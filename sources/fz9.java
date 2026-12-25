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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fz9 extends FrameLayout implements w6c {
    public final LinearLayout H;
    public final ImageView I;
    public final oo3 J;
    public final r7c K;
    public final FrameLayout L;
    public final yi9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final gx9 S;
    public final gx9 T;
    public final gx9 U;
    public final gx9 V;
    public final gx9 W;
    public final kb2 a;
    public final ArrayList a0;
    public final z6c b;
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
    public final m22 y;

    public fz9(Context context, final kb2 kb2Var) {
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
        this.a = kb2Var;
        z6c z6cVar = kb2Var.a.c;
        this.b = z6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = d7c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{d7c.u0(i, z6cVar), d7c.q1(0.0f, d7c.u0(i, z6cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, eff.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{d7c.q1(0.0f, d7c.u0(i, z6cVar)), d7c.u0(i, z6cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, eff.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, eff.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = d7c.Hl;
        int u0 = d7c.u0(i2, z6cVar);
        int u02 = d7c.u0(i2, z6cVar);
        int i3 = d7c.c6;
        Drawable X = d7c.X(u0, d7c.s(u02, d7c.u0(i3, z6cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new jx9(X));
        int i4 = d7c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i4, z6cVar, mode);
        slf.a(imageView);
        imageView.setContentDescription(uo6.M0(2131754874, null));
        imageView.setOnClickListener(new q30(kb2Var, (byte) 14));
        frameLayout.addView(imageView, eff.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new jx9(Z));
        frameLayout.addView(linearLayout, eff.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M = f8c.M(i3);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M, z6cVar);
        f8c.s(imageView2, i4, z6cVar, mode);
        slf.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                kb2 kb2Var2 = kb2Var;
                switch (b2) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, eff.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        k3a d02 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
        b8c M2 = f8c.M(i3);
        imageView3.setBackground(d02);
        f8c.j(imageView3, d02, null, M2, z6cVar);
        f8c.s(imageView3, i4, z6cVar, mode);
        slf.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, eff.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, eff.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, eff.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout3.addView(linearLayout2, eff.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i4, z6cVar, mode);
        Drawable X2 = d7c.X(d7c.u0(i2, z6cVar), d7c.s(d7c.u0(i2, z6cVar), d7c.u0(i3, z6cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new jx9(X2));
        linearLayout2.addView(imageView4, eff.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        slf.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = d7c.Z(cn.M(22.0f), d7c.u0(i, z6cVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new jx9(Z2));
        frameLayout4.addView(frameLayout5, eff.e(-2, 44, 81));
        mh4 mh4Var = new mh4(context, (byte) 2);
        mh4Var.setClipToOutline(true);
        mh4Var.setOutlineProvider(new tk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        mh4Var.addView(linearLayout3);
        frameLayout5.addView(mh4Var, eff.c(-1.0f, -1));
        m22 m22Var = new m22(context, 24);
        this.y = m22Var;
        m22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        f8c.s(m22Var, i4, z6cVar, mode);
        k3a X3 = d7c.X(d7c.u0(i, z6cVar), d7c.u0(i3, z6cVar), cn.M(20.0f), cn.M(20.0f));
        b8c M3 = f8c.M(i);
        b8c M4 = f8c.M(i3);
        m22Var.setBackground(X3);
        f8c.j(m22Var, X3, M3, M4, z6cVar);
        m22Var.j(k22.e, false);
        linearLayout3.addView(m22Var, eff.r(38, 38, 16));
        slf.a(m22Var);
        m22Var.setContentDescription("Emoji");
        final byte b4 = 10;
        m22Var.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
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
        f8c.s(imageView5, i4, z6cVar, mode);
        k3a X4 = d7c.X(d7c.u0(i, z6cVar), d7c.u0(i3, z6cVar), cn.M(20.0f), cn.M(20.0f));
        b8c M5 = f8c.M(i);
        b8c M6 = f8c.M(i3);
        imageView5.setBackground(X4);
        f8c.j(imageView5, X4, M5, M6, z6cVar);
        linearLayout3.addView(imageView5, eff.t(38, 38, 16, 2, 0, 0, 0));
        slf.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, eff.l(1.0f, 0, 44));
        r7c r7cVar = new r7c((byte) 14, context, this);
        this.K = r7cVar;
        r7cVar.setOrientation(0);
        r7cVar.setClipToPadding(false);
        r7cVar.setClipChildren(false);
        r7cVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(r7cVar, eff.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(frameLayout6, eff.e(80, 60, 81));
        yi9 yi9Var = new yi9(context);
        this.M = yi9Var;
        yi9Var.f(R.raw.group_pip_delete_icon, cn.M(16.0f), cn.M(16.0f), null);
        vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        yi9Var.setScaleType(scaleType);
        yi9Var.setColorFilter(new PorterDuffColorFilter(d7c.u0(i4, z6cVar), mode));
        Drawable Z3 = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(yi9Var, i2, Z3);
        yi9Var.setBackground(new jx9(Z3));
        frameLayout6.addView(yi9Var, eff.e(-1, -1, v28.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new jx9(Z4));
        r7cVar.addView(frameLayout7, eff.c(44.0f, -2));
        ez9 ez9Var = new ez9(this, context, (byte) 0);
        ez9Var.setHorizontalScrollBarEnabled(false);
        ez9Var.setClipToOutline(true);
        ez9Var.setOutlineProvider(new tk((byte) 14));
        frameLayout7.addView(ez9Var, eff.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ez9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        gx9 gx9Var = new gx9(R.drawable.iv_quote, z6cVar, context);
        this.W = gx9Var;
        gx9Var.c(i2);
        gx9Var.setContentDescription(uo6.M0(2131746004, null));
        final byte b6 = 0;
        gx9Var.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(gx9Var, eff.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        gx9 gx9Var2 = new gx9(R.drawable.iv_button, z6cVar, context);
        this.T = gx9Var2;
        gx9Var2.c(i2);
        gx9Var2.setContentDescription(uo6.M0(2131745572, null));
        final byte b7 = 1;
        gx9Var2.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(gx9Var2, eff.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z5 = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new jx9(Z5));
        r7cVar.addView(linearLayout5, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var3 = new gx9(R.drawable.media_link_24, z6cVar, context);
        this.S = gx9Var3;
        gx9Var3.c(i2);
        gx9Var3.setContentDescription(uo6.M0(2131751667, null));
        final byte b8 = 2;
        gx9Var3.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(gx9Var3, eff.r(38, 38, 16));
        gx9 gx9Var4 = new gx9(R.drawable.msg_calendar2, z6cVar, context);
        this.U = gx9Var4;
        gx9Var4.c(i2);
        gx9Var4.setContentDescription(uo6.M0(2131754857, null));
        final byte b9 = 3;
        gx9Var4.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(gx9Var4, eff.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z6 = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new jx9(Z6));
        r7cVar.addView(linearLayout6, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var5 = new gx9(R.drawable.iv_math, z6cVar, context);
        this.V = gx9Var5;
        gx9Var5.c(i2);
        gx9Var5.d();
        arrayList.add(gx9Var5);
        gx9Var5.setContentDescription(uo6.M0(2131754859, null));
        final byte b10 = 4;
        gx9Var5.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(gx9Var5, eff.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z7 = d7c.Z(cn.M(22.0f), d7c.u0(i2, z6cVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new jx9(Z7));
        r7cVar.addView(linearLayout7, 0, eff.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gx9 gx9Var6 = new gx9(R.drawable.input_ai, z6cVar, context);
        gx9Var6.setImageDrawable(new ud(context));
        gx9Var6.c(i2);
        gx9Var6.setContentDescription(uo6.M0(2131755003, null));
        final byte b11 = 5;
        gx9Var6.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(gx9Var6, eff.r(38, 38, 16));
        oo3 oo3Var = new oo3(this, context, z6cVar);
        this.J = oo3Var;
        int i5 = d7c.Je;
        Drawable Z8 = d7c.Z(cn.M(22.0f), d7c.u0(i5, z6cVar));
        f(oo3Var, i5, Z8);
        oo3Var.setBackground(new jx9(Z8));
        slf.a(oo3Var);
        linearLayout2.addView(oo3Var, eff.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        oo3Var.setContentDescription("Send");
        final byte b12 = 6;
        oo3Var.setOnClickListener(new View.OnClickListener() { // from class: bz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                kb2 kb2Var2 = kb2Var;
                switch (b22) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        break;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        break;
                    case 2:
                        kb2Var2.a.N.j4();
                        break;
                    case 3:
                        kb2Var2.a.N.g4();
                        break;
                    case 4:
                        kb2Var2.a.N.k4();
                        break;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        break;
                    case 10:
                        kb2Var2.a.q0();
                        break;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        break;
                }
            }
        });
        oo3Var.setOnLongClickListener(new av(kb2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        gx9 gx9Var = new gx9(i, this.b, linearLayout.getContext());
        gx9Var.c(d7c.X5);
        if (z) {
            gx9Var.d();
            this.c0.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(kx9.k0(i2));
        gx9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(gx9Var);
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        gx9 gx9Var = new gx9(i, this.b, getContext());
        gx9Var.c(d7c.Hl);
        if (z) {
            gx9Var.d();
            this.c0.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(kx9.m0(i2));
        gx9Var.setOnClickListener(new View.OnClickListener() { // from class: cz9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fz9.this.a.a.N.h4(i2);
            }
        });
        this.b0.add(gx9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gx9 gx9Var = (gx9) obj;
            int intValue = ((Integer) gx9Var.getTag()).intValue();
            gx9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                gx9Var.setEnabled(z5);
            }
        }
        gx9 gx9Var2 = this.S;
        gx9Var2.setSelected(z);
        gx9 gx9Var3 = this.U;
        gx9Var3.setSelected(z2);
        gx9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        gx9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            gx9 gx9Var = (gx9) obj;
            boolean z = i == ((Integer) gx9Var.getTag()).intValue();
            gx9Var.setSelected(z);
            if (!z || i2 == 0) {
                gx9Var.a();
            } else {
                gx9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        yi9 yi9Var = this.M;
        if (z2) {
            yi9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k93.h).start();
        } else {
            yi9Var.animate().cancel();
            yi9Var.setScaleX(f);
            yi9Var.setScaleY(f);
        }
        yi9Var.setColorFilter(new PorterDuffColorFilter(d7c.u0(z ? d7c.k7 : d7c.A6, this.b), PorterDuff.Mode.SRC_IN));
        vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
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
        z6c z6cVar = this.b;
        this.m0.add(Integer.valueOf(d7c.u0(i, z6cVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? d7c.s(d7c.u0(i, z6cVar), d7c.u0(d7c.c6, z6cVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        r7c r7cVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : cn.M(30.0f)).setDuration(420L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: dz9
                public final /* synthetic */ fz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    fz9 fz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            r7cVar.setVisibility(0);
            r7cVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : cn.M(30.0f)).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: dz9
                public final /* synthetic */ fz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    fz9 fz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: dz9
                public final /* synthetic */ fz9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    fz9 fz9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : cn.M(30.0f));
        r7cVar.setVisibility(i == 1 ? 0 : 8);
        r7cVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        r7cVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        r7cVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        r7cVar.setTranslationY(i == 1 ? 0.0f : cn.M(30.0f));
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

    public e22 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        k22 k22Var = z ? k22.d : k22.e;
        m22 m22Var = this.y;
        m22Var.j(k22Var, true);
        m22Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gx9) obj).setPremiumLocked(z);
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
        oo3 oo3Var = this.J;
        if (oo3Var.isEnabled() == z) {
            return;
        }
        oo3Var.setEnabled(z);
        k09.t(oo3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // w6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        z6c z6cVar = this.b;
        try {
            int u0 = d7c.u0(d7c.X5, z6cVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, d7c.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{d7c.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = d7c.u0(((Integer) this.l0.get(i)).intValue(), z6cVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = d7c.s(u02, d7c.u0(d7c.c6, z6cVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        d7c.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        d7c.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    d7c.B1(u02, drawable);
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
            yi9 yi9Var = this.M;
            if (yi9Var != null) {
                int u03 = d7c.u0(this.g0 ? d7c.k7 : d7c.A6, z6cVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                yi9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
