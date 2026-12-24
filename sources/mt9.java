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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class mt9 extends FrameLayout implements h0c {
    public final LinearLayout E;
    public final ImageView F;
    public final xk3 G;
    public final d1c H;
    public final FrameLayout I;
    public final fd9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final or9 P;
    public final or9 Q;
    public final or9 R;
    public final or9 S;
    public final or9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final h92 a;
    public boolean a0;
    public final k0c b;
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
    public final i02 y;

    public mt9(Context context, final h92 h92Var) {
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
        this.a = h92Var;
        k0c k0cVar = h92Var.a.c;
        this.b = k0cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = p0c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{p0c.u0(i, k0cVar), p0c.p1(0.0f, p0c.u0(i, k0cVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, n6f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{p0c.p1(0.0f, p0c.u0(i, k0cVar)), p0c.u0(i, k0cVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, n6f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, n6f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = p0c.Hl;
        int u0 = p0c.u0(i2, k0cVar);
        int u02 = p0c.u0(i2, k0cVar);
        int i3 = p0c.c6;
        Drawable X = p0c.X(u0, p0c.s(u02, p0c.u0(i3, k0cVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new rr9(X));
        int i4 = p0c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i4, k0cVar, mode);
        bdf.a(imageView);
        imageView.setContentDescription(wi6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(h92Var, (byte) 15));
        frameLayout.addView(imageView, n6f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new rr9(Z));
        frameLayout.addView(linearLayout, n6f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, -1);
        n1c M = r1c.M(i3);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M, k0cVar);
        r1c.s(imageView2, i4, k0cVar, mode);
        bdf.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                h92 h92Var2 = h92Var;
                switch (b2) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, n6f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        tx9 d02 = p0c.d0(p0c.u0(i3, k0cVar), 1, -1);
        n1c M2 = r1c.M(i3);
        imageView3.setBackground(d02);
        r1c.j(imageView3, d02, null, M2, k0cVar);
        r1c.s(imageView3, i4, k0cVar, mode);
        bdf.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, n6f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, n6f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, n6f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout3.addView(linearLayout2, n6f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, i4, k0cVar, mode);
        Drawable X2 = p0c.X(p0c.u0(i2, k0cVar), p0c.s(p0c.u0(i2, k0cVar), p0c.u0(i3, k0cVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new rr9(X2));
        linearLayout2.addView(imageView4, n6f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        bdf.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = p0c.Z(bm.M(22.0f), p0c.u0(i, k0cVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new rr9(Z2));
        frameLayout4.addView(frameLayout5, n6f.e(-2, 44, 81));
        tc4 tc4Var = new tc4(context, (byte) 2);
        tc4Var.setClipToOutline(true);
        tc4Var.setOutlineProvider(new sj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        tc4Var.addView(linearLayout3);
        frameLayout5.addView(tc4Var, n6f.c(-1.0f, -1));
        i02 i02Var = new i02(context, 24);
        this.y = i02Var;
        i02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        r1c.s(i02Var, i4, k0cVar, mode);
        tx9 X3 = p0c.X(p0c.u0(i, k0cVar), p0c.u0(i3, k0cVar), bm.M(20.0f), bm.M(20.0f));
        n1c M3 = r1c.M(i);
        n1c M4 = r1c.M(i3);
        i02Var.setBackground(X3);
        r1c.j(i02Var, X3, M3, M4, k0cVar);
        i02Var.j(g02.e, false);
        linearLayout3.addView(i02Var, n6f.r(38, 38, 16));
        bdf.a(i02Var);
        i02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        i02Var.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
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
        r1c.s(imageView5, i4, k0cVar, mode);
        tx9 X4 = p0c.X(p0c.u0(i, k0cVar), p0c.u0(i3, k0cVar), bm.M(20.0f), bm.M(20.0f));
        n1c M5 = r1c.M(i);
        n1c M6 = r1c.M(i3);
        imageView5.setBackground(X4);
        r1c.j(imageView5, X4, M5, M6, k0cVar);
        linearLayout3.addView(imageView5, n6f.t(38, 38, 16, 2, 0, 0, 0));
        bdf.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, n6f.l(1.0f, 0, 44));
        d1c d1cVar = new d1c((byte) 13, context, this);
        this.H = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setClipToPadding(false);
        d1cVar.setClipChildren(false);
        d1cVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(d1cVar, n6f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(frameLayout6, n6f.e(80, 60, 81));
        fd9 fd9Var = new fd9(context);
        this.J = fd9Var;
        fd9Var.f(R.raw.group_pip_delete_icon, bm.M(16.0f), bm.M(16.0f), null);
        cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        fd9Var.setScaleType(scaleType);
        fd9Var.setColorFilter(new PorterDuffColorFilter(p0c.u0(i4, k0cVar), mode));
        Drawable Z3 = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(fd9Var, i2, Z3);
        fd9Var.setBackground(new rr9(Z3));
        frameLayout6.addView(fd9Var, n6f.e(-1, -1, xw7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new rr9(Z4));
        d1cVar.addView(frameLayout7, n6f.c(44.0f, -2));
        lt9 lt9Var = new lt9(this, context, (byte) 0);
        lt9Var.setHorizontalScrollBarEnabled(false);
        lt9Var.setClipToOutline(true);
        lt9Var.setOutlineProvider(new sj((byte) 16));
        frameLayout7.addView(lt9Var, n6f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        lt9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        or9 or9Var = new or9(R.drawable.iv_quote, k0cVar, context);
        this.T = or9Var;
        or9Var.c(i2);
        or9Var.setContentDescription(wi6.M0(2131746032, null));
        final byte b6 = 0;
        or9Var.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(or9Var, n6f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        or9 or9Var2 = new or9(R.drawable.iv_button, k0cVar, context);
        this.Q = or9Var2;
        or9Var2.c(i2);
        or9Var2.setContentDescription(wi6.M0(2131745600, null));
        final byte b7 = 1;
        or9Var2.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(or9Var2, n6f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Z5 = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new rr9(Z5));
        d1cVar.addView(linearLayout5, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var3 = new or9(R.drawable.media_link_24, k0cVar, context);
        this.P = or9Var3;
        or9Var3.c(i2);
        or9Var3.setContentDescription(wi6.M0(2131751700, null));
        final byte b8 = 2;
        or9Var3.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(or9Var3, n6f.r(38, 38, 16));
        or9 or9Var4 = new or9(R.drawable.msg_calendar2, k0cVar, context);
        this.R = or9Var4;
        or9Var4.c(i2);
        or9Var4.setContentDescription(wi6.M0(2131754857, null));
        final byte b9 = 3;
        or9Var4.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(or9Var4, n6f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Z6 = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new rr9(Z6));
        d1cVar.addView(linearLayout6, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var5 = new or9(R.drawable.iv_math, k0cVar, context);
        this.S = or9Var5;
        or9Var5.c(i2);
        or9Var5.d();
        arrayList.add(or9Var5);
        or9Var5.setContentDescription(wi6.M0(2131754859, null));
        final byte b10 = 4;
        or9Var5.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(or9Var5, n6f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable Z7 = p0c.Z(bm.M(22.0f), p0c.u0(i2, k0cVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new rr9(Z7));
        d1cVar.addView(linearLayout7, 0, n6f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        or9 or9Var6 = new or9(R.drawable.input_ai, k0cVar, context);
        or9Var6.setImageDrawable(new sc(context));
        or9Var6.c(i2);
        or9Var6.setContentDescription(wi6.M0(2131755003, null));
        final byte b11 = 5;
        or9Var6.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(or9Var6, n6f.r(38, 38, 16));
        xk3 xk3Var = new xk3(this, context, k0cVar);
        this.G = xk3Var;
        int i5 = p0c.Je;
        Drawable Z8 = p0c.Z(bm.M(22.0f), p0c.u0(i5, k0cVar));
        f(xk3Var, i5, Z8);
        xk3Var.setBackground(new rr9(Z8));
        bdf.a(xk3Var);
        linearLayout2.addView(xk3Var, n6f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        xk3Var.setContentDescription("Send");
        final byte b12 = 6;
        xk3Var.setOnClickListener(new View.OnClickListener() { // from class: it9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                h92 h92Var2 = h92Var;
                switch (b22) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        break;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        break;
                    case 2:
                        h92Var2.a.K.i4();
                        break;
                    case 3:
                        h92Var2.a.K.f4();
                        break;
                    case 4:
                        h92Var2.a.K.j4();
                        break;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        break;
                    case 10:
                        h92Var2.a.r0();
                        break;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        break;
                }
            }
        });
        xk3Var.setOnLongClickListener(new yt(h92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        or9 or9Var = new or9(i, this.b, linearLayout.getContext());
        or9Var.c(p0c.X5);
        if (z) {
            or9Var.d();
            this.W.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(sr9.d0(i2));
        or9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.U.add(or9Var);
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        or9 or9Var = new or9(i, this.b, getContext());
        or9Var.c(p0c.Hl);
        if (z) {
            or9Var.d();
            this.W.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(sr9.f0(i2));
        or9Var.setOnClickListener(new View.OnClickListener() { // from class: jt9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mt9.this.a.a.K.g4(i2);
            }
        });
        this.V.add(or9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            or9 or9Var = (or9) obj;
            int intValue = ((Integer) or9Var.getTag()).intValue();
            or9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                or9Var.setEnabled(z5);
            }
        }
        or9 or9Var2 = this.P;
        or9Var2.setSelected(z);
        or9 or9Var3 = this.R;
        or9Var3.setSelected(z2);
        or9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        or9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            or9 or9Var = (or9) obj;
            boolean z = i == ((Integer) or9Var.getTag()).intValue();
            or9Var.setSelected(z);
            if (!z || i2 == 0) {
                or9Var.a();
            } else {
                or9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        fd9 fd9Var = this.J;
        if (z2) {
            fd9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(a73.h).start();
        } else {
            fd9Var.animate().cancel();
            fd9Var.setScaleX(f);
            fd9Var.setScaleY(f);
        }
        fd9Var.setColorFilter(new PorterDuffColorFilter(p0c.u0(z ? p0c.k7 : p0c.A6, this.b), PorterDuff.Mode.SRC_IN));
        cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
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
        k0c k0cVar = this.b;
        this.j0.add(Integer.valueOf(p0c.u0(i, k0cVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? p0c.s(p0c.u0(i, k0cVar), p0c.u0(p0c.c6, k0cVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        d1c d1cVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : bm.M(30.0f)).setDuration(420L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: kt9
                public final /* synthetic */ mt9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    mt9 mt9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            d1cVar.setVisibility(0);
            d1cVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : bm.M(30.0f)).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: kt9
                public final /* synthetic */ mt9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    mt9 mt9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: kt9
                public final /* synthetic */ mt9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    mt9 mt9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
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
        d1cVar.setVisibility(i == 1 ? 0 : 8);
        d1cVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        d1cVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        d1cVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        d1cVar.setTranslationY(i == 1 ? 0.0f : bm.M(30.0f));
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

    public b02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        g02 g02Var = z ? g02.d : g02.e;
        i02 i02Var = this.y;
        i02Var.j(g02Var, true);
        i02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((or9) obj).setPremiumLocked(z);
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
        vu8.t(xk3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // h0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        k0c k0cVar = this.b;
        try {
            int u0 = p0c.u0(p0c.X5, k0cVar);
            if (!this.m0 || u0 != this.l0) {
                this.m0 = true;
                this.l0 = u0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, p0c.p1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{p0c.p1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = p0c.u0(((Integer) this.i0.get(i)).intValue(), k0cVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int s = p0c.s(u02, p0c.u0(p0c.c6, k0cVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        p0c.F1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        p0c.F1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    p0c.A1(u02, drawable);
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
            fd9 fd9Var = this.J;
            if (fd9Var != null) {
                int u03 = p0c.u0(this.d0 ? p0c.k7 : p0c.A6, k0cVar);
                if (this.o0 && u03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = u03;
                fd9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
