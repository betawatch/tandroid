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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jm9 extends FrameLayout implements qrb {
    public final LinearLayout E;
    public final ImageView F;
    public final pi3 G;
    public final lsb H;
    public final FrameLayout I;
    public final s59 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final jk9 P;
    public final jk9 Q;
    public final jk9 R;
    public final jk9 S;
    public final jk9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final y72 a;
    public boolean a0;
    public final trb b;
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
    public final lz1 y;

    public jm9(Context context, final y72 y72Var) {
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
        this.a = y72Var;
        trb trbVar = y72Var.a.a;
        this.b = trbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = xrb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{xrb.v0(i, trbVar), xrb.p1(0.0f, xrb.v0(i, trbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, rwe.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{xrb.p1(0.0f, xrb.v0(i, trbVar)), xrb.v0(i, trbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, rwe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, rwe.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = xrb.Pl;
        int v0 = xrb.v0(i2, trbVar);
        int v02 = xrb.v0(i2, trbVar);
        int i3 = xrb.i6;
        Drawable Z = xrb.Z(v0, xrb.v(v02, xrb.v0(i3, trbVar)), hl.M(22.0f), hl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new mk9(Z));
        int i4 = xrb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView, i4, trbVar, mode);
        c3f.a(imageView);
        imageView.setContentDescription(xd6.M0(2131754874, null));
        imageView.setOnClickListener(new x00(y72Var, (byte) 14));
        frameLayout.addView(imageView, rwe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new mk9(b0));
        frameLayout.addView(linearLayout, rwe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        hf0 f0 = xrb.f0(xrb.v0(i3, trbVar), 1, -1);
        rsb M = vsb.M(i3);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M, trbVar);
        vsb.s(imageView2, i4, trbVar, mode);
        c3f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                y72 y72Var2 = y72Var;
                switch (b2) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, rwe.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        hf0 f02 = xrb.f0(xrb.v0(i3, trbVar), 1, -1);
        rsb M2 = vsb.M(i3);
        imageView3.setBackground(f02);
        vsb.j(imageView3, f02, null, M2, trbVar);
        vsb.s(imageView3, i4, trbVar, mode);
        c3f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, rwe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, rwe.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, rwe.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout3.addView(linearLayout2, rwe.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new hc(context));
        imageView4.setScaleType(scaleType);
        vsb.s(imageView4, i4, trbVar, mode);
        Drawable Z2 = xrb.Z(xrb.v0(i2, trbVar), xrb.v(xrb.v0(i2, trbVar), xrb.v0(i3, trbVar)), hl.M(22.0f), hl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new mk9(Z2));
        linearLayout2.addView(imageView4, rwe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        c3f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = xrb.b0(hl.M(22.0f), xrb.v0(i, trbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new mk9(b02));
        frameLayout4.addView(frameLayout5, rwe.e(-2, 44, 81));
        ka4 ka4Var = new ka4(context, (byte) 2);
        ka4Var.setClipToOutline(true);
        ka4Var.setOutlineProvider(new yi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ka4Var.addView(linearLayout3);
        frameLayout5.addView(ka4Var, rwe.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.y = lz1Var;
        lz1Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        vsb.s(lz1Var, i4, trbVar, mode);
        hf0 Z3 = xrb.Z(xrb.v0(i, trbVar), xrb.v0(i3, trbVar), hl.M(20.0f), hl.M(20.0f));
        rsb M3 = vsb.M(i);
        rsb M4 = vsb.M(i3);
        lz1Var.setBackground(Z3);
        vsb.j(lz1Var, Z3, M3, M4, trbVar);
        lz1Var.j(jz1.e, false);
        linearLayout3.addView(lz1Var, rwe.r(38, 38, 16));
        c3f.a(lz1Var);
        lz1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        lz1Var.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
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
        vsb.s(imageView5, i4, trbVar, mode);
        hf0 Z4 = xrb.Z(xrb.v0(i, trbVar), xrb.v0(i3, trbVar), hl.M(20.0f), hl.M(20.0f));
        rsb M5 = vsb.M(i);
        rsb M6 = vsb.M(i3);
        imageView5.setBackground(Z4);
        vsb.j(imageView5, Z4, M5, M6, trbVar);
        linearLayout3.addView(imageView5, rwe.t(38, 38, 16, 2, 0, 0, 0));
        c3f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, rwe.l(1.0f, 0, 44));
        lsb lsbVar = new lsb((byte) 14, context, this);
        this.H = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setClipToPadding(false);
        lsbVar.setClipChildren(false);
        lsbVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout2.addView(lsbVar, rwe.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout2.addView(frameLayout6, rwe.e(80, 60, 81));
        s59 s59Var = new s59(context);
        this.J = s59Var;
        s59Var.f(R.raw.group_pip_delete_icon, hl.M(16.0f), hl.M(16.0f), null);
        p59 animatedDrawable = s59Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        s59Var.setScaleType(scaleType);
        s59Var.setColorFilter(new PorterDuffColorFilter(xrb.v0(i4, trbVar), mode));
        Drawable b03 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(s59Var, i2, b03);
        s59Var.setBackground(new mk9(b03));
        frameLayout6.addView(s59Var, rwe.e(-1, -1, lq7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new mk9(b04));
        lsbVar.addView(frameLayout7, rwe.c(44.0f, -2));
        im9 im9Var = new im9(this, context, (byte) 0);
        im9Var.setHorizontalScrollBarEnabled(false);
        im9Var.setClipToOutline(true);
        im9Var.setOutlineProvider(new yi((byte) 16));
        frameLayout7.addView(im9Var, rwe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        im9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        jk9 jk9Var = new jk9(R.drawable.iv_quote, trbVar, context);
        this.T = jk9Var;
        jk9Var.c(i2);
        jk9Var.setContentDescription(xd6.M0(2131746159, null));
        final byte b6 = 0;
        jk9Var.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(jk9Var, rwe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        jk9 jk9Var2 = new jk9(R.drawable.iv_button, trbVar, context);
        this.Q = jk9Var2;
        jk9Var2.c(i2);
        jk9Var2.setContentDescription(xd6.M0(2131745730, null));
        final byte b7 = 1;
        jk9Var2.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(jk9Var2, rwe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        Drawable b05 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new mk9(b05));
        lsbVar.addView(linearLayout5, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var3 = new jk9(R.drawable.media_link_24, trbVar, context);
        this.P = jk9Var3;
        jk9Var3.c(i2);
        jk9Var3.setContentDescription(xd6.M0(2131751701, null));
        final byte b8 = 2;
        jk9Var3.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(jk9Var3, rwe.r(38, 38, 16));
        jk9 jk9Var4 = new jk9(R.drawable.msg_calendar2, trbVar, context);
        this.R = jk9Var4;
        jk9Var4.c(i2);
        jk9Var4.setContentDescription(xd6.M0(2131754857, null));
        final byte b9 = 3;
        jk9Var4.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(jk9Var4, rwe.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        Drawable b06 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new mk9(b06));
        lsbVar.addView(linearLayout6, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var5 = new jk9(R.drawable.iv_math, trbVar, context);
        this.S = jk9Var5;
        jk9Var5.c(i2);
        jk9Var5.d();
        arrayList.add(jk9Var5);
        jk9Var5.setContentDescription(xd6.M0(2131754859, null));
        final byte b10 = 4;
        jk9Var5.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(jk9Var5, rwe.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        Drawable b07 = xrb.b0(hl.M(22.0f), xrb.v0(i2, trbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new mk9(b07));
        lsbVar.addView(linearLayout7, 0, rwe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jk9 jk9Var6 = new jk9(R.drawable.input_ai, trbVar, context);
        jk9Var6.setImageDrawable(new hc(context));
        jk9Var6.c(i2);
        jk9Var6.setContentDescription(xd6.M0(2131755003, null));
        final byte b11 = 5;
        jk9Var6.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(jk9Var6, rwe.r(38, 38, 16));
        pi3 pi3Var = new pi3(this, context, trbVar);
        this.G = pi3Var;
        int i5 = xrb.Pe;
        Drawable b08 = xrb.b0(hl.M(22.0f), xrb.v0(i5, trbVar));
        f(pi3Var, i5, b08);
        pi3Var.setBackground(new mk9(b08));
        c3f.a(pi3Var);
        linearLayout2.addView(pi3Var, rwe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        pi3Var.setContentDescription("Send");
        final byte b12 = 6;
        pi3Var.setOnClickListener(new View.OnClickListener() { // from class: fm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                y72 y72Var2 = y72Var;
                switch (b22) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        break;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        y72Var2.a.r.d4();
                        break;
                    case 3:
                        y72Var2.a.r.a4();
                        break;
                    case 4:
                        y72Var2.a.r.e4();
                        break;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        break;
                    case 10:
                        y72Var2.a.Y();
                        break;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        break;
                }
            }
        });
        pi3Var.setOnLongClickListener(new ys(y72Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        jk9 jk9Var = new jk9(i, this.b, linearLayout.getContext());
        jk9Var.c(xrb.d6);
        if (z) {
            jk9Var.d();
            this.W.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(nk9.c0(i2));
        jk9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(jk9Var);
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        jk9 jk9Var = new jk9(i, this.b, getContext());
        jk9Var.c(xrb.Pl);
        if (z) {
            jk9Var.d();
            this.W.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(nk9.e0(i2));
        jk9Var.setOnClickListener(new View.OnClickListener() { // from class: gm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jm9.this.a.a.r.b4(i2);
            }
        });
        this.V.add(jk9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jk9 jk9Var = (jk9) obj;
            int intValue = ((Integer) jk9Var.getTag()).intValue();
            jk9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                jk9Var.setEnabled(z5);
            }
        }
        jk9 jk9Var2 = this.P;
        jk9Var2.setSelected(z);
        jk9 jk9Var3 = this.R;
        jk9Var3.setSelected(z2);
        jk9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        jk9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            jk9 jk9Var = (jk9) obj;
            boolean z = i == ((Integer) jk9Var.getTag()).intValue();
            jk9Var.setSelected(z);
            if (!z || i2 == 0) {
                jk9Var.a();
            } else {
                jk9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        s59 s59Var = this.J;
        if (z2) {
            s59Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(v43.h).start();
        } else {
            s59Var.animate().cancel();
            s59Var.setScaleX(f);
            s59Var.setScaleY(f);
        }
        s59Var.setColorFilter(new PorterDuffColorFilter(xrb.v0(z ? xrb.q7 : xrb.G6, this.b), PorterDuff.Mode.SRC_IN));
        p59 animatedDrawable = s59Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.b0 > 34) {
                    animatedDrawable.I(0, false, false);
                }
                animatedDrawable.K(33);
            } else {
                animatedDrawable.K(0);
            }
            animatedDrawable.start();
        }
    }

    public final void f(View view, int i, Drawable drawable) {
        this.g0.add(view);
        this.h0.add(drawable);
        this.i0.add(Integer.valueOf(i));
        trb trbVar = this.b;
        this.j0.add(Integer.valueOf(xrb.v0(i, trbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? xrb.v(xrb.v0(i, trbVar), xrb.v0(xrb.i6, trbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        lsb lsbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : hl.M(30.0f)).setDuration(420L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: hm9
                public final /* synthetic */ jm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    jm9 jm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            lsbVar.setVisibility(0);
            lsbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : hl.M(30.0f)).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: hm9
                public final /* synthetic */ jm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    jm9 jm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: hm9
                public final /* synthetic */ jm9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    jm9 jm9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : hl.M(30.0f));
        lsbVar.setVisibility(i == 1 ? 0 : 8);
        lsbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        lsbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        lsbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        lsbVar.setTranslationY(i == 1 ? 0.0f : hl.M(30.0f));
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

    public ez1 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        jz1 jz1Var = z ? jz1.d : jz1.e;
        lz1 lz1Var = this.y;
        lz1Var.j(jz1Var, true);
        lz1Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jk9) obj).setPremiumLocked(z);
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
        pi3 pi3Var = this.G;
        if (pi3Var.isEnabled() == z) {
            return;
        }
        pi3Var.setEnabled(z);
        tn8.s(pi3Var.animate(), z ? 1.0f : 0.5f, 150L);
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

    public void setTopGradientVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public void setTopPanelVisible(boolean z) {
        this.e.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:3:0x0007, B:5:0x0011, B:8:0x003a, B:10:0x0040, B:13:0x005c, B:15:0x0072, B:16:0x0078, B:18:0x0084, B:20:0x00a1, B:22:0x00aa, B:24:0x00b4, B:30:0x008f, B:32:0x009b, B:37:0x00be, B:39:0x00c2, B:40:0x00c7, B:42:0x00cf, B:46:0x00d3, B:49:0x00c5, B:51:0x0015, B:53:0x001e, B:54:0x0029, B:56:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7 A[ADDED_TO_REGION, SYNTHETIC] */
    @Override // qrb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        trb trbVar = this.b;
        try {
            int v0 = xrb.v0(xrb.d6, trbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, xrb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{xrb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = xrb.v0(((Integer) this.i0.get(i)).intValue(), trbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = xrb.v(v02, xrb.v0(xrb.i6, trbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        xrb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        xrb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    xrb.A1(v02, drawable);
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
            s59 s59Var = this.J;
            if (s59Var != null) {
                int v03 = xrb.v0(this.d0 ? xrb.q7 : xrb.G6, trbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                s59Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
