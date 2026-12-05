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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ip9 extends FrameLayout implements evb {
    public final LinearLayout E;
    public final ImageView F;
    public final bk3 G;
    public final zvb H;
    public final FrameLayout I;
    public final x89 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final jn9 P;
    public final jn9 Q;
    public final jn9 R;
    public final jn9 S;
    public final jn9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final f92 a;
    public boolean a0;
    public final hvb b;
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
    public final j02 y;

    public ip9(Context context, final f92 f92Var) {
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
        this.a = f92Var;
        hvb hvbVar = f92Var.a.c;
        this.b = hvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = lvb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{lvb.v0(i, hvbVar), lvb.p1(0.0f, lvb.v0(i, hvbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, j0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{lvb.p1(0.0f, lvb.v0(i, hvbVar)), lvb.v0(i, hvbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, j0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, j0f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = lvb.Pl;
        int v0 = lvb.v0(i2, hvbVar);
        int v02 = lvb.v0(i2, hvbVar);
        int i3 = lvb.i6;
        Drawable Z = lvb.Z(v0, lvb.v(v02, lvb.v0(i3, hvbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new mn9(Z));
        int i4 = lvb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView, i4, hvbVar, mode);
        x6f.a(imageView);
        imageView.setContentDescription(ag6.M0(2131754874, null));
        imageView.setOnClickListener(new w10(f92Var, (byte) 14));
        frameLayout.addView(imageView, j0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new mn9(b0));
        frameLayout.addView(linearLayout, j0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 1, -1);
        fwb M = jwb.M(i3);
        imageView2.setBackground(f0);
        jwb.j(imageView2, f0, null, M, hvbVar);
        jwb.s(imageView2, i4, hvbVar, mode);
        x6f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                f92 f92Var2 = f92Var;
                switch (b2) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, j0f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        fg0 f02 = lvb.f0(lvb.v0(i3, hvbVar), 1, -1);
        fwb M2 = jwb.M(i3);
        imageView3.setBackground(f02);
        jwb.j(imageView3, f02, null, M2, hvbVar);
        jwb.s(imageView3, i4, hvbVar, mode);
        x6f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, j0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, j0f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, j0f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout3.addView(linearLayout2, j0f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new pc(context));
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i4, hvbVar, mode);
        Drawable Z2 = lvb.Z(lvb.v0(i2, hvbVar), lvb.v(lvb.v0(i2, hvbVar), lvb.v0(i3, hvbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new mn9(Z2));
        linearLayout2.addView(imageView4, j0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        x6f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = lvb.b0(pl.M(22.0f), lvb.v0(i, hvbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new mn9(b02));
        frameLayout4.addView(frameLayout5, j0f.e(-2, 44, 81));
        yb4 yb4Var = new yb4(context, (byte) 2);
        yb4Var.setClipToOutline(true);
        yb4Var.setOutlineProvider(new gj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        yb4Var.addView(linearLayout3);
        frameLayout5.addView(yb4Var, j0f.c(-1.0f, -1));
        j02 j02Var = new j02(context, 24);
        this.y = j02Var;
        j02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        jwb.s(j02Var, i4, hvbVar, mode);
        fg0 Z3 = lvb.Z(lvb.v0(i, hvbVar), lvb.v0(i3, hvbVar), pl.M(20.0f), pl.M(20.0f));
        fwb M3 = jwb.M(i);
        fwb M4 = jwb.M(i3);
        j02Var.setBackground(Z3);
        jwb.j(j02Var, Z3, M3, M4, hvbVar);
        j02Var.j(h02.e, false);
        linearLayout3.addView(j02Var, j0f.r(38, 38, 16));
        x6f.a(j02Var);
        j02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        j02Var.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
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
        jwb.s(imageView5, i4, hvbVar, mode);
        fg0 Z4 = lvb.Z(lvb.v0(i, hvbVar), lvb.v0(i3, hvbVar), pl.M(20.0f), pl.M(20.0f));
        fwb M5 = jwb.M(i);
        fwb M6 = jwb.M(i3);
        imageView5.setBackground(Z4);
        jwb.j(imageView5, Z4, M5, M6, hvbVar);
        linearLayout3.addView(imageView5, j0f.t(38, 38, 16, 2, 0, 0, 0));
        x6f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, j0f.l(1.0f, 0, 44));
        zvb zvbVar = new zvb((byte) 14, context, this);
        this.H = zvbVar;
        zvbVar.setOrientation(0);
        zvbVar.setClipToPadding(false);
        zvbVar.setClipChildren(false);
        zvbVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(zvbVar, j0f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(frameLayout6, j0f.e(80, 60, 81));
        x89 x89Var = new x89(context);
        this.J = x89Var;
        x89Var.f(R.raw.group_pip_delete_icon, pl.M(16.0f), pl.M(16.0f), null);
        u89 animatedDrawable = x89Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        x89Var.setScaleType(scaleType);
        x89Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(i4, hvbVar), mode));
        Drawable b03 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(x89Var, i2, b03);
        x89Var.setBackground(new mn9(b03));
        frameLayout6.addView(x89Var, j0f.e(-1, -1, rt7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new mn9(b04));
        zvbVar.addView(frameLayout7, j0f.c(44.0f, -2));
        hp9 hp9Var = new hp9(this, context, (byte) 0);
        hp9Var.setHorizontalScrollBarEnabled(false);
        hp9Var.setClipToOutline(true);
        hp9Var.setOutlineProvider(new gj((byte) 16));
        frameLayout7.addView(hp9Var, j0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        hp9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        jn9 jn9Var = new jn9(R.drawable.iv_quote, hvbVar, context);
        this.T = jn9Var;
        jn9Var.c(i2);
        jn9Var.setContentDescription(ag6.M0(2131746114, null));
        final byte b6 = 0;
        jn9Var.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(jn9Var, j0f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        jn9 jn9Var2 = new jn9(R.drawable.iv_button, hvbVar, context);
        this.Q = jn9Var2;
        jn9Var2.c(i2);
        jn9Var2.setContentDescription(ag6.M0(2131745682, null));
        final byte b7 = 1;
        jn9Var2.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(jn9Var2, j0f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b05 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new mn9(b05));
        zvbVar.addView(linearLayout5, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var3 = new jn9(R.drawable.media_link_24, hvbVar, context);
        this.P = jn9Var3;
        jn9Var3.c(i2);
        jn9Var3.setContentDescription(ag6.M0(2131751701, null));
        final byte b8 = 2;
        jn9Var3.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(jn9Var3, j0f.r(38, 38, 16));
        jn9 jn9Var4 = new jn9(R.drawable.msg_calendar2, hvbVar, context);
        this.R = jn9Var4;
        jn9Var4.c(i2);
        jn9Var4.setContentDescription(ag6.M0(2131754857, null));
        final byte b9 = 3;
        jn9Var4.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(jn9Var4, j0f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b06 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new mn9(b06));
        zvbVar.addView(linearLayout6, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var5 = new jn9(R.drawable.iv_math, hvbVar, context);
        this.S = jn9Var5;
        jn9Var5.c(i2);
        jn9Var5.d();
        arrayList.add(jn9Var5);
        jn9Var5.setContentDescription(ag6.M0(2131754859, null));
        final byte b10 = 4;
        jn9Var5.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(jn9Var5, j0f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        Drawable b07 = lvb.b0(pl.M(22.0f), lvb.v0(i2, hvbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new mn9(b07));
        zvbVar.addView(linearLayout7, 0, j0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jn9 jn9Var6 = new jn9(R.drawable.input_ai, hvbVar, context);
        jn9Var6.setImageDrawable(new pc(context));
        jn9Var6.c(i2);
        jn9Var6.setContentDescription(ag6.M0(2131755003, null));
        final byte b11 = 5;
        jn9Var6.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(jn9Var6, j0f.r(38, 38, 16));
        bk3 bk3Var = new bk3(this, context, hvbVar);
        this.G = bk3Var;
        int i5 = lvb.Pe;
        Drawable b08 = lvb.b0(pl.M(22.0f), lvb.v0(i5, hvbVar));
        f(bk3Var, i5, b08);
        bk3Var.setBackground(new mn9(b08));
        x6f.a(bk3Var);
        linearLayout2.addView(bk3Var, j0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        bk3Var.setContentDescription("Send");
        final byte b12 = 6;
        bk3Var.setOnClickListener(new View.OnClickListener() { // from class: ep9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                f92 f92Var2 = f92Var;
                switch (b22) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        break;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        break;
                    case 2:
                        f92Var2.a.K.g4();
                        break;
                    case 3:
                        f92Var2.a.K.d4();
                        break;
                    case 4:
                        f92Var2.a.K.h4();
                        break;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        break;
                    case 10:
                        f92Var2.a.q0();
                        break;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        break;
                }
            }
        });
        bk3Var.setOnLongClickListener(new mt(f92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        jn9 jn9Var = new jn9(i, this.b, linearLayout.getContext());
        jn9Var.c(lvb.d6);
        if (z) {
            jn9Var.d();
            this.W.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(nn9.d0(i2));
        jn9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(jn9Var);
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        jn9 jn9Var = new jn9(i, this.b, getContext());
        jn9Var.c(lvb.Pl);
        if (z) {
            jn9Var.d();
            this.W.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(nn9.f0(i2));
        jn9Var.setOnClickListener(new View.OnClickListener() { // from class: fp9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ip9.this.a.a.K.e4(i2);
            }
        });
        this.V.add(jn9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jn9 jn9Var = (jn9) obj;
            int intValue = ((Integer) jn9Var.getTag()).intValue();
            jn9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                jn9Var.setEnabled(z5);
            }
        }
        jn9 jn9Var2 = this.P;
        jn9Var2.setSelected(z);
        jn9 jn9Var3 = this.R;
        jn9Var3.setSelected(z2);
        jn9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        jn9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            jn9 jn9Var = (jn9) obj;
            boolean z = i == ((Integer) jn9Var.getTag()).intValue();
            jn9Var.setSelected(z);
            if (!z || i2 == 0) {
                jn9Var.a();
            } else {
                jn9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        x89 x89Var = this.J;
        if (z2) {
            x89Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(j63.h).start();
        } else {
            x89Var.animate().cancel();
            x89Var.setScaleX(f);
            x89Var.setScaleY(f);
        }
        x89Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(z ? lvb.q7 : lvb.G6, this.b), PorterDuff.Mode.SRC_IN));
        u89 animatedDrawable = x89Var.getAnimatedDrawable();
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
        hvb hvbVar = this.b;
        this.j0.add(Integer.valueOf(lvb.v0(i, hvbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? lvb.v(lvb.v0(i, hvbVar), lvb.v0(lvb.i6, hvbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        zvb zvbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : pl.M(30.0f)).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: gp9
                public final /* synthetic */ ip9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    ip9 ip9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            zvbVar.setVisibility(0);
            zvbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : pl.M(30.0f)).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: gp9
                public final /* synthetic */ ip9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ip9 ip9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: gp9
                public final /* synthetic */ ip9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ip9 ip9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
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
        zvbVar.setVisibility(i == 1 ? 0 : 8);
        zvbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        zvbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        zvbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        zvbVar.setTranslationY(i == 1 ? 0.0f : pl.M(30.0f));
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

    public c02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        h02 h02Var = z ? h02.d : h02.e;
        j02 j02Var = this.y;
        j02Var.j(h02Var, true);
        j02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jn9) obj).setPremiumLocked(z);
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
        bk3 bk3Var = this.G;
        if (bk3Var.isEnabled() == z) {
            return;
        }
        bk3Var.setEnabled(z);
        xq8.s(bk3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // evb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        hvb hvbVar = this.b;
        try {
            int v0 = lvb.v0(lvb.d6, hvbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, lvb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{lvb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = lvb.v0(((Integer) this.i0.get(i)).intValue(), hvbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = lvb.v(v02, lvb.v0(lvb.i6, hvbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        lvb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        lvb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    lvb.A1(v02, drawable);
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
            x89 x89Var = this.J;
            if (x89Var != null) {
                int v03 = lvb.v0(this.d0 ? lvb.q7 : lvb.G6, hvbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                x89Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
