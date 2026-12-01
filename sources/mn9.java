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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class mn9 extends FrameLayout implements vsb {
    public final LinearLayout E;
    public final ImageView F;
    public final ij3 G;
    public final qtb H;
    public final FrameLayout I;
    public final u69 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final ml9 P;
    public final ml9 Q;
    public final ml9 R;
    public final ml9 S;
    public final ml9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final s82 a;
    public boolean a0;
    public final ysb b;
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

    public mn9(Context context, final s82 s82Var) {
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
        ysb ysbVar = s82Var.a.c;
        this.b = ysbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i = ctb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ctb.v0(i, ysbVar), ctb.p1(0.0f, ctb.v0(i, ysbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, uxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ctb.p1(0.0f, ctb.v0(i, ysbVar)), ctb.v0(i, ysbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, uxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, uxe.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i2 = ctb.Pl;
        int v0 = ctb.v0(i2, ysbVar);
        int v02 = ctb.v0(i2, ysbVar);
        int i3 = ctb.i6;
        Drawable Z = ctb.Z(v0, ctb.v(v02, ctb.v0(i3, ysbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView, i2, Z);
        imageView.setBackground(new pl9(Z));
        int i4 = ctb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView, i4, ysbVar, mode);
        f4f.a(imageView);
        imageView.setContentDescription(ve6.M0(2131754874, null));
        imageView.setOnClickListener(new i10(s82Var, (byte) 14));
        frameLayout.addView(imageView, uxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        Drawable b0 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(linearLayout, i2, b0);
        linearLayout.setBackground(new pl9(b0));
        frameLayout.addView(linearLayout, uxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(R.drawable.iv_undo);
        imageView2.setScaleType(scaleType);
        rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 1, -1);
        wtb M = aub.M(i3);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M, ysbVar);
        aub.s(imageView2, i4, ysbVar, mode);
        f4f.a(imageView2);
        imageView2.setContentDescription("Undo");
        final byte b = 7;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout.addView(imageView2, uxe.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(R.drawable.iv_redo);
        imageView3.setScaleType(scaleType);
        rf0 f02 = ctb.f0(ctb.v0(i3, ysbVar), 1, -1);
        wtb M2 = aub.M(i3);
        imageView3.setBackground(f02);
        aub.j(imageView3, f02, null, M2, ysbVar);
        aub.s(imageView3, i4, ysbVar, mode);
        f4f.a(imageView3);
        imageView3.setContentDescription("Redo");
        final byte b2 = 8;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout.addView(imageView3, uxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, uxe.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, uxe.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout3.addView(linearLayout2, uxe.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new gc(context));
        imageView4.setScaleType(scaleType);
        aub.s(imageView4, i4, ysbVar, mode);
        Drawable Z2 = ctb.Z(ctb.v0(i2, ysbVar), ctb.v(ctb.v0(i2, ysbVar), ctb.v0(i3, ysbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView4, i2, Z2);
        imageView4.setBackground(new pl9(Z2));
        linearLayout2.addView(imageView4, uxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        f4f.a(imageView4);
        imageView4.setContentDescription("AI");
        final byte b3 = 9;
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        Drawable b02 = ctb.b0(gl.M(22.0f), ctb.v0(i, ysbVar));
        f(frameLayout5, i, b02);
        frameLayout5.setBackground(new pl9(b02));
        frameLayout4.addView(frameLayout5, uxe.e(-2, 44, 81));
        gb4 gb4Var = new gb4(context, (byte) 2);
        gb4Var.setClipToOutline(true);
        gb4Var.setOutlineProvider(new xi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        gb4Var.addView(linearLayout3);
        frameLayout5.addView(gb4Var, uxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.y = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        aub.s(wz1Var, i4, ysbVar, mode);
        rf0 Z3 = ctb.Z(ctb.v0(i, ysbVar), ctb.v0(i3, ysbVar), gl.M(20.0f), gl.M(20.0f));
        wtb M3 = aub.M(i);
        wtb M4 = aub.M(i3);
        wz1Var.setBackground(Z3);
        aub.j(wz1Var, Z3, M3, M4, ysbVar);
        wz1Var.j(uz1.e, false);
        linearLayout3.addView(wz1Var, uxe.r(38, 38, 16));
        f4f.a(wz1Var);
        wz1Var.setContentDescription("Emoji");
        final byte b4 = 10;
        wz1Var.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        aub.s(imageView5, i4, ysbVar, mode);
        rf0 Z4 = ctb.Z(ctb.v0(i, ysbVar), ctb.v0(i3, ysbVar), gl.M(20.0f), gl.M(20.0f));
        wtb M5 = aub.M(i);
        wtb M6 = aub.M(i3);
        imageView5.setBackground(Z4);
        aub.j(imageView5, Z4, M5, M6, ysbVar);
        linearLayout3.addView(imageView5, uxe.t(38, 38, 16, 2, 0, 0, 0));
        f4f.a(imageView5);
        imageView5.setContentDescription("Attach");
        final byte b5 = 11;
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout2.addView(frameLayout4, uxe.l(1.0f, 0, 44));
        qtb qtbVar = new qtb((byte) 14, context, this);
        this.H = qtbVar;
        qtbVar.setOrientation(0);
        qtbVar.setClipToPadding(false);
        qtbVar.setClipChildren(false);
        qtbVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(qtbVar, uxe.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(frameLayout6, uxe.e(80, 60, 81));
        u69 u69Var = new u69(context);
        this.J = u69Var;
        u69Var.f(R.raw.group_pip_delete_icon, gl.M(16.0f), gl.M(16.0f), null);
        r69 animatedDrawable = u69Var.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        u69Var.setScaleType(scaleType);
        u69Var.setColorFilter(new PorterDuffColorFilter(ctb.v0(i4, ysbVar), mode));
        Drawable b03 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(u69Var, i2, b03);
        u69Var.setBackground(new pl9(b03));
        frameLayout6.addView(u69Var, uxe.e(-1, -1, nr7.D1));
        FrameLayout frameLayout7 = new FrameLayout(context);
        Drawable b04 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(frameLayout7, i2, b04);
        frameLayout7.setBackground(new pl9(b04));
        qtbVar.addView(frameLayout7, uxe.c(44.0f, -2));
        ln9 ln9Var = new ln9(this, context, (byte) 0);
        ln9Var.setHorizontalScrollBarEnabled(false);
        ln9Var.setClipToOutline(true);
        ln9Var.setOutlineProvider(new xi((byte) 16));
        frameLayout7.addView(ln9Var, uxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ln9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(R.drawable.formatting_bold, 1, false);
        b(R.drawable.formatting_italic, 2, false);
        b(R.drawable.formatting_underline, 16, false);
        b(R.drawable.formatting_strikethrough, 8, false);
        b(R.drawable.formatting_spoiler, 256, false);
        b(R.drawable.iv_code, 4, false);
        b(R.drawable.iv_sub, TLObject.FLAG_14, true);
        b(R.drawable.iv_super, 32768, true);
        ml9 ml9Var = new ml9(R.drawable.iv_quote, ysbVar, context);
        this.T = ml9Var;
        ml9Var.c(i2);
        ml9Var.setContentDescription(ve6.M0(2131746159, null));
        final byte b6 = 0;
        ml9Var.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout4.addView(ml9Var, uxe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        ml9 ml9Var2 = new ml9(R.drawable.iv_button, ysbVar, context);
        this.Q = ml9Var2;
        ml9Var2.c(i2);
        ml9Var2.setContentDescription(ve6.M0(2131745730, null));
        final byte b7 = 1;
        ml9Var2.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout4.addView(ml9Var2, uxe.t(38, 38, 16, linearLayout4.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b05 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(linearLayout5, i2, b05);
        linearLayout5.setBackground(new pl9(b05));
        qtbVar.addView(linearLayout5, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var3 = new ml9(R.drawable.media_link_24, ysbVar, context);
        this.P = ml9Var3;
        ml9Var3.c(i2);
        ml9Var3.setContentDescription(ve6.M0(2131751701, null));
        final byte b8 = 2;
        ml9Var3.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout5.addView(ml9Var3, uxe.r(38, 38, 16));
        ml9 ml9Var4 = new ml9(R.drawable.msg_calendar2, ysbVar, context);
        this.R = ml9Var4;
        ml9Var4.c(i2);
        ml9Var4.setContentDescription(ve6.M0(2131754857, null));
        final byte b9 = 3;
        ml9Var4.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout5.addView(ml9Var4, uxe.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b06 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(linearLayout6, i2, b06);
        linearLayout6.setBackground(new pl9(b06));
        qtbVar.addView(linearLayout6, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var5 = new ml9(R.drawable.iv_math, ysbVar, context);
        this.S = ml9Var5;
        ml9Var5.c(i2);
        ml9Var5.d();
        arrayList.add(ml9Var5);
        ml9Var5.setContentDescription(ve6.M0(2131754859, null));
        final byte b10 = 4;
        ml9Var5.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout6.addView(ml9Var5, uxe.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        Drawable b07 = ctb.b0(gl.M(22.0f), ctb.v0(i2, ysbVar));
        f(linearLayout7, i2, b07);
        linearLayout7.setBackground(new pl9(b07));
        qtbVar.addView(linearLayout7, 0, uxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        ml9 ml9Var6 = new ml9(R.drawable.input_ai, ysbVar, context);
        ml9Var6.setImageDrawable(new gc(context));
        ml9Var6.c(i2);
        ml9Var6.setContentDescription(ve6.M0(2131755003, null));
        final byte b11 = 5;
        ml9Var6.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        linearLayout7.addView(ml9Var6, uxe.r(38, 38, 16));
        ij3 ij3Var = new ij3(this, context, ysbVar);
        this.G = ij3Var;
        int i5 = ctb.Pe;
        Drawable b08 = ctb.b0(gl.M(22.0f), ctb.v0(i5, ysbVar));
        f(ij3Var, i5, b08);
        ij3Var.setBackground(new pl9(b08));
        f4f.a(ij3Var);
        linearLayout2.addView(ij3Var, uxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ij3Var.setContentDescription("Send");
        final byte b12 = 6;
        ij3Var.setOnClickListener(new View.OnClickListener() { // from class: in9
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
                        ym9 i22 = w82Var2.K.i2();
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
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            break;
                        }
                        break;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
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
        ml9 ml9Var = new ml9(i, this.b, linearLayout.getContext());
        ml9Var.c(ctb.d6);
        if (z) {
            ml9Var.d();
            this.W.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(ql9.c0(i2));
        ml9Var.setOnClickListener(new hb(this, i2, (byte) 6));
        this.U.add(ml9Var);
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        ml9 ml9Var = new ml9(i, this.b, getContext());
        ml9Var.c(ctb.Pl);
        if (z) {
            ml9Var.d();
            this.W.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(ql9.e0(i2));
        ml9Var.setOnClickListener(new View.OnClickListener() { // from class: jn9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mn9.this.a.a.K.e4(i2);
            }
        });
        this.V.add(ml9Var);
        LinearLayout linearLayout = this.K;
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ml9 ml9Var = (ml9) obj;
            int intValue = ((Integer) ml9Var.getTag()).intValue();
            ml9Var.setSelected((i & intValue) != 0);
            if (intValue == 1 || intValue == 2) {
                ml9Var.setEnabled(z5);
            }
        }
        ml9 ml9Var2 = this.P;
        ml9Var2.setSelected(z);
        ml9 ml9Var3 = this.R;
        ml9Var3.setSelected(z2);
        ml9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        ml9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ml9 ml9Var = (ml9) obj;
            boolean z = i == ((Integer) ml9Var.getTag()).intValue();
            ml9Var.setSelected(z);
            if (!z || i2 == 0) {
                ml9Var.a();
            } else {
                ml9Var.e(i2);
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.d0 == z && z2) {
            return;
        }
        this.d0 = z;
        float f = z ? 1.15f : 1.0f;
        u69 u69Var = this.J;
        if (z2) {
            u69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
        } else {
            u69Var.animate().cancel();
            u69Var.setScaleX(f);
            u69Var.setScaleY(f);
        }
        u69Var.setColorFilter(new PorterDuffColorFilter(ctb.v0(z ? ctb.q7 : ctb.G6, this.b), PorterDuff.Mode.SRC_IN));
        r69 animatedDrawable = u69Var.getAnimatedDrawable();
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
        ysb ysbVar = this.b;
        this.j0.add(Integer.valueOf(ctb.v0(i, ysbVar)));
        this.k0.add(Integer.valueOf(drawable instanceof RippleDrawable ? ctb.v(ctb.v0(i, ysbVar), ctb.v0(ctb.i6, ysbVar)) : 0));
    }

    public final void g(int i, boolean z) {
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        LinearLayout linearLayout = this.x;
        final byte b = 2;
        qtb qtbVar = this.H;
        final byte b2 = 1;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(i == 0 ? 1.0f : 0.0f).scaleX(i == 0 ? 1.0f : 0.8f).scaleY(i == 0 ? 1.0f : 0.8f).translationY(i == 0 ? 0.0f : gl.M(30.0f)).setDuration(420L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: kn9
                public final /* synthetic */ mn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = r2;
                    mn9 mn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            qtbVar.setVisibility(0);
            qtbVar.animate().alpha(i == 1 ? 1.0f : 0.0f).scaleX(i == 1 ? 1.0f : 0.8f).scaleY(i == 1 ? 1.0f : 0.8f).translationY(i == 1 ? 0.0f : gl.M(30.0f)).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: kn9
                public final /* synthetic */ mn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    mn9 mn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            frameLayout.animate().alpha(i == 2 ? 1.0f : 0.0f).scaleX(i == 2 ? 1.0f : 0.8f).scaleY(i == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: kn9
                public final /* synthetic */ mn9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    mn9 mn9Var = this.b;
                    switch (b3) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                break;
                            }
                            break;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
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
        qtbVar.setVisibility(i == 1 ? 0 : 8);
        qtbVar.setAlpha(i == 1 ? 1.0f : 0.0f);
        qtbVar.setScaleX(i == 1 ? 1.0f : 0.8f);
        qtbVar.setScaleY(i == 1 ? 1.0f : 0.8f);
        qtbVar.setTranslationY(i == 1 ? 0.0f : gl.M(30.0f));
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
            ((ml9) obj).setPremiumLocked(z);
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
        yo8.s(ij3Var.animate(), z ? 1.0f : 0.5f, 150L);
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
    @Override // vsb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateColors() {
        boolean z;
        View view;
        ArrayList arrayList = this.k0;
        ArrayList arrayList2 = this.h0;
        ysb ysbVar = this.b;
        try {
            int v0 = ctb.v0(ctb.d6, ysbVar);
            if (!this.m0 || v0 != this.l0) {
                this.m0 = true;
                this.l0 = v0;
                GradientDrawable gradientDrawable = this.e0;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(new int[]{v0, ctb.p1(0.0f, v0)});
                }
                GradientDrawable gradientDrawable2 = this.f0;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColors(new int[]{ctb.p1(0.0f, v0), v0});
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                Drawable drawable = (Drawable) arrayList2.get(i);
                int v02 = ctb.v0(((Integer) this.i0.get(i)).intValue(), ysbVar);
                boolean z2 = drawable instanceof RippleDrawable;
                ArrayList arrayList3 = this.j0;
                if (z2) {
                    int v = ctb.v(v02, ctb.v0(ctb.i6, ysbVar));
                    if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                        ctb.F1(drawable, v02, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (v != ((Integer) arrayList.get(i)).intValue()) {
                        arrayList.set(i, Integer.valueOf(v));
                        ctb.F1(drawable, v, true);
                        z = true;
                    }
                    arrayList3.set(i, Integer.valueOf(v02));
                    if (!z && (view = (View) this.g0.get(i)) != null) {
                        view.invalidate();
                    }
                } else if (v02 != ((Integer) arrayList3.get(i)).intValue()) {
                    ctb.A1(v02, drawable);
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
            u69 u69Var = this.J;
            if (u69Var != null) {
                int v03 = ctb.v0(this.d0 ? ctb.q7 : ctb.G6, ysbVar);
                if (this.o0 && v03 == this.n0) {
                    return;
                }
                this.o0 = true;
                this.n0 = v03;
                u69Var.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
