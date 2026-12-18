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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class py9 extends FrameLayout implements c6c {
    public final LinearLayout H;
    public final ImageView I;
    public final ln3 J;
    public final y6c K;
    public final FrameLayout L;
    public final ei9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final pw9 S;
    public final pw9 T;
    public final pw9 U;
    public final pw9 V;
    public final pw9 W;
    public final pa2 a;
    public final ArrayList a0;
    public final f6c b;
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
    public final r12 y;

    public py9(Context context, final pa2 pa2Var) {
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
        this.a = pa2Var;
        f6c f6cVar = pa2Var.a.c;
        this.b = f6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = j6c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{j6c.u0(i, f6cVar), j6c.p1(0.0f, j6c.u0(i, f6cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, zdf.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{j6c.p1(0.0f, j6c.u0(i, f6cVar)), j6c.u0(i, f6cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, zdf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, zdf.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = j6c.Hl;
        int u0 = j6c.u0(i2, f6cVar);
        int u02 = j6c.u0(i2, f6cVar);
        int i3 = j6c.c6;
        Drawable W = j6c.W(u0, j6c.s(u02, j6c.u0(i3, f6cVar)), cm.M(22.0f), cm.M(22.0f));
        f(imageView, i2, W);
        imageView.setBackground(new sw9(W));
        int i4 = j6c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i4, f6cVar, mode);
        nkf.a(imageView);
        imageView.setContentDescription(on6.M0(2131754874, null));
        imageView.setOnClickListener(new p20(pa2Var, (byte) 15));
        frameLayout.addView(imageView, zdf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable Y = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(linearLayout, i2, Y);
        linearLayout.setBackground(new sw9(Y));
        frameLayout.addView(linearLayout, zdf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M = m7c.M(i3);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M, f6cVar);
        m7c.s(imageView2, i4, f6cVar, mode);
        nkf.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                pa2 pa2Var2 = pa2Var;
                switch (b2) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, zdf.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        w2a c02 = j6c.c0(j6c.u0(i3, f6cVar), 1, -1);
        i7c M2 = m7c.M(i3);
        imageView3.setBackground(c02);
        m7c.j(imageView3, c02, null, M2, f6cVar);
        m7c.s(imageView3, i4, f6cVar, mode);
        nkf.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, zdf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, zdf.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, zdf.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout3.addView(linearLayout2, zdf.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, i4, f6cVar, mode);
        Drawable W2 = j6c.W(j6c.u0(i2, f6cVar), j6c.s(j6c.u0(i2, f6cVar), j6c.u0(i3, f6cVar)), cm.M(22.0f), cm.M(22.0f));
        f(imageView4, i2, W2);
        imageView4.setBackground(new sw9(W2));
        linearLayout2.addView(imageView4, zdf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        nkf.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable Y2 = j6c.Y(cm.M(22.0f), j6c.u0(i, f6cVar));
        f(frameLayout5, i, Y2);
        frameLayout5.setBackground(new sw9(Y2));
        frameLayout4.addView(frameLayout5, zdf.e(-2, 44, 81));
        jg4 jg4Var = new jg4(context, (byte) 2);
        jg4Var.setClipToOutline(true);
        jg4Var.setOutlineProvider(new tj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        jg4Var.addView(linearLayout3);
        frameLayout5.addView(jg4Var, zdf.c(-1.0f, -1));
        r12 r12Var = new r12(context, 24);
        this.y = r12Var;
        r12Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        m7c.s(r12Var, i4, f6cVar, mode);
        w2a W3 = j6c.W(j6c.u0(i, f6cVar), j6c.u0(i3, f6cVar), cm.M(20.0f), cm.M(20.0f));
        i7c M3 = m7c.M(i);
        i7c M4 = m7c.M(i3);
        r12Var.setBackground(W3);
        m7c.j(r12Var, W3, M3, M4, f6cVar);
        r12Var.j(p12.e, false);
        linearLayout3.addView(r12Var, zdf.r(38, 38, 16));
        nkf.a(r12Var);
        r12Var.setContentDescription("Emoji");
        final byte b4 = 10;
        r12Var.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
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
        m7c.s(imageView5, i4, f6cVar, mode);
        w2a W4 = j6c.W(j6c.u0(i, f6cVar), j6c.u0(i3, f6cVar), cm.M(20.0f), cm.M(20.0f));
        i7c M5 = m7c.M(i);
        i7c M6 = m7c.M(i3);
        imageView5.setBackground(W4);
        m7c.j(imageView5, W4, M5, M6, f6cVar);
        linearLayout3.addView(imageView5, zdf.t(38, 38, 16, 2, 0, 0, 0));
        nkf.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, zdf.l(1.0f, 0, 44));
        y6c y6cVar = new y6c((byte) 14, context, this);
        this.K = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setClipToPadding(false);
        y6cVar.setClipChildren(false);
        y6cVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout2.addView(y6cVar, zdf.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout2.addView(frameLayout6, zdf.e(80, 60, 81));
        ei9 ei9Var = new ei9(context);
        this.M = ei9Var;
        ei9Var.f(R.raw.group_pip_delete_icon, cm.M(16.0f), cm.M(16.0f), null);
        bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        ei9Var.setScaleType(scaleType);
        ei9Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(i4, f6cVar), mode));
        Drawable Y3 = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(ei9Var, i2, Y3);
        ei9Var.setBackground(new sw9(Y3));
        frameLayout6.addView(ei9Var, zdf.e(-1, -1, v18.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable Y4 = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(frameLayout7, i2, Y4);
        frameLayout7.setBackground(new sw9(Y4));
        y6cVar.addView(frameLayout7, zdf.c(44.0f, -2));
        oy9 oy9Var = new oy9(this, context, (byte) 0);
        oy9Var.setHorizontalScrollBarEnabled(false);
        oy9Var.setClipToOutline(true);
        oy9Var.setOutlineProvider(new tj((byte) 14));
        frameLayout7.addView(oy9Var, zdf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        oy9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        pw9 pw9Var = new pw9(R.drawable.iv_quote, f6cVar, context);
        this.W = pw9Var;
        pw9Var.c(i2);
        pw9Var.setContentDescription(on6.M0(2131746046, null));
        final byte b6 = 0;
        pw9Var.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(pw9Var, zdf.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        pw9 pw9Var2 = new pw9(R.drawable.iv_button, f6cVar, context);
        this.T = pw9Var2;
        pw9Var2.c(i2);
        pw9Var2.setContentDescription(on6.M0(2131745614, null));
        final byte b7 = 1;
        pw9Var2.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(pw9Var2, zdf.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        Drawable Y5 = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(linearLayout5, i2, Y5);
        linearLayout5.setBackground(new sw9(Y5));
        y6cVar.addView(linearLayout5, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var3 = new pw9(R.drawable.media_link_24, f6cVar, context);
        this.S = pw9Var3;
        pw9Var3.c(i2);
        pw9Var3.setContentDescription(on6.M0(2131751703, null));
        final byte b8 = 2;
        pw9Var3.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(pw9Var3, zdf.r(38, 38, 16));
        pw9 pw9Var4 = new pw9(R.drawable.msg_calendar2, f6cVar, context);
        this.U = pw9Var4;
        pw9Var4.c(i2);
        pw9Var4.setContentDescription(on6.M0(2131754857, null));
        final byte b9 = 3;
        pw9Var4.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(pw9Var4, zdf.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        Drawable Y6 = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(linearLayout6, i2, Y6);
        linearLayout6.setBackground(new sw9(Y6));
        y6cVar.addView(linearLayout6, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var5 = new pw9(R.drawable.iv_math, f6cVar, context);
        this.V = pw9Var5;
        pw9Var5.c(i2);
        pw9Var5.d();
        arrayList.add(pw9Var5);
        pw9Var5.setContentDescription(on6.M0(2131754859, null));
        final byte b10 = 4;
        pw9Var5.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(pw9Var5, zdf.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        Drawable Y7 = j6c.Y(cm.M(22.0f), j6c.u0(i2, f6cVar));
        f(linearLayout7, i2, Y7);
        linearLayout7.setBackground(new sw9(Y7));
        y6cVar.addView(linearLayout7, 0, zdf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        pw9 pw9Var6 = new pw9(R.drawable.input_ai, f6cVar, context);
        pw9Var6.setImageDrawable(new sc(context));
        pw9Var6.c(i2);
        pw9Var6.setContentDescription(on6.M0(2131755003, null));
        final byte b11 = 5;
        pw9Var6.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(pw9Var6, zdf.r(38, 38, 16));
        ln3 ln3Var = new ln3(this, context, f6cVar);
        this.J = ln3Var;
        int i5 = j6c.Je;
        Drawable Y8 = j6c.Y(cm.M(22.0f), j6c.u0(i5, f6cVar));
        f(ln3Var, i5, Y8);
        ln3Var.setBackground(new sw9(Y8));
        nkf.a(ln3Var);
        linearLayout2.addView(ln3Var, zdf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ln3Var.setContentDescription("Send");
        final byte b12 = 6;
        ln3Var.setOnClickListener(new View.OnClickListener() { // from class: ly9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                pa2 pa2Var2 = pa2Var;
                switch (b22) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        break;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        break;
                    case 2:
                        pa2Var2.a.N.h4();
                        break;
                    case 3:
                        pa2Var2.a.N.e4();
                        break;
                    case 4:
                        pa2Var2.a.N.i4();
                        break;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        break;
                    case 10:
                        pa2Var2.a.q0();
                        break;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        break;
                }
            }
        });
        ln3Var.setOnLongClickListener(new au(pa2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.H;
        pw9 pw9Var = new pw9(i, this.b, linearLayout.getContext());
        pw9Var.c(j6c.X5);
        if (z) {
            pw9Var.d();
            this.c0.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(tw9.k0(i2));
        pw9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(pw9Var);
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        pw9 pw9Var = new pw9(i, this.b, getContext());
        pw9Var.c(j6c.Hl);
        if (z) {
            pw9Var.d();
            this.c0.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(tw9.m0(i2));
        pw9Var.setOnClickListener(new View.OnClickListener() { // from class: my9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                py9.this.a.a.N.f4(i2);
            }
        });
        this.b0.add(pw9Var);
        LinearLayout linearLayout = this.N;
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pw9 pw9Var = (pw9) obj;
            int intValue = ((Integer) pw9Var.getTag()).intValue();
            pw9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                pw9Var.setEnabled(z5);
            }
        }
        pw9 pw9Var2 = this.S;
        pw9Var2.setSelected(z);
        pw9 pw9Var3 = this.U;
        pw9Var3.setSelected(z2);
        pw9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        pw9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            pw9 pw9Var = (pw9) obj;
            boolean z = i == ((Integer) pw9Var.getTag()).intValue();
            pw9Var.setSelected(z);
            if (!z || i2 == 0) {
                pw9Var.a();
            } else {
                pw9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.g0 == z && z2) {
            return;
        }
        this.g0 = z;
        float f = z ? 1.15f : 1.0f;
        ei9 ei9Var = this.M;
        if (z2) {
            ei9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i83.h).start();
        } else {
            ei9Var.animate().cancel();
            ei9Var.setScaleX(f);
            ei9Var.setScaleY(f);
        }
        ei9Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(z ? j6c.k7 : j6c.A6, this.b), PorterDuff.Mode.SRC_IN));
        bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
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
        f6c f6cVar = this.b;
        this.m0.add(Integer.valueOf(j6c.u0(i, f6cVar)));
        this.n0.add(Integer.valueOf(drawable instanceof RippleDrawable ? j6c.s(j6c.u0(i, f6cVar), j6c.u0(j6c.c6, f6cVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        y6c y6cVar = this.K;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : cm.M(30.0f)).setDuration(420L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: ny9
                public final /* synthetic */ py9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    py9 py9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            y6cVar.setVisibility(0);
            y6cVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : cm.M(30.0f)).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: ny9
                public final /* synthetic */ py9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    py9 py9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: ny9
                public final /* synthetic */ py9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    py9 py9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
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
        linearLayout.setTranslationY(i == 0 ? 0.0f : cm.M(30.0f));
        y6cVar.setVisibility(i == 1 ? 0 : 8);
        y6cVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        y6cVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        y6cVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        y6cVar.setTranslationY(i == 1 ? 0.0f : cm.M(30.0f));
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

    public j12 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        p12 p12Var = z ? p12.d : p12.e;
        r12 r12Var = this.y;
        r12Var.j(p12Var, true);
        r12Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pw9) obj).setPremiumLocked(z);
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
        ln3 ln3Var = this.J;
        if (ln3Var.isEnabled() == z) {
            return;
        }
        ln3Var.setEnabled(z);
        wz8.t(ln3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // c6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.k0;
        f6c f6cVar = this.b;
        try {
            int u0 = j6c.u0(j6c.X5, f6cVar);
            if (!this.p0 || u0 != this.o0) {
                this.p0 = true;
                this.o0 = u0;
                GradientDrawable gradientDrawable = this.h0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{u0, j6c.p1(0.0f, u0)});
                }
                GradientDrawable gradientDrawable2 = this.i0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{j6c.p1(0.0f, u0), u0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int u02 = j6c.u0(((Integer) this.l0.get(i)).intValue(), f6cVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.m0;
                if (z2) {
                    int s = j6c.s(u02, j6c.u0(j6c.c6, f6cVar));
                    if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                        j6c.F1(drawable, u02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(s));
                        j6c.F1(drawable, s, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(u02));
                    if (!z && (view = (View) this.j0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (u02 != ((Integer) arrayList3.get(i)).intValue()) {
                    j6c.A1(u02, drawable);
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
            ei9 ei9Var = this.M;
            if (ei9Var != null) {
                int u03 = j6c.u0(this.g0 ? j6c.k7 : j6c.A6, f6cVar);
                if (this.r0 && u03 == this.q0) {
                    return;
                }
                this.r0 = true;
                this.q0 = u03;
                ei9Var.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
