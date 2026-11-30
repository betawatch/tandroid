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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class cl9 extends FrameLayout implements hqb {
    public final LinearLayout E;
    public final ImageView F;
    public final mi3 G;
    public final drb H;
    public final FrameLayout I;
    public final m49 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final cj9 P;
    public final cj9 Q;
    public final cj9 R;
    public final cj9 S;
    public final cj9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final x72 a;
    public boolean a0;
    public final kqb b;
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

    public cl9(Context context, final x72 x72Var) {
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
        this.a = x72Var;
        kqb kqbVar = x72Var.a.a;
        this.b = kqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = pqb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{pqb.v0(i, kqbVar), pqb.p1(0.0f, pqb.v0(i, kqbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, que.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{pqb.p1(0.0f, pqb.v0(i, kqbVar)), pqb.v0(i, kqbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, que.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, que.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = pqb.Pl;
        int v0 = pqb.v0(i2, kqbVar);
        int v02 = pqb.v0(i2, kqbVar);
        int i3 = pqb.i6;
        Drawable Z = pqb.Z(v0, pqb.v(v02, pqb.v0(i3, kqbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new fj9(Z));
        int i4 = pqb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i4, kqbVar, mode);
        g1f.a(imageView);
        imageView.setContentDescription(sc6.M0(2131754874, null));
        imageView.setOnClickListener(new x00(x72Var, (byte) 14));
        frameLayout.addView(imageView, que.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new fj9(b0));
        frameLayout.addView(linearLayout, que.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        hf0 f0 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M = nrb.M(i3);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M, kqbVar);
        nrb.s(imageView2, i4, kqbVar, mode);
        g1f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                x72 x72Var2 = x72Var;
                switch (b2) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, que.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        hf0 f02 = pqb.f0(pqb.v0(i3, kqbVar), 1, -1);
        jrb M2 = nrb.M(i3);
        imageView3.setBackground(f02);
        nrb.j(imageView3, f02, null, M2, kqbVar);
        nrb.s(imageView3, i4, kqbVar, mode);
        g1f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, que.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, que.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, que.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout3.addView(linearLayout2, que.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new gc(context));
        imageView4.setScaleType(scaleType);
        nrb.s(imageView4, i4, kqbVar, mode);
        Drawable Z2 = pqb.Z(pqb.v0(i2, kqbVar), pqb.v(pqb.v0(i2, kqbVar), pqb.v0(i3, kqbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new fj9(Z2));
        linearLayout2.addView(imageView4, que.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        g1f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = pqb.b0(gl.M(22.0f), pqb.v0(i, kqbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new fj9(b02));
        frameLayout4.addView(frameLayout5, que.e(-2, 44, 81));
        ea4 ea4Var = new ea4(context, (byte) 2);
        ea4Var.setClipToOutline(true);
        ea4Var.setOutlineProvider(new xi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ea4Var.addView(linearLayout3);
        frameLayout5.addView(ea4Var, que.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.y = lz1Var;
        lz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        nrb.s(lz1Var, i4, kqbVar, mode);
        hf0 Z3 = pqb.Z(pqb.v0(i, kqbVar), pqb.v0(i3, kqbVar), gl.M(20.0f), gl.M(20.0f));
        jrb M3 = nrb.M(i);
        jrb M4 = nrb.M(i3);
        lz1Var.setBackground(Z3);
        nrb.j(lz1Var, Z3, M3, M4, kqbVar);
        lz1Var.j(jz1.e, false);
        linearLayout3.addView(lz1Var, que.r(38, 38, 16));
        g1f.a(lz1Var);
        lz1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        lz1Var.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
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
        nrb.s(imageView5, i4, kqbVar, mode);
        hf0 Z4 = pqb.Z(pqb.v0(i, kqbVar), pqb.v0(i3, kqbVar), gl.M(20.0f), gl.M(20.0f));
        jrb M5 = nrb.M(i);
        jrb M6 = nrb.M(i3);
        imageView5.setBackground(Z4);
        nrb.j(imageView5, Z4, M5, M6, kqbVar);
        linearLayout3.addView(imageView5, que.t(38, 38, 16, 2, 0, 0, 0));
        g1f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, que.l(1.0f, 0, 44));
        drb drbVar = new drb((byte) 14, context, this);
        this.H = drbVar;
        drbVar.setOrientation(0);
        drbVar.setClipToPadding(false);
        drbVar.setClipChildren(false);
        drbVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(drbVar, que.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(frameLayout6, que.e(80, 60, 81));
        m49 m49Var = new m49(context);
        this.J = m49Var;
        m49Var.f(R.raw.group_pip_delete_icon, gl.M(16.0f), gl.M(16.0f), null);
        j49 animatedDrawable = m49Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        m49Var.setScaleType(scaleType);
        m49Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(i4, kqbVar), mode));
        Drawable b03 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(m49Var, i2, b03);
        m49Var.setBackground(new fj9(b03));
        frameLayout6.addView(m49Var, que.e(-1, -1, ep7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new fj9(b04));
        drbVar.addView(frameLayout7, que.c(44.0f, -2));
        bl9 bl9Var = new bl9(this, context, (byte) 0);
        bl9Var.setHorizontalScrollBarEnabled(false);
        bl9Var.setClipToOutline(true);
        bl9Var.setOutlineProvider(new xi((byte) 16));
        frameLayout7.addView(bl9Var, que.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        bl9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        cj9 cj9Var = new cj9(R.drawable.iv_quote, kqbVar, context);
        this.T = cj9Var;
        cj9Var.c(i2);
        cj9Var.setContentDescription(sc6.M0(2131746159, null));
        final byte b6 = 0;
        cj9Var.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(cj9Var, que.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        cj9 cj9Var2 = new cj9(R.drawable.iv_button, kqbVar, context);
        this.Q = cj9Var2;
        cj9Var2.c(i2);
        cj9Var2.setContentDescription(sc6.M0(2131745730, null));
        final byte b7 = 1;
        cj9Var2.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(cj9Var2, que.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b05 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new fj9(b05));
        drbVar.addView(linearLayout5, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var3 = new cj9(R.drawable.media_link_24, kqbVar, context);
        this.P = cj9Var3;
        cj9Var3.c(i2);
        cj9Var3.setContentDescription(sc6.M0(2131751701, null));
        final byte b8 = 2;
        cj9Var3.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(cj9Var3, que.r(38, 38, 16));
        cj9 cj9Var4 = new cj9(R.drawable.msg_calendar2, kqbVar, context);
        this.R = cj9Var4;
        cj9Var4.c(i2);
        cj9Var4.setContentDescription(sc6.M0(2131754857, null));
        final byte b9 = 3;
        cj9Var4.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(cj9Var4, que.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b06 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new fj9(b06));
        drbVar.addView(linearLayout6, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var5 = new cj9(R.drawable.iv_math, kqbVar, context);
        this.S = cj9Var5;
        cj9Var5.c(i2);
        cj9Var5.d();
        arrayList.add(cj9Var5);
        cj9Var5.setContentDescription(sc6.M0(2131754859, null));
        final byte b10 = 4;
        cj9Var5.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(cj9Var5, que.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b07 = pqb.b0(gl.M(22.0f), pqb.v0(i2, kqbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new fj9(b07));
        drbVar.addView(linearLayout7, 0, que.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        cj9 cj9Var6 = new cj9(R.drawable.input_ai, kqbVar, context);
        cj9Var6.setImageDrawable(new gc(context));
        cj9Var6.c(i2);
        cj9Var6.setContentDescription(sc6.M0(2131755003, null));
        final byte b11 = 5;
        cj9Var6.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(cj9Var6, que.r(38, 38, 16));
        mi3 mi3Var = new mi3(this, context, kqbVar);
        this.G = mi3Var;
        int i5 = pqb.Pe;
        Drawable b08 = pqb.b0(gl.M(22.0f), pqb.v0(i5, kqbVar));
        f(mi3Var, i5, b08);
        mi3Var.setBackground(new fj9(b08));
        g1f.a(mi3Var);
        linearLayout2.addView(mi3Var, que.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        mi3Var.setContentDescription("Send");
        final byte b12 = 6;
        mi3Var.setOnClickListener(new View.OnClickListener() { // from class: yk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                x72 x72Var2 = x72Var;
                switch (b22) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        break;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        break;
                    case 2:
                        x72Var2.a.r.d4();
                        break;
                    case 3:
                        x72Var2.a.r.a4();
                        break;
                    case 4:
                        x72Var2.a.r.e4();
                        break;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        break;
                    case 10:
                        x72Var2.a.X();
                        break;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        break;
                }
            }
        });
        mi3Var.setOnLongClickListener(new ys(x72Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        cj9 cj9Var = new cj9(i, this.b, linearLayout.getContext());
        cj9Var.c(pqb.d6);
        if (z) {
            cj9Var.d();
            this.W.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(gj9.b0(i2));
        cj9Var.setOnClickListener(new hb(this, i2, (byte) 6));
        this.U.add(cj9Var);
        linearLayout.addView(cj9Var, que.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        cj9 cj9Var = new cj9(i, this.b, getContext());
        cj9Var.c(pqb.Pl);
        if (z) {
            cj9Var.d();
            this.W.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(gj9.d0(i2));
        cj9Var.setOnClickListener(new View.OnClickListener() { // from class: zk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cl9.this.a.a.r.b4(i2);
            }
        });
        this.V.add(cj9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(cj9Var, que.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cj9 cj9Var = (cj9) obj;
            int intValue = ((Integer) cj9Var.getTag()).intValue();
            cj9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                cj9Var.setEnabled(z5);
            }
        }
        cj9 cj9Var2 = this.P;
        cj9Var2.setSelected(z);
        cj9 cj9Var3 = this.R;
        cj9Var3.setSelected(z2);
        cj9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        cj9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cj9 cj9Var = (cj9) obj;
            boolean z = i == ((Integer) cj9Var.getTag()).intValue();
            cj9Var.setSelected(z);
            if (!z || i2 == 0) {
                cj9Var.a();
            } else {
                cj9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        m49 m49Var = this.J;
        if (z2) {
            m49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
        } else {
            m49Var.animate().cancel();
            m49Var.setScaleX(f);
            m49Var.setScaleY(f);
        }
        m49Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(z ? pqb.q7 : pqb.G6, this.b), PorterDuff.Mode.SRC_IN));
        j49 animatedDrawable = m49Var.getAnimatedDrawable();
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
        kqb kqbVar = this.b;
        this.j0.add(Integer.valueOf(pqb.v0(i, kqbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? pqb.v(pqb.v0(i, kqbVar), pqb.v0(pqb.i6, kqbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        drb drbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : gl.M(30.0f)).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: al9
                public final /* synthetic */ cl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    cl9 cl9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            drbVar.setVisibility(0);
            drbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : gl.M(30.0f)).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: al9
                public final /* synthetic */ cl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    cl9 cl9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: al9
                public final /* synthetic */ cl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    cl9 cl9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : gl.M(30.0f));
        drbVar.setVisibility(i == 1 ? 0 : 8);
        drbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        drbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        drbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        drbVar.setTranslationY(i == 1 ? 0.0f : gl.M(30.0f));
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
            ((cj9) obj).setPremiumLocked(z);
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
        mi3 mi3Var = this.G;
        if (mi3Var.isEnabled() == z) {
            return;
        }
        mi3Var.setEnabled(z);
        km8.s(mi3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // hqb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        kqb kqbVar = this.b;
        try {
            int v0 = pqb.v0(pqb.d6, kqbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, pqb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{pqb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = pqb.v0(((Integer) this.i0.get(i)).intValue(), kqbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = pqb.v(v02, pqb.v0(pqb.i6, kqbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        pqb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        pqb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    pqb.A1(v02, drawable);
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
            m49 m49Var = this.J;
            if (m49Var != null) {
                int v03 = pqb.v0(this.d0 ? pqb.q7 : pqb.G6, kqbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                m49Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
