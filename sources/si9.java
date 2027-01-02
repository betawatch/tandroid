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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class si9 extends FrameLayout implements xue {
    public final LinearLayout H;
    public final ImageView I;
    public final si3 J;
    public final rve K;
    public final FrameLayout L;
    public final p39 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final yg9 S;
    public final yg9 T;
    public final yg9 U;
    public final yg9 V;
    public final yg9 W;
    public final t25 a;
    public final ArrayList a0;
    public final ave b;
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
    public final wy1 y;

    public si9(Context context, final t25 t25Var) {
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
        this.a = t25Var;
        ave aveVar = ((k72) t25Var.a).c;
        this.b = aveVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = eve.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{eve.u0(i, aveVar), eve.q1(0.0f, eve.u0(i, aveVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, f2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{eve.q1(0.0f, eve.u0(i, aveVar)), eve.u0(i, aveVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, f2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, f2i.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = eve.Hl;
        int u0 = eve.u0(i2, aveVar);
        int u02 = eve.u0(i2, aveVar);
        int i3 = eve.c6;
        Drawable X = eve.X(u0, eve.s(u02, eve.u0(i3, aveVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView, i2, X);
        imageView.setBackground(new bh9(X));
        int i4 = eve.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView, i4, aveVar, mode);
        bai.a(imageView);
        imageView.setContentDescription(md6.M0(2131754874, null));
        imageView.setOnClickListener(new t20(t25Var, (byte) 15));
        frameLayout.addView(imageView, f2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Z = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(linearLayout, i2, Z);
        linearLayout.setBackground(new bh9(Z));
        frameLayout.addView(linearLayout, f2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, -1);
        bwe M = fwe.M(i3);
        imageView2.setBackground(d0);
        fwe.j(imageView2, d0, null, M, aveVar);
        fwe.s(imageView2, i4, aveVar, mode);
        bai.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                t25 t25Var2 = t25Var;
                switch (b2) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, f2i.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        km9 d02 = eve.d0(eve.u0(i3, aveVar), 1, -1);
        bwe M2 = fwe.M(i3);
        imageView3.setBackground(d02);
        fwe.j(imageView3, d02, null, M2, aveVar);
        fwe.s(imageView3, i4, aveVar, mode);
        bai.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, f2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, f2i.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, f2i.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout3.addView(linearLayout2, f2i.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sd(context));
        imageView4.setScaleType(scaleType);
        fwe.s(imageView4, i4, aveVar, mode);
        Drawable X2 = eve.X(eve.u0(i2, aveVar), eve.s(eve.u0(i2, aveVar), eve.u0(i3, aveVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView4, i2, X2);
        imageView4.setBackground(new bh9(X2));
        linearLayout2.addView(imageView4, f2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        bai.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Z2 = eve.Z(pm.M(22.0f), eve.u0(i, aveVar));
        f(frameLayout5, i, Z2);
        frameLayout5.setBackground(new bh9(Z2));
        frameLayout4.addView(frameLayout5, f2i.e(-2, 44, 81));
        w94 w94Var = new w94(context, (byte) 2);
        w94Var.setClipToOutline(true);
        w94Var.setOutlineProvider(new jk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        w94Var.addView(linearLayout3);
        frameLayout5.addView(w94Var, f2i.c(-1.0f, -1));
        wy1 wy1Var = new wy1(context, 24);
        this.y = wy1Var;
        wy1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        fwe.s(wy1Var, i4, aveVar, mode);
        km9 X3 = eve.X(eve.u0(i, aveVar), eve.u0(i3, aveVar), pm.M(20.0f), pm.M(20.0f));
        bwe M3 = fwe.M(i);
        bwe M4 = fwe.M(i3);
        wy1Var.setBackground(X3);
        fwe.j(wy1Var, X3, M3, M4, aveVar);
        wy1Var.j(uy1.e, false);
        linearLayout3.addView(wy1Var, f2i.r(38, 38, 16));
        bai.a(wy1Var);
        wy1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        wy1Var.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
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
        fwe.s(imageView5, i4, aveVar, mode);
        km9 X4 = eve.X(eve.u0(i, aveVar), eve.u0(i3, aveVar), pm.M(20.0f), pm.M(20.0f));
        bwe M5 = fwe.M(i);
        bwe M6 = fwe.M(i3);
        imageView5.setBackground(X4);
        fwe.j(imageView5, X4, M5, M6, aveVar);
        linearLayout3.addView(imageView5, f2i.t(38, 38, 16, 2, 0, 0, 0));
        bai.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, f2i.l(1.0f, 0, 44));
        rve rveVar = new rve((byte) 15, context, this);
        this.K = rveVar;
        rveVar.setOrientation(0);
        rveVar.setClipToPadding(false);
        rveVar.setClipChildren(false);
        rveVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(rveVar, f2i.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(frameLayout6, f2i.e(80, 60, 81));
        p39 p39Var = new p39(context);
        this.M = p39Var;
        p39Var.f(R.raw.group_pip_delete_icon, pm.M(16.0f), pm.M(16.0f), null);
        n39 animatedDrawable = p39Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        p39Var.setScaleType(scaleType);
        p39Var.setColorFilter(new PorterDuffColorFilter(eve.u0(i4, aveVar), mode));
        Drawable Z3 = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(p39Var, i2, Z3);
        p39Var.setBackground(new bh9(Z3));
        frameLayout6.addView(p39Var, f2i.e(-1, -1, jq7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Z4 = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(frameLayout7, i2, Z4);
        frameLayout7.setBackground(new bh9(Z4));
        rveVar.addView(frameLayout7, f2i.c(44.0f, -2));
        ri9 ri9Var = new ri9(this, context, (byte) 0);
        ri9Var.setHorizontalScrollBarEnabled(false);
        ri9Var.setClipToOutline(true);
        ri9Var.setOutlineProvider(new jk((byte) 15));
        frameLayout7.addView(ri9Var, f2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ri9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        yg9 yg9Var = new yg9(R.drawable.iv_quote, aveVar, context);
        this.W = yg9Var;
        yg9Var.c(i2);
        yg9Var.setContentDescription(md6.M0(2131745971, null));
        final byte b6 = 0;
        yg9Var.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(yg9Var, f2i.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        yg9 yg9Var2 = new yg9(R.drawable.iv_button, aveVar, context);
        this.T = yg9Var2;
        yg9Var2.c(i2);
        yg9Var2.setContentDescription(md6.M0(2131745539, null));
        final byte b7 = 1;
        yg9Var2.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(yg9Var2, f2i.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z5 = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(linearLayout5, i2, Z5);
        linearLayout5.setBackground(new bh9(Z5));
        rveVar.addView(linearLayout5, f2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        yg9 yg9Var3 = new yg9(R.drawable.media_link_24, aveVar, context);
        this.S = yg9Var3;
        yg9Var3.c(i2);
        yg9Var3.setContentDescription(md6.M0(2131751667, null));
        final byte b8 = 2;
        yg9Var3.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(yg9Var3, f2i.r(38, 38, 16));
        yg9 yg9Var4 = new yg9(R.drawable.msg_calendar2, aveVar, context);
        this.U = yg9Var4;
        yg9Var4.c(i2);
        yg9Var4.setContentDescription(md6.M0(2131754857, null));
        final byte b9 = 3;
        yg9Var4.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(yg9Var4, f2i.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z6 = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(linearLayout6, i2, Z6);
        linearLayout6.setBackground(new bh9(Z6));
        rveVar.addView(linearLayout6, f2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        yg9 yg9Var5 = new yg9(R.drawable.iv_math, aveVar, context);
        this.V = yg9Var5;
        yg9Var5.c(i2);
        yg9Var5.d();
        arrayList.add(yg9Var5);
        yg9Var5.setContentDescription(md6.M0(2131754859, null));
        final byte b10 = 4;
        yg9Var5.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(yg9Var5, f2i.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        Drawable Z7 = eve.Z(pm.M(22.0f), eve.u0(i2, aveVar));
        f(linearLayout7, i2, Z7);
        linearLayout7.setBackground(new bh9(Z7));
        rveVar.addView(linearLayout7, 0, f2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        yg9 yg9Var6 = new yg9(R.drawable.input_ai, aveVar, context);
        yg9Var6.setImageDrawable(new sd(context));
        yg9Var6.c(i2);
        yg9Var6.setContentDescription(md6.M0(2131755003, null));
        final byte b11 = 5;
        yg9Var6.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(yg9Var6, f2i.r(38, 38, 16));
        si3 si3Var = new si3(this, context, aveVar);
        this.J = si3Var;
        int i5 = eve.Je;
        Drawable Z8 = eve.Z(pm.M(22.0f), eve.u0(i5, aveVar));
        f(si3Var, i5, Z8);
        si3Var.setBackground(new bh9(Z8));
        bai.a(si3Var);
        linearLayout2.addView(si3Var, f2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        si3Var.setContentDescription("Send");
        final byte b12 = 6;
        si3Var.setOnClickListener(new View.OnClickListener() { // from class: oi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                t25 t25Var2 = t25Var;
                switch (b22) {
                    case 0:
                        k72 k72Var = (k72) t25Var2.a;
                        k72Var.N.c5();
                        k72Var.u0();
                        break;
                    case 1:
                        ((k72) t25Var2.a).N.i4(view3);
                        break;
                    case 2:
                        ((k72) t25Var2.a).N.j4();
                        break;
                    case 3:
                        ((k72) t25Var2.a).N.g4();
                        break;
                    case 4:
                        ((k72) t25Var2.a).N.k4();
                        break;
                    case 5:
                        k72 k72Var2 = (k72) t25Var2.a;
                        gi9 l2 = k72Var2.N.l2();
                        if (l2 != null) {
                            prc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(k72Var2.getContext(), k72Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fe2(l2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        ((k72) t25Var2.a).W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        gh9 gh9Var = ((k72) t25Var2.a).N.U3;
                        if (gh9Var != null) {
                            gh9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        gh9 gh9Var2 = ((k72) t25Var2.a).N.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        k72 k72Var3 = (k72) t25Var2.a;
                        new if9(k72Var3.M, k72Var3.c, new fe2(t25Var2, (byte) 21), k72Var3.getContext()).show();
                        break;
                    case 10:
                        ((k72) t25Var2.a).r0();
                        break;
                    default:
                        k72 k72Var4 = (k72) t25Var2.a;
                        k72Var4.N.m4 = null;
                        k72Var4.l0(90, 0);
                        break;
                }
            }
        });
        si3Var.setOnLongClickListener(new lu(t25Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        yg9 yg9Var = new yg9(i, this.b, linearLayout.getContext());
        yg9Var.c(eve.X5);
        if (z) {
            yg9Var.d();
            this.c0.add(yg9Var);
        }
        yg9Var.setTag(Integer.valueOf(i2));
        yg9Var.setContentDescription(ch9.j0(i2));
        yg9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(yg9Var);
        linearLayout.addView(yg9Var, f2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        yg9 yg9Var = new yg9(i, this.b, getContext());
        yg9Var.c(eve.Hl);
        if (z) {
            yg9Var.d();
            this.c0.add(yg9Var);
        }
        yg9Var.setTag(Integer.valueOf(i2));
        yg9Var.setContentDescription(ch9.l0(i2));
        yg9Var.setOnClickListener(new View.OnClickListener() { // from class: pi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((k72) si9.this.a.a).N.h4(i2);
            }
        });
        this.b0.add(yg9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(yg9Var, f2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yg9 yg9Var = (yg9) obj;
            int intValue = ((Integer) yg9Var.getTag()).intValue();
            yg9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                yg9Var.setEnabled(z5);
            }
        }
        yg9 yg9Var2 = this.S;
        yg9Var2.setSelected(z);
        yg9 yg9Var3 = this.U;
        yg9Var3.setSelected(z2);
        yg9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        yg9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yg9 yg9Var = (yg9) obj;
            boolean z = i == ((Integer) yg9Var.getTag()).intValue();
            yg9Var.setSelected(z);
            if (!z || i2 == 0) {
                yg9Var.a();
            } else {
                yg9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        p39 p39Var = this.M;
        if (z2) {
            p39Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q33.h).start();
        } else {
            p39Var.animate().cancel();
            p39Var.setScaleX(f);
            p39Var.setScaleY(f);
        }
        p39Var.setColorFilter(new PorterDuffColorFilter(eve.u0(z ? eve.k7 : eve.A6, this.b), PorterDuff.Mode.SRC_IN));
        n39 animatedDrawable = p39Var.getAnimatedDrawable();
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
        ave aveVar = this.b;
        this.m0.add(Integer.valueOf(eve.u0(i, aveVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? eve.s(eve.u0(i, aveVar), eve.u0(eve.c6, aveVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        rve rveVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : pm.M(30.0f)).setDuration(420L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: qi9
                public final /* synthetic */ si9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    si9 si9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (si9Var.e0 != 0) {
                                si9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (si9Var.e0 != 1) {
                                si9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (si9Var.e0 != 2) {
                                si9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            rveVar.setVisibility(0);
            rveVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : pm.M(30.0f)).setDuration(420L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: qi9
                public final /* synthetic */ si9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    si9 si9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (si9Var.e0 != 0) {
                                si9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (si9Var.e0 != 1) {
                                si9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (si9Var.e0 != 2) {
                                si9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: qi9
                public final /* synthetic */ si9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    si9 si9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (si9Var.e0 != 0) {
                                si9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (si9Var.e0 != 1) {
                                si9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (si9Var.e0 != 2) {
                                si9Var.L.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : pm.M(30.0f));
        rveVar.setVisibility(i == 1 ? 0 : 8);
        rveVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        rveVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        rveVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        rveVar.setTranslationY(i == 1 ? 0.0f : pm.M(30.0f));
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

    public oy1 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        uy1 uy1Var = z ? uy1.d : uy1.e;
        wy1 wy1Var = this.y;
        wy1Var.j(uy1Var, true);
        wy1Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yg9) obj).setPremiumLocked(z);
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
        si3 si3Var = this.J;
        if (si3Var.isEnabled() == z) {
            return;
        }
        si3Var.setEnabled(z);
        qm8.t(si3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // xue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        ave aveVar = this.b;
        try {
            int u0 = eve.u0(eve.X5, aveVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, eve.q1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{eve.q1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = eve.u0(((Integer) this.l0.get(i)).intValue(), aveVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = eve.s(u02, eve.u0(eve.c6, aveVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        eve.G1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        eve.G1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    eve.B1(u02, drawable);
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
            p39 p39Var = this.M;
            if (p39Var != null) {
                int u03 = eve.u0(this.g0 ? eve.k7 : eve.A6, aveVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                p39Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
