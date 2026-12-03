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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class co9 extends FrameLayout implements ptb {
    public final LinearLayout E;
    public final ImageView F;
    public final ck3 G;
    public final kub H;
    public final FrameLayout I;
    public final o79 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final dm9 P;
    public final dm9 Q;
    public final dm9 R;
    public final dm9 S;
    public final dm9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final g92 a;
    public boolean a0;
    public final stb b;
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
    public final k02 y;

    public co9(Context context, final g92 g92Var) {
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
        this.a = g92Var;
        stb stbVar = g92Var.a.c;
        this.b = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = wtb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{wtb.v0(i, stbVar), wtb.p1(0.0f, wtb.v0(i, stbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, sye.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{wtb.p1(0.0f, wtb.v0(i, stbVar)), wtb.v0(i, stbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, sye.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, sye.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = wtb.Pl;
        int v0 = wtb.v0(i2, stbVar);
        int v02 = wtb.v0(i2, stbVar);
        int i3 = wtb.i6;
        Drawable Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i3, stbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new gm9(Z));
        int i4 = wtb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i4, stbVar, mode);
        d5f.a(imageView);
        imageView.setContentDescription(qf6.M0(2131754874, null));
        imageView.setOnClickListener(new w10(g92Var, (byte) 14));
        frameLayout.addView(imageView, sye.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new gm9(b0));
        frameLayout.addView(linearLayout, sye.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        fg0 f0 = wtb.f0(wtb.v0(i3, stbVar), 1, -1);
        qub M = uub.M(i3);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M, stbVar);
        uub.s(imageView2, i4, stbVar, mode);
        d5f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                g92 g92Var2 = g92Var;
                switch (b2) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, sye.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        fg0 f02 = wtb.f0(wtb.v0(i3, stbVar), 1, -1);
        qub M2 = uub.M(i3);
        imageView3.setBackground(f02);
        uub.j(imageView3, f02, null, M2, stbVar);
        uub.s(imageView3, i4, stbVar, mode);
        d5f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, sye.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, sye.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, sye.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout3.addView(linearLayout2, sye.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new pc(context));
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, i4, stbVar, mode);
        Drawable Z2 = wtb.Z(wtb.v0(i2, stbVar), wtb.v(wtb.v0(i2, stbVar), wtb.v0(i3, stbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new gm9(Z2));
        linearLayout2.addView(imageView4, sye.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        d5f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = wtb.b0(pl.M(22.0f), wtb.v0(i, stbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new gm9(b02));
        frameLayout4.addView(frameLayout5, sye.e(-2, 44, 81));
        ac4 ac4Var = new ac4(context, (byte) 2);
        ac4Var.setClipToOutline(true);
        ac4Var.setOutlineProvider(new gj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ac4Var.addView(linearLayout3);
        frameLayout5.addView(ac4Var, sye.c(-1.0f, -1));
        k02 k02Var = new k02(context, 24);
        this.y = k02Var;
        k02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        uub.s(k02Var, i4, stbVar, mode);
        fg0 Z3 = wtb.Z(wtb.v0(i, stbVar), wtb.v0(i3, stbVar), pl.M(20.0f), pl.M(20.0f));
        qub M3 = uub.M(i);
        qub M4 = uub.M(i3);
        k02Var.setBackground(Z3);
        uub.j(k02Var, Z3, M3, M4, stbVar);
        k02Var.j(i02.e, false);
        linearLayout3.addView(k02Var, sye.r(38, 38, 16));
        d5f.a(k02Var);
        k02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        k02Var.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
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
        uub.s(imageView5, i4, stbVar, mode);
        fg0 Z4 = wtb.Z(wtb.v0(i, stbVar), wtb.v0(i3, stbVar), pl.M(20.0f), pl.M(20.0f));
        qub M5 = uub.M(i);
        qub M6 = uub.M(i3);
        imageView5.setBackground(Z4);
        uub.j(imageView5, Z4, M5, M6, stbVar);
        linearLayout3.addView(imageView5, sye.t(38, 38, 16, 2, 0, 0, 0));
        d5f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, sye.l(1.0f, 0, 44));
        kub kubVar = new kub((byte) 14, context, this);
        this.H = kubVar;
        kubVar.setOrientation(0);
        kubVar.setClipToPadding(false);
        kubVar.setClipChildren(false);
        kubVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(kubVar, sye.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(frameLayout6, sye.e(80, 60, 81));
        o79 o79Var = new o79(context);
        this.J = o79Var;
        o79Var.f(R.raw.group_pip_delete_icon, pl.M(16.0f), pl.M(16.0f), null);
        l79 animatedDrawable = o79Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        o79Var.setScaleType(scaleType);
        o79Var.setColorFilter(new PorterDuffColorFilter(wtb.v0(i4, stbVar), mode));
        Drawable b03 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(o79Var, i2, b03);
        o79Var.setBackground(new gm9(b03));
        frameLayout6.addView(o79Var, sye.e(-1, -1, es7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new gm9(b04));
        kubVar.addView(frameLayout7, sye.c(44.0f, -2));
        bo9 bo9Var = new bo9(this, context, (byte) 0);
        bo9Var.setHorizontalScrollBarEnabled(false);
        bo9Var.setClipToOutline(true);
        bo9Var.setOutlineProvider(new gj((byte) 16));
        frameLayout7.addView(bo9Var, sye.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        bo9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        dm9 dm9Var = new dm9(R.drawable.iv_quote, stbVar, context);
        this.T = dm9Var;
        dm9Var.c(i2);
        dm9Var.setContentDescription(qf6.M0(2131746154, null));
        final byte b6 = 0;
        dm9Var.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(dm9Var, sye.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        dm9 dm9Var2 = new dm9(R.drawable.iv_button, stbVar, context);
        this.Q = dm9Var2;
        dm9Var2.c(i2);
        dm9Var2.setContentDescription(qf6.M0(2131745723, null));
        final byte b7 = 1;
        dm9Var2.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(dm9Var2, sye.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b05 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new gm9(b05));
        kubVar.addView(linearLayout5, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var3 = new dm9(R.drawable.media_link_24, stbVar, context);
        this.P = dm9Var3;
        dm9Var3.c(i2);
        dm9Var3.setContentDescription(qf6.M0(2131751701, null));
        final byte b8 = 2;
        dm9Var3.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(dm9Var3, sye.r(38, 38, 16));
        dm9 dm9Var4 = new dm9(R.drawable.msg_calendar2, stbVar, context);
        this.R = dm9Var4;
        dm9Var4.c(i2);
        dm9Var4.setContentDescription(qf6.M0(2131754857, null));
        final byte b9 = 3;
        dm9Var4.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(dm9Var4, sye.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b06 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new gm9(b06));
        kubVar.addView(linearLayout6, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var5 = new dm9(R.drawable.iv_math, stbVar, context);
        this.S = dm9Var5;
        dm9Var5.c(i2);
        dm9Var5.d();
        arrayList.add(dm9Var5);
        dm9Var5.setContentDescription(qf6.M0(2131754859, null));
        final byte b10 = 4;
        dm9Var5.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(dm9Var5, sye.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b07 = wtb.b0(pl.M(22.0f), wtb.v0(i2, stbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new gm9(b07));
        kubVar.addView(linearLayout7, 0, sye.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        dm9 dm9Var6 = new dm9(R.drawable.input_ai, stbVar, context);
        dm9Var6.setImageDrawable(new pc(context));
        dm9Var6.c(i2);
        dm9Var6.setContentDescription(qf6.M0(2131755003, null));
        final byte b11 = 5;
        dm9Var6.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(dm9Var6, sye.r(38, 38, 16));
        ck3 ck3Var = new ck3(this, context, stbVar);
        this.G = ck3Var;
        int i5 = wtb.Pe;
        Drawable b08 = wtb.b0(pl.M(22.0f), wtb.v0(i5, stbVar));
        f(ck3Var, i5, b08);
        ck3Var.setBackground(new gm9(b08));
        d5f.a(ck3Var);
        linearLayout2.addView(ck3Var, sye.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ck3Var.setContentDescription("Send");
        final byte b12 = 6;
        ck3Var.setOnClickListener(new View.OnClickListener() { // from class: yn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                g92 g92Var2 = g92Var;
                switch (b22) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        break;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        g92Var2.a.K.h4();
                        break;
                    case 3:
                        g92Var2.a.K.e4();
                        break;
                    case 4:
                        g92Var2.a.K.i4();
                        break;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        break;
                    case 10:
                        g92Var2.a.q0();
                        break;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        break;
                }
            }
        });
        ck3Var.setOnLongClickListener(new mt(g92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        dm9 dm9Var = new dm9(i, this.b, linearLayout.getContext());
        dm9Var.c(wtb.d6);
        if (z) {
            dm9Var.d();
            this.W.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(hm9.d0(i2));
        dm9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(dm9Var);
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        dm9 dm9Var = new dm9(i, this.b, getContext());
        dm9Var.c(wtb.Pl);
        if (z) {
            dm9Var.d();
            this.W.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(hm9.f0(i2));
        dm9Var.setOnClickListener(new View.OnClickListener() { // from class: zn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                co9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(dm9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dm9 dm9Var = (dm9) obj;
            int intValue = ((Integer) dm9Var.getTag()).intValue();
            dm9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                dm9Var.setEnabled(z5);
            }
        }
        dm9 dm9Var2 = this.P;
        dm9Var2.setSelected(z);
        dm9 dm9Var3 = this.R;
        dm9Var3.setSelected(z2);
        dm9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        dm9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            dm9 dm9Var = (dm9) obj;
            boolean z = i == ((Integer) dm9Var.getTag()).intValue();
            dm9Var.setSelected(z);
            if (!z || i2 == 0) {
                dm9Var.a();
            } else {
                dm9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        o79 o79Var = this.J;
        if (z2) {
            o79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k63.h).start();
        } else {
            o79Var.animate().cancel();
            o79Var.setScaleX(f);
            o79Var.setScaleY(f);
        }
        o79Var.setColorFilter(new PorterDuffColorFilter(wtb.v0(z ? wtb.q7 : wtb.G6, this.b), PorterDuff.Mode.SRC_IN));
        l79 animatedDrawable = o79Var.getAnimatedDrawable();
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
        stb stbVar = this.b;
        this.j0.add(Integer.valueOf(wtb.v0(i, stbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? wtb.v(wtb.v0(i, stbVar), wtb.v0(wtb.i6, stbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        kub kubVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : pl.M(30.0f)).setDuration(420L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).withEndAction(new Runnable(this) { // from class: ao9
                public final /* synthetic */ co9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    co9 co9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            kubVar.setVisibility(0);
            kubVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : pl.M(30.0f)).setDuration(420L).setInterpolator(k63Var).withEndAction(new Runnable(this) { // from class: ao9
                public final /* synthetic */ co9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    co9 co9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k63Var).withEndAction(new Runnable(this) { // from class: ao9
                public final /* synthetic */ co9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    co9 co9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : pl.M(30.0f));
        kubVar.setVisibility(i == 1 ? 0 : 8);
        kubVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        kubVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        kubVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        kubVar.setTranslationY(i == 1 ? 0.0f : pl.M(30.0f));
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

    public d02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        i02 i02Var = z ? i02.d : i02.e;
        k02 k02Var = this.y;
        k02Var.j(i02Var, true);
        k02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dm9) obj).setPremiumLocked(z);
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
        ck3 ck3Var = this.G;
        if (ck3Var.isEnabled() == z) {
            return;
        }
        ck3Var.setEnabled(z);
        op8.s(ck3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // ptb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        stb stbVar = this.b;
        try {
            int v0 = wtb.v0(wtb.d6, stbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, wtb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{wtb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = wtb.v0(((Integer) this.i0.get(i)).intValue(), stbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = wtb.v(v02, wtb.v0(wtb.i6, stbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        wtb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        wtb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    wtb.A1(v02, drawable);
                    z = true;
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z) {
                        view.invalidate();
                    }
                } else {
                    z = false;
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z) {
                    }
                }
            }
            o79 o79Var = this.J;
            if (o79Var != null) {
                int v03 = wtb.v0(this.d0 ? wtb.q7 : wtb.G6, stbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                o79Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
