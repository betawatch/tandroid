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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class rq9 extends FrameLayout implements tie {
    public final LinearLayout H;
    public final ImageView I;
    public final ll3 J;
    public final oje K;
    public final FrameLayout L;
    public final sa9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final to9 S;
    public final to9 T;
    public final to9 U;
    public final to9 V;
    public final to9 W;
    public final pp6 a;
    public final ArrayList a0;
    public final wie b;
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
    public final m02 y;

    public rq9(Context context, final pp6 pp6Var) {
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
        this.a = pp6Var;
        wie wieVar = ((h92) pp6Var.b).c;
        this.b = wieVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = aje.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{aje.u0(i, wieVar), aje.q1(0.0f, aje.u0(i, wieVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, nqh.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{aje.q1(0.0f, aje.u0(i, wieVar)), aje.u0(i, wieVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, nqh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, nqh.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = aje.Hl;
        int u0 = aje.u0(i2, wieVar);
        int u02 = aje.u0(i2, wieVar);
        int i3 = aje.c6;
        Drawable X = aje.X(u0, aje.s(u02, aje.u0(i3, wieVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new wo9(X));
        int i4 = aje.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i4, wieVar, mode);
        cxh.a(imageView);
        imageView.setContentDescription(ki6.M0(2131754874, null));
        imageView.setOnClickListener(new z20(pp6Var, (byte) 14));
        frameLayout.addView(imageView, nqh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new wo9(Z));
        frameLayout.addView(linearLayout, nqh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, -1);
        yje M = cke.M(i3);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M, wieVar);
        cke.s(imageView2, i4, wieVar, mode);
        cxh.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                pp6 pp6Var2 = pp6Var;
                switch (b2) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, nqh.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        wu9 d02 = aje.d0(aje.u0(i3, wieVar), 1, -1);
        yje M2 = cke.M(i3);
        imageView3.setBackground(d02);
        cke.j(imageView3, d02, null, M2, wieVar);
        cke.s(imageView3, i4, wieVar, mode);
        cxh.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, nqh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, nqh.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, nqh.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout3.addView(linearLayout2, nqh.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new qd(context));
        imageView4.setScaleType(scaleType);
        cke.s(imageView4, i4, wieVar, mode);
        Drawable X2 = aje.X(aje.u0(i2, wieVar), aje.s(aje.u0(i2, wieVar), aje.u0(i3, wieVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new wo9(X2));
        linearLayout2.addView(imageView4, nqh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        cxh.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = aje.Z(nm.M(22.0f), aje.u0(i, wieVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new wo9(Z2));
        frameLayout4.addView(frameLayout5, nqh.e(-2, 44, 81));
        od4 od4Var = new od4(context, (byte) 2);
        od4Var.setClipToOutline(true);
        od4Var.setOutlineProvider(new hk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        od4Var.addView(linearLayout3);
        frameLayout5.addView(od4Var, nqh.c(-1.0f, -1));
        m02 m02Var = new m02(context, 24);
        this.y = m02Var;
        m02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        cke.s(m02Var, i4, wieVar, mode);
        wu9 X3 = aje.X(aje.u0(i, wieVar), aje.u0(i3, wieVar), nm.M(20.0f), nm.M(20.0f));
        yje M3 = cke.M(i);
        yje M4 = cke.M(i3);
        m02Var.setBackground(X3);
        cke.j(m02Var, X3, M3, M4, wieVar);
        m02Var.j(k02.e, false);
        linearLayout3.addView(m02Var, nqh.r(38, 38, 16));
        cxh.a(m02Var);
        m02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        m02Var.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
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
        cke.s(imageView5, i4, wieVar, mode);
        wu9 X4 = aje.X(aje.u0(i, wieVar), aje.u0(i3, wieVar), nm.M(20.0f), nm.M(20.0f));
        yje M5 = cke.M(i);
        yje M6 = cke.M(i3);
        imageView5.setBackground(X4);
        cke.j(imageView5, X4, M5, M6, wieVar);
        linearLayout3.addView(imageView5, nqh.t(38, 38, 16, 2, 0, 0, 0));
        cxh.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, nqh.l(1.0f, 0, 44));
        byte b6 = 15;
        oje ojeVar = new oje((byte) 15, context, this);
        this.K = ojeVar;
        ojeVar.setOrientation(0);
        ojeVar.setClipToPadding(false);
        ojeVar.setClipChildren(false);
        ojeVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(ojeVar, nqh.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(frameLayout6, nqh.e(80, 60, 81));
        sa9 sa9Var = new sa9(context);
        this.M = sa9Var;
        sa9Var.f(R.raw.group_pip_delete_icon, nm.M(16.0f), nm.M(16.0f), null);
        pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        sa9Var.setScaleType(scaleType);
        sa9Var.setColorFilter(new PorterDuffColorFilter(aje.u0(i4, wieVar), mode));
        Drawable Z3 = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(sa9Var, i2, Z3);
        sa9Var.setBackground(new wo9(Z3));
        frameLayout6.addView(sa9Var, nqh.e(-1, -1, yv7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new wo9(Z4));
        ojeVar.addView(frameLayout7, nqh.c(44.0f, -2));
        qq9 qq9Var = new qq9(this, context, (byte) 0);
        qq9Var.setHorizontalScrollBarEnabled(false);
        qq9Var.setClipToOutline(true);
        qq9Var.setOutlineProvider(new hk((byte) 15));
        frameLayout7.addView(qq9Var, nqh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        qq9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        to9 to9Var = new to9(R.drawable.iv_quote, wieVar, context);
        this.W = to9Var;
        to9Var.c(i2);
        to9Var.setContentDescription(ki6.M0(2131746004, null));
        final byte b7 = 0;
        to9Var.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(to9Var, nqh.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        to9 to9Var2 = new to9(R.drawable.iv_button, wieVar, context);
        this.T = to9Var2;
        to9Var2.c(i2);
        to9Var2.setContentDescription(ki6.M0(2131745572, null));
        final byte b8 = 1;
        to9Var2.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(to9Var2, nqh.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z5 = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new wo9(Z5));
        ojeVar.addView(linearLayout5, nqh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        to9 to9Var3 = new to9(R.drawable.media_link_24, wieVar, context);
        this.S = to9Var3;
        to9Var3.c(i2);
        to9Var3.setContentDescription(ki6.M0(2131751667, null));
        final byte b9 = 2;
        to9Var3.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(to9Var3, nqh.r(38, 38, 16));
        to9 to9Var4 = new to9(R.drawable.msg_calendar2, wieVar, context);
        this.U = to9Var4;
        to9Var4.c(i2);
        to9Var4.setContentDescription(ki6.M0(2131754857, null));
        final byte b10 = 3;
        to9Var4.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(to9Var4, nqh.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z6 = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new wo9(Z6));
        ojeVar.addView(linearLayout6, nqh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        to9 to9Var5 = new to9(R.drawable.iv_math, wieVar, context);
        this.V = to9Var5;
        to9Var5.c(i2);
        to9Var5.d();
        arrayList.add(to9Var5);
        to9Var5.setContentDescription(ki6.M0(2131754859, null));
        final byte b11 = 4;
        to9Var5.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(to9Var5, nqh.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        Drawable Z7 = aje.Z(nm.M(22.0f), aje.u0(i2, wieVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new wo9(Z7));
        ojeVar.addView(linearLayout7, 0, nqh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        to9 to9Var6 = new to9(R.drawable.input_ai, wieVar, context);
        to9Var6.setImageDrawable(new qd(context));
        to9Var6.c(i2);
        to9Var6.setContentDescription(ki6.M0(2131755003, null));
        final byte b12 = 5;
        to9Var6.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(to9Var6, nqh.r(38, 38, 16));
        ll3 ll3Var = new ll3(this, context, wieVar);
        this.J = ll3Var;
        int i5 = aje.Je;
        Drawable Z8 = aje.Z(nm.M(22.0f), aje.u0(i5, wieVar));
        f(ll3Var, i5, Z8);
        ll3Var.setBackground(new wo9(Z8));
        cxh.a(ll3Var);
        linearLayout2.addView(ll3Var, nqh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ll3Var.setContentDescription("Send");
        final byte b13 = 6;
        ll3Var.setOnClickListener(new View.OnClickListener() { // from class: nq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b13;
                pp6 pp6Var2 = pp6Var;
                switch (b22) {
                    case 0:
                        h92 h92Var = (h92) pp6Var2.b;
                        h92Var.N.c5();
                        h92Var.u0();
                        break;
                    case 1:
                        ((h92) pp6Var2.b).N.i4(view3);
                        break;
                    case 2:
                        ((h92) pp6Var2.b).N.j4();
                        break;
                    case 3:
                        ((h92) pp6Var2.b).N.g4();
                        break;
                    case 4:
                        ((h92) pp6Var2.b).N.k4();
                        break;
                    case 5:
                        h92 h92Var2 = (h92) pp6Var2.b;
                        dq9 l2 = h92Var2.N.l2();
                        if (l2 != null) {
                            ylc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(h92Var2.getContext(), h92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new mg2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((h92) pp6Var2.b).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        bp9 bp9Var = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var != null) {
                            bp9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        bp9 bp9Var2 = ((h92) pp6Var2.b).N.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        h92 h92Var3 = (h92) pp6Var2.b;
                        new xm9(h92Var3.M, h92Var3.c, new mg2(pp6Var2, (byte) 21), h92Var3.getContext()).show();
                        break;
                    case 10:
                        ((h92) pp6Var2.b).r0();
                        break;
                    default:
                        h92 h92Var4 = (h92) pp6Var2.b;
                        h92Var4.N.m4 = null;
                        h92Var4.l0(90, 0);
                        break;
                }
            }
        });
        ll3Var.setOnLongClickListener(new ku(pp6Var, b6));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        to9 to9Var = new to9(i, this.b, linearLayout.getContext());
        to9Var.c(aje.X5);
        if (z) {
            to9Var.d();
            this.c0.add(to9Var);
        }
        to9Var.setTag(Integer.valueOf(i2));
        to9Var.setContentDescription(xo9.l0(i2));
        to9Var.setOnClickListener(new jb(this, i2, (byte) 6));
        this.a0.add(to9Var);
        linearLayout.addView(to9Var, nqh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        to9 to9Var = new to9(i, this.b, getContext());
        to9Var.c(aje.Hl);
        if (z) {
            to9Var.d();
            this.c0.add(to9Var);
        }
        to9Var.setTag(Integer.valueOf(i2));
        to9Var.setContentDescription(xo9.n0(i2));
        to9Var.setOnClickListener(new View.OnClickListener() { // from class: oq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((h92) rq9.this.a.b).N.h4(i2);
            }
        });
        this.b0.add(to9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(to9Var, nqh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            to9 to9Var = (to9) obj;
            int intValue = ((Integer) to9Var.getTag()).intValue();
            to9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                to9Var.setEnabled(z5);
            }
        }
        to9 to9Var2 = this.S;
        to9Var2.setSelected(z);
        to9 to9Var3 = this.U;
        to9Var3.setSelected(z2);
        to9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        to9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            to9 to9Var = (to9) obj;
            boolean z = i == ((Integer) to9Var.getTag()).intValue();
            to9Var.setSelected(z);
            if (!z || i2 == 0) {
                to9Var.a();
            } else {
                to9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        sa9 sa9Var = this.M;
        if (z2) {
            sa9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(h63.h).start();
        } else {
            sa9Var.animate().cancel();
            sa9Var.setScaleX(f);
            sa9Var.setScaleY(f);
        }
        sa9Var.setColorFilter(new PorterDuffColorFilter(aje.u0(z ? aje.k7 : aje.A6, this.b), PorterDuff.Mode.SRC_IN));
        pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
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
        wie wieVar = this.b;
        this.m0.add(Integer.valueOf(aje.u0(i, wieVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? aje.s(aje.u0(i, wieVar), aje.u0(aje.c6, wieVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        oje ojeVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : nm.M(30.0f)).setDuration(420L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).withEndAction(new Runnable(this) { // from class: pq9
                public final /* synthetic */ rq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    rq9 rq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (rq9Var.e0 != 0) {
                                rq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (rq9Var.e0 != 1) {
                                rq9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (rq9Var.e0 != 2) {
                                rq9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            ojeVar.setVisibility(0);
            ojeVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : nm.M(30.0f)).setDuration(420L).setInterpolator(h63Var).withEndAction(new Runnable(this) { // from class: pq9
                public final /* synthetic */ rq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    rq9 rq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (rq9Var.e0 != 0) {
                                rq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (rq9Var.e0 != 1) {
                                rq9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (rq9Var.e0 != 2) {
                                rq9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(h63Var).withEndAction(new Runnable(this) { // from class: pq9
                public final /* synthetic */ rq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    rq9 rq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (rq9Var.e0 != 0) {
                                rq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (rq9Var.e0 != 1) {
                                rq9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (rq9Var.e0 != 2) {
                                rq9Var.L.setVisibility(8);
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
        ojeVar.setVisibility(i == 1 ? 0 : 8);
        ojeVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        ojeVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        ojeVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        ojeVar.setTranslationY(i == 1 ? 0.0f : nm.M(30.0f));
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

    public e02 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        k02 k02Var = z ? k02.d : k02.e;
        m02 m02Var = this.y;
        m02Var.j(k02Var, true);
        m02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((to9) obj).setPremiumLocked(z);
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
        ll3 ll3Var = this.J;
        if (ll3Var.isEnabled() == z) {
            return;
        }
        ll3Var.setEnabled(z);
        vs8.t(ll3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // tie
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        wie wieVar = this.b;
        try {
            int u0 = aje.u0(aje.X5, wieVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, aje.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{aje.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = aje.u0(((Integer) this.l0.get(i)).intValue(), wieVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = aje.s(u02, aje.u0(aje.c6, wieVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        aje.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        aje.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    aje.B1(u02, drawable);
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
            sa9 sa9Var = this.M;
            if (sa9Var != null) {
                int u03 = aje.u0(this.g0 ? aje.k7 : aje.A6, wieVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                sa9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
