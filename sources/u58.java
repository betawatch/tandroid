// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class u58 extends qwa implements f48, f74, a48, owa, vlb {
    public int A0;
    public md9 A1;
    public float B0;
    public xc9 B1;
    public ValueAnimator C0;
    public float C1;
    public boolean D0;
    public boolean D1;
    public final x58 E0;
    public boolean E1;
    public final w64 F0;
    public cn0 F1;
    public final int G0;
    public final v10 G1;
    public BigInteger H0;
    public final olb H1;
    public TextView I0;
    public boolean I1;
    public TextView J0;
    public ObjectAnimator J1;
    public TextView K0;
    public boolean K1;
    public final g48 L0;
    public final td1 L1;
    public final c48 M0;
    public final iib M1;
    public final o48 N0;
    public final yl4 N1;
    public final ImageView O0;
    public final float[] O1;
    public final TextView P0;
    public j58 P1;
    public final TextView Q0;
    public boolean Q1;
    public final TextView R0;
    public boolean R1;
    public final Paint S0;
    public boolean S1;
    public final Paint T0;
    public final int[] T1;
    public float U0;
    public p54 U1;
    public boolean V0;
    public boolean V1;
    public pza W0;
    public boolean W1;
    public final e58 X0;
    public boolean X1;
    public final Paint Y0;
    public int Y1;
    public final Paint Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final s38 b0;
    public final pqb b1;
    public int b2;
    public final x38 c0;
    public boolean c1;
    public int c2;
    public final Bitmap d0;
    public pza d1;
    public boolean d2;
    public final kjc e0;
    public float e1;
    public final ur3 f0;
    public final Paint f1;
    public final nu6 g0;
    public final int g1;
    public boolean h0;
    public final gr5 h1;
    public kwa i0;
    public o8 i1;
    public boolean j0;
    public t58 j1;
    public h74 k0;
    public Rect k1;
    public boolean l0;
    public Runnable l1;
    public int m0;
    public Runnable m1;
    public boolean n0;
    public final ylb n1;
    public final boolean o0;
    public AnimatorSet o1;
    public final o58 p0;
    public final f58 p1;
    public final wb q0;
    public iib q1;
    public final d58 r0;
    public ArrayList r1;
    public final p58 s0;
    public int s1;
    public final FrameLayout t0;
    public int t1;
    public final q58 u0;
    public fp2 u1;
    public final d58 v0;
    public final boolean v1;
    public final FrameLayout w0;
    public final File w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final boolean y1;
    public int z0;
    public boolean z1;

    public u58(Context context, boolean z, File file, boolean z2, boolean z3, ylb ylbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, iib iibVar, int i3, int i4, nu6 nu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, olb olbVar) {
        super(context, activity);
        gr5 gr5Var;
        cn0 cn0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final dlb dlbVar = (dlb) this;
        w64 w64Var = new w64(dlbVar);
        this.F0 = w64Var;
        Paint paint = new Paint(1);
        this.S0 = paint;
        Paint paint2 = new Paint(1);
        this.T0 = paint2;
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.a1 = paint3;
        pqb pqbVar = new pqb(1.0f, 0.016773745f, -1);
        this.b1 = pqbVar;
        this.f1 = new Paint(1);
        yl4 yl4Var = new yl4((Object) dlbVar, (byte) 22);
        this.N1 = yl4Var;
        this.O1 = new float[2];
        this.R1 = false;
        this.T1 = new int[2];
        new jd7(dlbVar, (byte) 4);
        setDelegate(this);
        this.F1 = cn0Var;
        this.G1 = v10Var;
        this.v1 = z;
        this.w1 = file;
        this.x1 = z2;
        this.y1 = z3;
        this.n1 = ylbVar;
        this.s1 = i3;
        this.t1 = i4;
        this.H1 = olbVar;
        this.g1 = i;
        if (z2 && !z3 && iibVar != null && iibVar.L != null && !iibVar.v()) {
            this.M1 = iibVar;
            File file2 = iibVar.L;
            td1 td1Var = (file2 != null && file2.exists() && DictationAsr.K(i)) ? new td1(file2, yl4Var) : null;
            this.L1 = td1Var;
            if (td1Var != null) {
                td1Var.d = new t48(dlbVar, (byte) 0);
            }
        }
        gr5 gr5Var2 = new gr5(s83Var);
        this.h1 = gr5Var2;
        this.g0 = nu6Var;
        this.o0 = context instanceof BubbleActivity;
        tf8 e = tf8.e(i);
        e.i(0, true);
        pqbVar.a = e.c();
        pqbVar.c = e.i;
        ur3 ur3Var = new ur3("Paint", true);
        this.f0 = ur3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        kjc kjcVar = new kjc();
        this.e0 = kjcVar;
        kjcVar.a = new ws6(dlbVar, (byte) 25);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        e68 e68Var = new e68(getPaintingSize(), null, i2, cn0Var);
        if (iibVar == null || !iibVar.u) {
            gr5Var = gr5Var2;
            cn0Var2 = cn0Var;
        } else {
            gr5Var = gr5Var2;
            cn0Var2 = null;
        }
        o58 o58Var = new o58(dlbVar, context, e68Var, bitmap, bitmap2, cn0Var2);
        this.p0 = o58Var;
        o58Var.setDelegate(new pd3(dlbVar, (byte) 25));
        o58Var.setUndoStore(kjcVar);
        o58Var.setQueue(ur3Var);
        o58Var.setVisibility(4);
        byte b = 24;
        wb wbVar = new wb(b, context, dlbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        p58 p58Var = new p58(dlbVar, context, new xl4(dlbVar, b));
        this.s0 = p58Var;
        this.q1 = iibVar;
        this.r1 = arrayList;
        if (this.s1 > 0 && this.t1 > 0) {
            B0();
        }
        p58Var.setVisibility(4);
        this.r0 = new d58(dlbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.t0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, l3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(gyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: u48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                dlb dlbVar2 = dlbVar;
                switch (b3) {
                    case 0:
                        if (!dlbVar2.c1) {
                            if (!dlbVar2.V1) {
                                if (!dlbVar2.l0) {
                                    Runnable runnable = dlbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    dlbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                dlbVar2.m0(true);
                                break;
                            }
                        } else {
                            dlbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            dlbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        break;
                    default:
                        dlbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, l3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(gyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131746909, null));
        linearLayout.addView(jo4.k(context, R.drawable.photo_zoomout), l3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, l3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, l3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.P0 = textView2;
        textView2.setBackground(gyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(ki6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: u48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                dlb dlbVar2 = dlbVar;
                switch (b32) {
                    case 0:
                        if (!dlbVar2.c1) {
                            if (!dlbVar2.V1) {
                                if (!dlbVar2.l0) {
                                    Runnable runnable = dlbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    dlbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                dlbVar2.m0(true);
                                break;
                            }
                        } else {
                            dlbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            dlbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        break;
                    default:
                        dlbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = ft8.l(frameLayout, textView2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Q0 = l;
        l.setBackground(gyb.c0(822083583, 7, -1));
        l.setText(ki6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        final byte b4 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: u48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                dlb dlbVar2 = dlbVar;
                switch (b32) {
                    case 0:
                        if (!dlbVar2.c1) {
                            if (!dlbVar2.V1) {
                                if (!dlbVar2.l0) {
                                    Runnable runnable = dlbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    dlbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                dlbVar2.m0(true);
                                break;
                            }
                        } else {
                            dlbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            dlbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        break;
                    default:
                        dlbVar2.x0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = ft8.l(frameLayout, l, l3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.R0 = l2;
        l2.setBackground(gyb.c0(822083583, 7, -1));
        l2.setText(ki6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        final byte b5 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: u48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                dlb dlbVar2 = dlbVar;
                switch (b32) {
                    case 0:
                        if (!dlbVar2.c1) {
                            if (!dlbVar2.V1) {
                                if (!dlbVar2.l0) {
                                    Runnable runnable = dlbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    dlbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                dlbVar2.m0(true);
                                break;
                            }
                        } else {
                            dlbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            dlbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        break;
                    default:
                        dlbVar2.x0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        q58 q58Var = new q58(dlbVar, context, e);
        this.u0 = q58Var;
        q58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        q58Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(q58Var, l3f.e(-1, uv7.o1, 80));
        g48 g48Var = new g48(context, (iibVar == null || iibVar.v() || iibVar.u || cn0Var == null) ? false : true);
        this.L0 = g48Var;
        g48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        g48Var.setDelegate(this);
        g48Var.setSelectedIndex(1);
        q58Var.addView(g48Var, l3f.c(48.0f, -1));
        c48 c48Var = new c48(context);
        this.M0 = c48Var;
        c48Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        c48Var.setVisibility(8);
        c48Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: v48
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                dlb dlbVar2 = dlbVar;
                switch (b7) {
                    case 0:
                        pqb pqbVar2 = dlbVar2.b1;
                        dlbVar2.z0(pqbVar2);
                        tf8.e(i5).j(pqbVar2.c);
                        break;
                    default:
                        dlbVar2.M0.setTypeface(tf8.e(i5).j);
                        break;
                }
            }
        });
        c48Var.setAlignment(tf8.e(i).g);
        q58Var.addView(c48Var, l3f.c(48.0f, -1));
        d58 d58Var = new d58(dlbVar, context, (byte) 0);
        this.v0 = d58Var;
        addView(d58Var, l3f.c(-1.0f, -1));
        o48 o48Var = new o48(context);
        this.N0 = o48Var;
        o48Var.setVisibility(8);
        o48Var.setOnItemClickListener(new al4(dlbVar, (byte) 16));
        c48Var.setTypefaceListView(o48Var);
        d58Var.addView(o48Var, l3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(gyb.u0(gyb.A8, gr5Var));
        e58 e58Var = new e58(dlbVar, context);
        this.X0 = e58Var;
        e58Var.setVisibility(8);
        e58Var.setColorPalette(tf8.e(i));
        e58Var.setColorListener(new dx(dlbVar, (byte) 11));
        q58Var.addView(e58Var, l3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        s38 s38Var = new s38(context);
        this.b0 = s38Var;
        s38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        s38Var.setBackground(gyb.c0(1090519039, 1, -1));
        q58Var.addView(s38Var, l3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        s38Var.setOnClickListener(new View.OnClickListener() { // from class: u48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                dlb dlbVar2 = dlbVar;
                switch (b32) {
                    case 0:
                        if (!dlbVar2.c1) {
                            if (!dlbVar2.V1) {
                                if (!dlbVar2.l0) {
                                    Runnable runnable = dlbVar2.m1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    dlbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                dlbVar2.m0(true);
                                break;
                            }
                        } else {
                            dlbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            break;
                        } else {
                            dlbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        break;
                    default:
                        dlbVar2.x0(null, true);
                        break;
                }
            }
        });
        x38 x38Var = new x38(context);
        this.c0 = x38Var;
        x38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        x38Var.setBackground(gyb.c0(1090519039, 1, -1));
        x38Var.setOnClickListener(new wx4(dlbVar, context, e, (byte) 13));
        q58Var.addView(x38Var, l3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        x58 x58Var = new x58(context);
        this.E0 = x58Var;
        x58Var.setColorSwatch(pqbVar);
        x58Var.setRenderView(o58Var);
        x58Var.setValueOverride(w64Var);
        pqbVar.c = w64Var.get();
        final byte b8 = 0;
        x58Var.setOnUpdate(new Runnable() { // from class: v48
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                dlb dlbVar2 = dlbVar;
                switch (b72) {
                    case 0:
                        pqb pqbVar2 = dlbVar2.b1;
                        dlbVar2.z0(pqbVar2);
                        tf8.e(i5).j(pqbVar2.c);
                        break;
                    default:
                        dlbVar2.M0.setTypeface(tf8.e(i5).j);
                        break;
                }
            }
        });
        addView(x58Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w0 = frameLayout2;
        addView(frameLayout2, l3f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(pqbVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.p1 = new f58(dlbVar, ylbVar, new o85(dlbVar, ylbVar, (byte) 18));
        b04.y1 = 1;
    }

    public static void A0(awb awbVar, int i) {
        awbVar.setAlign(i);
        int i2 = 2;
        awbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = ki6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        awbVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.z0 == 2 ? this.M0 : this.L0;
    }

    private int getFrameRotation() {
        int i = this.G0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private kwa getPaintingSize() {
        kwa kwaVar = this.i0;
        if (kwaVar != null) {
            return kwaVar;
        }
        kwa kwaVar2 = new kwa(1080.0f, 1920.0f);
        this.i0 = kwaVar2;
        return kwaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    return "video/webm".equals(document.mime_type) || "video/mp4".equals(document.mime_type);
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            p58 p58Var = this.s0;
            if (i >= p58Var.getChildCount()) {
                return;
            }
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof wdb) {
                ImageReceiver imageReceiver = ((wdb) childAt).z0;
                gb9 y = imageReceiver.y();
                fn m = imageReceiver.m();
                boolean z2 = !z;
                imageReceiver.v0 = z2;
                imageReceiver.u0 = z2;
                if (y != null) {
                    if (z) {
                        y.stop();
                    } else {
                        y.start();
                    }
                } else if (m != null) {
                    m.E = z;
                    if (z) {
                        m.x(false);
                        m.stop();
                    } else {
                        m.start();
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        pqb pqbVar = this.b1;
        int i2 = pqbVar.a;
        pqbVar.a = i;
        y0(pqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            ((awb) h74Var).setType(i);
        }
        tf8 e = tf8.e(this.g1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(h74 h74Var) {
        boolean z = h74Var instanceof yd1;
        x58 x58Var = this.E0;
        if (z) {
            x58Var.b(0.3f, 1.1f);
        } else {
            x58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, l3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(ki6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = gyb.c6;
        gr5 gr5Var = this.h1;
        izb.R(textView2, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        final byte b2 = 1;
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        final byte b3 = 2;
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: q48
            public final /* synthetic */ u58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                u58 u58Var = this.b;
                switch (b4) {
                    case 0:
                        u58Var.t0();
                        break;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!u58Var.l0) {
                            u58Var.L0(0);
                            break;
                        } else {
                            u58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.I0, l3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(ki6.M0(2131746918, null).toUpperCase());
        izb.R(this.J0, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: q48
            public final /* synthetic */ u58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                u58 u58Var = this.b;
                switch (b4) {
                    case 0:
                        u58Var.t0();
                        break;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!u58Var.l0) {
                            u58Var.L0(0);
                            break;
                        } else {
                            u58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(bm.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.x0.addView(this.J0, l3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(ki6.M0(2131746917, null).toUpperCase());
        izb.R(this.K0, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: q48
            public final /* synthetic */ u58 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                u58 u58Var = this.b;
                switch (b4) {
                    case 0:
                        u58Var.t0();
                        break;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!u58Var.l0) {
                            u58Var.L0(0);
                            break;
                        } else {
                            u58Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.K0, l3f.l(1.0f, 0, -2));
    }

    @Override // f74
    public final void A(h74 h74Var) {
        I0(false);
        G0(h74Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, p58] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        zoc zocVar;
        float f;
        h74 h74Var;
        h74 h74Var2;
        oy3[] oy3VarArr;
        h74 h74Var3;
        ArrayList arrayList = this.r1;
        if (arrayList == null) {
            return;
        }
        iib iibVar = this.q1;
        this.q1 = null;
        this.r1 = null;
        int size = arrayList.size();
        boolean z = false;
        yd1 yd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.s0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            zoc zocVar2 = (zoc) arrayList.get(i2);
            byte b = zocVar2.a;
            if (b == 11) {
                if (yd1Var != null) {
                    yd1Var.u(zocVar2.V, zocVar2.W, zocVar2.j, zocVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    yd1 Y = Y();
                    Y.setType(zocVar2.b);
                    Y.setTypeface(zocVar2.n);
                    Y.setBaseFontSize(zocVar2.m);
                    A0(Y, zocVar2.p);
                    pqb swatch = Y.getSwatch();
                    swatch.a = zocVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(zocVar2.V, zocVar2.W, zocVar2.j, zocVar2.X);
                    f = 1.0f;
                    i = i2;
                    yd1Var = Y;
                    h74Var3 = Y;
                    zocVar = zocVar2;
                    h74Var = h74Var3;
                }
            } else if (b == 0) {
                m58 e0 = e0(zocVar2.C, zocVar2.B);
                if ((zocVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = zocVar2.q;
                layoutParams.height = zocVar2.r;
                f = 1.0f;
                i = i2;
                h74Var3 = e0;
                zocVar = zocVar2;
                h74Var = h74Var3;
            } else {
                if (b == 1) {
                    awb f0 = f0(z);
                    f0.setType(zocVar2.b);
                    f0.setTypeface(zocVar2.n);
                    f0.setBaseFontSize(zocVar2.m);
                    SpannableString spannableString = new SpannableString(zocVar2.j);
                    ArrayList arrayList2 = zocVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        yoc yocVar = (yoc) r3.get(r6);
                        Object obj = r3;
                        bn bnVar = new bn(yocVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = yocVar.offset;
                        spannableString.setSpan(bnVar, i3, yocVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = ry3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                        for (oy3 oy3Var : oy3VarArr) {
                            oy3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, zocVar2.p);
                    pqb swatch2 = f0.getSwatch();
                    swatch2.a = zocVar2.l;
                    f0.setSwatch(swatch2);
                    h74Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        oi8 b0 = b0(zocVar2.j, false);
                        b0.J0 = zocVar2.u;
                        b0.D0 = false;
                        if ((zocVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((zocVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = zocVar2.q;
                        layoutParams2.height = zocVar2.r;
                        h74Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = iibVar.v;
                        boolean z2 = iibVar.K;
                        this.Q1 = true;
                        f = 1.0f;
                        zocVar = zocVar2;
                        h74 l58Var = new l58(this, getContext(), V(), arrayList3, this.F1, z2, this.G1);
                        l58Var.setDelegate(this);
                        r15.addView(l58Var);
                        W();
                        if (zocVar.q > 0 && zocVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = l58Var.getLayoutParams();
                            layoutParams3.width = zocVar.q;
                            layoutParams3.height = zocVar.r;
                        }
                        h74Var = l58Var;
                    } else {
                        zocVar = zocVar2;
                        f = 1.0f;
                        if (b == 3) {
                            pk6 a0 = a0(zocVar.O, zocVar.N);
                            int i4 = zocVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(zocVar.b);
                            h74Var = a0;
                        } else {
                            if (b == 8) {
                                y7d y7dVar = zocVar.P;
                                if (y7dVar != null) {
                                    b8d g0 = g0(y7dVar);
                                    int i5 = zocVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(zocVar.b);
                                    h74Var = g0;
                                }
                            } else if (b == 7) {
                                ld6 Z = Z(zocVar.a0);
                                ad6 ad6Var = Z.s0;
                                int i6 = zocVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = ad6Var.e();
                                int i7 = ad6Var.h;
                                int i8 = ad6Var.f;
                                if (e) {
                                    ad6Var.setPreviewType(zocVar.b);
                                }
                                byte b2 = zocVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    ad6Var.d();
                                    zocVar.q = ((int) Math.ceil(ad6Var.b0)) + i8 + i8;
                                    zocVar.r = ((int) Math.ceil(ad6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.t1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    h74Var = Z;
                                }
                            } else if (b == 4) {
                                xc9 c0 = c0(false);
                                c0.s(ae9.d(zocVar.N.reaction), false);
                                if (zocVar.N.flipped) {
                                    c0.r(false);
                                }
                                h74Var = c0;
                                if (zocVar.N.dark) {
                                    c0.q(false);
                                    h74Var = c0;
                                }
                            } else if (b == 5 && iibVar.o0 != null) {
                                qy9 d0 = d0(iibVar.p0, false);
                                zlb zlbVar = ((dlb) this).f2;
                                olb olbVar = zlbVar.Y0;
                                if (olbVar != null) {
                                    olbVar.x = d0;
                                    xpc xpcVar = olbVar.y;
                                    if (xpcVar != null) {
                                        xpcVar.z0(d0.w0);
                                    }
                                }
                                plb plbVar = zlbVar.d1;
                                if (plbVar != null) {
                                    plbVar.setHasRoundVideo(true);
                                }
                                h74Var = d0;
                                if ((zocVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.f(z3, true);
                                    d0.invalidate();
                                    h74Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                zocVar = zocVar2;
                f = 1.0f;
                h74Var = h74Var2;
            }
            h74Var.setX((zocVar.c * this.s1) - (((f - zocVar.v) * zocVar.q) / 2.0f));
            h74Var.setY((zocVar.d * this.t1) - (((f - zocVar.v) * zocVar.r) / 2.0f));
            h74Var.setPosition(new PointF((zocVar.q / 2.0f) + h74Var.getX(), (zocVar.r / 2.0f) + h74Var.getY()));
            h74Var.setScale(zocVar.v);
            h74Var.setRotation((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.c1 != z) {
            this.c1 = z;
            pza pzaVar = this.d1;
            if (pzaVar != null) {
                pzaVar.d();
            }
            pza pzaVar2 = new pza(new vo4(z ? 0.0f : 1000.0f));
            this.d1 = pzaVar2;
            qza qzaVar = new qza();
            qzaVar.i = z ? 1000.0f : 0.0f;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            byte b = 0;
            final boolean[] zArr = {this.p1.c() || this.Y1 > 0};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.d1.b(new rv3() { // from class: r48
                @Override // rv3
                public final void a(pza pzaVar3, float f, float f2) {
                    float f3;
                    u58 u58Var = u58.this;
                    q58 q58Var = u58Var.u0;
                    float f4 = f / 1000.0f;
                    u58Var.e1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(u58Var.e1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(u58Var.e1, 0.25f) / 0.25f));
                    e58 e58Var = u58Var.X0;
                    float f6 = u58Var.e1;
                    boolean z2 = z;
                    e58Var.I1(z2, f6);
                    x38 x38Var = u58Var.c0;
                    x38Var.setProgress(u58Var.e1);
                    s38 s38Var = u58Var.b0;
                    s38Var.setProgress(u58Var.e1);
                    u58Var.x0.setTranslationY(bm.M(32.0f) * u58Var.e1);
                    AnimatorSet animatorSet = u58Var.o1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = u58Var.e1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        x38Var.setAlpha(bm.U1(f8, f3, f7));
                        s38Var.setAlpha(bm.U1(f8, z2 ? 1.0f : 0.0f, f7));
                        q58Var.setTranslationY(translationY - ((bm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    q58Var.invalidate();
                    if (viewGroup == u58Var.M0) {
                        u58Var.v0.invalidate();
                    }
                }
            });
            this.d1.a(new s48(this, z, b));
            this.d1.h();
            if (z) {
                e58 e58Var = this.X0;
                e58Var.setVisibility(0);
                e58Var.setSelectedColorIndex(tf8.e(this.g1).d());
            }
        }
    }

    @Override // a48
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        c48 c48Var = this.M0;
        f58 f58Var = this.p1;
        byte b = 1;
        if (i == 1) {
            p54 p54Var = this.U1;
            boolean z = p54Var != null && p54Var.getVisibility() == 0;
            p54 p54Var2 = this.U1;
            ylb ylbVar = this.n1;
            if (p54Var2 != null && p54Var2.d1 != ilc.t0) {
                ylbVar.removeView(p54Var2);
                p54Var2 = null;
                this.U1 = null;
            }
            if (p54Var2 == null) {
                p54 p54Var3 = new p54(null, true, false, false, getContext(), false, null, null, true, this.h1, false, false);
                this.U1 = p54Var3;
                p54Var3.x2 = false;
                p54Var3.V0 = true;
                p54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.U1.setForseMultiwindowLayout(true);
                }
                this.U1.setDelegate(new n58(this));
                ylbVar.addView(this.U1);
            }
            this.U1.setVisibility(0);
            this.V1 = true;
            p54 p54Var4 = this.U1;
            if (this.a2 <= 0) {
                if (bm.R1()) {
                    this.a2 = bm.M(150.0f);
                } else {
                    this.a2 = oj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.b2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.b2 = i2;
                } else {
                    i2 = oj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.b2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.a2;
            }
            int paddingUnderContainer = ylbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            p54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                h74 h74Var = this.k0;
                if (h74Var instanceof awb) {
                    bm.w1(((awb) h74Var).getEditText());
                }
            }
            this.Y1 = paddingUnderContainer;
            f58Var.a();
            requestLayout();
            p02 emojiButton = c48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.W1) {
                    this.Z1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, 0.0f);
                    ofFloat.addUpdateListener(new p48(this, b));
                    ofFloat.addListener(new i58(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = c48Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            p54 p54Var5 = this.U1;
            if (p54Var5 != null) {
                this.V1 = false;
                if (bm.D || bm.E) {
                    p54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Y1 = 0;
                f58Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(ld6 ld6Var) {
        xib xibVar = new xib(getContext(), this.h1, this.H1, new o85(this, ld6Var, (byte) 20));
        if (ld6Var != null) {
            zc6 zc6Var = ld6Var.w0;
            xibVar.T1 = true;
            ax3 ax3Var = xibVar.Q1;
            ax3 ax3Var2 = xibVar.P1;
            if (zc6Var != null) {
                xibVar.X1 = zc6Var.d;
                xibVar.Y1 = false;
                ax3Var2.setText(zc6Var.c);
                ax3Var.setText(zc6Var.b);
                xibVar.d2 = !TextUtils.isEmpty(zc6Var.b);
                xibVar.e2 = zc6Var.f;
                xibVar.f2 = zc6Var.e;
            } else {
                ax3Var2.setText("");
                ax3Var.setText("");
                xibVar.e2 = true;
                xibVar.f2 = false;
            }
            String M0 = ki6.M0(2131744198, null);
            o61 o61Var = xibVar.S1;
            o61Var.i(M0, false, true);
            ha4 ha4Var = xibVar.O1;
            if (ha4Var != null) {
                ha4Var.O(false);
            }
            o61Var.setEnabled(xibVar.V0(ax3Var2.getText().toString()));
            xibVar.T1 = false;
        }
        xibVar.setOnDismissListener(new c58(this, (byte) 1));
        xibVar.show();
        s0(true);
    }

    public final void F0(pk6 pk6Var, vmc vmcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new k58(this, vmcVar), false, true, false, this.h1);
        b32Var.d3 = new wuf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (pk6Var != null && (messageMedia = pk6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            b32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else if (this.v1) {
            b32Var.x4 = this.x1;
            b32Var.y4 = this.w1;
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else {
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        }
        b32Var.setOnDismissListener(new c58(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(h74 h74Var) {
        byte b = 1;
        if (h74Var instanceof na7) {
            o8 o8Var = this.i1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.i1.d(true);
            return;
        }
        int[] iArr = this.T1;
        h74Var.getLocationInWindow(iArr);
        float scaleX = h74Var.getScaleX() * h74Var.getWidth();
        p58 p58Var = this.s0;
        float scaleX2 = p58Var.getScaleX() * scaleX;
        float scaleY = p58Var.getScaleY() * h74Var.getScaleY() * h74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new w48(this, h74Var, b), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, u58 u58Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.i1;
        if (o8Var != null && o8Var.isShowing()) {
            this.i1.d(true);
            return;
        }
        if (this.j1 == null) {
            this.k1 = new Rect();
            t58 t58Var = new t58(this, getContext());
            this.j1 = t58Var;
            t58Var.setAnimationEnabled(true);
            this.j1.setOnTouchListener(new c7(this, (byte) 12));
            this.j1.setDispatchKeyEventListener(new y48(this));
            this.j1.setShownFromBottom(true);
        }
        t58 t58Var2 = this.j1;
        t58Var2.a0 = z;
        t58Var2.d();
        runnable.run();
        if (this.i1 == null) {
            o8 o8Var2 = new o8(this.j1, -2, -2);
            this.i1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.i1.setOutsideTouchable(true);
            this.i1.setClippingEnabled(true);
            this.i1.setInputMethodMode(2);
            this.i1.setSoftInputMode(0);
            this.i1.getContentView().setFocusableInTouchMode(true);
            this.i1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.j1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31));
        this.i1.setFocusable(true);
        int measuredWidth = i2 - (this.j1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.j1.getMeasuredHeight();
        this.i1.showAtLocation(u58Var, i, measuredWidth, measuredHeight);
        o8.i(this.j1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        t58 t58Var3 = this.j1;
        if (z) {
            t58Var3.setBackgroundDrawable(new fn0(new gn0(this.F1, t58Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
        } else {
            t58Var3.setBackgroundDrawable(mutate);
            this.j1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.D1 != z) {
            if (z || this.A1 != null) {
                this.D1 = z;
                byte b = 0;
                if (!z) {
                    this.B1 = null;
                    if (this.A1.getReactionsWindow() != null) {
                        this.A1.getReactionsWindow().e();
                    }
                    this.A1.animate().alpha(0.0f).setDuration(150L).setListener(new i58(this, b)).start();
                    return;
                }
                this.A1.k();
                this.A1.setVisibility(0);
                this.A1.setSelectedReaction(this.B1.getCurrentReaction());
                this.A1.getParent().bringChildToFront(this.A1);
                this.E1 = true;
                this.n1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
                this.A1.setTransitionProgress(this.C1);
                ofFloat.addUpdateListener(new p48(this, (byte) 2));
                ofFloat.addListener(new gj4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    @Override // qwa, pwa
    public final int J() {
        return this.p1.l - this.n1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            pza pzaVar = this.W0;
            if (pzaVar != null) {
                pzaVar.d();
            }
            pza pzaVar2 = new pza(new vo4(z ? 0.0f : 1000.0f));
            this.W0 = pzaVar2;
            qza qzaVar = new qza();
            qzaVar.i = z ? 1000.0f : 0.0f;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            if (z) {
                o48 o48Var = this.N0;
                o48Var.setAlpha(0.0f);
                o48Var.setVisibility(0);
            }
            this.W0.b(new p20(this, (byte) 8));
            this.W0.a(new s48(this, z, (byte) 1));
            this.W0.h();
        }
    }

    public final PointF K0(h74 h74Var) {
        float f;
        float f2;
        nu6 nu6Var = this.g0;
        float f3 = nu6Var != null ? 200.0f / nu6Var.c : 200.0f;
        float f4 = 0.2f;
        if (h74Var != null) {
            PointF position = h74Var.getPosition();
            float min = Math.min(h74Var.getHeight(), h74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = nu6Var != null ? 100.0f / nu6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                p58 p58Var = this.s0;
                if (i2 >= p58Var.getChildCount()) {
                    break;
                }
                View childAt = p58Var.getChildAt(i2);
                if (!(childAt instanceof h74) || (childAt instanceof na7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((h74) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    public final void L0(int i) {
        if (this.z0 == i || this.A0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.z0;
        ViewGroup viewGroup = this.M0;
        ViewGroup viewGroup2 = this.L0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.A0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.g1;
        tf8 e = tf8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = tf8.e(i3).c();
        pqb pqbVar = this.b1;
        pqbVar.a = c;
        this.K1 = i != 2;
        y0(pqbVar, null, false);
        this.K1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.C0 = duration;
        duration.setInterpolator(f73.f);
        this.C0.addUpdateListener(new hl(this, viewGroup3, viewGroup4, (byte) 3));
        this.C0.addListener(new mr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.C0.start();
    }

    @Override // owa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > bm.M(50.0f) && this.W1 && !bm.E && !bm.R1()) {
            if (z) {
                this.b2 = i;
                oj7.d1().edit().putInt("kbd_height_land3", this.b2).commit();
            } else {
                this.a2 = i;
                oj7.d1().edit().putInt("kbd_height", this.a2).commit();
            }
        }
        boolean z4 = this.V1;
        f58 f58Var = this.p1;
        if (z4) {
            int paddingUnderContainer = this.n1.getPaddingUnderContainer() + (z ? this.b2 : this.a2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.U1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = bm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.U1.setLayoutParams(layoutParams);
                this.Y1 = layoutParams.height;
                f58Var.a();
                requestLayout();
            }
        }
        if (this.c2 == i && this.d2 == z) {
            return;
        }
        this.c2 = i;
        this.d2 = z;
        boolean z5 = this.W1;
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            z2 = ((awb) h74Var).getEditText().isFocused() && f58Var.c();
            this.W1 = z2;
        } else {
            this.W1 = false;
            z2 = false;
        }
        if (z2 && this.V1) {
            D0(0);
        }
        if (this.Y1 != 0 && !(z3 = this.W1) && z3 != z5 && !this.V1) {
            this.Y1 = 0;
            f58Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.W1 && this.Y1 > 0 && this.Z1) {
            this.Z1 = false;
        }
        M0();
    }

    public final void M0() {
        f58 f58Var = this.p1;
        c48 c48Var = this.M0;
        if (c48Var != null) {
            if (f58Var.c()) {
                c48Var.a(R.drawable.input_smile);
            } else if (this.V1) {
                c48Var.a(R.drawable.input_keyboard);
            } else {
                c48Var.a(R.drawable.msg_add);
            }
        }
        boolean z = f58Var.c() || this.V1;
        boolean z2 = !z;
        bm.R3(1.0f, this.P0, z2, false);
        bm.R3(1.0f, this.O0, z2, false);
        bm.R3(1.0f, this.R0, z, false);
        bm.R3(1.0f, this.Q0, z, false);
    }

    public final void N0() {
        h74 h74Var;
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        f58 f58Var = this.p1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!f58Var.c() || f58Var.d) && this.Y1 <= 0) || (h74Var = this.k0) == null) ? 0.0f : view.getScaleY() * (-(h74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.J1 = ofFloat;
        ofFloat.setDuration(350L);
        this.J1.setInterpolator(f73.h);
        this.J1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.k0 instanceof awb) {
            f58 f58Var = this.p1;
            if ((f58Var.c() || this.Y1 > 0) && !f58Var.d) {
                z = true;
                View view = this.y0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new glc((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.y0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new glc((byte) 29, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new k28(this, view, (byte) 1)).start();
    }

    public final PointF V() {
        p58 p58Var = this.s0;
        int measuredWidth = p58Var.getMeasuredWidth();
        int measuredHeight = p58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.t1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.x1;
        p58 p58Var = this.s0;
        boolean z2 = true;
        if (!z && !this.z1) {
            int i = 0;
            loop0: while (true) {
                if (i >= p58Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = p58Var.getChildAt(i);
                boolean z3 = childAt instanceof awb;
                int i2 = this.g1;
                if (z3) {
                    CharSequence text = ((awb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(i2, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                qm.g(i2).e(document);
                            }
                            xf4.H(i2);
                            if (iib.u(document, xf4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof wdb) {
                    TLRPC.Document sticker = ((wdb) childAt).getSticker();
                    xf4.H(i2);
                    if (iib.u(sticker, xf4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof qy9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < p58Var.getChildCount(); i3++) {
            View childAt2 = p58Var.getChildAt(i3);
            if (childAt2 instanceof h74) {
                ((h74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        izb.X(textView, gyb.y8, this.h1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final yd1 Y() {
        kwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new pqb(1.0f, this.b1.c, -1));
        float f = paintingSize.a / 9.0f;
        x48 x48Var = new x48(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = x48Var;
        final byte b = 1;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth(this.s1 - bm.M(32.0f));
        yd1Var.setTypeface(tf8.e(this.g1).j);
        yd1Var.setType(3);
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final yl4 yl4Var = this.N1;
            Objects.requireNonNull(yl4Var);
            yd1Var.setPositionProvider(new ws6(yl4Var, (byte) 26));
            final byte b2 = 0;
            yd1Var.setOnEditing(new cnc() { // from class: b58
                @Override // cnc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            yd1Var.setOnSeek(new cnc() { // from class: b58
                @Override // cnc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            break;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.s0.addView(yd1Var, l3f.c(-2.0f, -2));
        A0(yd1Var, 1);
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            yd1Var.j(1.0f / nu6Var.c);
            yd1Var.f(-(nu6Var.k + nu6Var.d));
        }
        return yd1Var;
    }

    public final ld6 Z(zc6 zc6Var) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        float measuredWidth = p58Var.getMeasuredWidth() <= 0 ? this.s1 : p58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        ld6 ld6Var = new ld6(getContext(), K0, this.g1, zc6Var, measuredWidth / 360.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            ld6Var.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            ld6Var.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            ld6Var.setColor(i);
        }
        ld6Var.setDelegate(this);
        ld6Var.setMaxWidth(M);
        p58Var.addView(ld6Var, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            ld6Var.j(1.0f / nu6Var.c);
            ld6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return ld6Var;
    }

    @Override // f48, a48
    public final void a() {
        C0(true);
    }

    public final pk6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        float measuredWidth = p58Var.getMeasuredWidth() <= 0 ? this.s1 : p58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        pk6 pk6Var = new pk6(getContext(), K0, this.g1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            pk6Var.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            pk6Var.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            pk6Var.setColor(i);
        }
        pk6Var.setDelegate(this);
        pk6Var.setMaxWidth(M);
        p58Var.addView(pk6Var, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            pk6Var.j(1.0f / nu6Var.c);
            pk6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return pk6Var;
    }

    @Override // pwa, zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A8));
        hashSet.add(Integer.valueOf(gyb.b5));
        hashSet.add(Integer.valueOf(gyb.d5));
        hashSet.add(Integer.valueOf(gyb.l5));
        hashSet.add(Integer.valueOf(gyb.tf));
        hashSet.add(Integer.valueOf(gyb.wf));
        hashSet.add(Integer.valueOf(gyb.zf));
        hashSet.add(Integer.valueOf(gyb.Df));
        hashSet.add(Integer.valueOf(gyb.yf));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.vi));
        hashSet.add(Integer.valueOf(gyb.oi));
        hashSet.add(Integer.valueOf(gyb.ni));
        hashSet.add(Integer.valueOf(gyb.pi));
        hashSet.add(Integer.valueOf(gyb.qi));
        hashSet.add(Integer.valueOf(gyb.vf));
        hashSet.add(Integer.valueOf(gyb.uf));
        hashSet.add(Integer.valueOf(gyb.U6));
    }

    @Override // a48
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final oi8 b0(String str, boolean z) {
        float f;
        kwa kwaVar;
        this.Q1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            cg4.g(e, true);
            f = 1.0f;
        }
        p58 p58Var = this.s0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.s1, p58Var.getMeasuredWidth()) * 0.5d);
            kwaVar = new kwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.t1, p58Var.getMeasuredHeight()) * 0.5d);
            kwaVar = new kwa(f * floor2, floor2);
        }
        kwa kwaVar2 = kwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = kwaVar2.a;
            kwaVar2.a = kwaVar2.b;
            kwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        oi8 oi8Var = new oi8(context, V, kwaVar2, str, intValue);
        oi8Var.setDelegate(this);
        p58Var.addView(oi8Var);
        W();
        return oi8Var;
    }

    @Override // a48
    public final void c(int i) {
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            A0((awb) h74Var, i);
            tf8 e = tf8.e(this.g1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final xc9 c0(boolean z) {
        String str;
        kwa kwaVar = new kwa(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        p58 p58Var = this.s0;
        if (p58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < p58Var.getChildCount(); i++) {
                    View childAt = p58Var.getChildAt(i);
                    if (p4f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (p58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (p58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, p58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, p58Var.getMeasuredHeight(), 0.0f);
            }
        }
        xc9 xc9Var = new xc9(getContext(), V);
        xc9Var.t0 = new gkb(xc9Var);
        xc9Var.u0 = new gkb(xc9Var);
        xc9Var.v0 = new uc9(xc9Var);
        xc9Var.w0 = new uc9(xc9Var);
        gn gnVar = new gn(xc9Var);
        xc9Var.y0 = gnVar;
        gn gnVar2 = new gn(xc9Var);
        xc9Var.z0 = gnVar2;
        xc9Var.B0 = 1.0f;
        xc9Var.s0 = kwaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = sy6.d0(ilc.t0).h;
        uc9 uc9Var = xc9Var.v0;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
            if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                break;
            }
            i2++;
        }
        ae9 b = ae9.b(str);
        xc9Var.x0 = b;
        uc9Var.e(b);
        xc9Var.k();
        xc9Var.setDelegate(this);
        p58Var.addView(xc9Var);
        W();
        if (z) {
            u0(xc9Var);
            w0(xc9Var);
        }
        return xc9Var;
    }

    public final qy9 d0(String str, boolean z) {
        this.Q1 = true;
        this.S1 = true;
        h0();
        p58 p58Var = this.s0;
        int measuredWidth = p58Var.getMeasuredWidth();
        p58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        kwa kwaVar = new kwa(floor, floor);
        qy9 qy9Var = new qy9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (kwaVar.b / 2.0f) + bm.M(72.0f)), kwaVar, str);
        qy9Var.setDelegate(this);
        p58Var.addView(qy9Var);
        W();
        byte b = 0;
        if (z) {
            u0(qy9Var);
            post(new z48(this, qy9Var, b));
        }
        this.S1 = false;
        return qy9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nu6 nu6Var;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (nu6Var = this.g0) != null) {
            canvas.save();
            r1 = this.o0 ? 0 : bm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = nu6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nu6Var.e)) / nu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nu6Var.f)) / nu6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final m58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            f = -(nu6Var.k + nu6Var.d);
            f2 = 0.75f / nu6Var.c;
        } else {
            f = 0.0f;
        }
        l56 l56Var = new l56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        m58 m58Var = new m58(context, l56Var.a, l56Var.c, l56Var.b, new kwa(floor, floor), document, obj);
        boolean D4 = db7.D4(document);
        ImageReceiver imageReceiver = m58Var.z0;
        if (D4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        m58Var.setDelegate(this);
        this.s0.addView(m58Var);
        W();
        return m58Var;
    }

    public final awb f0(boolean z) {
        kwa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        awb awbVar = new awb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.b1, this.m0);
        float f = paintingSize.a / 9.0f;
        x48 x48Var = new x48(this, (byte) 0);
        awbVar.y0 = (int) (0.5f * f);
        awbVar.z0 = (int) (f * 2.0f);
        awbVar.A0 = x48Var;
        float f2 = K0.x;
        p58 p58Var = this.s0;
        if (f2 == p58Var.getMeasuredWidth() / 2.0f) {
            awbVar.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            awbVar.setStickyY(2);
        }
        awbVar.setDelegate(this);
        awbVar.setMaxWidth(this.s1 - bm.M(32.0f));
        int i = this.g1;
        awbVar.setTypeface(tf8.e(i).j);
        awbVar.setType(tf8.e(i).h);
        p58Var.addView(awbVar, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            awbVar.j(1.0f / nu6Var.c);
            awbVar.f(-(nu6Var.k + nu6Var.d));
        }
        if (z) {
            u0(awbVar);
            awbVar.q();
            x0(awbVar, false);
            awbVar.getFocusedView().requestFocus();
            bm.H3(awbVar.getFocusedView());
            this.l0 = true;
            int i2 = tf8.e(i).g;
            c48 c48Var = this.M0;
            c48Var.d(i2, true);
            c48Var.setOutlineType(tf8.e(i).h);
        }
        return awbVar;
    }

    public final b8d g0(y7d y7dVar) {
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        float measuredWidth = p58Var.getMeasuredWidth() <= 0 ? this.s1 : p58Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        b8d b8dVar = new b8d(getContext(), K0, this.g1, y7dVar, measuredWidth / 240.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            b8dVar.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            b8dVar.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            b8dVar.setColor(i);
        }
        b8dVar.setDelegate(this);
        b8dVar.setMaxWidth(M);
        p58Var.addView(b8dVar, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            b8dVar.j(1.0f / nu6Var.c);
            b8dVar.f(-(nu6Var.k + nu6Var.d));
        }
        return b8dVar;
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.p0.c(true, false);
    }

    public View getBottomLayout() {
        return this.u0;
    }

    public View getCancelView() {
        return this.b0;
    }

    public float getCropRotation() {
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            return nu6Var.d + nu6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public View getEntitiesView() {
        return this.s0;
    }

    public long getLcm() {
        return this.H0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        p58 p58Var = this.s0;
        int childCount = p58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof wdb) {
                TLRPC.Document sticker = ((wdb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof awb) {
                CharSequence text = ((awb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.g1, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.p0, this.q0, this.s0, this.r0);
    }

    public View getRenderInputView() {
        return this.q0;
    }

    public rj9 getRenderView() {
        return this.p0;
    }

    public h74 getSelectedEntity() {
        return this.k0;
    }

    public View getSelectionEntitiesView() {
        return this.r0;
    }

    public View getTextDimView() {
        return this.y0;
    }

    public View getTopLayout() {
        return this.t0;
    }

    public View getWeightChooserView() {
        return this.E0;
    }

    @Override // vlb
    public final boolean h(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        if (this.k0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.p0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            p58 p58Var = this.s0;
            if (i >= p58Var.getChildCount()) {
                return;
            }
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof qy9) {
                byte b = 1;
                if (this.k0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(f73.h).withEndAction(new z48(this, (qy9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // f74
    public final boolean i(h74 h74Var) {
        return x0(h74Var, true);
    }

    public abstract void i0();

    public final na7 j0() {
        int i = 0;
        while (true) {
            p58 p58Var = this.s0;
            if (i >= p58Var.getChildCount()) {
                return null;
            }
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof na7) {
                return (na7) childAt;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, iib iibVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        p58 p58Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        na7 na7Var;
        ga7 ga7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        ih2 ih2Var;
        x4b x4bVar;
        ImageReceiver imageReceiver3;
        ImageReceiver imageReceiver4;
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        float scaleX;
        boolean z9;
        boolean z10;
        float radius;
        double d;
        TL_stories.MediaArea mediaArea;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates;
        Spanned spanned;
        boolean z11;
        u58 u58Var = this;
        o58 o58Var = u58Var.p0;
        int i6 = 0;
        p58 p58Var2 = u58Var.s0;
        byte b2 = 1;
        if (z) {
            createBitmap = o58Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, p58Var2.getMeasuredWidth()), Math.max(1, p58Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                u58Var.H0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < p58Var2.getChildCount(); i++) {
                    if (p58Var2.getChildAt(i) instanceof h74) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = p58Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = p58Var2.getChildAt(i7);
                        if (childAt instanceof h74) {
                            h74 h74Var = (h74) childAt;
                            h74Var.getPosition();
                            zoc zocVar = new zoc();
                            if (!(h74Var instanceof yd1)) {
                                if (arrayList != null) {
                                    boolean z12 = h74Var instanceof awb;
                                    int i8 = u58Var.g1;
                                    if (z12) {
                                        zocVar.a = b2;
                                        awb awbVar = (awb) h74Var;
                                        CharSequence text = awbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            p58Var = p58Var2;
                                            bn[] bnVarArr = (bn[]) spanned2.getSpans(i6, text.length(), bn.class);
                                            if (bnVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < bnVarArr.length) {
                                                    bn bnVar = bnVarArr[i9];
                                                    bn[] bnVarArr2 = bnVarArr;
                                                    TLRPC.Document document = bnVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = qm.e(i8, bnVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        qm.g(i8).e(document);
                                                    }
                                                    yoc yocVar = new yoc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    yocVar.document_id = bnVar.getDocumentId();
                                                    yocVar.document = document;
                                                    yocVar.offset = spanned2.getSpanStart(bnVar);
                                                    yocVar.length = spanned2.getSpanEnd(bnVar) - yocVar.offset;
                                                    xf4.H(i8);
                                                    yocVar.a = xf4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(yocVar.a).exists()) {
                                                            break;
                                                        }
                                                        xf4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        yocVar.a = xf4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean M2 = db7.M2(yocVar.document, z11);
                                                    if (M2 || o0(yocVar.document)) {
                                                        yocVar.c = (byte) (yocVar.c | (M2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (db7.D4(yocVar.document)) {
                                                        yocVar.c = (byte) (yocVar.c | 8);
                                                    }
                                                    zocVar.k.add(yocVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        u58Var.H0 = u58Var.H0.multiply(valueOf).divide(u58Var.H0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    bnVarArr = bnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            p58Var = p58Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        zocVar.j = text.toString();
                                        zocVar.b = (byte) awbVar.getType();
                                        zocVar.l = awbVar.getSwatch().a;
                                        zocVar.m = awbVar.getTextSize();
                                        zocVar.n = awbVar.getTypeface();
                                        zocVar.p = awbVar.getAlign();
                                    } else {
                                        p58Var = p58Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (h74Var instanceof wdb) {
                                            zocVar.a = (byte) 0;
                                            wdb wdbVar = (wdb) h74Var;
                                            kwa baseSize = wdbVar.getBaseSize();
                                            zocVar.f = baseSize.a;
                                            zocVar.g = baseSize.b;
                                            zocVar.B = wdbVar.getSticker();
                                            zocVar.C = wdbVar.getParentObject();
                                            TLRPC.Document sticker = wdbVar.getSticker();
                                            xf4.H(ilc.t0);
                                            zocVar.j = xf4.L(sticker, null, true, true).getAbsolutePath();
                                            if (db7.M2(sticker, true) || o0(sticker)) {
                                                boolean M22 = db7.M2(sticker, true);
                                                zocVar.b = (byte) (zocVar.b | (M22 ? (byte) 1 : (byte) 4));
                                                r21 = (M22 || o0(sticker)) ? wdbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    u58Var.H0 = u58Var.H0.multiply(valueOf2).divide(u58Var.H0.gcd(valueOf2));
                                                }
                                            }
                                            if (db7.D4(sticker)) {
                                                zocVar.l = -1;
                                                zocVar.b = (byte) (zocVar.b | 8);
                                            }
                                            if (wdbVar.v0) {
                                                zocVar.b = (byte) (zocVar.b | 2);
                                            }
                                        } else if (h74Var instanceof oi8) {
                                            oi8 oi8Var = (oi8) h74Var;
                                            zocVar.a = (byte) 2;
                                            kwa baseSize2 = oi8Var.getBaseSize();
                                            zocVar.f = baseSize2.a;
                                            zocVar.g = baseSize2.b;
                                            zocVar.j = oi8Var.q(i8);
                                            zocVar.u = oi8Var.J0;
                                            if (oi8Var.v0) {
                                                zocVar.b = (byte) (zocVar.b | 2);
                                            }
                                        } else if (h74Var instanceof pk6) {
                                            pk6 pk6Var = (pk6) h74Var;
                                            hk6 hk6Var = pk6Var.s0;
                                            zocVar.a = (byte) 3;
                                            zocVar.b = (byte) pk6Var.getType();
                                            zocVar.f = hk6Var.getWidth();
                                            zocVar.g = hk6Var.getHeight();
                                            zocVar.j = hk6Var.getText();
                                            zocVar.l = pk6Var.t0 ? pk6Var.getColor() : 0;
                                            zocVar.Q = hk6Var.E;
                                            zocVar.O = pk6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = pk6Var.x0;
                                            zocVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = hk6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                yoc yocVar2 = new yoc();
                                                yocVar2.document_id = codeEmojiDocument.id;
                                                yocVar2.document = codeEmojiDocument;
                                                xf4.H(i8);
                                                yocVar2.a = xf4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean M23 = db7.M2(yocVar2.document, true);
                                                if (M23 || o0(yocVar2.document)) {
                                                    yocVar2.c = (byte) (yocVar2.c | (M23 ? (byte) 1 : (byte) 4));
                                                }
                                                zocVar.k.add(yocVar2);
                                            }
                                        } else if (h74Var instanceof b8d) {
                                            b8d b8dVar = (b8d) h74Var;
                                            hk6 hk6Var2 = b8dVar.s0;
                                            zocVar.a = (byte) 8;
                                            zocVar.b = (byte) b8dVar.getType();
                                            zocVar.f = hk6Var2.getWidth();
                                            zocVar.g = hk6Var2.getHeight();
                                            zocVar.j = hk6Var2.getText();
                                            zocVar.l = b8dVar.t0 ? b8dVar.getColor() : 0;
                                            zocVar.Q = hk6Var2.E;
                                            zocVar.P = b8dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = b8dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = hk6Var2.f.getColor();
                                            zocVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = hk6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                yoc yocVar3 = new yoc();
                                                yocVar3.document_id = codeEmojiDocument2.id;
                                                yocVar3.document = codeEmojiDocument2;
                                                xf4.H(i8);
                                                yocVar3.a = xf4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean M24 = db7.M2(yocVar3.document, true);
                                                if (M24 || o0(yocVar3.document)) {
                                                    yocVar3.c = (byte) (yocVar3.c | (M24 ? (byte) 1 : (byte) 4));
                                                }
                                                zocVar.k.add(yocVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(zocVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            zocVar.q = view.getWidth();
                                            zocVar.r = view.getHeight();
                                            zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                            zocVar.g = (view.getHeight() * scaleY) / p58Var.getMeasuredHeight();
                                            zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / p58Var.getMeasuredWidth();
                                            zocVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / p58Var.getMeasuredHeight();
                                            zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            zocVar.y = ((view.getWidth() / 2.0f) + x) / p58Var.getMeasuredWidth();
                                            zocVar.z = ((view.getHeight() / 2.0f) + y) / p58Var.getMeasuredHeight();
                                            zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                            zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                            zocVar.v = scaleX;
                                            if (h74Var instanceof na7) {
                                                z9 = z7;
                                                if (h74Var instanceof wdb) {
                                                    float v = ((wdb) h74Var).z0.v();
                                                    float f = (zocVar.f / 2.0f) + zocVar.c;
                                                    float f2 = (zocVar.g / 2.0f) + zocVar.d;
                                                    float measuredWidth = p58Var.getMeasuredWidth() / p58Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (zocVar.f * measuredWidth) / v;
                                                        zocVar.g = f3;
                                                        zocVar.r = (int) (zocVar.q / v);
                                                        zocVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (zocVar.g / measuredWidth) * v;
                                                        zocVar.f = f4;
                                                        zocVar.q = (int) (zocVar.r * v);
                                                        zocVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = zocVar.N;
                                                    if (mediaArea3 != null && (((z10 = h74Var instanceof pk6)) || (h74Var instanceof b8d) || (h74Var instanceof ld6) || (h74Var instanceof xc9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = zocVar.c;
                                                        float f6 = zocVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((zocVar.g / 2.0f) + zocVar.d) * 100.0f;
                                                        if (z10) {
                                                            hk6 hk6Var3 = ((pk6) h74Var).s0;
                                                            mediaAreaCoordinates2.w = ss9.e((hk6Var3.J << 1) * scaleX, p58Var.getMeasuredWidth(), f6, 100.0f);
                                                            zocVar.N.coordinates.h = ss9.e((hk6Var3.K << 1) * scaleY, p58Var.getMeasuredHeight(), zocVar.g, 100.0f);
                                                        } else if (h74Var instanceof b8d) {
                                                            hk6 hk6Var4 = ((b8d) h74Var).s0;
                                                            mediaAreaCoordinates2.w = ss9.e((hk6Var4.J << 1) * scaleX, p58Var.getMeasuredWidth(), f6, 100.0f);
                                                            zocVar.N.coordinates.h = ss9.e((hk6Var4.K << 1) * scaleY, p58Var.getMeasuredHeight(), zocVar.g, 100.0f);
                                                        } else if (h74Var instanceof ld6) {
                                                            ad6 ad6Var = ((ld6) h74Var).s0;
                                                            mediaAreaCoordinates2.w = ss9.e((ad6Var.f << 1) * scaleX, p58Var.getMeasuredWidth(), f6, 100.0f);
                                                            zocVar.N.coordinates.h = ss9.e((ad6Var.h << 1) * scaleY, p58Var.getMeasuredHeight(), zocVar.g, 100.0f);
                                                        } else if (h74Var instanceof xc9) {
                                                            xc9 xc9Var = (xc9) h74Var;
                                                            float padding = ((xc9Var.getPadding() << 1) * scaleX) / p58Var.getMeasuredWidth();
                                                            float padding2 = ((xc9Var.getPadding() << 1) * scaleX) / p58Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = zocVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (zocVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (zocVar.g - padding2) * 100.0f;
                                                        }
                                                        zocVar.N.coordinates.rotation = ((-zocVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((pk6) h74Var).s0.getRadius();
                                                        } else if (h74Var instanceof b8d) {
                                                            radius = ((b8d) h74Var).s0.getRadius();
                                                        } else if (h74Var instanceof ld6) {
                                                            radius = ((ld6) h74Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                na7 na7Var2 = (na7) h74Var;
                                                ha7 ha7Var = na7Var2.t0;
                                                ga7 ga7Var2 = na7Var2.s0;
                                                RectF rectF = bm.P;
                                                z9 = z7;
                                                double r = na7Var2.r(rectF);
                                                rectF.offset(ga7Var2.getX(), ga7Var2.getY());
                                                rectF.offset(ha7Var.getX(), ha7Var.getY());
                                                zocVar.N.coordinates.x = (((rectF.centerX() * scaleX) + ss9.w(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / p58Var.getMeasuredWidth()) * 100.0f;
                                                zocVar.N.coordinates.y = (((rectF.centerY() * scaleY) + ss9.w(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / p58Var.getMeasuredHeight()) * 100.0f;
                                                zocVar.N.coordinates.w = ((rectF.width() * scaleX) / p58Var.getMeasuredWidth()) * 100.0f;
                                                zocVar.N.coordinates.h = ((rectF.height() * scaleY) / p58Var.getMeasuredHeight()) * 100.0f;
                                                zocVar.N.coordinates.rotation = ((-zocVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = zocVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (h74Var instanceof ld6) {
                                                ld6 ld6Var = (ld6) h74Var;
                                                ad6 ad6Var2 = ld6Var.s0;
                                                zocVar.a = (byte) 7;
                                                if (ad6Var2.e()) {
                                                    zocVar.b = (byte) ad6Var2.getPreviewType();
                                                } else {
                                                    zocVar.b = (byte) ld6Var.getType();
                                                }
                                                zocVar.f = ad6Var2.getWidth();
                                                zocVar.g = ad6Var2.getHeight();
                                                zocVar.l = ld6Var.v0 ? ld6Var.getColor() : 0;
                                                zocVar.Q = ad6Var2.e;
                                                zocVar.a0 = ld6Var.w0;
                                                boolean z13 = ad6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = ad6Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        ut5.z().L(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    zc6 zc6Var = zocVar.a0;
                                                    zc6Var.a |= 4;
                                                    zc6Var.i = ad6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                zocVar.N = tL_mediaAreaUrl;
                                                zc6 zc6Var2 = ld6Var.w0;
                                                if (zc6Var2 != null) {
                                                    TLRPC.WebPage webPage = zc6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? ld6Var.w0.c : ld6Var.w0.d.url;
                                                    zocVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (h74Var instanceof xc9) {
                                                    xc9 xc9Var2 = (xc9) h74Var;
                                                    zocVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    zocVar.N = tL_mediaAreaSuggestedReaction;
                                                    ae9 currentReaction = xc9Var2.getCurrentReaction();
                                                    if (currentReaction.f != null) {
                                                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                                                        tL_reactionEmoji.emoticon = currentReaction.f;
                                                        tL_reactionCustomEmoji = tL_reactionEmoji;
                                                    } else {
                                                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                                                        tL_reactionCustomEmoji2.document_id = currentReaction.g;
                                                        tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                                                    }
                                                    tL_mediaAreaSuggestedReaction.reaction = tL_reactionCustomEmoji;
                                                    zocVar.N.dark = xc9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = zocVar.N;
                                                    mediaArea4.flipped = xc9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (h74Var instanceof qy9) {
                                                    qy9 qy9Var = (qy9) h74Var;
                                                    kwa baseSize3 = qy9Var.getBaseSize();
                                                    zocVar.f = baseSize3.a;
                                                    zocVar.g = baseSize3.b;
                                                    zocVar.a = (byte) 5;
                                                    if (iibVar != null) {
                                                        zocVar.j = iibVar.o0.getAbsolutePath();
                                                        zocVar.R = iibVar.r0;
                                                        long j = iibVar.q0;
                                                        zocVar.U = j;
                                                        float f7 = j;
                                                        zocVar.S = (long) (iibVar.s0 * f7);
                                                        zocVar.T = (long) (iibVar.t0 * f7);
                                                    }
                                                    zocVar.b = (byte) 4;
                                                    if (qy9Var.t0) {
                                                        zocVar.b = (byte) 6;
                                                    }
                                                } else if (h74Var instanceof na7) {
                                                    na7 na7Var3 = (na7) h74Var;
                                                    ga7 ga7Var3 = na7Var3.s0;
                                                    ArrayList arrayList3 = na7Var3.u0;
                                                    ha7 ha7Var2 = na7Var3.t0;
                                                    zocVar.a = (byte) 6;
                                                    int width = na7Var3.getWidth();
                                                    zocVar.q = width;
                                                    zocVar.f = width;
                                                    int height = na7Var3.getHeight();
                                                    zocVar.r = height;
                                                    zocVar.g = height;
                                                    db7 db7Var = arrayList3.size() > 0 ? (db7) arrayList3.get(0) : null;
                                                    if (db7Var != null && (message = db7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            zocVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= ha7Var2.getChildCount()) {
                                                                    ih2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = ha7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof ih2) {
                                                                    ih2Var = (ih2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (ih2Var == null || (x4bVar = ih2Var.E0) == null || (imageReceiver3 = x4bVar.d) == null) {
                                                                na7Var = na7Var3;
                                                                ga7Var = ga7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (iibVar != null) {
                                                                        Matrix matrix = iibVar.n0;
                                                                        if (iibVar.K) {
                                                                            matrix.reset();
                                                                            if (ha7Var2.getChildCount() == 1) {
                                                                                view3 = ha7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yd2 ? ((yd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, iibVar.k0), imageReceiver2.O0 / Math.max(1, iibVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((iibVar.k0 * max) / 2.0f), imageReceiver2.s() - ((iibVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(ga7Var.getX(), ga7Var.getY());
                                                                                matrix.postTranslate(ha7Var2.getX(), ha7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(na7Var.getScaleX(), na7Var.getScaleY(), na7Var.getPivotX(), na7Var.getPivotY());
                                                                                matrix.postRotate(na7Var.getRotation(), na7Var.getPivotX(), na7Var.getPivotY());
                                                                                matrix.postTranslate(na7Var.getX(), na7Var.getY());
                                                                                matrix.postScale(1.0f / p58Var.getWidth(), 1.0f / p58Var.getHeight());
                                                                                matrix.postScale(iibVar.i0, iibVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(zocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                zocVar.q = view.getWidth();
                                                                zocVar.r = view.getHeight();
                                                                zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                                                zocVar.g = (view.getHeight() * scaleY2) / p58Var.getMeasuredHeight();
                                                                zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / p58Var.getMeasuredWidth();
                                                                zocVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / p58Var.getMeasuredHeight();
                                                                zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                zocVar.y = ((view.getWidth() / 2.0f) + x2) / p58Var.getMeasuredWidth();
                                                                zocVar.z = ((view.getHeight() / 2.0f) + y2) / p58Var.getMeasuredHeight();
                                                                zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                                                zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                                                zocVar.v = scaleX;
                                                                if (h74Var instanceof na7) {
                                                                }
                                                                mediaArea = zocVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) g7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = bm.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + ih2Var.getX() + ha7Var2.getX() + ih2Var.z0;
                                                                    float s = imageReceiver3.s() + ih2Var.getY() + ha7Var2.getY() + ih2Var.A0;
                                                                    zoc zocVar2 = new zoc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    zocVar2.a = (byte) 0;
                                                                    zocVar2.f = M;
                                                                    zocVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    zocVar2.B = document2;
                                                                    zocVar2.C = starGift;
                                                                    xf4.H(ilc.t0);
                                                                    zocVar2.j = xf4.M(document2, true).getAbsolutePath();
                                                                    if (db7.M2(document2, true) || o0(document2)) {
                                                                        boolean M25 = db7.M2(document2, true);
                                                                        zocVar2.b = (byte) (zocVar2.b | (M25 ? (byte) 1 : (byte) 4));
                                                                        gb9 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (M25 || o0(document2))) {
                                                                            r21 = y3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            u58Var.H0 = u58Var.H0.multiply(valueOf3).divide(u58Var.H0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    zocVar2.q = i15;
                                                                    zocVar2.r = i15;
                                                                    zocVar2.f = (M * scaleX2) / p58Var.getMeasuredWidth();
                                                                    zocVar2.g = (M * scaleY3) / p58Var.getMeasuredHeight();
                                                                    zocVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    zocVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float w = ss9.w(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    na7Var = na7Var3;
                                                                    ga7Var = ga7Var3;
                                                                    view = childAt;
                                                                    double d2 = w;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double w2 = ss9.w(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    zocVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * w2)) + zocVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * w2) + (Math.sin(rotation) * d2) + zocVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + zocVar2.c;
                                                                    zocVar2.c = f9;
                                                                    zocVar2.d = (f8 * scaleY3) + cos;
                                                                    zocVar2.c = f9 / p58Var.getMeasuredWidth();
                                                                    zocVar2.d /= p58Var.getMeasuredHeight();
                                                                    zocVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    zocVar2.v = scaleX2;
                                                                    arrayList.add(zocVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    na7Var = na7Var3;
                                                                    ga7Var = ga7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(zocVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                zocVar.q = view.getWidth();
                                                                zocVar.r = view.getHeight();
                                                                zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                                                zocVar.g = (view.getHeight() * scaleY22) / p58Var.getMeasuredHeight();
                                                                zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / p58Var.getMeasuredWidth();
                                                                zocVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / p58Var.getMeasuredHeight();
                                                                zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                zocVar.y = ((view.getWidth() / 2.0f) + x22) / p58Var.getMeasuredWidth();
                                                                zocVar.z = ((view.getHeight() / 2.0f) + y22) / p58Var.getMeasuredHeight();
                                                                zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                                                zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                                                zocVar.v = scaleX;
                                                                if (h74Var instanceof na7) {
                                                                }
                                                                mediaArea = zocVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    na7Var = na7Var3;
                                                    ga7Var = ga7Var3;
                                                    view = childAt;
                                                    if (db7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        zocVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) zocVar.N).channel = oj7.s1(i8).h1(-iib.p(db7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) zocVar.N;
                                                        Boolean C = iib.C(db7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? db7Var.k.fwd_from.channel_post : db7Var.f1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        zocVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(zocVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    zocVar.q = view.getWidth();
                                                    zocVar.r = view.getHeight();
                                                    zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                                    zocVar.g = (view.getHeight() * scaleY222) / p58Var.getMeasuredHeight();
                                                    zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / p58Var.getMeasuredWidth();
                                                    zocVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / p58Var.getMeasuredHeight();
                                                    zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    zocVar.y = ((view.getWidth() / 2.0f) + x222) / p58Var.getMeasuredWidth();
                                                    zocVar.z = ((view.getHeight() / 2.0f) + y222) / p58Var.getMeasuredHeight();
                                                    zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                                    zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                                    zocVar.v = scaleX;
                                                    if (h74Var instanceof na7) {
                                                    }
                                                    mediaArea = zocVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(zocVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                zocVar.q = view.getWidth();
                                                zocVar.r = view.getHeight();
                                                zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                                zocVar.g = (view.getHeight() * scaleY2222) / p58Var.getMeasuredHeight();
                                                zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / p58Var.getMeasuredWidth();
                                                zocVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / p58Var.getMeasuredHeight();
                                                zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                zocVar.y = ((view.getWidth() / 2.0f) + x2222) / p58Var.getMeasuredWidth();
                                                zocVar.z = ((view.getHeight() / 2.0f) + y2222) / p58Var.getMeasuredHeight();
                                                zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                                zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                                zocVar.v = scaleX;
                                                if (h74Var instanceof na7) {
                                                }
                                                mediaArea = zocVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            u58Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            p58Var2 = p58Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(zocVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    zocVar.q = view.getWidth();
                                    zocVar.r = view.getHeight();
                                    zocVar.f = (view.getWidth() * scaleX) / p58Var.getMeasuredWidth();
                                    zocVar.g = (view.getHeight() * scaleY22222) / p58Var.getMeasuredHeight();
                                    zocVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / p58Var.getMeasuredWidth();
                                    zocVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / p58Var.getMeasuredHeight();
                                    zocVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    zocVar.y = ((view.getWidth() / 2.0f) + x22222) / p58Var.getMeasuredWidth();
                                    zocVar.z = ((view.getHeight() / 2.0f) + y22222) / p58Var.getMeasuredHeight();
                                    zocVar.w = zocVar.q / p58Var.getMeasuredWidth();
                                    zocVar.x = zocVar.r / p58Var.getMeasuredHeight();
                                    zocVar.v = scaleX;
                                    if (h74Var instanceof na7) {
                                    }
                                    mediaArea = zocVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    p58Var = p58Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && zocVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / p58Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(zocVar.c * p58Var.getMeasuredWidth(), zocVar.d * p58Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((zocVar.f / 2.0f) / view.getScaleX()) * p58Var.getMeasuredWidth(), ((zocVar.g / 2.0f) / view.getScaleY()) * p58Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof awb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof na7) {
                                                    na7 na7Var4 = (na7) view2;
                                                    ha7 ha7Var3 = na7Var4.t0;
                                                    boolean z14 = true;
                                                    na7Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < ha7Var3.getChildCount()) {
                                                        View childAt3 = ha7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yd2) {
                                                            ((yd2) childAt3).bd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    na7Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < ha7Var3.getChildCount()) {
                                                        View childAt4 = ha7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof yd2) {
                                                            ((yd2) childAt4).bd = z15;
                                                        }
                                                        i18++;
                                                        z15 = false;
                                                    }
                                                } else {
                                                    view2.draw(canvas3);
                                                }
                                            } else {
                                                int scaleX3 = (int) (view2.getScaleX() * view2.getWidth());
                                                int scaleY4 = (int) (view2.getScaleY() * view2.getHeight());
                                                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                                Bitmap a = zd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    cg4.f(e);
                                                }
                                                a.recycle();
                                            }
                                            canvas3.restore();
                                        }
                                        i16++;
                                        canvas2 = canvas;
                                        view = view2;
                                    }
                                    if (imageReceiver != null) {
                                        b = 1;
                                        i3 = 0;
                                        imageReceiver.v0(true, false);
                                        i7 = i5 + 1;
                                        u58Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        p58Var2 = p58Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                u58Var = this;
                                b2 = b;
                                i6 = i3;
                                p58Var2 = p58Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((yd1) h74Var).y(p58Var2.getMeasuredWidth(), p58Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        p58Var = p58Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        u58Var = this;
                        b2 = b;
                        i6 = i3;
                        p58Var2 = p58Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = o58Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        u58Var.H0 = BigInteger.ONE;
        i2 = 0;
        while (i < p58Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.e0.a() || this.Q1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.V1) {
            D0(0);
        }
        if (z) {
            p54 p54Var = this.U1;
            if (p54Var == null || p54Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.U1.getMeasuredHeight());
            ofFloat.addUpdateListener(new p48(this, b));
            this.X1 = true;
            ofFloat.addListener(new i58(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        p54 p54Var;
        if (!this.V1 && (p54Var = this.U1) != null && p54Var.getVisibility() != 8) {
            this.U1.setVisibility(8);
        }
        int i = this.Y1;
        this.Y1 = 0;
        if (i != 0) {
            this.p1.a();
        }
    }

    @Override // f74
    public final boolean o() {
        return !(this.k0 instanceof na7);
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.f(null);
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
            td1Var.a.l(false);
        }
        this.N1.l(false);
        md9 md9Var = this.A1;
        if (md9Var != null) {
            bm.E2(md9Var);
            this.A1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        od1 od1Var;
        this.h0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.i0.a;
        h74 h74Var = this.k0;
        if (h74Var != null) {
            h74Var.m();
        }
        measureChild(this.u0, i, i2);
        measureChild(this.E0, i, i2);
        measureChild(this.w0, i, i2);
        td1 td1Var = this.L1;
        if (td1Var != null && (od1Var = td1Var.e) != null) {
            od1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.v0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.Y1 - this.n1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.t0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.h0 = false;
        if (bm.M(20.0f) >= 0 && !this.V1 && !this.X1) {
            this.h0 = true;
            n0();
            this.h0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // f74
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(tf8 tf8Var, Integer num) {
        tf8Var.h(num.intValue(), true);
        tf8Var.g();
        setNewColor(num.intValue());
        this.X0.setSelectedColorIndex(tf8Var.d());
        this.u1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.D1) {
            if (this.A1.getReactionsWindow() == null || this.A1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.A1.b();
            return true;
        }
        if (this.c1) {
            C0(false);
            return true;
        }
        if (this.V1) {
            m0(true);
            return true;
        }
        if (!this.l0) {
            return false;
        }
        if (!this.n0) {
            x0(null, true);
            return true;
        }
        this.n0 = false;
        this.p1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }

    @Override // f48
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        x58 x58Var = this.E0;
        if (z || (e21Var instanceof a21)) {
            x58Var.b(0.4f, 1.75f);
        } else {
            x58Var.b(0.05f, 1.0f);
        }
        x58Var.setDrawCenter(!(e21Var instanceof d21));
        o58 o58Var = this.p0;
        if (o58Var.getCurrentBrush() instanceof d21) {
            this.D0 = true;
        }
        o58Var.setBrush(e21Var);
        pqb pqbVar = this.b1;
        int i = pqbVar.a;
        pqbVar.a = tf8.e(this.g1).c();
        pqbVar.c = this.F0.get();
        y0(pqbVar, Integer.valueOf(i), false);
        this.q0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(cn0 cn0Var) {
        this.F1 = cn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.R1 != z) {
            this.R1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            p58 p58Var = this.s0;
            if (i >= p58Var.getChildCount()) {
                return;
            }
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof wdb) {
                ImageReceiver imageReceiver = ((wdb) childAt).z0;
                gb9 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.J(Math.round(((j % y.n()) / y.n()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.z1) {
            this.z1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.m1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    @Override // a48
    public final void t() {
        if (!this.W1 && !this.V1) {
            this.Q1 = true;
            f0(true);
            return;
        }
        if (this.V1) {
            h74 h74Var = this.k0;
            if (h74Var instanceof awb) {
                this.p1.e = true;
                bm.H3(((awb) h74Var).getEditText());
            }
        }
        D0(!this.V1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new nn6((Object) this, (byte) 13), 350L);
        j58 j58Var = new j58(this, getContext(), this.h1, i);
        this.P1 = j58Var;
        ylb ylbVar = this.n1;
        Objects.requireNonNull(ylbVar);
        j58Var.s1 = new jy4((Object) ylbVar, (byte) 28);
        boolean[] zArr = {true};
        j58Var.setOnDismissListener(new v46(this, zArr, i, (byte) 1));
        j58Var.u1 = new y48(this);
        j58Var.E0(new r(this, zArr, j58Var, (byte) 2));
        j58Var.show();
        s0(true);
    }

    @Override // f74
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.p0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = ((y - view2.getPivotY()) / view2.getScaleY()) + view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = pivotY;
    }

    public final void u0(h74 h74Var) {
        this.e0.b(h74Var.getUUID(), new w48(this, h74Var, (byte) 0));
    }

    @Override // pwa, zxb
    public final void updateColors() {
        this.f1.setColor(-15132391);
    }

    @Override // f74
    public final int[] v(h74 h74Var) {
        int i = (int) h74Var.getPosition().x;
        int[] iArr = this.T1;
        iArr[0] = i;
        iArr[1] = (int) h74Var.getPosition().y;
        return iArr;
    }

    public final void v0(h74 h74Var) {
        h74 h74Var2 = this.k0;
        if (h74Var == h74Var2 && h74Var2 != null) {
            h74Var2.l(h74Var2.o0, false);
            x0(null, true);
            if (h74Var instanceof awb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(h74Var);
        W();
        if (h74Var != null) {
            UUID uuid = h74Var.getUUID();
            kjc kjcVar = this.e0;
            kjcVar.b.remove(uuid);
            kjcVar.c.remove(uuid);
            bm.f3(new wrb(kjcVar, (byte) 26));
        }
        x58 x58Var = this.E0;
        w64 w64Var = this.F0;
        x58Var.setValueOverride(w64Var);
        x58Var.setShowPreview(true);
        float f = w64Var.get();
        pqb pqbVar = this.b1;
        pqbVar.c = f;
        y0(pqbVar, null, false);
        if (this.S1 || !(h74Var instanceof qy9)) {
            return;
        }
        zlb zlbVar = ((dlb) this).f2;
        olb olbVar = zlbVar.Y0;
        if (olbVar != null) {
            olbVar.s(null, null, true);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            dlbVar.h0();
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            plbVar.setHasRoundVideo(false);
        }
        iib iibVar = zlbVar.L1;
        if (iibVar != null) {
            File file = iibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                iibVar = zlbVar.L1;
                iibVar.o0 = null;
            }
            if (iibVar.p0 != null) {
                try {
                    new File(zlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                zlbVar.L1.p0 = null;
            }
        }
    }

    @Override // f48
    public final tf8 w() {
        return tf8.e(this.g1);
    }

    public final void w0(h74 h74Var) {
        x0(h74Var, true);
    }

    public final boolean x0(h74 h74Var, boolean z) {
        boolean z2;
        w2c w2cVar;
        w2c w2cVar2;
        md9 md9Var;
        int i;
        boolean z3 = h74Var instanceof awb;
        byte b = 2;
        if (z3 && ((i = this.A0) != -1 ? i != 2 : this.z0 != 2)) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            awb awbVar = (awb) h74Var;
            int gravity = awbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            c48 c48Var = this.M0;
            c48Var.setAlignment(i2);
            m48 typeface = awbVar.getTypeface();
            if (typeface != null) {
                c48Var.setTypeface(typeface.a);
            }
            c48Var.e(awbVar.getType(), true);
            this.v0.invalidate();
        }
        h74 h74Var2 = this.k0;
        if (h74Var2 == null) {
            z2 = false;
        } else {
            if (h74Var2 == h74Var) {
                if (!h74Var.f0) {
                    if (h74Var instanceof pk6) {
                        pk6 pk6Var = (pk6) h74Var;
                        pk6Var.setType((pk6Var.getType() + 1) % pk6Var.getTypesCount());
                        return true;
                    }
                    if (h74Var instanceof b8d) {
                        b8d b8dVar = (b8d) h74Var;
                        b8dVar.setType((b8dVar.getType() + 1) % b8dVar.getTypesCount());
                        return true;
                    }
                    if (h74Var instanceof ld6) {
                        ld6 ld6Var = (ld6) h74Var;
                        ad6 ad6Var = ld6Var.s0;
                        if (ad6Var.e()) {
                            ad6Var.setPreviewType(ad6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        ld6Var.setType(ld6Var.getNextType());
                        return true;
                    }
                    if (!this.l0) {
                        if (h74Var instanceof awb) {
                            this.n0 = true;
                            i0();
                            return true;
                        }
                        if (!(h74Var instanceof xc9)) {
                            G0(h74Var2);
                            return true;
                        }
                        xc9 xc9Var = (xc9) h74Var;
                        if (this.D1 && this.B1 == h74Var) {
                            xc9Var.q(true);
                            return true;
                        }
                        xc9 xc9Var2 = this.B1;
                        if (xc9Var2 != null && xc9Var2 != xc9Var && (md9Var = this.A1) != null) {
                            md9Var.animate().alpha(0.0f).setListener(new g58(md9Var, r2));
                            this.A1 = null;
                            this.D1 = false;
                            this.C1 = 0.0f;
                        }
                        if (this.A1 == null) {
                            md9 md9Var2 = new md9(2, this.g1, new yv0(new s83(), b), getContext(), LaunchActivity.Q());
                            this.A1 = md9Var2;
                            gn0 gn0Var = new gn0(this.F1, md9Var2, 0, false);
                            this.A1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                            this.n1.addView(this.A1, l3f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(hp2.o(-16777216, uv7.E1));
                            this.A1.setDelegate(new h58(this, gn0Var, paint));
                            this.A1.m(null, null, true);
                        }
                        this.A1.setFragment(LaunchActivity.Q());
                        this.B1 = xc9Var;
                        I0(true);
                        return true;
                    }
                    if (h74Var2 instanceof awb) {
                        bm.H3(((awb) h74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            h74Var2.l(h74Var2.o0, false);
            h74 h74Var3 = this.k0;
            if (h74Var3 instanceof awb) {
                ((awb) h74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.w1(((awb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((h74Var3 instanceof qy9) && (w2cVar2 = ((dlb) this).f2.a1) != null) {
                w2cVar2.l(false);
            }
            z2 = true;
        }
        h74 h74Var4 = this.k0;
        this.k0 = h74Var;
        if ((h74Var4 instanceof awb) && TextUtils.isEmpty(((awb) h74Var4).getText()) && !(h74Var4 instanceof yd1)) {
            v0(h74Var4);
        }
        h74 h74Var5 = this.k0;
        if (h74Var4 != h74Var5 && (h74Var5 instanceof qy9) && (w2cVar = ((dlb) this).f2.a1) != null) {
            w2cVar.l(true);
        }
        h74 h74Var6 = this.k0;
        w64 w64Var = this.F0;
        pqb pqbVar = this.b1;
        x58 x58Var = this.E0;
        if (h74Var6 != null) {
            d58 d58Var = this.r0;
            h74Var6.o0 = d58Var;
            h74Var6.l(d58Var, true);
            h74 h74Var7 = this.k0;
            if (h74Var7 instanceof awb) {
                awb awbVar2 = (awb) h74Var7;
                awbVar2.getSwatch().c = pqbVar.c;
                awbVar2.B0 = false;
                z0(awbVar2.getSwatch());
                float f = (int) (this.i0.a / 9.0f);
                setTextWeightRange(awbVar2);
                x58Var.setValueOverride(new z46(awbVar2, f, z4 ? (byte) 1 : (byte) 0));
                x58Var.setShowPreview(false);
            } else {
                x58Var.setValueOverride(w64Var);
                x58Var.setShowPreview(true);
                pqbVar.c = w64Var.get();
                y0(pqbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.C0;
            if (valueAnimator2 != null && this.A0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(0);
            x58Var.setValueOverride(w64Var);
            x58Var.setShowPreview(true);
            pqbVar.c = w64Var.get();
            y0(pqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(pqb pqbVar, Integer num, boolean z) {
        pqb pqbVar2 = this.b1;
        if (pqbVar2 != pqbVar) {
            pqbVar2.a = pqbVar.a;
            pqbVar2.b = pqbVar.b;
            pqbVar2.c = pqbVar.c;
            int i = this.g1;
            tf8.e(i).h(pqbVar.a, true);
            tf8.e(i).j(pqbVar.c);
        }
        int i2 = pqbVar.a;
        o58 o58Var = this.p0;
        o58Var.setColor(i2);
        o58Var.setBrushSize(pqbVar.c);
        int i3 = pqbVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            q58 q58Var = this.u0;
            if (q58Var != null) {
                q58Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new f64(this, num, i3, b));
            duration.start();
        }
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            if (this.K1) {
                return;
            }
            ((awb) h74Var).setSwatch(new pqb(pqbVar.b, pqbVar.c, pqbVar.a));
            return;
        }
        if (z) {
            if (h74Var instanceof pk6) {
                ((pk6) h74Var).setColor(pqbVar.a);
                ((pk6) this.k0).setType(3);
            } else if (h74Var instanceof b8d) {
                ((b8d) h74Var).setColor(pqbVar.a);
                ((b8d) this.k0).setType(3);
            } else if (h74Var instanceof ld6) {
                ((ld6) h74Var).setColor(pqbVar.a);
                ((ld6) this.k0).setType(0);
            }
        }
    }

    @Override // f48
    public final void z() {
        H0(new x48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(pqb pqbVar) {
        y0(pqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
