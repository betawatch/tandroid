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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tm9 extends FrameLayout implements tue {
    public final LinearLayout H;
    public final ImageView I;
    public final wj3 J;
    public final nve K;
    public final FrameLayout L;
    public final d79 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final vk9 S;
    public final vk9 T;
    public final vk9 U;
    public final vk9 V;
    public final vk9 W;
    public final jt2 a;
    public final ArrayList a0;
    public final wue b;
    public final ArrayList b0;
    public final View c;
    public final ArrayList c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public int e0;
    public final ImageView f;
    public int f0;
    public boolean g0;
    public final LinearLayout h;
    public final GradientDrawable h0;
    public final GradientDrawable i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public final ImageView n;
    public final ArrayList n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final ImageView r;
    public boolean r0;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final jz1 y;

    public tm9(Context context, final jt2 jt2Var) {
        super(context);
        this.O = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.e0 = -1;
        this.f0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.a = jt2Var;
        wue wueVar = ((b82) jt2Var.b).c;
        this.b = wueVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ave.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ave.u0(i, wueVar), ave.q1(0.0f, ave.u0(i, wueVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, g2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ave.q1(0.0f, ave.u0(i, wueVar)), ave.u0(i, wueVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, g2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, g2i.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = ave.Hl;
        int u0 = ave.u0(i2, wueVar);
        int u02 = ave.u0(i2, wueVar);
        int i3 = ave.c6;
        Drawable X = ave.X(u0, ave.s(u02, ave.u0(i3, wueVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new yk9(X));
        int i4 = ave.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i4, wueVar, mode);
        u8i.a(imageView);
        imageView.setContentDescription(rf6.M0(2131754874, null));
        imageView.setOnClickListener(new u20(jt2Var, (byte) 15));
        frameLayout.addView(imageView, g2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new yk9(Z));
        frameLayout.addView(linearLayout, g2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, -1);
        xve M = bwe.M(i3);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M, wueVar);
        bwe.s(imageView2, i4, wueVar, mode);
        u8i.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                jt2 jt2Var2 = jt2Var;
                switch (b2) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, g2i.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        rq9 d02 = ave.d0(ave.u0(i3, wueVar), 1, -1);
        xve M2 = bwe.M(i3);
        imageView3.setBackground(d02);
        bwe.j(imageView3, d02, null, M2, wueVar);
        bwe.s(imageView3, i4, wueVar, mode);
        u8i.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, g2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, g2i.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, g2i.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout3.addView(linearLayout2, g2i.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sd(context));
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, i4, wueVar, mode);
        Drawable X2 = ave.X(ave.u0(i2, wueVar), ave.s(ave.u0(i2, wueVar), ave.u0(i3, wueVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new yk9(X2));
        linearLayout2.addView(imageView4, g2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u8i.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = ave.Z(pm.M(22.0f), ave.u0(i, wueVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new yk9(Z2));
        frameLayout4.addView(frameLayout5, g2i.e(-2, 44, 81));
        ob4 ob4Var = new ob4(context, (byte) 2);
        ob4Var.setClipToOutline(true);
        ob4Var.setOutlineProvider(new jk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ob4Var.addView(linearLayout3);
        frameLayout5.addView(ob4Var, g2i.c(-1.0f, -1));
        jz1 jz1Var = new jz1(context, 24);
        this.y = jz1Var;
        jz1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        bwe.s(jz1Var, i4, wueVar, mode);
        rq9 X3 = ave.X(ave.u0(i, wueVar), ave.u0(i3, wueVar), pm.M(20.0f), pm.M(20.0f));
        xve M3 = bwe.M(i);
        xve M4 = bwe.M(i3);
        jz1Var.setBackground(X3);
        bwe.j(jz1Var, X3, M3, M4, wueVar);
        jz1Var.j(hz1.e, false);
        linearLayout3.addView(jz1Var, g2i.r(38, 38, 16));
        u8i.a(jz1Var);
        jz1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        jz1Var.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        a(R.drawable.iv_text, 1, false);
        a(R.drawable.iv_lists, 2, true);
        a(R.drawable.iv_table, 4, true);
        a(R.drawable.iv_math, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.I = imageView5;
        imageView5.setImageResource(R.drawable.outline_poll_attach_24);
        imageView5.setScaleType(scaleType);
        bwe.s(imageView5, i4, wueVar, mode);
        rq9 X4 = ave.X(ave.u0(i, wueVar), ave.u0(i3, wueVar), pm.M(20.0f), pm.M(20.0f));
        xve M5 = bwe.M(i);
        xve M6 = bwe.M(i3);
        imageView5.setBackground(X4);
        bwe.j(imageView5, X4, M5, M6, wueVar);
        linearLayout3.addView(imageView5, g2i.t(38, 38, 16, 2, 0, 0, 0));
        u8i.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, g2i.l(1.0f, 0, 44));
        nve nveVar = new nve((byte) 15, context, this);
        this.K = nveVar;
        nveVar.setOrientation(0);
        nveVar.setClipToPadding(false);
        nveVar.setClipChildren(false);
        nveVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(nveVar, g2i.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(frameLayout6, g2i.e(80, 60, 81));
        d79 d79Var = new d79(context);
        this.M = d79Var;
        d79Var.f(R.raw.group_pip_delete_icon, pm.M(16.0f), pm.M(16.0f), null);
        a79 animatedDrawable = d79Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        d79Var.setScaleType(scaleType);
        d79Var.setColorFilter(new PorterDuffColorFilter(ave.u0(i4, wueVar), mode));
        Drawable Z3 = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(d79Var, i2, Z3);
        d79Var.setBackground(new yk9(Z3));
        frameLayout6.addView(d79Var, g2i.e(-1, -1, ws7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new yk9(Z4));
        nveVar.addView(frameLayout7, g2i.c(44.0f, -2));
        sm9 sm9Var = new sm9(this, context, (byte) 0);
        sm9Var.setHorizontalScrollBarEnabled(false);
        sm9Var.setClipToOutline(true);
        sm9Var.setOutlineProvider(new jk((byte) 15));
        frameLayout7.addView(sm9Var, g2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        sm9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        vk9 vk9Var = new vk9(R.drawable.iv_quote, wueVar, context);
        this.W = vk9Var;
        vk9Var.c(i2);
        vk9Var.setContentDescription(rf6.M0(2131745971, null));
        final byte b6 = 0;
        vk9Var.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(vk9Var, g2i.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        vk9 vk9Var2 = new vk9(R.drawable.iv_button, wueVar, context);
        this.T = vk9Var2;
        vk9Var2.c(i2);
        vk9Var2.setContentDescription(rf6.M0(2131745539, null));
        final byte b7 = 1;
        vk9Var2.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(vk9Var2, g2i.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z5 = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new yk9(Z5));
        nveVar.addView(linearLayout5, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var3 = new vk9(R.drawable.media_link_24, wueVar, context);
        this.S = vk9Var3;
        vk9Var3.c(i2);
        vk9Var3.setContentDescription(rf6.M0(2131751667, null));
        final byte b8 = 2;
        vk9Var3.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(vk9Var3, g2i.r(38, 38, 16));
        vk9 vk9Var4 = new vk9(R.drawable.msg_calendar2, wueVar, context);
        this.U = vk9Var4;
        vk9Var4.c(i2);
        vk9Var4.setContentDescription(rf6.M0(2131754857, null));
        final byte b9 = 3;
        vk9Var4.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(vk9Var4, g2i.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z6 = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new yk9(Z6));
        nveVar.addView(linearLayout6, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var5 = new vk9(R.drawable.iv_math, wueVar, context);
        this.V = vk9Var5;
        vk9Var5.c(i2);
        vk9Var5.d();
        arrayList.add(vk9Var5);
        vk9Var5.setContentDescription(rf6.M0(2131754859, null));
        final byte b10 = 4;
        vk9Var5.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(vk9Var5, g2i.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z7 = ave.Z(pm.M(22.0f), ave.u0(i2, wueVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new yk9(Z7));
        nveVar.addView(linearLayout7, 0, g2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        vk9 vk9Var6 = new vk9(R.drawable.input_ai, wueVar, context);
        vk9Var6.setImageDrawable(new sd(context));
        vk9Var6.c(i2);
        vk9Var6.setContentDescription(rf6.M0(2131755003, null));
        final byte b11 = 5;
        vk9Var6.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(vk9Var6, g2i.r(38, 38, 16));
        wj3 wj3Var = new wj3(this, context, wueVar);
        this.J = wj3Var;
        int i5 = ave.Je;
        Drawable Z8 = ave.Z(pm.M(22.0f), ave.u0(i5, wueVar));
        f(wj3Var, i5, Z8);
        wj3Var.setBackground(new yk9(Z8));
        u8i.a(wj3Var);
        linearLayout2.addView(wj3Var, g2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        wj3Var.setContentDescription("Send");
        final byte b12 = 6;
        wj3Var.setOnClickListener(new View.OnClickListener() { // from class: pm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                jt2 jt2Var2 = jt2Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        break;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        break;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        break;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        break;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        break;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        break;
                }
            }
        });
        wj3Var.setOnLongClickListener(new lu(jt2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        vk9 vk9Var = new vk9(i, this.b, linearLayout.getContext());
        vk9Var.c(ave.X5);
        if (z) {
            vk9Var.d();
            this.c0.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(zk9.k0(i2));
        vk9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(vk9Var);
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        vk9 vk9Var = new vk9(i, this.b, getContext());
        vk9Var.c(ave.Hl);
        if (z) {
            vk9Var.d();
            this.c0.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(zk9.m0(i2));
        vk9Var.setOnClickListener(new View.OnClickListener() { // from class: qm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((b82) tm9.this.a.b).N.h4(i2);
            }
        });
        this.b0.add(vk9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vk9 vk9Var = (vk9) obj;
            int intValue = ((Integer) vk9Var.getTag()).intValue();
            vk9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                vk9Var.setEnabled(z5);
            }
        }
        vk9 vk9Var2 = this.S;
        vk9Var2.setSelected(z);
        vk9 vk9Var3 = this.U;
        vk9Var3.setSelected(z2);
        vk9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        vk9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vk9 vk9Var = (vk9) obj;
            boolean z = i == ((Integer) vk9Var.getTag()).intValue();
            vk9Var.setSelected(z);
            if (!z || i2 == 0) {
                vk9Var.a();
            } else {
                vk9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        d79 d79Var = this.M;
        if (z2) {
            d79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
        } else {
            d79Var.animate().cancel();
            d79Var.setScaleX(f);
            d79Var.setScaleY(f);
        }
        d79Var.setColorFilter(new PorterDuffColorFilter(ave.u0(z ? ave.k7 : ave.A6, this.b), PorterDuff.Mode.SRC_IN));
        a79 animatedDrawable = d79Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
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
        this.j0.add(view);
        this.k0.add(drawable);
        this.l0.add(Integer.valueOf(i));
        wue wueVar = this.b;
        this.m0.add(Integer.valueOf(ave.u0(i, wueVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? ave.s(ave.u0(i, wueVar), ave.u0(ave.c6, wueVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        nve nveVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : pm.M(30.0f)).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: rm9
                public final /* synthetic */ tm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    tm9 tm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            nveVar.setVisibility(0);
            nveVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : pm.M(30.0f)).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: rm9
                public final /* synthetic */ tm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    tm9 tm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: rm9
                public final /* synthetic */ tm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    tm9 tm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : pm.M(30.0f));
        nveVar.setVisibility(i == 1 ? 0 : 8);
        nveVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        nveVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        nveVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        nveVar.setTranslationY(i == 1 ? 0.0f : pm.M(30.0f));
        frameLayout.setVisibility(i != 2 ? (byte) 8 : (byte) 0);
        frameLayout.setAlpha(i == 2 ? 1.0f : 0.0f);
        frameLayout.setScaleX(i == 2 ? 1.0f : 0.8f);
        frameLayout.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public ImageView getAddButton() {
        return this.I;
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

    public bz1 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        hz1 hz1Var = z ? hz1.d : hz1.e;
        jz1 jz1Var = this.y;
        jz1Var.j(hz1Var, true);
        jz1Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vk9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.W.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        this.J.setResourceId(z ? R.drawable.input_done : R.drawable.send_plane_24);
    }

    public void setSendEnabled(boolean z) {
        wj3 wj3Var = this.J;
        if (wj3Var.isEnabled() == z) {
            return;
        }
        wj3Var.setEnabled(z);
        qp8.t(wj3Var.animate(), z ? 1.0f : 0.5f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        this.J.invalidate();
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
    @Override // tue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        wue wueVar = this.b;
        try {
            int u0 = ave.u0(ave.X5, wueVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, ave.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{ave.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = ave.u0(((Integer) this.l0.get(i)).intValue(), wueVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = ave.s(u02, ave.u0(ave.c6, wueVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        ave.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        ave.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    ave.B1(u02, drawable);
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
            d79 d79Var = this.M;
            if (d79Var != null) {
                int u03 = ave.u0(this.g0 ? ave.k7 : ave.A6, wueVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                d79Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
