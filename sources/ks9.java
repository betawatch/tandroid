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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ks9 extends FrameLayout implements rle {
    public final LinearLayout H;
    public final ImageView I;
    public final ml3 J;
    public final mme K;
    public final FrameLayout L;
    public final lc9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final mq9 S;
    public final mq9 T;
    public final mq9 U;
    public final mq9 V;
    public final mq9 W;
    public final kq6 a;
    public final ArrayList a0;
    public final ule b;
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
    public final n02 y;

    public ks9(Context context, final kq6 kq6Var) {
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
        this.a = kq6Var;
        ule uleVar = ((i92) kq6Var.b).c;
        this.b = uleVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = yle.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{yle.u0(i, uleVar), yle.q1(0.0f, yle.u0(i, uleVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, euh.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{yle.q1(0.0f, yle.u0(i, uleVar)), yle.u0(i, uleVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, euh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, euh.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = yle.Hl;
        int u0 = yle.u0(i2, uleVar);
        int u02 = yle.u0(i2, uleVar);
        int i3 = yle.c6;
        Drawable X = yle.X(u0, yle.s(u02, yle.u0(i3, uleVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new pq9(X));
        int i4 = yle.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i4, uleVar, mode);
        u0i.a(imageView);
        imageView.setContentDescription(fj6.M0(2131754874, null));
        imageView.setOnClickListener(new z20(kq6Var, (byte) 15));
        frameLayout.addView(imageView, euh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new pq9(Z));
        frameLayout.addView(linearLayout, euh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M = ane.M(i3);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M, uleVar);
        ane.s(imageView2, i4, uleVar, mode);
        u0i.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                kq6 kq6Var2 = kq6Var;
                switch (b2) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, euh.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        qw9 d02 = yle.d0(yle.u0(i3, uleVar), 1, -1);
        wme M2 = ane.M(i3);
        imageView3.setBackground(d02);
        ane.j(imageView3, d02, null, M2, uleVar);
        ane.s(imageView3, i4, uleVar, mode);
        u0i.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, euh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, euh.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, euh.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout3.addView(linearLayout2, euh.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new qd(context));
        imageView4.setScaleType(scaleType);
        ane.s(imageView4, i4, uleVar, mode);
        Drawable X2 = yle.X(yle.u0(i2, uleVar), yle.s(yle.u0(i2, uleVar), yle.u0(i3, uleVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new pq9(X2));
        linearLayout2.addView(imageView4, euh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u0i.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = yle.Z(nm.M(22.0f), yle.u0(i, uleVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new pq9(Z2));
        frameLayout4.addView(frameLayout5, euh.e(-2, 44, 81));
        pd4 pd4Var = new pd4(context, (byte) 2);
        pd4Var.setClipToOutline(true);
        pd4Var.setOutlineProvider(new hk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        pd4Var.addView(linearLayout3);
        frameLayout5.addView(pd4Var, euh.c(-1.0f, -1));
        n02 n02Var = new n02(context, 24);
        this.y = n02Var;
        n02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        ane.s(n02Var, i4, uleVar, mode);
        qw9 X3 = yle.X(yle.u0(i, uleVar), yle.u0(i3, uleVar), nm.M(20.0f), nm.M(20.0f));
        wme M3 = ane.M(i);
        wme M4 = ane.M(i3);
        n02Var.setBackground(X3);
        ane.j(n02Var, X3, M3, M4, uleVar);
        n02Var.j(l02.e, false);
        linearLayout3.addView(n02Var, euh.r(38, 38, 16));
        u0i.a(n02Var);
        n02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        n02Var.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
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
        ane.s(imageView5, i4, uleVar, mode);
        qw9 X4 = yle.X(yle.u0(i, uleVar), yle.u0(i3, uleVar), nm.M(20.0f), nm.M(20.0f));
        wme M5 = ane.M(i);
        wme M6 = ane.M(i3);
        imageView5.setBackground(X4);
        ane.j(imageView5, X4, M5, M6, uleVar);
        linearLayout3.addView(imageView5, euh.t(38, 38, 16, 2, 0, 0, 0));
        u0i.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, euh.l(1.0f, 0, 44));
        mme mmeVar = new mme((byte) 15, context, this);
        this.K = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setClipToPadding(false);
        mmeVar.setClipChildren(false);
        mmeVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(mmeVar, euh.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(frameLayout6, euh.e(80, 60, 81));
        lc9 lc9Var = new lc9(context);
        this.M = lc9Var;
        lc9Var.f(R.raw.group_pip_delete_icon, nm.M(16.0f), nm.M(16.0f), null);
        ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        lc9Var.setScaleType(scaleType);
        lc9Var.setColorFilter(new PorterDuffColorFilter(yle.u0(i4, uleVar), mode));
        Drawable Z3 = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(lc9Var, i2, Z3);
        lc9Var.setBackground(new pq9(Z3));
        frameLayout6.addView(lc9Var, euh.e(-1, -1, ex7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new pq9(Z4));
        mmeVar.addView(frameLayout7, euh.c(44.0f, -2));
        js9 js9Var = new js9(this, context, (byte) 0);
        js9Var.setHorizontalScrollBarEnabled(false);
        js9Var.setClipToOutline(true);
        js9Var.setOutlineProvider(new hk((byte) 15));
        frameLayout7.addView(js9Var, euh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        js9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        mq9 mq9Var = new mq9(R.drawable.iv_quote, uleVar, context);
        this.W = mq9Var;
        mq9Var.c(i2);
        mq9Var.setContentDescription(fj6.M0(2131745971, null));
        final byte b6 = 0;
        mq9Var.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(mq9Var, euh.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        mq9 mq9Var2 = new mq9(R.drawable.iv_button, uleVar, context);
        this.T = mq9Var2;
        mq9Var2.c(i2);
        mq9Var2.setContentDescription(fj6.M0(2131745539, null));
        final byte b7 = 1;
        mq9Var2.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(mq9Var2, euh.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z5 = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new pq9(Z5));
        mmeVar.addView(linearLayout5, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var3 = new mq9(R.drawable.media_link_24, uleVar, context);
        this.S = mq9Var3;
        mq9Var3.c(i2);
        mq9Var3.setContentDescription(fj6.M0(2131751667, null));
        final byte b8 = 2;
        mq9Var3.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(mq9Var3, euh.r(38, 38, 16));
        mq9 mq9Var4 = new mq9(R.drawable.msg_calendar2, uleVar, context);
        this.U = mq9Var4;
        mq9Var4.c(i2);
        mq9Var4.setContentDescription(fj6.M0(2131754857, null));
        final byte b9 = 3;
        mq9Var4.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(mq9Var4, euh.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z6 = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new pq9(Z6));
        mmeVar.addView(linearLayout6, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var5 = new mq9(R.drawable.iv_math, uleVar, context);
        this.V = mq9Var5;
        mq9Var5.c(i2);
        mq9Var5.d();
        arrayList.add(mq9Var5);
        mq9Var5.setContentDescription(fj6.M0(2131754859, null));
        final byte b10 = 4;
        mq9Var5.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(mq9Var5, euh.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z7 = yle.Z(nm.M(22.0f), yle.u0(i2, uleVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new pq9(Z7));
        mmeVar.addView(linearLayout7, 0, euh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mq9 mq9Var6 = new mq9(R.drawable.input_ai, uleVar, context);
        mq9Var6.setImageDrawable(new qd(context));
        mq9Var6.c(i2);
        mq9Var6.setContentDescription(fj6.M0(2131755003, null));
        final byte b11 = 5;
        mq9Var6.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(mq9Var6, euh.r(38, 38, 16));
        ml3 ml3Var = new ml3(this, context, uleVar);
        this.J = ml3Var;
        int i5 = yle.Je;
        Drawable Z8 = yle.Z(nm.M(22.0f), yle.u0(i5, uleVar));
        f(ml3Var, i5, Z8);
        ml3Var.setBackground(new pq9(Z8));
        u0i.a(ml3Var);
        linearLayout2.addView(ml3Var, euh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ml3Var.setContentDescription("Send");
        final byte b12 = 6;
        ml3Var.setOnClickListener(new View.OnClickListener() { // from class: gs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                kq6 kq6Var2 = kq6Var;
                switch (b22) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        break;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        break;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        break;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        break;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        break;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        break;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        break;
                }
            }
        });
        ml3Var.setOnLongClickListener(new ku(kq6Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        mq9 mq9Var = new mq9(i, this.b, linearLayout.getContext());
        mq9Var.c(yle.X5);
        if (z) {
            mq9Var.d();
            this.c0.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(qq9.l0(i2));
        mq9Var.setOnClickListener(new jb(this, i2, (byte) 6));
        this.a0.add(mq9Var);
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        mq9 mq9Var = new mq9(i, this.b, getContext());
        mq9Var.c(yle.Hl);
        if (z) {
            mq9Var.d();
            this.c0.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(qq9.n0(i2));
        mq9Var.setOnClickListener(new View.OnClickListener() { // from class: hs9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((i92) ks9.this.a.b).N.h4(i2);
            }
        });
        this.b0.add(mq9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mq9 mq9Var = (mq9) obj;
            int intValue = ((Integer) mq9Var.getTag()).intValue();
            mq9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                mq9Var.setEnabled(z5);
            }
        }
        mq9 mq9Var2 = this.S;
        mq9Var2.setSelected(z);
        mq9 mq9Var3 = this.U;
        mq9Var3.setSelected(z2);
        mq9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        mq9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mq9 mq9Var = (mq9) obj;
            boolean z = i == ((Integer) mq9Var.getTag()).intValue();
            mq9Var.setSelected(z);
            if (!z || i2 == 0) {
                mq9Var.a();
            } else {
                mq9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        lc9 lc9Var = this.M;
        if (z2) {
            lc9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i63.h).start();
        } else {
            lc9Var.animate().cancel();
            lc9Var.setScaleX(f);
            lc9Var.setScaleY(f);
        }
        lc9Var.setColorFilter(new PorterDuffColorFilter(yle.u0(z ? yle.k7 : yle.A6, this.b), PorterDuff.Mode.SRC_IN));
        ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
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
        ule uleVar = this.b;
        this.m0.add(Integer.valueOf(yle.u0(i, uleVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? yle.s(yle.u0(i, uleVar), yle.u0(yle.c6, uleVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        mme mmeVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : nm.M(30.0f)).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: is9
                public final /* synthetic */ ks9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    ks9 ks9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            mmeVar.setVisibility(0);
            mmeVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : nm.M(30.0f)).setDuration(420L).setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: is9
                public final /* synthetic */ ks9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ks9 ks9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: is9
                public final /* synthetic */ ks9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ks9 ks9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : nm.M(30.0f));
        mmeVar.setVisibility(i == 1 ? 0 : 8);
        mmeVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        mmeVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        mmeVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        mmeVar.setTranslationY(i == 1 ? 0.0f : nm.M(30.0f));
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

    public f02 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        l02 l02Var = z ? l02.d : l02.e;
        n02 n02Var = this.y;
        n02Var.j(l02Var, true);
        n02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mq9) obj).setPremiumLocked(z);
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
        ml3 ml3Var = this.J;
        if (ml3Var.isEnabled() == z) {
            return;
        }
        ml3Var.setEnabled(z);
        nu8.t(ml3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // rle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        ule uleVar = this.b;
        try {
            int u0 = yle.u0(yle.X5, uleVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, yle.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{yle.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = yle.u0(((Integer) this.l0.get(i)).intValue(), uleVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = yle.s(u02, yle.u0(yle.c6, uleVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        yle.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        yle.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    yle.B1(u02, drawable);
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
            lc9 lc9Var = this.M;
            if (lc9Var != null) {
                int u03 = yle.u0(this.g0 ? yle.k7 : yle.A6, uleVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                lc9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
