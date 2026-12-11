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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hq9 extends FrameLayout implements bwb {
    public final LinearLayout E;
    public final ImageView F;
    public final kk3 G;
    public final xwb H;
    public final FrameLayout I;
    public final ca9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final go9 P;
    public final go9 Q;
    public final go9 R;
    public final go9 S;
    public final go9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final m92 a;
    public boolean a0;
    public final ewb b;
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
    public final p02 y;

    public hq9(Context context, final m92 m92Var) {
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
        this.a = m92Var;
        ewb ewbVar = m92Var.a.c;
        this.b = ewbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = jwb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{jwb.w0(i, ewbVar), jwb.r1(0.0f, jwb.w0(i, ewbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, b1f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{jwb.r1(0.0f, jwb.w0(i, ewbVar)), jwb.w0(i, ewbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, b1f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, b1f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = jwb.Nl;
        int w0 = jwb.w0(i2, ewbVar);
        int w02 = jwb.w0(i2, ewbVar);
        int i3 = jwb.i6;
        Drawable Z = jwb.Z(w0, jwb.v(w02, jwb.w0(i3, ewbVar)), am.M(22.0f), am.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new jo9(Z));
        int i4 = jwb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i4, ewbVar, mode);
        n7f.a(imageView);
        imageView.setContentDescription(jh6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(m92Var, (byte) 14));
        frameLayout.addView(imageView, b1f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new jo9(b0));
        frameLayout.addView(linearLayout, b1f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M = hxb.M(i3);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M, ewbVar);
        hxb.s(imageView2, i4, ewbVar, mode);
        n7f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                m92 m92Var2 = m92Var;
                switch (b2) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, b1f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        pg0 f02 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M2 = hxb.M(i3);
        imageView3.setBackground(f02);
        hxb.j(imageView3, f02, null, M2, ewbVar);
        hxb.s(imageView3, i4, ewbVar, mode);
        n7f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, b1f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, b1f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, b1f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout3.addView(linearLayout2, b1f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new rc(context));
        imageView4.setScaleType(scaleType);
        hxb.s(imageView4, i4, ewbVar, mode);
        Drawable Z2 = jwb.Z(jwb.w0(i2, ewbVar), jwb.v(jwb.w0(i2, ewbVar), jwb.w0(i3, ewbVar)), am.M(22.0f), am.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new jo9(Z2));
        linearLayout2.addView(imageView4, b1f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        n7f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = jwb.b0(am.M(22.0f), jwb.w0(i, ewbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new jo9(b02));
        frameLayout4.addView(frameLayout5, b1f.e(-2, 44, 81));
        fc4 fc4Var = new fc4(context, (byte) 2);
        fc4Var.setClipToOutline(true);
        fc4Var.setOutlineProvider(new rj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        fc4Var.addView(linearLayout3);
        frameLayout5.addView(fc4Var, b1f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.y = p02Var;
        p02Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        hxb.s(p02Var, i4, ewbVar, mode);
        pg0 Z3 = jwb.Z(jwb.w0(i, ewbVar), jwb.w0(i3, ewbVar), am.M(20.0f), am.M(20.0f));
        dxb M3 = hxb.M(i);
        dxb M4 = hxb.M(i3);
        p02Var.setBackground(Z3);
        hxb.j(p02Var, Z3, M3, M4, ewbVar);
        p02Var.j(n02.e, false);
        linearLayout3.addView(p02Var, b1f.r(38, 38, 16));
        n7f.a(p02Var);
        p02Var.setContentDescription("Emoji");
        final byte b4 = 10;
        p02Var.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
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
        hxb.s(imageView5, i4, ewbVar, mode);
        pg0 Z4 = jwb.Z(jwb.w0(i, ewbVar), jwb.w0(i3, ewbVar), am.M(20.0f), am.M(20.0f));
        dxb M5 = hxb.M(i);
        dxb M6 = hxb.M(i3);
        imageView5.setBackground(Z4);
        hxb.j(imageView5, Z4, M5, M6, ewbVar);
        linearLayout3.addView(imageView5, b1f.t(38, 38, 16, 2, 0, 0, 0));
        n7f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, b1f.l(1.0f, 0, 44));
        xwb xwbVar = new xwb((byte) 13, context, this);
        this.H = xwbVar;
        xwbVar.setOrientation(0);
        xwbVar.setClipToPadding(false);
        xwbVar.setClipChildren(false);
        xwbVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout2.addView(xwbVar, b1f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout2.addView(frameLayout6, b1f.e(80, 60, 81));
        ca9 ca9Var = new ca9(context);
        this.J = ca9Var;
        ca9Var.f(R.raw.group_pip_delete_icon, am.M(16.0f), am.M(16.0f), null);
        z99 animatedDrawable = ca9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        ca9Var.setScaleType(scaleType);
        ca9Var.setColorFilter(new PorterDuffColorFilter(jwb.w0(i4, ewbVar), mode));
        Drawable b03 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(ca9Var, i2, b03);
        ca9Var.setBackground(new jo9(b03));
        frameLayout6.addView(ca9Var, b1f.e(-1, -1, ru7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new jo9(b04));
        xwbVar.addView(frameLayout7, b1f.c(44.0f, -2));
        gq9 gq9Var = new gq9(this, context, (byte) 0);
        gq9Var.setHorizontalScrollBarEnabled(false);
        gq9Var.setClipToOutline(true);
        gq9Var.setOutlineProvider(new rj((byte) 16));
        frameLayout7.addView(gq9Var, b1f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        gq9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        go9 go9Var = new go9(R.drawable.iv_quote, ewbVar, context);
        this.T = go9Var;
        go9Var.c(i2);
        go9Var.setContentDescription(jh6.M0(2131746098, null));
        final byte b6 = 0;
        go9Var.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(go9Var, b1f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        go9 go9Var2 = new go9(R.drawable.iv_button, ewbVar, context);
        this.Q = go9Var2;
        go9Var2.c(i2);
        go9Var2.setContentDescription(jh6.M0(2131745666, null));
        final byte b7 = 1;
        go9Var2.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(go9Var2, b1f.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        Drawable b05 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new jo9(b05));
        xwbVar.addView(linearLayout5, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var3 = new go9(R.drawable.media_link_24, ewbVar, context);
        this.P = go9Var3;
        go9Var3.c(i2);
        go9Var3.setContentDescription(jh6.M0(2131751703, null));
        final byte b8 = 2;
        go9Var3.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(go9Var3, b1f.r(38, 38, 16));
        go9 go9Var4 = new go9(R.drawable.msg_calendar2, ewbVar, context);
        this.R = go9Var4;
        go9Var4.c(i2);
        go9Var4.setContentDescription(jh6.M0(2131754857, null));
        final byte b9 = 3;
        go9Var4.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(go9Var4, b1f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        Drawable b06 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new jo9(b06));
        xwbVar.addView(linearLayout6, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var5 = new go9(R.drawable.iv_math, ewbVar, context);
        this.S = go9Var5;
        go9Var5.c(i2);
        go9Var5.d();
        arrayList.add(go9Var5);
        go9Var5.setContentDescription(jh6.M0(2131754859, null));
        final byte b10 = 4;
        go9Var5.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(go9Var5, b1f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        Drawable b07 = jwb.b0(am.M(22.0f), jwb.w0(i2, ewbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new jo9(b07));
        xwbVar.addView(linearLayout7, 0, b1f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        go9 go9Var6 = new go9(R.drawable.input_ai, ewbVar, context);
        go9Var6.setImageDrawable(new rc(context));
        go9Var6.c(i2);
        go9Var6.setContentDescription(jh6.M0(2131755003, null));
        final byte b11 = 5;
        go9Var6.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(go9Var6, b1f.r(38, 38, 16));
        kk3 kk3Var = new kk3(this, context, ewbVar);
        this.G = kk3Var;
        int i5 = jwb.Pe;
        Drawable b08 = jwb.b0(am.M(22.0f), jwb.w0(i5, ewbVar));
        f(kk3Var, i5, b08);
        kk3Var.setBackground(new jo9(b08));
        n7f.a(kk3Var);
        linearLayout2.addView(kk3Var, b1f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        kk3Var.setContentDescription("Send");
        final byte b12 = 6;
        kk3Var.setOnClickListener(new View.OnClickListener() { // from class: dq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                m92 m92Var2 = m92Var;
                switch (b22) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
                        break;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        break;
                    case 2:
                        m92Var2.a.K.h4();
                        break;
                    case 3:
                        m92Var2.a.K.e4();
                        break;
                    case 4:
                        m92Var2.a.K.i4();
                        break;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        break;
                    case 10:
                        m92Var2.a.q0();
                        break;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        break;
                }
            }
        });
        kk3Var.setOnLongClickListener(new xt(m92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        go9 go9Var = new go9(i, this.b, linearLayout.getContext());
        go9Var.c(jwb.d6);
        if (z) {
            go9Var.d();
            this.W.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(ko9.e0(i2));
        go9Var.setOnClickListener(new kb(this, i2, (byte) 6));
        this.U.add(go9Var);
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        go9 go9Var = new go9(i, this.b, getContext());
        go9Var.c(jwb.Nl);
        if (z) {
            go9Var.d();
            this.W.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(ko9.g0(i2));
        go9Var.setOnClickListener(new View.OnClickListener() { // from class: eq9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hq9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(go9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            go9 go9Var = (go9) obj;
            int intValue = ((Integer) go9Var.getTag()).intValue();
            go9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                go9Var.setEnabled(z5);
            }
        }
        go9 go9Var2 = this.P;
        go9Var2.setSelected(z);
        go9 go9Var3 = this.R;
        go9Var3.setSelected(z2);
        go9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        go9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            go9 go9Var = (go9) obj;
            boolean z = i == ((Integer) go9Var.getTag()).intValue();
            go9Var.setSelected(z);
            if (!z || i2 == 0) {
                go9Var.a();
            } else {
                go9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        ca9 ca9Var = this.J;
        if (z2) {
            ca9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r63.h).start();
        } else {
            ca9Var.animate().cancel();
            ca9Var.setScaleX(f);
            ca9Var.setScaleY(f);
        }
        ca9Var.setColorFilter(new PorterDuffColorFilter(jwb.w0(z ? jwb.q7 : jwb.G6, this.b), PorterDuff.Mode.SRC_IN));
        z99 animatedDrawable = ca9Var.getAnimatedDrawable();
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
        ewb ewbVar = this.b;
        this.j0.add(Integer.valueOf(jwb.w0(i, ewbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? jwb.v(jwb.w0(i, ewbVar), jwb.w0(jwb.i6, ewbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        xwb xwbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : am.M(30.0f)).setDuration(420L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).withEndAction(new Runnable(this) { // from class: fq9
                public final /* synthetic */ hq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    hq9 hq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            xwbVar.setVisibility(0);
            xwbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : am.M(30.0f)).setDuration(420L).setInterpolator(r63Var).withEndAction(new Runnable(this) { // from class: fq9
                public final /* synthetic */ hq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    hq9 hq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(r63Var).withEndAction(new Runnable(this) { // from class: fq9
                public final /* synthetic */ hq9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    hq9 hq9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : am.M(30.0f));
        xwbVar.setVisibility(i == 1 ? 0 : 8);
        xwbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        xwbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        xwbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        xwbVar.setTranslationY(i == 1 ? 0.0f : am.M(30.0f));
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

    public i02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        n02 n02Var = z ? n02.d : n02.e;
        p02 p02Var = this.y;
        p02Var.j(n02Var, true);
        p02Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((go9) obj).setPremiumLocked(z);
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
        kk3 kk3Var = this.G;
        if (kk3Var.isEnabled() == z) {
            return;
        }
        kk3Var.setEnabled(z);
        zr8.s(kk3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // bwb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        ewb ewbVar = this.b;
        try {
            int w0 = jwb.w0(jwb.d6, ewbVar);
            if (!this.m0 || w0 != this.l0) {
                this.m0 = true;
                this.l0 = w0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{w0, jwb.r1(0.0f, w0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{jwb.r1(0.0f, w0), w0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int w02 = jwb.w0(((Integer) this.i0.get(i)).intValue(), ewbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = jwb.v(w02, jwb.w0(jwb.i6, ewbVar));
                    if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                        jwb.H1(drawable, w02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        jwb.H1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(w02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (w02 != ((Integer) arrayList3.get(i)).intValue()) {
                    jwb.C1(w02, drawable);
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
            ca9 ca9Var = this.J;
            if (ca9Var != null) {
                int w03 = jwb.w0(this.d0 ? jwb.q7 : jwb.G6, ewbVar);
                if (this.o0 && w03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = w03;
                ca9Var.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
