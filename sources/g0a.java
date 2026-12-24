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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class g0a extends FrameLayout implements e8c {
    public final LinearLayout H;
    public final ImageView I;
    public final qo3 J;
    public final z8c K;
    public final FrameLayout L;
    public final yj9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final gy9 S;
    public final gy9 T;
    public final gy9 U;
    public final gy9 V;
    public final gy9 W;
    public final mb2 a;
    public final ArrayList a0;
    public final h8c b;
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
    public final o22 y;

    public g0a(Context context, final mb2 mb2Var) {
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
        this.a = mb2Var;
        h8c h8cVar = mb2Var.a.c;
        this.b = h8cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = l8c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{l8c.u0(i, h8cVar), l8c.q1(0.0f, l8c.u0(i, h8cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, mgf.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{l8c.q1(0.0f, l8c.u0(i, h8cVar)), l8c.u0(i, h8cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, mgf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, mgf.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = l8c.Hl;
        int u0 = l8c.u0(i2, h8cVar);
        int u02 = l8c.u0(i2, h8cVar);
        int i3 = l8c.c6;
        Drawable X = l8c.X(u0, l8c.s(u02, l8c.u0(i3, h8cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new ky9(X));
        int i4 = l8c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i4, h8cVar, mode);
        anf.a(imageView);
        imageView.setContentDescription(xo6.M0(2131754874, null));
        imageView.setOnClickListener(new q30(mb2Var, (byte) 15));
        frameLayout.addView(imageView, mgf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new ky9(Z));
        frameLayout.addView(linearLayout, mgf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, -1);
        j9c M = n9c.M(i3);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M, h8cVar);
        n9c.s(imageView2, i4, h8cVar, mode);
        anf.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                mb2 mb2Var2 = mb2Var;
                switch (b2) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, mgf.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        l4a d02 = l8c.d0(l8c.u0(i3, h8cVar), 1, -1);
        j9c M2 = n9c.M(i3);
        imageView3.setBackground(d02);
        n9c.j(imageView3, d02, null, M2, h8cVar);
        n9c.s(imageView3, i4, h8cVar, mode);
        anf.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, mgf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, mgf.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, mgf.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout3.addView(linearLayout2, mgf.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, i4, h8cVar, mode);
        Drawable X2 = l8c.X(l8c.u0(i2, h8cVar), l8c.s(l8c.u0(i2, h8cVar), l8c.u0(i3, h8cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new ky9(X2));
        linearLayout2.addView(imageView4, mgf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        anf.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = l8c.Z(cn.M(22.0f), l8c.u0(i, h8cVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new ky9(Z2));
        frameLayout4.addView(frameLayout5, mgf.e(-2, 44, 81));
        oh4 oh4Var = new oh4(context, (byte) 2);
        oh4Var.setClipToOutline(true);
        oh4Var.setOutlineProvider(new tk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        oh4Var.addView(linearLayout3);
        frameLayout5.addView(oh4Var, mgf.c(-1.0f, -1));
        o22 o22Var = new o22(context, 24);
        this.y = o22Var;
        o22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        n9c.s(o22Var, i4, h8cVar, mode);
        l4a X3 = l8c.X(l8c.u0(i, h8cVar), l8c.u0(i3, h8cVar), cn.M(20.0f), cn.M(20.0f));
        j9c M3 = n9c.M(i);
        j9c M4 = n9c.M(i3);
        o22Var.setBackground(X3);
        n9c.j(o22Var, X3, M3, M4, h8cVar);
        o22Var.j(m22.e, false);
        linearLayout3.addView(o22Var, mgf.r(38, 38, 16));
        anf.a(o22Var);
        o22Var.setContentDescription("Emoji");
        final byte b4 = 10;
        o22Var.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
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
        n9c.s(imageView5, i4, h8cVar, mode);
        l4a X4 = l8c.X(l8c.u0(i, h8cVar), l8c.u0(i3, h8cVar), cn.M(20.0f), cn.M(20.0f));
        j9c M5 = n9c.M(i);
        j9c M6 = n9c.M(i3);
        imageView5.setBackground(X4);
        n9c.j(imageView5, X4, M5, M6, h8cVar);
        linearLayout3.addView(imageView5, mgf.t(38, 38, 16, 2, 0, 0, 0));
        anf.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, mgf.l(1.0f, 0, 44));
        z8c z8cVar = new z8c((byte) 14, context, this);
        this.K = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setClipToPadding(false);
        z8cVar.setClipChildren(false);
        z8cVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(z8cVar, mgf.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(frameLayout6, mgf.e(80, 60, 81));
        yj9 yj9Var = new yj9(context);
        this.M = yj9Var;
        yj9Var.f(R.raw.group_pip_delete_icon, cn.M(16.0f), cn.M(16.0f), null);
        vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        yj9Var.setScaleType(scaleType);
        yj9Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(i4, h8cVar), mode));
        Drawable Z3 = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(yj9Var, i2, Z3);
        yj9Var.setBackground(new ky9(Z3));
        frameLayout6.addView(yj9Var, mgf.e(-1, -1, j38.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new ky9(Z4));
        z8cVar.addView(frameLayout7, mgf.c(44.0f, -2));
        f0a f0aVar = new f0a(this, context, (byte) 0);
        f0aVar.setHorizontalScrollBarEnabled(false);
        f0aVar.setClipToOutline(true);
        f0aVar.setOutlineProvider(new tk((byte) 14));
        frameLayout7.addView(f0aVar, mgf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        f0aVar.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        gy9 gy9Var = new gy9(R.drawable.iv_quote, h8cVar, context);
        this.W = gy9Var;
        gy9Var.c(i2);
        gy9Var.setContentDescription(xo6.M0(2131746001, null));
        final byte b6 = 0;
        gy9Var.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(gy9Var, mgf.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        gy9 gy9Var2 = new gy9(R.drawable.iv_button, h8cVar, context);
        this.T = gy9Var2;
        gy9Var2.c(i2);
        gy9Var2.setContentDescription(xo6.M0(2131745569, null));
        final byte b7 = 1;
        gy9Var2.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(gy9Var2, mgf.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z5 = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new ky9(Z5));
        z8cVar.addView(linearLayout5, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var3 = new gy9(R.drawable.media_link_24, h8cVar, context);
        this.S = gy9Var3;
        gy9Var3.c(i2);
        gy9Var3.setContentDescription(xo6.M0(2131751667, null));
        final byte b8 = 2;
        gy9Var3.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(gy9Var3, mgf.r(38, 38, 16));
        gy9 gy9Var4 = new gy9(R.drawable.msg_calendar2, h8cVar, context);
        this.U = gy9Var4;
        gy9Var4.c(i2);
        gy9Var4.setContentDescription(xo6.M0(2131754857, null));
        final byte b9 = 3;
        gy9Var4.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(gy9Var4, mgf.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z6 = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new ky9(Z6));
        z8cVar.addView(linearLayout6, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var5 = new gy9(R.drawable.iv_math, h8cVar, context);
        this.V = gy9Var5;
        gy9Var5.c(i2);
        gy9Var5.d();
        arrayList.add(gy9Var5);
        gy9Var5.setContentDescription(xo6.M0(2131754859, null));
        final byte b10 = 4;
        gy9Var5.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(gy9Var5, mgf.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        Drawable Z7 = l8c.Z(cn.M(22.0f), l8c.u0(i2, h8cVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new ky9(Z7));
        z8cVar.addView(linearLayout7, 0, mgf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gy9 gy9Var6 = new gy9(R.drawable.input_ai, h8cVar, context);
        gy9Var6.setImageDrawable(new ud(context));
        gy9Var6.c(i2);
        gy9Var6.setContentDescription(xo6.M0(2131755003, null));
        final byte b11 = 5;
        gy9Var6.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(gy9Var6, mgf.r(38, 38, 16));
        qo3 qo3Var = new qo3(this, context, h8cVar);
        this.J = qo3Var;
        int i5 = l8c.Je;
        Drawable Z8 = l8c.Z(cn.M(22.0f), l8c.u0(i5, h8cVar));
        f(qo3Var, i5, Z8);
        qo3Var.setBackground(new ky9(Z8));
        anf.a(qo3Var);
        linearLayout2.addView(qo3Var, mgf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        qo3Var.setContentDescription("Send");
        final byte b12 = 6;
        qo3Var.setOnClickListener(new View.OnClickListener() { // from class: c0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                mb2 mb2Var2 = mb2Var;
                switch (b22) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        break;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        break;
                    case 2:
                        mb2Var2.a.N.i4();
                        break;
                    case 3:
                        mb2Var2.a.N.f4();
                        break;
                    case 4:
                        mb2Var2.a.N.j4();
                        break;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        break;
                    case 10:
                        mb2Var2.a.q0();
                        break;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        break;
                }
            }
        });
        qo3Var.setOnLongClickListener(new av(mb2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        gy9 gy9Var = new gy9(i, this.b, linearLayout.getContext());
        gy9Var.c(l8c.X5);
        if (z) {
            gy9Var.d();
            this.c0.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(ly9.k0(i2));
        gy9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(gy9Var);
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        gy9 gy9Var = new gy9(i, this.b, getContext());
        gy9Var.c(l8c.Hl);
        if (z) {
            gy9Var.d();
            this.c0.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(ly9.m0(i2));
        gy9Var.setOnClickListener(new View.OnClickListener() { // from class: d0a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g0a.this.a.a.N.g4(i2);
            }
        });
        this.b0.add(gy9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gy9 gy9Var = (gy9) obj;
            int intValue = ((Integer) gy9Var.getTag()).intValue();
            gy9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                gy9Var.setEnabled(z5);
            }
        }
        gy9 gy9Var2 = this.S;
        gy9Var2.setSelected(z);
        gy9 gy9Var3 = this.U;
        gy9Var3.setSelected(z2);
        gy9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        gy9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            gy9 gy9Var = (gy9) obj;
            boolean z = i == ((Integer) gy9Var.getTag()).intValue();
            gy9Var.setSelected(z);
            if (!z || i2 == 0) {
                gy9Var.a();
            } else {
                gy9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        yj9 yj9Var = this.M;
        if (z2) {
            yj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(m93.h).start();
        } else {
            yj9Var.animate().cancel();
            yj9Var.setScaleX(f);
            yj9Var.setScaleY(f);
        }
        yj9Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(z ? l8c.k7 : l8c.A6, this.b), PorterDuff.Mode.SRC_IN));
        vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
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
        h8c h8cVar = this.b;
        this.m0.add(Integer.valueOf(l8c.u0(i, h8cVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? l8c.s(l8c.u0(i, h8cVar), l8c.u0(l8c.c6, h8cVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        z8c z8cVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : cn.M(30.0f)).setDuration(420L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: e0a
                public final /* synthetic */ g0a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    g0a g0aVar = this.b;
                    switch (b3) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            z8cVar.setVisibility(0);
            z8cVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : cn.M(30.0f)).setDuration(420L).setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: e0a
                public final /* synthetic */ g0a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    g0a g0aVar = this.b;
                    switch (b3) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: e0a
                public final /* synthetic */ g0a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    g0a g0aVar = this.b;
                    switch (b3) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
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
        z8cVar.setVisibility(i == 1 ? 0 : 8);
        z8cVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        z8cVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        z8cVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        z8cVar.setTranslationY(i == 1 ? 0.0f : cn.M(30.0f));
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

    public g22 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        m22 m22Var = z ? m22.d : m22.e;
        o22 o22Var = this.y;
        o22Var.j(m22Var, true);
        o22Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gy9) obj).setPremiumLocked(z);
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
        qo3 qo3Var = this.J;
        if (qo3Var.isEnabled() == z) {
            return;
        }
        qo3Var.setEnabled(z);
        j19.t(qo3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // e8c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        h8c h8cVar = this.b;
        try {
            int u0 = l8c.u0(l8c.X5, h8cVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, l8c.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{l8c.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = l8c.u0(((Integer) this.l0.get(i)).intValue(), h8cVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = l8c.s(u02, l8c.u0(l8c.c6, h8cVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        l8c.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        l8c.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    l8c.B1(u02, drawable);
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
            yj9 yj9Var = this.M;
            if (yj9Var != null) {
                int u03 = l8c.u0(this.g0 ? l8c.k7 : l8c.A6, h8cVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                yj9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
