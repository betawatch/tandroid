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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ml9 extends FrameLayout implements tqb {
    public final LinearLayout E;
    public final ImageView F;
    public final kj3 G;
    public final qrb H;
    public final FrameLayout I;
    public final t49 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final mj9 P;
    public final mj9 Q;
    public final mj9 R;
    public final mj9 S;
    public final mj9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final u82 a;
    public boolean a0;
    public final wqb b;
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
    public final h02 y;

    public ml9(Context context, final u82 u82Var) {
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
        this.a = u82Var;
        wqb wqbVar = u82Var.a.a;
        this.b = wqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = brb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{brb.v0(i, wqbVar), brb.p1(0.0f, brb.v0(i, wqbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, dve.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{brb.p1(0.0f, brb.v0(i, wqbVar)), brb.v0(i, wqbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, dve.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, dve.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = brb.Pl;
        int v0 = brb.v0(i2, wqbVar);
        int v02 = brb.v0(i2, wqbVar);
        int i3 = brb.i6;
        Drawable Z = brb.Z(v0, brb.v(v02, brb.v0(i3, wqbVar)), hm.L(22.0f), hm.L(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new pj9(Z));
        int i4 = brb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i4, wqbVar, mode);
        s1f.a(imageView);
        imageView.setContentDescription(nd6.M0(2131754874, null));
        imageView.setOnClickListener(new x10(u82Var, (byte) 14));
        frameLayout.addView(imageView, dve.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new pj9(b0));
        frameLayout.addView(linearLayout, dve.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M = asb.M(i3);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M, wqbVar);
        asb.s(imageView2, i4, wqbVar, mode);
        s1f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                u82 u82Var2 = u82Var;
                switch (b2) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, dve.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        hg0 f02 = brb.f0(brb.v0(i3, wqbVar), 1, -1);
        wrb M2 = asb.M(i3);
        imageView3.setBackground(f02);
        asb.j(imageView3, f02, null, M2, wqbVar);
        asb.s(imageView3, i4, wqbVar, mode);
        s1f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, dve.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, dve.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, dve.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout3.addView(linearLayout2, dve.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new id(context));
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, i4, wqbVar, mode);
        Drawable Z2 = brb.Z(brb.v0(i2, wqbVar), brb.v(brb.v0(i2, wqbVar), brb.v0(i3, wqbVar)), hm.L(22.0f), hm.L(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new pj9(Z2));
        linearLayout2.addView(imageView4, dve.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        s1f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = brb.b0(hm.L(22.0f), brb.v0(i, wqbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new pj9(b02));
        frameLayout4.addView(frameLayout5, dve.e(-2, 44, 81));
        kj9 kj9Var = new kj9(context, (byte) 1);
        kj9Var.setClipToOutline(true);
        kj9Var.setOutlineProvider(new yj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        linearLayout3.setOrientation(0);
        kj9Var.addView(linearLayout3);
        frameLayout5.addView(kj9Var, dve.c(-1.0f, -1));
        h02 h02Var = new h02(context, 24);
        this.y = h02Var;
        h02Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        asb.s(h02Var, i4, wqbVar, mode);
        hg0 Z3 = brb.Z(brb.v0(i, wqbVar), brb.v0(i3, wqbVar), hm.L(20.0f), hm.L(20.0f));
        wrb M3 = asb.M(i);
        wrb M4 = asb.M(i3);
        h02Var.setBackground(Z3);
        asb.j(h02Var, Z3, M3, M4, wqbVar);
        h02Var.j(f02.e, false);
        linearLayout3.addView(h02Var, dve.r(38, 38, 16));
        s1f.a(h02Var);
        h02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        h02Var.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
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
        asb.s(imageView5, i4, wqbVar, mode);
        hg0 Z4 = brb.Z(brb.v0(i, wqbVar), brb.v0(i3, wqbVar), hm.L(20.0f), hm.L(20.0f));
        wrb M5 = asb.M(i);
        wrb M6 = asb.M(i3);
        imageView5.setBackground(Z4);
        asb.j(imageView5, Z4, M5, M6, wqbVar);
        linearLayout3.addView(imageView5, dve.t(38, 38, 16, 2, 0, 0, 0));
        s1f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, dve.l(1.0f, 0, 44));
        qrb qrbVar = new qrb((byte) 14, context, this);
        this.H = qrbVar;
        qrbVar.setOrientation(0);
        qrbVar.setClipToPadding(false);
        qrbVar.setClipChildren(false);
        qrbVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout2.addView(qrbVar, dve.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout2.addView(frameLayout6, dve.e(80, 60, 81));
        t49 t49Var = new t49(context);
        this.J = t49Var;
        t49Var.f(R.raw.group_pip_delete_icon, hm.L(16.0f), hm.L(16.0f), null);
        q49 animatedDrawable = t49Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        t49Var.setScaleType(scaleType);
        t49Var.setColorFilter(new PorterDuffColorFilter(brb.v0(i4, wqbVar), mode));
        Drawable b03 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(t49Var, i2, b03);
        t49Var.setBackground(new pj9(b03));
        frameLayout6.addView(t49Var, dve.e(-1, -1, op7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new pj9(b04));
        qrbVar.addView(frameLayout7, dve.c(44.0f, -2));
        ll9 ll9Var = new ll9(this, context, (byte) 0);
        ll9Var.setHorizontalScrollBarEnabled(false);
        ll9Var.setClipToOutline(true);
        ll9Var.setOutlineProvider(new yj((byte) 16));
        frameLayout7.addView(ll9Var, dve.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        ll9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        mj9 mj9Var = new mj9(R.drawable.iv_quote, wqbVar, context);
        this.T = mj9Var;
        mj9Var.c(i2);
        mj9Var.setContentDescription(nd6.M0(2131746135, null));
        final byte b6 = 0;
        mj9Var.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(mj9Var, dve.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        mj9 mj9Var2 = new mj9(R.drawable.iv_button, wqbVar, context);
        this.Q = mj9Var2;
        mj9Var2.c(i2);
        mj9Var2.setContentDescription(nd6.M0(2131745706, null));
        final byte b7 = 1;
        mj9Var2.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(mj9Var2, dve.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        Drawable b05 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new pj9(b05));
        qrbVar.addView(linearLayout5, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var3 = new mj9(R.drawable.media_link_24, wqbVar, context);
        this.P = mj9Var3;
        mj9Var3.c(i2);
        mj9Var3.setContentDescription(nd6.M0(2131751677, null));
        final byte b8 = 2;
        mj9Var3.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(mj9Var3, dve.r(38, 38, 16));
        mj9 mj9Var4 = new mj9(R.drawable.msg_calendar2, wqbVar, context);
        this.R = mj9Var4;
        mj9Var4.c(i2);
        mj9Var4.setContentDescription(nd6.M0(2131754857, null));
        final byte b9 = 3;
        mj9Var4.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(mj9Var4, dve.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        Drawable b06 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new pj9(b06));
        qrbVar.addView(linearLayout6, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var5 = new mj9(R.drawable.iv_math, wqbVar, context);
        this.S = mj9Var5;
        mj9Var5.c(i2);
        mj9Var5.d();
        arrayList.add(mj9Var5);
        mj9Var5.setContentDescription(nd6.M0(2131754859, null));
        final byte b10 = 4;
        mj9Var5.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(mj9Var5, dve.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        Drawable b07 = brb.b0(hm.L(22.0f), brb.v0(i2, wqbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new pj9(b07));
        qrbVar.addView(linearLayout7, 0, dve.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mj9 mj9Var6 = new mj9(R.drawable.input_ai, wqbVar, context);
        mj9Var6.setImageDrawable(new id(context));
        mj9Var6.c(i2);
        mj9Var6.setContentDescription(nd6.M0(2131755003, null));
        final byte b11 = 5;
        mj9Var6.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(mj9Var6, dve.r(38, 38, 16));
        kj3 kj3Var = new kj3(this, context, wqbVar);
        this.G = kj3Var;
        int i5 = brb.Pe;
        Drawable b08 = brb.b0(hm.L(22.0f), brb.v0(i5, wqbVar));
        f(kj3Var, i5, b08);
        kj3Var.setBackground(new pj9(b08));
        s1f.a(kj3Var);
        linearLayout2.addView(kj3Var, dve.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        kj3Var.setContentDescription("Send");
        final byte b12 = 6;
        kj3Var.setOnClickListener(new View.OnClickListener() { // from class: il9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                u82 u82Var2 = u82Var;
                switch (b22) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        break;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        break;
                    case 2:
                        u82Var2.a.r.c4();
                        break;
                    case 3:
                        u82Var2.a.r.Z3();
                        break;
                    case 4:
                        u82Var2.a.r.d4();
                        break;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        break;
                    case 10:
                        u82Var2.a.Y();
                        break;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        break;
                }
            }
        });
        kj3Var.setOnLongClickListener(new zt(u82Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        mj9 mj9Var = new mj9(i, this.b, linearLayout.getContext());
        mj9Var.c(brb.d6);
        if (z) {
            mj9Var.d();
            this.W.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(qj9.d0(i2));
        mj9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(mj9Var);
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        mj9 mj9Var = new mj9(i, this.b, getContext());
        mj9Var.c(brb.Pl);
        if (z) {
            mj9Var.d();
            this.W.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(qj9.f0(i2));
        mj9Var.setOnClickListener(new View.OnClickListener() { // from class: jl9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ml9.this.a.a.r.a4(i2);
            }
        });
        this.V.add(mj9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mj9 mj9Var = (mj9) obj;
            int intValue = ((Integer) mj9Var.getTag()).intValue();
            mj9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                mj9Var.setEnabled(z5);
            }
        }
        mj9 mj9Var2 = this.P;
        mj9Var2.setSelected(z);
        mj9 mj9Var3 = this.R;
        mj9Var3.setSelected(z2);
        mj9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        mj9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mj9 mj9Var = (mj9) obj;
            boolean z = i == ((Integer) mj9Var.getTag()).intValue();
            mj9Var.setSelected(z);
            if (!z || i2 == 0) {
                mj9Var.a();
            } else {
                mj9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        t49 t49Var = this.J;
        if (z2) {
            t49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r53.h).start();
        } else {
            t49Var.animate().cancel();
            t49Var.setScaleX(f);
            t49Var.setScaleY(f);
        }
        t49Var.setColorFilter(new PorterDuffColorFilter(brb.v0(z ? brb.q7 : brb.G6, this.b), PorterDuff.Mode.SRC_IN));
        q49 animatedDrawable = t49Var.getAnimatedDrawable();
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
        wqb wqbVar = this.b;
        this.j0.add(Integer.valueOf(brb.v0(i, wqbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? brb.v(brb.v0(i, wqbVar), brb.v0(brb.i6, wqbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        qrb qrbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : hm.L(30.0f)).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new Runnable(this) { // from class: kl9
                public final /* synthetic */ ml9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    ml9 ml9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            qrbVar.setVisibility(0);
            qrbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : hm.L(30.0f)).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) { // from class: kl9
                public final /* synthetic */ ml9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ml9 ml9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) { // from class: kl9
                public final /* synthetic */ ml9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ml9 ml9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : hm.L(30.0f));
        qrbVar.setVisibility(i == 1 ? 0 : 8);
        qrbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        qrbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        qrbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        qrbVar.setTranslationY(i == 1 ? 0.0f : hm.L(30.0f));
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

    public a02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        f02 f02Var = z ? f02.d : f02.e;
        h02 h02Var = this.y;
        h02Var.j(f02Var, true);
        h02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mj9) obj).setPremiumLocked(z);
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
        kj3 kj3Var = this.G;
        if (kj3Var.isEnabled() == z) {
            return;
        }
        kj3Var.setEnabled(z);
        um8.s(kj3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // tqb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        wqb wqbVar = this.b;
        try {
            int v0 = brb.v0(brb.d6, wqbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, brb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{brb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = brb.v0(((Integer) this.i0.get(i)).intValue(), wqbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = brb.v(v02, brb.v0(brb.i6, wqbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        brb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        brb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    brb.A1(v02, drawable);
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
            t49 t49Var = this.J;
            if (t49Var != null) {
                int v03 = brb.v0(this.d0 ? brb.q7 : brb.G6, wqbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                t49Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
