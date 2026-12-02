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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class nn9 extends FrameLayout implements xsb {
    public final LinearLayout E;
    public final ImageView F;
    public final ij3 G;
    public final stb H;
    public final FrameLayout I;
    public final w69 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final nl9 P;
    public final nl9 Q;
    public final nl9 R;
    public final nl9 S;
    public final nl9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final s82 a;
    public boolean a0;
    public final atb b;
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
    public final wz1 y;

    public nn9(Context context, final s82 s82Var) {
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
        this.a = s82Var;
        atb atbVar = s82Var.a.c;
        this.b = atbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = etb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{etb.v0(i, atbVar), etb.p1(0.0f, etb.v0(i, atbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, vxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{etb.p1(0.0f, etb.v0(i, atbVar)), etb.v0(i, atbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, vxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, vxe.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = etb.Pl;
        int v0 = etb.v0(i2, atbVar);
        int v02 = etb.v0(i2, atbVar);
        int i3 = etb.i6;
        Drawable Z = etb.Z(v0, etb.v(v02, etb.v0(i3, atbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new ql9(Z));
        int i4 = etb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView, i4, atbVar, mode);
        g4f.a(imageView);
        imageView.setContentDescription(ue6.M0(2131754874, null));
        imageView.setOnClickListener(new i10(s82Var, (byte) 14));
        frameLayout.addView(imageView, vxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new ql9(b0));
        frameLayout.addView(linearLayout, vxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, -1);
        ytb M = cub.M(i3);
        imageView2.setBackground(f0);
        cub.j(imageView2, f0, null, M, atbVar);
        cub.s(imageView2, i4, atbVar, mode);
        g4f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                s82 s82Var2 = s82Var;
                switch (b2) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView2, vxe.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        rf0 f02 = etb.f0(etb.v0(i3, atbVar), 1, -1);
        ytb M2 = cub.M(i3);
        imageView3.setBackground(f02);
        cub.j(imageView3, f02, null, M2, atbVar);
        cub.s(imageView3, i4, atbVar, mode);
        g4f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b2;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout.addView(imageView3, vxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, vxe.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, vxe.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout3.addView(linearLayout2, vxe.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new gc(context));
        imageView4.setScaleType(scaleType);
        cub.s(imageView4, i4, atbVar, mode);
        Drawable Z2 = etb.Z(etb.v0(i2, atbVar), etb.v(etb.v0(i2, atbVar), etb.v0(i3, atbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new ql9(Z2));
        linearLayout2.addView(imageView4, vxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        g4f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b3;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        Drawable b02 = etb.b0(gl.M(22.0f), etb.v0(i, atbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new ql9(b02));
        frameLayout4.addView(frameLayout5, vxe.e(-2, 44, 81));
        fb4 fb4Var = new fb4(context, (byte) 2);
        fb4Var.setClipToOutline(true);
        fb4Var.setOutlineProvider(new xi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        fb4Var.addView(linearLayout3);
        frameLayout5.addView(fb4Var, vxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.y = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        cub.s(wz1Var, i4, atbVar, mode);
        rf0 Z3 = etb.Z(etb.v0(i, atbVar), etb.v0(i3, atbVar), gl.M(20.0f), gl.M(20.0f));
        ytb M3 = cub.M(i);
        ytb M4 = cub.M(i3);
        wz1Var.setBackground(Z3);
        cub.j(wz1Var, Z3, M3, M4, atbVar);
        wz1Var.j(uz1.e, false);
        linearLayout3.addView(wz1Var, vxe.r(38, 38, 16));
        g4f.a(wz1Var);
        wz1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        wz1Var.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b4;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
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
        cub.s(imageView5, i4, atbVar, mode);
        rf0 Z4 = etb.Z(etb.v0(i, atbVar), etb.v0(i3, atbVar), gl.M(20.0f), gl.M(20.0f));
        ytb M5 = cub.M(i);
        ytb M6 = cub.M(i3);
        imageView5.setBackground(Z4);
        cub.j(imageView5, Z4, M5, M6, atbVar);
        linearLayout3.addView(imageView5, vxe.t(38, 38, 16, 2, 0, 0, 0));
        g4f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b5;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout2.addView(frameLayout4, vxe.l(1.0f, 0, 44));
        stb stbVar = new stb((byte) 14, context, this);
        this.H = stbVar;
        stbVar.setOrientation(0);
        stbVar.setClipToPadding(false);
        stbVar.setClipChildren(false);
        stbVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(stbVar, vxe.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(frameLayout6, vxe.e(80, 60, 81));
        w69 w69Var = new w69(context);
        this.J = w69Var;
        w69Var.f(R.raw.group_pip_delete_icon, gl.M(16.0f), gl.M(16.0f), null);
        t69 animatedDrawable = w69Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        w69Var.setScaleType(scaleType);
        w69Var.setColorFilter(new PorterDuffColorFilter(etb.v0(i4, atbVar), mode));
        Drawable b03 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(w69Var, i2, b03);
        w69Var.setBackground(new ql9(b03));
        frameLayout6.addView(w69Var, vxe.e(-1, -1, or7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new ql9(b04));
        stbVar.addView(frameLayout7, vxe.c(44.0f, -2));
        mn9 mn9Var = new mn9(this, context, (byte) 0);
        mn9Var.setHorizontalScrollBarEnabled(false);
        mn9Var.setClipToOutline(true);
        mn9Var.setOutlineProvider(new xi((byte) 16));
        frameLayout7.addView(mn9Var, vxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        mn9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        nl9 nl9Var = new nl9(R.drawable.iv_quote, atbVar, context);
        this.T = nl9Var;
        nl9Var.c(i2);
        nl9Var.setContentDescription(ue6.M0(2131746154, null));
        final byte b6 = 0;
        nl9Var.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b6;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(nl9Var, vxe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        nl9 nl9Var2 = new nl9(R.drawable.iv_button, atbVar, context);
        this.Q = nl9Var2;
        nl9Var2.c(i2);
        nl9Var2.setContentDescription(ue6.M0(2131745725, null));
        final byte b7 = 1;
        nl9Var2.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b7;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout4.addView(nl9Var2, vxe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b05 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new ql9(b05));
        stbVar.addView(linearLayout5, vxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        nl9 nl9Var3 = new nl9(R.drawable.media_link_24, atbVar, context);
        this.P = nl9Var3;
        nl9Var3.c(i2);
        nl9Var3.setContentDescription(ue6.M0(2131751701, null));
        final byte b8 = 2;
        nl9Var3.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b8;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(nl9Var3, vxe.r(38, 38, 16));
        nl9 nl9Var4 = new nl9(R.drawable.msg_calendar2, atbVar, context);
        this.R = nl9Var4;
        nl9Var4.c(i2);
        nl9Var4.setContentDescription(ue6.M0(2131754857, null));
        final byte b9 = 3;
        nl9Var4.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b9;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout5.addView(nl9Var4, vxe.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b06 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new ql9(b06));
        stbVar.addView(linearLayout6, vxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        nl9 nl9Var5 = new nl9(R.drawable.iv_math, atbVar, context);
        this.S = nl9Var5;
        nl9Var5.c(i2);
        nl9Var5.d();
        arrayList.add(nl9Var5);
        nl9Var5.setContentDescription(ue6.M0(2131754859, null));
        final byte b10 = 4;
        nl9Var5.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b10;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout6.addView(nl9Var5, vxe.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b07 = etb.b0(gl.M(22.0f), etb.v0(i2, atbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new ql9(b07));
        stbVar.addView(linearLayout7, 0, vxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        nl9 nl9Var6 = new nl9(R.drawable.input_ai, atbVar, context);
        nl9Var6.setImageDrawable(new gc(context));
        nl9Var6.c(i2);
        nl9Var6.setContentDescription(ue6.M0(2131755003, null));
        final byte b11 = 5;
        nl9Var6.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b11;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        linearLayout7.addView(nl9Var6, vxe.r(38, 38, 16));
        ij3 ij3Var = new ij3(this, context, atbVar);
        this.G = ij3Var;
        int i5 = etb.Pe;
        Drawable b08 = etb.b0(gl.M(22.0f), etb.v0(i5, atbVar));
        f(ij3Var, i5, b08);
        ij3Var.setBackground(new ql9(b08));
        g4f.a(ij3Var);
        linearLayout2.addView(ij3Var, vxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ij3Var.setContentDescription("Send");
        final byte b12 = 6;
        ij3Var.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b22 = b12;
                s82 s82Var2 = s82Var;
                switch (b22) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        break;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        break;
                    case 2:
                        s82Var2.a.K.g4();
                        break;
                    case 3:
                        s82Var2.a.K.d4();
                        break;
                    case 4:
                        s82Var2.a.K.h4();
                        break;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        zm9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        break;
                    case 7:
                        vl9 vl9Var = s82Var2.a.K.R3;
                        if (vl9Var != null) {
                            vl9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        vl9 vl9Var2 = s82Var2.a.K.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.i();
                            break;
                        }
                        break;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        break;
                    case 10:
                        s82Var2.a.q0();
                        break;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        break;
                }
            }
        });
        ij3Var.setOnLongClickListener(new xs(s82Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        LinearLayout linearLayout = this.E;
        nl9 nl9Var = new nl9(i, this.b, linearLayout.getContext());
        nl9Var.c(etb.d6);
        if (z) {
            nl9Var.d();
            this.W.add(nl9Var);
        }
        nl9Var.setTag(Integer.valueOf(i2));
        nl9Var.setContentDescription(rl9.d0(i2));
        nl9Var.setOnClickListener(new hb(this, i2, (byte) 6));
        this.U.add(nl9Var);
        linearLayout.addView(nl9Var, vxe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        nl9 nl9Var = new nl9(i, this.b, getContext());
        nl9Var.c(etb.Pl);
        if (z) {
            nl9Var.d();
            this.W.add(nl9Var);
        }
        nl9Var.setTag(Integer.valueOf(i2));
        nl9Var.setContentDescription(rl9.f0(i2));
        nl9Var.setOnClickListener(new View.OnClickListener() { // from class: kn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nn9.this.a.a.K.e4(i2);
            }
        });
        this.V.add(nl9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(nl9Var, vxe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            nl9 nl9Var = (nl9) obj;
            int intValue = ((Integer) nl9Var.getTag()).intValue();
            nl9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                nl9Var.setEnabled(z5);
            }
        }
        nl9 nl9Var2 = this.P;
        nl9Var2.setSelected(z);
        nl9 nl9Var3 = this.R;
        nl9Var3.setSelected(z2);
        nl9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        nl9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            nl9 nl9Var = (nl9) obj;
            boolean z = i == ((Integer) nl9Var.getTag()).intValue();
            nl9Var.setSelected(z);
            if (!z || i2 == 0) {
                nl9Var.a();
            } else {
                nl9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        w69 w69Var = this.J;
        if (z2) {
            w69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
        } else {
            w69Var.animate().cancel();
            w69Var.setScaleX(f);
            w69Var.setScaleY(f);
        }
        w69Var.setColorFilter(new PorterDuffColorFilter(etb.v0(z ? etb.q7 : etb.G6, this.b), PorterDuff.Mode.SRC_IN));
        t69 animatedDrawable = w69Var.getAnimatedDrawable();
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
        atb atbVar = this.b;
        this.j0.add(Integer.valueOf(etb.v0(i, atbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? etb.v(etb.v0(i, atbVar), etb.v0(etb.i6, atbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        stb stbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : gl.M(30.0f)).setDuration(420L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: ln9
                public final /* synthetic */ nn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    nn9 nn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (nn9Var.b0 != 0) {
                                nn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (nn9Var.b0 != 1) {
                                nn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (nn9Var.b0 != 2) {
                                nn9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            stbVar.setVisibility(0);
            stbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : gl.M(30.0f)).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: ln9
                public final /* synthetic */ nn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    nn9 nn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (nn9Var.b0 != 0) {
                                nn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (nn9Var.b0 != 1) {
                                nn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (nn9Var.b0 != 2) {
                                nn9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: ln9
                public final /* synthetic */ nn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    nn9 nn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (nn9Var.b0 != 0) {
                                nn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (nn9Var.b0 != 1) {
                                nn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (nn9Var.b0 != 2) {
                                nn9Var.I.setVisibility(8);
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
        stbVar.setVisibility(i == 1 ? 0 : 8);
        stbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        stbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        stbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        stbVar.setTranslationY(i == 1 ? 0.0f : gl.M(30.0f));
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

    public pz1 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        this.f.setVisibility(z ? 0 : 8);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        uz1 uz1Var = z ? uz1.d : uz1.e;
        wz1 wz1Var = this.y;
        wz1Var.j(uz1Var, true);
        wz1Var.setContentDescription(z ? "Keyboard" : "Emoji");
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nl9) obj).setPremiumLocked(z);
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
        ij3 ij3Var = this.G;
        if (ij3Var.isEnabled() == z) {
            return;
        }
        ij3Var.setEnabled(z);
        zo8.s(ij3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // xsb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        atb atbVar = this.b;
        try {
            int v0 = etb.v0(etb.d6, atbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, etb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{etb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = etb.v0(((Integer) this.i0.get(i)).intValue(), atbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = etb.v(v02, etb.v0(etb.i6, atbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        etb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        etb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    etb.A1(v02, drawable);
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
            w69 w69Var = this.J;
            if (w69Var != null) {
                int v03 = etb.v0(this.d0 ? etb.q7 : etb.G6, atbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                w69Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
