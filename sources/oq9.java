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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class oq9 extends FrameLayout implements fwb {
    public final LinearLayout E;
    public final ImageView F;
    public final lk3 G;
    public final bxb H;
    public final FrameLayout I;
    public final la9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final oo9 P;
    public final oo9 Q;
    public final oo9 R;
    public final oo9 S;
    public final oo9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final o92 a;
    public boolean a0;
    public final iwb b;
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
    public final s02 y;

    public oq9(Context context, final o92 o92Var) {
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
        this.a = o92Var;
        iwb iwbVar = o92Var.a.c;
        this.b = iwbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = nwb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{nwb.w0(i, iwbVar), nwb.r1(0.0f, nwb.w0(i, iwbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, k1f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{nwb.r1(0.0f, nwb.w0(i, iwbVar)), nwb.w0(i, iwbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, k1f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, k1f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = nwb.Nl;
        int w0 = nwb.w0(i2, iwbVar);
        int w02 = nwb.w0(i2, iwbVar);
        int i3 = nwb.i6;
        Drawable Z = nwb.Z(w0, nwb.v(w02, nwb.w0(i3, iwbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new ro9(Z));
        int i4 = nwb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i4, iwbVar, mode);
        w7f.a(imageView);
        imageView.setContentDescription(kh6.M0(2131754874, null));
        imageView.setOnClickListener(new g20(o92Var, (byte) 14));
        frameLayout.addView(imageView, k1f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new ro9(b0));
        frameLayout.addView(linearLayout, k1f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 1, -1);
        hxb M = lxb.M(i3);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M, iwbVar);
        lxb.s(imageView2, i4, iwbVar, mode);
        w7f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                o92 o92Var2 = o92Var;
                switch (b2) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, k1f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        pg0 f02 = nwb.f0(nwb.w0(i3, iwbVar), 1, -1);
        hxb M2 = lxb.M(i3);
        imageView3.setBackground(f02);
        lxb.j(imageView3, f02, null, M2, iwbVar);
        lxb.s(imageView3, i4, iwbVar, mode);
        w7f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, k1f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, k1f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, k1f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout3.addView(linearLayout2, k1f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        lxb.s(imageView4, i4, iwbVar, mode);
        Drawable Z2 = nwb.Z(nwb.w0(i2, iwbVar), nwb.v(nwb.w0(i2, iwbVar), nwb.w0(i3, iwbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new ro9(Z2));
        linearLayout2.addView(imageView4, k1f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        w7f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = nwb.b0(bm.M(22.0f), nwb.w0(i, iwbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new ro9(b02));
        frameLayout4.addView(frameLayout5, k1f.e(-2, 44, 81));
        hc4 hc4Var = new hc4(context, (byte) 2);
        hc4Var.setClipToOutline(true);
        hc4Var.setOutlineProvider(new sj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        hc4Var.addView(linearLayout3);
        frameLayout5.addView(hc4Var, k1f.c(-1.0f, -1));
        s02 s02Var = new s02(context, 24);
        this.y = s02Var;
        s02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        lxb.s(s02Var, i4, iwbVar, mode);
        pg0 Z3 = nwb.Z(nwb.w0(i, iwbVar), nwb.w0(i3, iwbVar), bm.M(20.0f), bm.M(20.0f));
        hxb M3 = lxb.M(i);
        hxb M4 = lxb.M(i3);
        s02Var.setBackground(Z3);
        lxb.j(s02Var, Z3, M3, M4, iwbVar);
        s02Var.j(q02.e, false);
        linearLayout3.addView(s02Var, k1f.r(38, 38, 16));
        w7f.a(s02Var);
        s02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        s02Var.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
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
        lxb.s(imageView5, i4, iwbVar, mode);
        pg0 Z4 = nwb.Z(nwb.w0(i, iwbVar), nwb.w0(i3, iwbVar), bm.M(20.0f), bm.M(20.0f));
        hxb M5 = lxb.M(i);
        hxb M6 = lxb.M(i3);
        imageView5.setBackground(Z4);
        lxb.j(imageView5, Z4, M5, M6, iwbVar);
        linearLayout3.addView(imageView5, k1f.t(38, 38, 16, 2, 0, 0, 0));
        w7f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, k1f.l(1.0f, 0, 44));
        bxb bxbVar = new bxb((byte) 14, context, this);
        this.H = bxbVar;
        bxbVar.setOrientation(0);
        bxbVar.setClipToPadding(false);
        bxbVar.setClipChildren(false);
        bxbVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(bxbVar, k1f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(frameLayout6, k1f.e(80, 60, 81));
        la9 la9Var = new la9(context);
        this.J = la9Var;
        la9Var.f(R.raw.group_pip_delete_icon, bm.M(16.0f), bm.M(16.0f), null);
        ia9 animatedDrawable = la9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        la9Var.setScaleType(scaleType);
        la9Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(i4, iwbVar), mode));
        Drawable b03 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(la9Var, i2, b03);
        la9Var.setBackground(new ro9(b03));
        frameLayout6.addView(la9Var, k1f.e(-1, -1, dv7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new ro9(b04));
        bxbVar.addView(frameLayout7, k1f.c(44.0f, -2));
        nq9 nq9Var = new nq9(this, context, (byte) 0);
        nq9Var.setHorizontalScrollBarEnabled(false);
        nq9Var.setClipToOutline(true);
        nq9Var.setOutlineProvider(new sj((byte) 16));
        frameLayout7.addView(nq9Var, k1f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        nq9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        oo9 oo9Var = new oo9(R.drawable.iv_quote, iwbVar, context);
        this.T = oo9Var;
        oo9Var.c(i2);
        oo9Var.setContentDescription(kh6.M0(2131746106, null));
        final byte b6 = 0;
        oo9Var.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(oo9Var, k1f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        oo9 oo9Var2 = new oo9(R.drawable.iv_button, iwbVar, context);
        this.Q = oo9Var2;
        oo9Var2.c(i2);
        oo9Var2.setContentDescription(kh6.M0(2131745674, null));
        final byte b7 = 1;
        oo9Var2.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(oo9Var2, k1f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable b05 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new ro9(b05));
        bxbVar.addView(linearLayout5, k1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        oo9 oo9Var3 = new oo9(R.drawable.media_link_24, iwbVar, context);
        this.P = oo9Var3;
        oo9Var3.c(i2);
        oo9Var3.setContentDescription(kh6.M0(2131751702, null));
        final byte b8 = 2;
        oo9Var3.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(oo9Var3, k1f.r(38, 38, 16));
        oo9 oo9Var4 = new oo9(R.drawable.msg_calendar2, iwbVar, context);
        this.R = oo9Var4;
        oo9Var4.c(i2);
        oo9Var4.setContentDescription(kh6.M0(2131754857, null));
        final byte b9 = 3;
        oo9Var4.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(oo9Var4, k1f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable b06 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new ro9(b06));
        bxbVar.addView(linearLayout6, k1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        oo9 oo9Var5 = new oo9(R.drawable.iv_math, iwbVar, context);
        this.S = oo9Var5;
        oo9Var5.c(i2);
        oo9Var5.d();
        arrayList.add(oo9Var5);
        oo9Var5.setContentDescription(kh6.M0(2131754859, null));
        final byte b10 = 4;
        oo9Var5.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(oo9Var5, k1f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        Drawable b07 = nwb.b0(bm.M(22.0f), nwb.w0(i2, iwbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new ro9(b07));
        bxbVar.addView(linearLayout7, 0, k1f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        oo9 oo9Var6 = new oo9(R.drawable.input_ai, iwbVar, context);
        oo9Var6.setImageDrawable(new sc(context));
        oo9Var6.c(i2);
        oo9Var6.setContentDescription(kh6.M0(2131755003, null));
        final byte b11 = 5;
        oo9Var6.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(oo9Var6, k1f.r(38, 38, 16));
        lk3 lk3Var = new lk3(this, context, iwbVar);
        this.G = lk3Var;
        int i5 = nwb.Pe;
        Drawable b08 = nwb.b0(bm.M(22.0f), nwb.w0(i5, iwbVar));
        f(lk3Var, i5, b08);
        lk3Var.setBackground(new ro9(b08));
        w7f.a(lk3Var);
        linearLayout2.addView(lk3Var, k1f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        lk3Var.setContentDescription("Send");
        final byte b12 = 6;
        lk3Var.setOnClickListener(new View.OnClickListener() { // from class: kq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                o92 o92Var2 = o92Var;
                switch (b22) {
                    case 0:
                        s92 s92Var = o92Var2.a;
                        s92Var.K.a5();
                        s92Var.t0();
                        break;
                    case 1:
                        o92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        o92Var2.a.K.h4();
                        break;
                    case 3:
                        o92Var2.a.K.e4();
                        break;
                    case 4:
                        o92Var2.a.K.i4();
                        break;
                    case 5:
                        s92 s92Var2 = o92Var2.a;
                        aq9 j2 = s92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(s92Var2.getContext(), s92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new sg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        o92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        wo9 wo9Var = o92Var2.a.K.S3;
                        if (wo9Var != null) {
                            wo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        wo9 wo9Var2 = o92Var2.a.K.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        s92 s92Var3 = o92Var2.a;
                        new rm9(s92Var3.J, s92Var3.c, new sg2(o92Var2, (byte) 21), s92Var3.getContext()).show();
                        break;
                    case 10:
                        o92Var2.a.q0();
                        break;
                    default:
                        s92 s92Var4 = o92Var2.a;
                        s92Var4.K.k4 = null;
                        s92Var4.k0(90, 0);
                        break;
                }
            }
        });
        lk3Var.setOnLongClickListener(new xt(o92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        oo9 oo9Var = new oo9(i, this.b, linearLayout.getContext());
        oo9Var.c(nwb.d6);
        if (z) {
            oo9Var.d();
            this.W.add(oo9Var);
        }
        oo9Var.setTag(Integer.valueOf(i2));
        oo9Var.setContentDescription(so9.d0(i2));
        oo9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.U.add(oo9Var);
        linearLayout.addView(oo9Var, k1f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        oo9 oo9Var = new oo9(i, this.b, getContext());
        oo9Var.c(nwb.Nl);
        if (z) {
            oo9Var.d();
            this.W.add(oo9Var);
        }
        oo9Var.setTag(Integer.valueOf(i2));
        oo9Var.setContentDescription(so9.f0(i2));
        oo9Var.setOnClickListener(new View.OnClickListener() { // from class: lq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oq9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(oo9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(oo9Var, k1f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oo9 oo9Var = (oo9) obj;
            int intValue = ((Integer) oo9Var.getTag()).intValue();
            oo9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                oo9Var.setEnabled(z5);
            }
        }
        oo9 oo9Var2 = this.P;
        oo9Var2.setSelected(z);
        oo9 oo9Var3 = this.R;
        oo9Var3.setSelected(z2);
        oo9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        oo9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            oo9 oo9Var = (oo9) obj;
            boolean z = i == ((Integer) oo9Var.getTag()).intValue();
            oo9Var.setSelected(z);
            if (!z || i2 == 0) {
                oo9Var.a();
            } else {
                oo9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        la9 la9Var = this.J;
        if (z2) {
            la9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t63.h).start();
        } else {
            la9Var.animate().cancel();
            la9Var.setScaleX(f);
            la9Var.setScaleY(f);
        }
        la9Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(z ? nwb.q7 : nwb.G6, this.b), PorterDuff.Mode.SRC_IN));
        ia9 animatedDrawable = la9Var.getAnimatedDrawable();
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
        iwb iwbVar = this.b;
        this.j0.add(Integer.valueOf(nwb.w0(i, iwbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? nwb.v(nwb.w0(i, iwbVar), nwb.w0(nwb.i6, iwbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        bxb bxbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : bm.M(30.0f)).setDuration(420L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: mq9
                public final /* synthetic */ oq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    oq9 oq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (oq9Var.b0 != 0) {
                                oq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (oq9Var.b0 != 1) {
                                oq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (oq9Var.b0 != 2) {
                                oq9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            bxbVar.setVisibility(0);
            bxbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : bm.M(30.0f)).setDuration(420L).setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: mq9
                public final /* synthetic */ oq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    oq9 oq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (oq9Var.b0 != 0) {
                                oq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (oq9Var.b0 != 1) {
                                oq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (oq9Var.b0 != 2) {
                                oq9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t63Var).withEndAction(new Runnable(this) { // from class: mq9
                public final /* synthetic */ oq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    oq9 oq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (oq9Var.b0 != 0) {
                                oq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (oq9Var.b0 != 1) {
                                oq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (oq9Var.b0 != 2) {
                                oq9Var.I.setVisibility(8);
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
        bxbVar.setVisibility(i == 1 ? 0 : 8);
        bxbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        bxbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        bxbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        bxbVar.setTranslationY(i == 1 ? 0.0f : bm.M(30.0f));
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

    public l02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        q02 q02Var = z ? q02.d : q02.e;
        s02 s02Var = this.y;
        s02Var.j(q02Var, true);
        s02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oo9) obj).setPremiumLocked(z);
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
        lk3 lk3Var = this.G;
        if (lk3Var.isEnabled() == z) {
            return;
        }
        lk3Var.setEnabled(z);
        js8.s(lk3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // fwb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        iwb iwbVar = this.b;
        try {
            int w0 = nwb.w0(nwb.d6, iwbVar);
            if (!this.m0 || w0 != this.l0) {
                this.m0 = true;
                this.l0 = w0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{w0, nwb.r1(0.0f, w0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{nwb.r1(0.0f, w0), w0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int w02 = nwb.w0(((Integer) this.i0.get(i)).intValue(), iwbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = nwb.v(w02, nwb.w0(nwb.i6, iwbVar));
                    if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                        nwb.H1(drawable, w02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        nwb.H1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(w02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                    nwb.C1(w02, drawable);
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
            la9 la9Var = this.J;
            if (la9Var != null) {
                int w03 = nwb.w0(this.d0 ? nwb.q7 : nwb.G6, iwbVar);
                if (this.o0 && w03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = w03;
                la9Var.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
