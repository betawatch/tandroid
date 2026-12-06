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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class q38 extends lua implements b28, l64, x18, jua, gjb {
    public float A0;
    public ta9 A1;
    public ValueAnimator B0;
    public float B1;
    public boolean C0;
    public boolean C1;
    public final t38 D0;
    public boolean D1;
    public final pm4 E0;
    public wm0 E1;
    public final int F0;
    public final r10 F1;
    public BigInteger G0;
    public final zib G1;
    public TextView H0;
    public boolean H1;
    public TextView I0;
    public ObjectAnimator I1;
    public TextView J0;
    public boolean J1;
    public final c28 K0;
    public final ld1 K1;
    public final z18 L0;
    public final ufb L1;
    public final k28 M0;
    public final xu4 M1;
    public final ImageView N0;
    public final float[] N1;
    public final TextView O0;
    public f38 O1;
    public final TextView P0;
    public boolean P1;
    public final TextView Q0;
    public boolean Q1;
    public final Paint R0;
    public boolean R1;
    public final Paint S0;
    public final int[] S1;
    public float T0;
    public w44 T1;
    public boolean U0;
    public boolean U1;
    public jxa V0;
    public boolean V1;
    public final a38 W0;
    public boolean W1;
    public final Paint X0;
    public int X1;
    public final Paint Y0;
    public boolean Y1;
    public final Paint Z0;
    public int Z1;
    public final p18 a0;
    public final znb a1;
    public int a2;
    public final u18 b0;
    public boolean b1;
    public int b2;
    public final Bitmap c0;
    public jxa c1;
    public boolean c2;
    public final xgc d0;
    public float d1;
    public final br3 e0;
    public final Paint e1;
    public final us6 f0;
    public final int f1;
    public boolean g0;
    public final dp5 g1;
    public fua h0;
    public o8 h1;
    public boolean i0;
    public p38 i1;
    public n64 j0;
    public Rect j1;
    public boolean k0;
    public Runnable k1;
    public int l0;
    public Runnable l1;
    public boolean m0;
    public final jjb m1;
    public final boolean n0;
    public AnimatorSet n1;
    public final k38 o0;
    public final b38 o1;
    public final vb p0;
    public ufb p1;
    public final z28 q0;
    public ArrayList q1;
    public final l38 r0;
    public int r1;
    public final FrameLayout s0;
    public int s1;
    public final m38 t0;
    public oo2 t1;
    public final z28 u0;
    public final boolean u1;
    public final FrameLayout v0;
    public final File v1;
    public h7 w0;
    public final boolean w1;
    public final View x0;
    public final boolean x1;
    public int y0;
    public boolean y1;
    public int z0;
    public ib9 z1;

    public q38(Context context, boolean z, File file, boolean z2, boolean z3, jjb jjbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ufb ufbVar, int i3, int i4, us6 us6Var, wm0 wm0Var, b83 b83Var, r10 r10Var, zib zibVar) {
        super(context, activity);
        br3 br3Var;
        wm0 wm0Var2;
        int i5;
        this.y0 = 0;
        this.z0 = -1;
        final oib oibVar = (oib) this;
        pm4 pm4Var = new pm4(oibVar);
        this.E0 = pm4Var;
        Paint paint = new Paint(1);
        this.R0 = paint;
        Paint paint2 = new Paint(1);
        this.S0 = paint2;
        this.X0 = new Paint(1);
        this.Y0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.Z0 = paint3;
        znb znbVar = new znb(1.0f, 0.016773745f, -1);
        this.a1 = znbVar;
        this.e1 = new Paint(1);
        xu4 xu4Var = new xu4((Object) oibVar, (byte) 18);
        this.M1 = xu4Var;
        this.N1 = new float[2];
        this.Q1 = false;
        this.S1 = new int[2];
        new q97(oibVar, (byte) 5);
        setDelegate(this);
        this.E1 = wm0Var;
        this.F1 = r10Var;
        this.u1 = z;
        this.v1 = file;
        this.w1 = z2;
        this.x1 = z3;
        this.m1 = jjbVar;
        this.r1 = i3;
        this.s1 = i4;
        this.G1 = zibVar;
        this.f1 = i;
        if (z2 && !z3 && ufbVar != null && ufbVar.L != null && !ufbVar.v()) {
            this.L1 = ufbVar;
            File file2 = ufbVar.L;
            ld1 ld1Var = (file2 != null && file2.exists() && DictationAsr.H(i)) ? new ld1(file2, xu4Var) : null;
            this.K1 = ld1Var;
            if (ld1Var != null) {
                ld1Var.d = new p28(oibVar, (byte) 0);
            }
        }
        dp5 dp5Var = new dp5(b83Var);
        this.g1 = dp5Var;
        this.f0 = us6Var;
        this.n0 = context instanceof BubbleActivity;
        pd8 e = pd8.e(i);
        e.i(0, true);
        znbVar.a = e.c();
        znbVar.c = e.i;
        br3 br3Var2 = new br3("Paint", true);
        this.e0 = br3Var2;
        this.c0 = bitmap;
        this.F0 = i2;
        xgc xgcVar = new xgc();
        this.d0 = xgcVar;
        xgcVar.a = new sq6(oibVar, (byte) 25);
        View view = new View(context);
        this.x0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        a48 a48Var = new a48(getPaintingSize(), null, i2, wm0Var);
        if (ufbVar == null || !ufbVar.u) {
            br3Var = br3Var2;
            wm0Var2 = wm0Var;
        } else {
            br3Var = br3Var2;
            wm0Var2 = null;
        }
        k38 k38Var = new k38(oibVar, context, a48Var, bitmap, bitmap2, wm0Var2);
        this.o0 = k38Var;
        k38Var.setDelegate(new ad3((Object) oibVar, (byte) 26));
        k38Var.setUndoStore(xgcVar);
        k38Var.setQueue(br3Var);
        k38Var.setVisibility(4);
        vb vbVar = new vb((byte) 24, context, oibVar);
        this.p0 = vbVar;
        vbVar.setVisibility(4);
        l38 l38Var = new l38(oibVar, context, new kt4((Object) oibVar, (byte) 20));
        this.r0 = l38Var;
        this.p1 = ufbVar;
        this.q1 = arrayList;
        if (this.r1 > 0 && this.s1 > 0) {
            B0();
        }
        l38Var.setVisibility(4);
        this.q0 = new z28(oibVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.s0 = frameLayout;
        frameLayout.setPadding(ul.M(4.0f), ul.M(12.0f), ul.M(4.0f), ul.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, n0f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.N0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
        final byte b = 1;
        imageView.setBackground(svb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: q28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                oib oibVar2 = oibVar;
                switch (b2) {
                    case 0:
                        if (!oibVar2.b1) {
                            if (!oibVar2.U1) {
                                if (!oibVar2.k0) {
                                    Runnable runnable = oibVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    oibVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                oibVar2.m0(true);
                                break;
                            }
                        } else {
                            oibVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        k38 k38Var2 = oibVar2.o0;
                        if (k38Var2 != null && (k38Var2.getCurrentBrush() instanceof y11)) {
                            k38Var2.b();
                            oibVar2.K0.setSelectedIndex(1);
                            oibVar2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            oibVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        k38 k38Var3 = oibVar2.o0;
                        xgc xgcVar2 = oibVar2.d0;
                        if (xgcVar2.a()) {
                            if (k38Var3 != null && (k38Var3.getCurrentBrush() instanceof y11)) {
                                k38Var3.b();
                                oibVar2.K0.setSelectedIndex(1);
                                oibVar2.s((z11) z11.a.get(0));
                            }
                            if (k38Var3 != null) {
                                k38Var3.a();
                            }
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            oibVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n64 n64Var = oibVar2.j0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (oibVar2.U1) {
                            oibVar2.m0(false);
                        }
                        oibVar2.v0(oibVar2.j0);
                        oibVar2.x0(null, true);
                        break;
                    default:
                        oibVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, n0f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(svb.f0(822083583, 7, -1));
        linearLayout.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131746942, null));
        linearLayout.addView(xg4.k(context, R.drawable.photo_zoomout), n0f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, n0f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new b20((byte) 12));
        frameLayout.addView(linearLayout, n0f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.O0 = textView2;
        textView2.setBackground(svb.f0(822083583, 7, -1));
        textView2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        textView2.setText(fg6.M0(2131746954, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 16.0f);
        final byte b2 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: q28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                oib oibVar2 = oibVar;
                switch (b22) {
                    case 0:
                        if (!oibVar2.b1) {
                            if (!oibVar2.U1) {
                                if (!oibVar2.k0) {
                                    Runnable runnable = oibVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    oibVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                oibVar2.m0(true);
                                break;
                            }
                        } else {
                            oibVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        k38 k38Var2 = oibVar2.o0;
                        if (k38Var2 != null && (k38Var2.getCurrentBrush() instanceof y11)) {
                            k38Var2.b();
                            oibVar2.K0.setSelectedIndex(1);
                            oibVar2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            oibVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        k38 k38Var3 = oibVar2.o0;
                        xgc xgcVar2 = oibVar2.d0;
                        if (xgcVar2.a()) {
                            if (k38Var3 != null && (k38Var3.getCurrentBrush() instanceof y11)) {
                                k38Var3.b();
                                oibVar2.K0.setSelectedIndex(1);
                                oibVar2.s((z11) z11.a.get(0));
                            }
                            if (k38Var3 != null) {
                                k38Var3.a();
                            }
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            oibVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n64 n64Var = oibVar2.j0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (oibVar2.U1) {
                            oibVar2.m0(false);
                        }
                        oibVar2.v0(oibVar2.j0);
                        oibVar2.x0(null, true);
                        break;
                    default:
                        oibVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = er8.l(frameLayout, textView2, n0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.P0 = l;
        l.setBackground(svb.f0(822083583, 7, -1));
        l.setText(fg6.M0(2131752059, null));
        l.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(ul.o());
        l.setTextSize(1, 16.0f);
        final byte b3 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: q28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                oib oibVar2 = oibVar;
                switch (b22) {
                    case 0:
                        if (!oibVar2.b1) {
                            if (!oibVar2.U1) {
                                if (!oibVar2.k0) {
                                    Runnable runnable = oibVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    oibVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                oibVar2.m0(true);
                                break;
                            }
                        } else {
                            oibVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        k38 k38Var2 = oibVar2.o0;
                        if (k38Var2 != null && (k38Var2.getCurrentBrush() instanceof y11)) {
                            k38Var2.b();
                            oibVar2.K0.setSelectedIndex(1);
                            oibVar2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            oibVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        k38 k38Var3 = oibVar2.o0;
                        xgc xgcVar2 = oibVar2.d0;
                        if (xgcVar2.a()) {
                            if (k38Var3 != null && (k38Var3.getCurrentBrush() instanceof y11)) {
                                k38Var3.b();
                                oibVar2.K0.setSelectedIndex(1);
                                oibVar2.s((z11) z11.a.get(0));
                            }
                            if (k38Var3 != null) {
                                k38Var3.a();
                            }
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            oibVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n64 n64Var = oibVar2.j0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (oibVar2.U1) {
                            oibVar2.m0(false);
                        }
                        oibVar2.v0(oibVar2.j0);
                        oibVar2.x0(null, true);
                        break;
                    default:
                        oibVar2.x0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = er8.l(frameLayout, l, n0f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.Q0 = l2;
        l2.setBackground(svb.f0(822083583, 7, -1));
        l2.setText(fg6.M0(2131751312, null));
        l2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(ul.o());
        l2.setTextSize(1, 16.0f);
        final byte b4 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: q28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                oib oibVar2 = oibVar;
                switch (b22) {
                    case 0:
                        if (!oibVar2.b1) {
                            if (!oibVar2.U1) {
                                if (!oibVar2.k0) {
                                    Runnable runnable = oibVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    oibVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                oibVar2.m0(true);
                                break;
                            }
                        } else {
                            oibVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        k38 k38Var2 = oibVar2.o0;
                        if (k38Var2 != null && (k38Var2.getCurrentBrush() instanceof y11)) {
                            k38Var2.b();
                            oibVar2.K0.setSelectedIndex(1);
                            oibVar2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            oibVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        k38 k38Var3 = oibVar2.o0;
                        xgc xgcVar2 = oibVar2.d0;
                        if (xgcVar2.a()) {
                            if (k38Var3 != null && (k38Var3.getCurrentBrush() instanceof y11)) {
                                k38Var3.b();
                                oibVar2.K0.setSelectedIndex(1);
                                oibVar2.s((z11) z11.a.get(0));
                            }
                            if (k38Var3 != null) {
                                k38Var3.a();
                            }
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            oibVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n64 n64Var = oibVar2.j0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (oibVar2.U1) {
                            oibVar2.m0(false);
                        }
                        oibVar2.v0(oibVar2.j0);
                        oibVar2.x0(null, true);
                        break;
                    default:
                        oibVar2.x0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, n0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        m38 m38Var = new m38(oibVar, context, e);
        this.t0 = m38Var;
        m38Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), 0);
        m38Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(m38Var, n0f.e(-1, yt7.o1, 80));
        c28 c28Var = new c28(context, (ufbVar == null || ufbVar.v() || ufbVar.u || wm0Var == null) ? false : true);
        this.K0 = c28Var;
        c28Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        c28Var.setDelegate(this);
        c28Var.setSelectedIndex(1);
        m38Var.addView(c28Var, n0f.c(48.0f, -1));
        z18 z18Var = new z18(context);
        this.L0 = z18Var;
        z18Var.setPadding(ul.M(16.0f), 0, ul.M(8.0f), 0);
        z18Var.setVisibility(8);
        z18Var.setDelegate(this);
        final byte b5 = 1;
        post(new Runnable() { // from class: r28
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i6 = i;
                oib oibVar2 = oibVar;
                switch (b6) {
                    case 0:
                        znb znbVar2 = oibVar2.a1;
                        oibVar2.z0(znbVar2);
                        pd8.e(i6).j(znbVar2.c);
                        break;
                    default:
                        oibVar2.L0.setTypeface(pd8.e(i6).j);
                        break;
                }
            }
        });
        z18Var.setAlignment(pd8.e(i).g);
        m38Var.addView(z18Var, n0f.c(48.0f, -1));
        z28 z28Var = new z28(oibVar, context, (byte) 0);
        this.u0 = z28Var;
        addView(z28Var, n0f.c(-1.0f, -1));
        k28 k28Var = new k28(context);
        this.M0 = k28Var;
        k28Var.setVisibility(8);
        k28Var.setOnItemClickListener(new hk4(oibVar, (byte) 15));
        z18Var.setTypefaceListView(k28Var);
        z28Var.addView(k28Var, n0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(svb.w0(svb.G8, dp5Var));
        a38 a38Var = new a38(oibVar, context);
        this.W0 = a38Var;
        a38Var.setVisibility(8);
        a38Var.setColorPalette(pd8.e(i));
        a38Var.setColorListener(new yw(oibVar, (byte) 11));
        m38Var.addView(a38Var, n0f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        p18 p18Var = new p18(context);
        this.a0 = p18Var;
        p18Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        p18Var.setBackground(svb.f0(1090519039, 1, -1));
        m38Var.addView(p18Var, n0f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b6 = 0;
        p18Var.setOnClickListener(new View.OnClickListener() { // from class: q28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b6;
                oib oibVar2 = oibVar;
                switch (b22) {
                    case 0:
                        if (!oibVar2.b1) {
                            if (!oibVar2.U1) {
                                if (!oibVar2.k0) {
                                    Runnable runnable = oibVar2.l1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    oibVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                oibVar2.m0(true);
                                break;
                            }
                        } else {
                            oibVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        k38 k38Var2 = oibVar2.o0;
                        if (k38Var2 != null && (k38Var2.getCurrentBrush() instanceof y11)) {
                            k38Var2.b();
                            oibVar2.K0.setSelectedIndex(1);
                            oibVar2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            oibVar2.d0.c();
                            break;
                        }
                        break;
                    case 2:
                        k38 k38Var3 = oibVar2.o0;
                        xgc xgcVar2 = oibVar2.d0;
                        if (xgcVar2.a()) {
                            if (k38Var3 != null && (k38Var3.getCurrentBrush() instanceof y11)) {
                                k38Var3.b();
                                oibVar2.K0.setSelectedIndex(1);
                                oibVar2.s((z11) z11.a.get(0));
                            }
                            if (k38Var3 != null) {
                                k38Var3.a();
                            }
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            oibVar2.r0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        n64 n64Var = oibVar2.j0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (oibVar2.U1) {
                            oibVar2.m0(false);
                        }
                        oibVar2.v0(oibVar2.j0);
                        oibVar2.x0(null, true);
                        break;
                    default:
                        oibVar2.x0(null, true);
                        break;
                }
            }
        });
        u18 u18Var = new u18(context);
        this.b0 = u18Var;
        u18Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        u18Var.setBackground(svb.f0(1090519039, 1, -1));
        u18Var.setOnClickListener(new j05(oibVar, context, e, (byte) 12));
        m38Var.addView(u18Var, n0f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t38 t38Var = new t38(context);
        this.D0 = t38Var;
        t38Var.setColorSwatch(znbVar);
        t38Var.setRenderView(k38Var);
        t38Var.setValueOverride(pm4Var);
        znbVar.c = pm4Var.get();
        final byte b7 = 0;
        t38Var.setOnUpdate(new Runnable() { // from class: r28
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i6 = i;
                oib oibVar2 = oibVar;
                switch (b62) {
                    case 0:
                        znb znbVar2 = oibVar2.a1;
                        oibVar2.z0(znbVar2);
                        pd8.e(i6).j(znbVar2.c);
                        break;
                    default:
                        oibVar2.L0.setTypeface(pd8.e(i6).j);
                        break;
                }
            }
        });
        addView(t38Var, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v0 = frameLayout2;
        addView(frameLayout2, n0f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ul.M(2.0f));
        y0(znbVar, null, false);
        s((z11) z11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = ul.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), ul.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.o1 = new b38(oibVar, jjbVar, new j75(oibVar, jjbVar, (byte) 16));
        iz3.y1 = i5;
    }

    public static void A0(ktb ktbVar, int i) {
        ktbVar.setAlign(i);
        int i2 = 2;
        ktbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = fg6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        ktbVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.y0 == 2 ? this.L0 : this.K0;
    }

    private int getFrameRotation() {
        int i = this.F0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private fua getPaintingSize() {
        fua fuaVar = this.h0;
        if (fuaVar != null) {
            return fuaVar;
        }
        fua fuaVar2 = new fua(1080.0f, 1920.0f);
        this.h0 = fuaVar2;
        return fuaVar2;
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
            l38 l38Var = this.r0;
            if (i >= l38Var.getChildCount()) {
                return;
            }
            View childAt = l38Var.getChildAt(i);
            if (childAt instanceof mbb) {
                ImageReceiver imageReceiver = ((mbb) childAt).z0;
                d99 y = imageReceiver.y();
                ym m = imageReceiver.m();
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
        znb znbVar = this.a1;
        int i2 = znbVar.a;
        znbVar.a = i;
        y0(znbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new un(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.l0 = i;
        n64 n64Var = this.j0;
        if (n64Var instanceof ktb) {
            ((ktb) n64Var).setType(i);
        }
        pd8 e = pd8.e(this.f1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.L0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(n64 n64Var) {
        boolean z = n64Var instanceof qd1;
        t38 t38Var = this.D0;
        if (z) {
            t38Var.b(0.3f, 1.1f);
        } else {
            t38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.w0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.w0.setOrientation(0);
        this.t0.addView(this.w0, n0f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.H0 = textView;
        textView.setText(fg6.M0(2131746952, null).toUpperCase());
        TextView textView2 = this.H0;
        int i = svb.i6;
        dp5 dp5Var = this.g1;
        qwb.R(textView2, svb.f0(svb.w0(i, dp5Var), 7, -1), null, qwb.M(i), dp5Var);
        this.H0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.H0.setTextColor(-1);
        final byte b2 = 1;
        this.H0.setTextSize(1, 14.0f);
        this.H0.setGravity(1);
        this.H0.setTypeface(ul.o());
        this.H0.setSingleLine();
        final byte b3 = 2;
        this.H0.setOnClickListener(new View.OnClickListener(this) { // from class: m28
            public final /* synthetic */ q38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                q38 q38Var = this.b;
                switch (b4) {
                    case 0:
                        q38Var.t0();
                        break;
                    case 1:
                        q38Var.L0(2);
                        if (!(q38Var.j0 instanceof ktb)) {
                            q38Var.P1 = true;
                            q38Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q38Var.k0) {
                            q38Var.L0(0);
                            break;
                        } else {
                            q38Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.w0.addView(this.H0, n0f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.I0 = textView3;
        textView3.setText(fg6.M0(2131746951, null).toUpperCase());
        qwb.R(this.I0, svb.f0(svb.w0(i, dp5Var), 7, -1), null, qwb.M(i), dp5Var);
        this.I0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: m28
            public final /* synthetic */ q38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                q38 q38Var = this.b;
                switch (b4) {
                    case 0:
                        q38Var.t0();
                        break;
                    case 1:
                        q38Var.L0(2);
                        if (!(q38Var.j0 instanceof ktb)) {
                            q38Var.P1 = true;
                            q38Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q38Var.k0) {
                            q38Var.L0(0);
                            break;
                        } else {
                            q38Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(ul.o());
        this.I0.setAlpha(0.6f);
        this.I0.setSingleLine();
        this.w0.addView(this.I0, n0f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.J0 = textView4;
        textView4.setText(fg6.M0(2131746950, null).toUpperCase());
        qwb.R(this.J0, svb.f0(svb.w0(i, dp5Var), 7, -1), null, qwb.M(i), dp5Var);
        this.J0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(ul.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: m28
            public final /* synthetic */ q38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                q38 q38Var = this.b;
                switch (b4) {
                    case 0:
                        q38Var.t0();
                        break;
                    case 1:
                        q38Var.L0(2);
                        if (!(q38Var.j0 instanceof ktb)) {
                            q38Var.P1 = true;
                            q38Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!q38Var.k0) {
                            q38Var.L0(0);
                            break;
                        } else {
                            q38Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.w0.addView(this.J0, n0f.l(1.0f, 0, -2));
    }

    @Override // l64
    public final void A(n64 n64Var) {
        I0(false);
        G0(n64Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, l38] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        jmc jmcVar;
        float f;
        n64 n64Var;
        n64 n64Var2;
        vx3[] vx3VarArr;
        n64 n64Var3;
        ArrayList arrayList = this.q1;
        if (arrayList == null) {
            return;
        }
        ufb ufbVar = this.p1;
        this.p1 = null;
        this.q1 = null;
        int size = arrayList.size();
        boolean z = false;
        qd1 qd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.r0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            jmc jmcVar2 = (jmc) arrayList.get(i2);
            byte b = jmcVar2.a;
            if (b == 11) {
                if (qd1Var != null) {
                    qd1Var.u(jmcVar2.V, jmcVar2.W, jmcVar2.j, jmcVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    qd1 Y = Y();
                    Y.setType(jmcVar2.b);
                    Y.setTypeface(jmcVar2.n);
                    Y.setBaseFontSize(jmcVar2.m);
                    A0(Y, jmcVar2.p);
                    znb swatch = Y.getSwatch();
                    swatch.a = jmcVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(jmcVar2.V, jmcVar2.W, jmcVar2.j, jmcVar2.X);
                    f = 1.0f;
                    i = i2;
                    qd1Var = Y;
                    n64Var3 = Y;
                    jmcVar = jmcVar2;
                    n64Var = n64Var3;
                }
            } else if (b == 0) {
                i38 e0 = e0(jmcVar2.C, jmcVar2.B);
                if ((jmcVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = jmcVar2.q;
                layoutParams.height = jmcVar2.r;
                f = 1.0f;
                i = i2;
                n64Var3 = e0;
                jmcVar = jmcVar2;
                n64Var = n64Var3;
            } else {
                if (b == 1) {
                    ktb f0 = f0(z);
                    f0.setType(jmcVar2.b);
                    f0.setTypeface(jmcVar2.n);
                    f0.setBaseFontSize(jmcVar2.m);
                    SpannableString spannableString = new SpannableString(jmcVar2.j);
                    ArrayList arrayList2 = jmcVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        imc imcVar = (imc) r3.get(r6);
                        Object obj = r3;
                        um umVar = new um(imcVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = imcVar.offset;
                        spannableString.setSpan(umVar, i3, imcVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = yx3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (vx3VarArr = (vx3[]) ((Spanned) m).getSpans(0, m.length(), vx3.class)) != null) {
                        for (vx3 vx3Var : vx3VarArr) {
                            vx3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, jmcVar2.p);
                    znb swatch2 = f0.getSwatch();
                    swatch2.a = jmcVar2.l;
                    f0.setSwatch(swatch2);
                    n64Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        lg8 b0 = b0(jmcVar2.j, false);
                        b0.J0 = jmcVar2.u;
                        b0.D0 = false;
                        if ((jmcVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((jmcVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = jmcVar2.q;
                        layoutParams2.height = jmcVar2.r;
                        n64Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = ufbVar.v;
                        boolean z2 = ufbVar.K;
                        this.P1 = true;
                        f = 1.0f;
                        jmcVar = jmcVar2;
                        n64 h38Var = new h38(this, getContext(), V(), arrayList3, this.E1, z2, this.F1);
                        h38Var.setDelegate(this);
                        r15.addView(h38Var);
                        W();
                        if (jmcVar.q > 0 && jmcVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = h38Var.getLayoutParams();
                            layoutParams3.width = jmcVar.q;
                            layoutParams3.height = jmcVar.r;
                        }
                        n64Var = h38Var;
                    } else {
                        jmcVar = jmcVar2;
                        f = 1.0f;
                        if (b == 3) {
                            ki6 a0 = a0(jmcVar.O, jmcVar.N);
                            int i4 = jmcVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(jmcVar.b);
                            n64Var = a0;
                        } else {
                            if (b == 8) {
                                f5d f5dVar = jmcVar.P;
                                if (f5dVar != null) {
                                    i5d g0 = g0(f5dVar);
                                    int i5 = jmcVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(jmcVar.b);
                                    n64Var = g0;
                                }
                            } else if (b == 7) {
                                gb6 Z = Z(jmcVar.a0);
                                va6 va6Var = Z.s0;
                                int i6 = jmcVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = va6Var.e();
                                int i7 = va6Var.h;
                                int i8 = va6Var.f;
                                if (e) {
                                    va6Var.setPreviewType(jmcVar.b);
                                }
                                byte b2 = jmcVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    va6Var.d();
                                    jmcVar.q = ((int) Math.ceil(va6Var.b0)) + i8 + i8;
                                    jmcVar.r = ((int) Math.ceil(va6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.s1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    n64Var = Z;
                                }
                            } else if (b == 4) {
                                ta9 c0 = c0(false);
                                c0.s(wb9.d(jmcVar.N.reaction), false);
                                if (jmcVar.N.flipped) {
                                    c0.r(false);
                                }
                                n64Var = c0;
                                if (jmcVar.N.dark) {
                                    c0.q(false);
                                    n64Var = c0;
                                }
                            } else if (b == 5 && ufbVar.o0 != null) {
                                rw9 d0 = d0(ufbVar.p0, false);
                                kjb kjbVar = ((oib) this).e2;
                                zib zibVar = kjbVar.Y0;
                                if (zibVar != null) {
                                    zibVar.x = d0;
                                    inc incVar = zibVar.y;
                                    if (incVar != null) {
                                        incVar.z0(d0.w0);
                                    }
                                }
                                ajb ajbVar = kjbVar.d1;
                                if (ajbVar != null) {
                                    ajbVar.setHasRoundVideo(true);
                                }
                                n64Var = d0;
                                if ((jmcVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.f(z3, true);
                                    d0.invalidate();
                                    n64Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                jmcVar = jmcVar2;
                f = 1.0f;
                n64Var = n64Var2;
            }
            n64Var.setX((jmcVar.c * this.r1) - (((f - jmcVar.v) * jmcVar.q) / 2.0f));
            n64Var.setY((jmcVar.d * this.s1) - (((f - jmcVar.v) * jmcVar.r) / 2.0f));
            n64Var.setPosition(new PointF((jmcVar.q / 2.0f) + n64Var.getX(), (jmcVar.r / 2.0f) + n64Var.getY()));
            n64Var.setScale(jmcVar.v);
            n64Var.setRotation((float) (((-jmcVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.b1 != z) {
            this.b1 = z;
            jxa jxaVar = this.c1;
            if (jxaVar != null) {
                jxaVar.d();
            }
            jxa jxaVar2 = new jxa(new ao4(z ? 0.0f : 1000.0f));
            this.c1 = jxaVar2;
            kxa kxaVar = new kxa();
            kxaVar.i = z ? 1000.0f : 0.0f;
            kxaVar.b(1250.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            byte b = 0;
            final boolean[] zArr = {this.o1.c() || this.X1 > 0};
            final float translationY = this.t0.getTranslationY();
            final float alpha = this.b0.getAlpha();
            final ViewGroup barView = getBarView();
            this.c1.b(new yu3() { // from class: n28
                @Override // yu3
                public final void a(jxa jxaVar3, float f, float f2) {
                    float f3;
                    q38 q38Var = q38.this;
                    m38 m38Var = q38Var.t0;
                    float f4 = f / 1000.0f;
                    q38Var.d1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(q38Var.d1, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(q38Var.d1, 0.25f) / 0.25f));
                    a38 a38Var = q38Var.W0;
                    float f6 = q38Var.d1;
                    boolean z2 = z;
                    a38Var.I1(z2, f6);
                    u18 u18Var = q38Var.b0;
                    u18Var.setProgress(q38Var.d1);
                    p18 p18Var = q38Var.a0;
                    p18Var.setProgress(q38Var.d1);
                    q38Var.w0.setTranslationY(ul.M(32.0f) * q38Var.d1);
                    AnimatorSet animatorSet = q38Var.n1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = q38Var.d1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        u18Var.setAlpha(ul.T1(f8, f3, f7));
                        p18Var.setAlpha(ul.T1(f8, z2 ? 1.0f : 0.0f, f7));
                        m38Var.setTranslationY(translationY - ((ul.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    m38Var.invalidate();
                    if (viewGroup == q38Var.L0) {
                        q38Var.u0.invalidate();
                    }
                }
            });
            this.c1.a(new o28(this, z, b));
            this.c1.h();
            if (z) {
                a38 a38Var = this.W0;
                a38Var.setVisibility(0);
                a38Var.setSelectedColorIndex(pd8.e(this.f1).d());
            }
        }
    }

    @Override // x18
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        z18 z18Var = this.L0;
        b38 b38Var = this.o1;
        byte b = 1;
        if (i == 1) {
            w44 w44Var = this.T1;
            boolean z = w44Var != null && w44Var.getVisibility() == 0;
            w44 w44Var2 = this.T1;
            jjb jjbVar = this.m1;
            if (w44Var2 != null && w44Var2.d1 != uic.t0) {
                jjbVar.removeView(w44Var2);
                w44Var2 = null;
                this.T1 = null;
            }
            if (w44Var2 == null) {
                w44 w44Var3 = new w44(null, true, false, false, getContext(), false, null, null, true, this.g1, false, false);
                this.T1 = w44Var3;
                w44Var3.x2 = false;
                w44Var3.V0 = true;
                w44Var3.setVisibility(8);
                if (ul.Q1()) {
                    this.T1.setForseMultiwindowLayout(true);
                }
                this.T1.setDelegate(new j38(this));
                jjbVar.addView(this.T1);
            }
            this.T1.setVisibility(0);
            this.U1 = true;
            w44 w44Var4 = this.T1;
            if (this.Z1 <= 0) {
                if (ul.Q1()) {
                    this.Z1 = ul.M(150.0f);
                } else {
                    this.Z1 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                }
            }
            int i2 = this.a2;
            if (i2 <= 0) {
                if (ul.Q1()) {
                    i2 = ul.M(150.0f);
                    this.a2 = i2;
                } else {
                    i2 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
                    this.a2 = i2;
                }
            }
            Point point = ul.q;
            if (point.x <= point.y) {
                i2 = this.Z1;
            }
            int paddingUnderContainer = jjbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w44Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            w44Var4.setLayoutParams(layoutParams);
            if (!ul.E && !ul.Q1()) {
                n64 n64Var = this.j0;
                if (n64Var instanceof ktb) {
                    ul.v1(((ktb) n64Var).getEditText());
                }
            }
            this.X1 = paddingUnderContainer;
            b38Var.a();
            requestLayout();
            o02 emojiButton = z18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(m02.d, true);
            }
            if (!z) {
                if (this.V1) {
                    this.Y1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, 0.0f);
                    ofFloat.addUpdateListener(new l28(this, b));
                    ofFloat.addListener(new e38(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(jb.w);
                    ofFloat.start();
                }
            }
        } else {
            o02 emojiButton2 = z18Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(m02.e, true);
            }
            w44 w44Var5 = this.T1;
            if (w44Var5 != null) {
                this.U1 = false;
                if (ul.D || ul.E) {
                    w44Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.X1 = 0;
                b38Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(gb6 gb6Var) {
        jgb jgbVar = new jgb(getContext(), this.g1, this.G1, new j75(this, gb6Var, (byte) 18));
        if (gb6Var != null) {
            ua6 ua6Var = gb6Var.w0;
            jgbVar.T1 = true;
            hw3 hw3Var = jgbVar.Q1;
            hw3 hw3Var2 = jgbVar.P1;
            if (ua6Var != null) {
                jgbVar.X1 = ua6Var.d;
                jgbVar.Y1 = false;
                hw3Var2.setText(ua6Var.c);
                hw3Var.setText(ua6Var.b);
                jgbVar.d2 = !TextUtils.isEmpty(ua6Var.b);
                jgbVar.e2 = ua6Var.f;
                jgbVar.f2 = ua6Var.e;
            } else {
                hw3Var2.setText("");
                hw3Var.setText("");
                jgbVar.e2 = true;
                jgbVar.f2 = false;
            }
            String M0 = fg6.M0(2131744237, null);
            g61 g61Var = jgbVar.S1;
            g61Var.i(M0, false, true);
            n94 n94Var = jgbVar.O1;
            if (n94Var != null) {
                n94Var.O(false);
            }
            g61Var.setEnabled(jgbVar.V0(hw3Var2.getText().toString()));
            jgbVar.T1 = false;
        }
        jgbVar.setOnDismissListener(new y28(this, (byte) 1));
        jgbVar.show();
        s0(true);
    }

    public final void F0(ki6 ki6Var, fkc fkcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new g38(this, fkcVar), false, true, false, this.g1);
        b32Var.d3 = new esf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (ki6Var != null && (messageMedia = ki6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            b32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else if (this.u1) {
            b32Var.x4 = this.w1;
            b32Var.y4 = this.v1;
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else {
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        }
        b32Var.setOnDismissListener(new y28(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(n64 n64Var) {
        byte b = 1;
        if (n64Var instanceof u87) {
            o8 o8Var = this.h1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.h1.d(true);
            return;
        }
        int[] iArr = this.S1;
        n64Var.getLocationInWindow(iArr);
        float scaleX = n64Var.getScaleX() * n64Var.getWidth();
        l38 l38Var = this.r0;
        float scaleX2 = l38Var.getScaleX() * scaleX;
        float scaleY = l38Var.getScaleY() * n64Var.getScaleY() * n64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new s28(this, n64Var, b), this, 51, i, i2 - ul.M(32.0f), true);
    }

    public final void H0(Runnable runnable, q38 q38Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.h1;
        if (o8Var != null && o8Var.isShowing()) {
            this.h1.d(true);
            return;
        }
        if (this.i1 == null) {
            this.j1 = new Rect();
            p38 p38Var = new p38(this, getContext());
            this.i1 = p38Var;
            p38Var.setAnimationEnabled(true);
            this.i1.setOnTouchListener(new c7(this, (byte) 12));
            this.i1.setDispatchKeyEventListener(new u28(this));
            this.i1.setShownFromBottom(true);
        }
        p38 p38Var2 = this.i1;
        p38Var2.a0 = z;
        p38Var2.d();
        runnable.run();
        if (this.h1 == null) {
            o8 o8Var2 = new o8(this.i1, -2, -2);
            this.h1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.h1.setOutsideTouchable(true);
            this.h1.setClippingEnabled(true);
            this.h1.setInputMethodMode(2);
            this.h1.setSoftInputMode(0);
            this.h1.getContentView().setFocusableInTouchMode(true);
            this.h1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.i1.measure(View.MeasureSpec.makeMeasureSpec(ul.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(10000.0f), TLObject.FLAG_31));
        this.h1.setFocusable(true);
        int measuredWidth = i2 - (this.i1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.i1.getMeasuredHeight();
        this.h1.showAtLocation(q38Var, i, measuredWidth, measuredHeight);
        o8.i(this.i1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        p38 p38Var3 = this.i1;
        if (z) {
            p38Var3.setBackgroundDrawable(new zm0(new an0(this.E1, p38Var3, 5, false), measuredWidth, measuredHeight, mutate, ul.O(8.3f)));
        } else {
            p38Var3.setBackgroundDrawable(mutate);
            this.i1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.C1 != z) {
            if (z || this.z1 != null) {
                this.C1 = z;
                byte b = 0;
                if (!z) {
                    this.A1 = null;
                    if (this.z1.getReactionsWindow() != null) {
                        this.z1.getReactionsWindow().e();
                    }
                    this.z1.animate().alpha(0.0f).setDuration(150L).setListener(new e38(this, b)).start();
                    return;
                }
                this.z1.k();
                this.z1.setVisibility(0);
                this.z1.setSelectedReaction(this.A1.getCurrentReaction());
                this.z1.getParent().bringChildToFront(this.z1);
                this.D1 = true;
                this.m1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B1, z ? 1.0f : 0.0f);
                this.z1.setTransitionProgress(this.B1);
                ofFloat.addUpdateListener(new l28(this, (byte) 2));
                ofFloat.addListener(new oi4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(n63.g);
                ofFloat.start();
            }
        }
    }

    @Override // lua, kua
    public final int J() {
        return this.o1.l - this.m1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            jxa jxaVar = this.V0;
            if (jxaVar != null) {
                jxaVar.d();
            }
            jxa jxaVar2 = new jxa(new ao4(z ? 0.0f : 1000.0f));
            this.V0 = jxaVar2;
            kxa kxaVar = new kxa();
            kxaVar.i = z ? 1000.0f : 0.0f;
            kxaVar.b(1250.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            if (z) {
                k28 k28Var = this.M0;
                k28Var.setAlpha(0.0f);
                k28Var.setVisibility(0);
            }
            this.V0.b(new l20(this, (byte) 8));
            this.V0.a(new o28(this, z, (byte) 1));
            this.V0.h();
        }
    }

    public final PointF K0(n64 n64Var) {
        float f;
        float f2;
        us6 us6Var = this.f0;
        float f3 = us6Var != null ? 200.0f / us6Var.c : 200.0f;
        float f4 = 0.2f;
        if (n64Var != null) {
            PointF position = n64Var.getPosition();
            float min = Math.min(n64Var.getHeight(), n64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = us6Var != null ? 100.0f / us6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                l38 l38Var = this.r0;
                if (i2 >= l38Var.getChildCount()) {
                    break;
                }
                View childAt = l38Var.getChildAt(i2);
                if (!(childAt instanceof n64) || (childAt instanceof u87)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((n64) childAt).getPosition();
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
        if (this.y0 == i || this.z0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.y0;
        ViewGroup viewGroup = this.L0;
        ViewGroup viewGroup2 = this.K0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.z0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.f1;
        pd8 e = pd8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = pd8.e(i3).c();
        znb znbVar = this.a1;
        znbVar.a = c;
        this.J1 = i != 2;
        y0(znbVar, null, false);
        this.J1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.B0 = duration;
        duration.setInterpolator(n63.f);
        this.B0.addUpdateListener(new id(this, viewGroup3, viewGroup4, (byte) 4));
        this.B0.addListener(new lr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.B0.start();
    }

    @Override // jua
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > ul.M(50.0f) && this.V1 && !ul.E && !ul.Q1()) {
            if (z) {
                this.a2 = i;
                qh7.d1().edit().putInt("kbd_height_land3", this.a2).commit();
            } else {
                this.Z1 = i;
                qh7.d1().edit().putInt("kbd_height", this.Z1).commit();
            }
        }
        boolean z4 = this.U1;
        b38 b38Var = this.o1;
        if (z4) {
            int paddingUnderContainer = this.m1.getPaddingUnderContainer() + (z ? this.a2 : this.Z1);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = ul.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.T1.setLayoutParams(layoutParams);
                this.X1 = layoutParams.height;
                b38Var.a();
                requestLayout();
            }
        }
        if (this.b2 == i && this.c2 == z) {
            return;
        }
        this.b2 = i;
        this.c2 = z;
        boolean z5 = this.V1;
        n64 n64Var = this.j0;
        if (n64Var instanceof ktb) {
            z2 = ((ktb) n64Var).getEditText().isFocused() && b38Var.c();
            this.V1 = z2;
        } else {
            this.V1 = false;
            z2 = false;
        }
        if (z2 && this.U1) {
            D0(0);
        }
        if (this.X1 != 0 && !(z3 = this.V1) && z3 != z5 && !this.U1) {
            this.X1 = 0;
            b38Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.V1 && this.X1 > 0 && this.Y1) {
            this.Y1 = false;
        }
        M0();
    }

    public final void M0() {
        b38 b38Var = this.o1;
        z18 z18Var = this.L0;
        if (z18Var != null) {
            if (b38Var.c()) {
                z18Var.a(R.drawable.input_smile);
            } else if (this.U1) {
                z18Var.a(R.drawable.input_keyboard);
            } else {
                z18Var.a(R.drawable.msg_add);
            }
        }
        boolean z = b38Var.c() || this.U1;
        boolean z2 = !z;
        ul.Q3(1.0f, this.O0, z2, false);
        ul.Q3(1.0f, this.N0, z2, false);
        ul.Q3(1.0f, this.Q0, z, false);
        ul.Q3(1.0f, this.P0, z, false);
    }

    public final void N0() {
        n64 n64Var;
        ObjectAnimator objectAnimator = this.I1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.o0.getParent();
        if (view == null) {
            return;
        }
        b38 b38Var = this.o1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!b38Var.c() || b38Var.d) && this.X1 <= 0) || (n64Var = this.j0) == null) ? 0.0f : view.getScaleY() * (-(n64Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.I1 = ofFloat;
        ofFloat.setDuration(350L);
        this.I1.setInterpolator(n63.h);
        this.I1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        if (this.j0 instanceof ktb) {
            b38 b38Var = this.o1;
            if ((b38Var.c() || this.X1 > 0) && !b38Var.d) {
                z = true;
                View view = this.x0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new tic((byte) 29, this, z)).start();
            }
        }
        z = false;
        View view2 = this.x0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new tic((byte) 29, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new sj7(this, view, (byte) 27)).start();
    }

    public final PointF V() {
        l38 l38Var = this.r0;
        int measuredWidth = l38Var.getMeasuredWidth();
        int measuredHeight = l38Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.s1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.w1;
        l38 l38Var = this.r0;
        boolean z2 = true;
        if (!z && !this.y1) {
            int i = 0;
            loop0: while (true) {
                if (i >= l38Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = l38Var.getChildAt(i);
                boolean z3 = childAt instanceof ktb;
                int i2 = this.f1;
                if (z3) {
                    CharSequence text = ((ktb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (um umVar : (um[]) ((Spanned) text).getSpans(0, text.length(), um.class)) {
                            TLRPC.Document document = umVar.document;
                            if (document == null) {
                                document = jm.e(i2, umVar.getDocumentId());
                            }
                            if (document != null) {
                                jm.g(i2).e(document);
                            }
                            df4.H(i2);
                            if (ufb.u(document, df4.L(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof mbb) {
                    TLRPC.Document sticker = ((mbb) childAt).getSticker();
                    df4.H(i2);
                    if (ufb.u(sticker, df4.L(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof rw9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < l38Var.getChildCount(); i3++) {
            View childAt2 = l38Var.getChildAt(i3);
            if (childAt2 instanceof n64) {
                ((n64) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        qwb.X(textView, svb.E8, this.g1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ul.o());
        textView.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final qd1 Y() {
        fua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        qd1 qd1Var = new qd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new znb(1.0f, this.a1.c, -1));
        float f = paintingSize.a / 9.0f;
        t28 t28Var = new t28(this, (byte) 2);
        qd1Var.y0 = (int) (0.5f * f);
        qd1Var.z0 = (int) (f * 2.0f);
        qd1Var.A0 = t28Var;
        final byte b = 1;
        qd1Var.B0 = true;
        qd1Var.setStickyX(2);
        qd1Var.setDelegate(this);
        qd1Var.setMaxWidth(this.r1 - ul.M(32.0f));
        qd1Var.setTypeface(pd8.e(this.f1).j);
        qd1Var.setType(3);
        ld1 ld1Var = this.K1;
        if (ld1Var != null) {
            ld1Var.b(qd1Var);
        } else {
            final xu4 xu4Var = this.M1;
            Objects.requireNonNull(xu4Var);
            qd1Var.setPositionProvider(new sq6(xu4Var, (byte) 26));
            final byte b2 = 0;
            qd1Var.setOnEditing(new mkc() { // from class: x28
                @Override // mkc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            xu4Var.i(((Boolean) obj).booleanValue());
                            break;
                        default:
                            xu4Var.P(((Long) obj).longValue());
                            break;
                    }
                }
            });
            qd1Var.setOnSeek(new mkc() { // from class: x28
                @Override // mkc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            xu4Var.i(((Boolean) obj).booleanValue());
                            break;
                        default:
                            xu4Var.P(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.r0.addView(qd1Var, n0f.c(-2.0f, -2));
        A0(qd1Var, 1);
        W();
        us6 us6Var = this.f0;
        if (us6Var != null) {
            qd1Var.j(1.0f / us6Var.c);
            qd1Var.f(-(us6Var.k + us6Var.d));
        }
        return qd1Var;
    }

    public final gb6 Z(ua6 ua6Var) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        l38 l38Var = this.r0;
        float measuredWidth = l38Var.getMeasuredWidth() <= 0 ? this.r1 : l38Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - ul.M(58.0f);
        gb6 gb6Var = new gb6(getContext(), K0, this.f1, ua6Var, measuredWidth / 360.0f, M);
        if (K0.x == l38Var.getMeasuredWidth() / 2.0f) {
            gb6Var.setStickyX(2);
        }
        if (K0.y == l38Var.getMeasuredHeight() / 2.0f) {
            gb6Var.setStickyY(2);
        }
        znb znbVar = this.a1;
        if (znbVar != null && (i = znbVar.a) != -47814) {
            gb6Var.setColor(i);
        }
        gb6Var.setDelegate(this);
        gb6Var.setMaxWidth(M);
        l38Var.addView(gb6Var, n0f.c(-2.0f, -2));
        W();
        us6 us6Var = this.f0;
        if (us6Var != null) {
            gb6Var.j(1.0f / us6Var.c);
            gb6Var.f(-(us6Var.k + us6Var.d));
        }
        return gb6Var;
    }

    @Override // b28, x18
    public final void a() {
        C0(true);
    }

    public final ki6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        l38 l38Var = this.r0;
        float measuredWidth = l38Var.getMeasuredWidth() <= 0 ? this.r1 : l38Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - ul.M(58.0f);
        ki6 ki6Var = new ki6(getContext(), K0, this.f1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == l38Var.getMeasuredWidth() / 2.0f) {
            ki6Var.setStickyX(2);
        }
        if (K0.y == l38Var.getMeasuredHeight() / 2.0f) {
            ki6Var.setStickyY(2);
        }
        znb znbVar = this.a1;
        if (znbVar != null && (i = znbVar.a) != -47814) {
            ki6Var.setColor(i);
        }
        ki6Var.setDelegate(this);
        ki6Var.setMaxWidth(M);
        l38Var.addView(ki6Var, n0f.c(-2.0f, -2));
        W();
        us6 us6Var = this.f0;
        if (us6Var != null) {
            ki6Var.j(1.0f / us6Var.c);
            ki6Var.f(-(us6Var.k + us6Var.d));
        }
        return ki6Var;
    }

    @Override // kua, kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G8));
        hashSet.add(Integer.valueOf(svb.h5));
        hashSet.add(Integer.valueOf(svb.j5));
        hashSet.add(Integer.valueOf(svb.r5));
        hashSet.add(Integer.valueOf(svb.zf));
        hashSet.add(Integer.valueOf(svb.Cf));
        hashSet.add(Integer.valueOf(svb.Ff));
        hashSet.add(Integer.valueOf(svb.Jf));
        hashSet.add(Integer.valueOf(svb.Ef));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Bi));
        hashSet.add(Integer.valueOf(svb.ui));
        hashSet.add(Integer.valueOf(svb.ti));
        hashSet.add(Integer.valueOf(svb.vi));
        hashSet.add(Integer.valueOf(svb.wi));
        hashSet.add(Integer.valueOf(svb.Bf));
        hashSet.add(Integer.valueOf(svb.Af));
        hashSet.add(Integer.valueOf(svb.a7));
    }

    @Override // x18
    public final void b() {
        setTextType((this.l0 + 1) % 4);
    }

    public final lg8 b0(String str, boolean z) {
        float f;
        fua fuaVar;
        this.P1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            if4.g(e, true);
            f = 1.0f;
        }
        l38 l38Var = this.r0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.r1, l38Var.getMeasuredWidth()) * 0.5d);
            fuaVar = new fua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.s1, l38Var.getMeasuredHeight()) * 0.5d);
            fuaVar = new fua(f * floor2, floor2);
        }
        fua fuaVar2 = fuaVar;
        Pair O0 = ul.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = fuaVar2.a;
            fuaVar2.a = fuaVar2.b;
            fuaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        lg8 lg8Var = new lg8(context, V, fuaVar2, str, intValue);
        lg8Var.setDelegate(this);
        l38Var.addView(lg8Var);
        W();
        return lg8Var;
    }

    @Override // x18
    public final void c(int i) {
        n64 n64Var = this.j0;
        if (n64Var instanceof ktb) {
            A0((ktb) n64Var, i);
            pd8 e = pd8.e(this.f1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final ta9 c0(boolean z) {
        String str;
        fua fuaVar = new fua(ul.M(106.0f), ul.M(106.0f));
        PointF V = V();
        l38 l38Var = this.r0;
        if (l38Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < l38Var.getChildCount(); i++) {
                    View childAt = l38Var.getChildAt(i);
                    if (s1f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < ul.M(6.0f)) {
                        break;
                    }
                }
                V.x = (l38Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (l38Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, l38Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, l38Var.getMeasuredHeight(), 0.0f);
            }
        }
        ta9 ta9Var = new ta9(getContext(), V);
        ta9Var.t0 = new rhb(ta9Var);
        ta9Var.u0 = new rhb(ta9Var);
        ta9Var.v0 = new qa9(ta9Var);
        ta9Var.w0 = new qa9(ta9Var);
        zm zmVar = new zm(ta9Var);
        ta9Var.y0 = zmVar;
        zm zmVar2 = new zm(ta9Var);
        ta9Var.z0 = zmVar2;
        ta9Var.B0 = 1.0f;
        ta9Var.s0 = fuaVar;
        zmVar2.e(true, 1.0f);
        zmVar.e(true, 1.0f);
        ArrayList arrayList = yw6.d0(uic.t0).h;
        qa9 qa9Var = ta9Var.v0;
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
        wb9 b = wb9.b(str);
        ta9Var.x0 = b;
        qa9Var.e(b);
        ta9Var.k();
        ta9Var.setDelegate(this);
        l38Var.addView(ta9Var);
        W();
        if (z) {
            u0(ta9Var);
            x0(ta9Var, true);
        }
        return ta9Var;
    }

    public final rw9 d0(String str, boolean z) {
        this.P1 = true;
        this.R1 = true;
        h0();
        l38 l38Var = this.r0;
        int measuredWidth = l38Var.getMeasuredWidth();
        l38Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.r1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        fua fuaVar = new fua(floor, floor);
        rw9 rw9Var = new rw9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - ul.M(16.0f), (fuaVar.b / 2.0f) + ul.M(72.0f)), fuaVar, str);
        rw9Var.setDelegate(this);
        l38Var.addView(rw9Var);
        W();
        byte b = 0;
        if (z) {
            u0(rw9Var);
            post(new v28(this, rw9Var, b));
        }
        this.R1 = false;
        return rw9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        us6 us6Var;
        if ((view == this.o0 || view == this.p0 || view == this.r0 || view == this.q0) && (us6Var = this.f0) != null) {
            canvas.save();
            r1 = this.n0 ? 0 : ul.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = us6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * us6Var.e)) / us6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * us6Var.f)) / us6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - ul.M(48.0f))) - scaleY) / 2.0f) + ul.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final i38 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        us6 us6Var = this.f0;
        if (us6Var != null) {
            f = -(us6Var.k + us6Var.d);
            f2 = 0.75f / us6Var.c;
        } else {
            f = 0.0f;
        }
        h36 h36Var = new h36(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        i38 i38Var = new i38(context, h36Var.a, h36Var.c, h36Var.b, new fua(floor, floor), document, obj);
        boolean C4 = k97.C4(document);
        ImageReceiver imageReceiver = i38Var.z0;
        if (C4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        i38Var.setDelegate(this);
        this.r0.addView(i38Var);
        W();
        return i38Var;
    }

    public final ktb f0(boolean z) {
        fua paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        ktb ktbVar = new ktb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.a1, this.l0);
        float f = paintingSize.a / 9.0f;
        t28 t28Var = new t28(this, (byte) 0);
        ktbVar.y0 = (int) (0.5f * f);
        ktbVar.z0 = (int) (f * 2.0f);
        ktbVar.A0 = t28Var;
        float f2 = K0.x;
        l38 l38Var = this.r0;
        if (f2 == l38Var.getMeasuredWidth() / 2.0f) {
            ktbVar.setStickyX(2);
        }
        if (K0.y == l38Var.getMeasuredHeight() / 2.0f) {
            ktbVar.setStickyY(2);
        }
        ktbVar.setDelegate(this);
        ktbVar.setMaxWidth(this.r1 - ul.M(32.0f));
        int i = this.f1;
        ktbVar.setTypeface(pd8.e(i).j);
        ktbVar.setType(pd8.e(i).h);
        l38Var.addView(ktbVar, n0f.c(-2.0f, -2));
        W();
        us6 us6Var = this.f0;
        if (us6Var != null) {
            ktbVar.j(1.0f / us6Var.c);
            ktbVar.f(-(us6Var.k + us6Var.d));
        }
        if (z) {
            u0(ktbVar);
            ktbVar.q();
            x0(ktbVar, false);
            ktbVar.getFocusedView().requestFocus();
            ul.G3(ktbVar.getFocusedView());
            this.k0 = true;
            int i2 = pd8.e(i).g;
            z18 z18Var = this.L0;
            z18Var.d(i2, true);
            z18Var.setOutlineType(pd8.e(i).h);
        }
        return ktbVar;
    }

    public final i5d g0(f5d f5dVar) {
        int i;
        this.P1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        l38 l38Var = this.r0;
        float measuredWidth = l38Var.getMeasuredWidth() <= 0 ? this.r1 : l38Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - ul.M(58.0f);
        i5d i5dVar = new i5d(getContext(), K0, this.f1, f5dVar, measuredWidth / 240.0f, M);
        if (K0.x == l38Var.getMeasuredWidth() / 2.0f) {
            i5dVar.setStickyX(2);
        }
        if (K0.y == l38Var.getMeasuredHeight() / 2.0f) {
            i5dVar.setStickyY(2);
        }
        znb znbVar = this.a1;
        if (znbVar != null && (i = znbVar.a) != -47814) {
            i5dVar.setColor(i);
        }
        i5dVar.setDelegate(this);
        i5dVar.setMaxWidth(M);
        l38Var.addView(i5dVar, n0f.c(-2.0f, -2));
        W();
        us6 us6Var = this.f0;
        if (us6Var != null) {
            i5dVar.j(1.0f / us6Var.c);
            i5dVar.f(-(us6Var.k + us6Var.d));
        }
        return i5dVar;
    }

    public int getAdditionalBottom() {
        return ul.M(24.0f);
    }

    public int getAdditionalTop() {
        return ul.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.o0.c(true, false);
    }

    public View getBottomLayout() {
        return this.t0;
    }

    public View getCancelView() {
        return this.a0;
    }

    public float getCropRotation() {
        us6 us6Var = this.f0;
        if (us6Var != null) {
            return us6Var.d + us6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.b0;
    }

    public View getEntitiesView() {
        return this.r0;
    }

    public long getLcm() {
        return this.G0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        um[] umVarArr;
        l38 l38Var = this.r0;
        int childCount = l38Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = l38Var.getChildAt(i);
            if (childAt instanceof mbb) {
                TLRPC.Document sticker = ((mbb) childAt).getSticker();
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
            } else if (childAt instanceof ktb) {
                CharSequence text = ((ktb) childAt).getText();
                if ((text instanceof Spanned) && (umVarArr = (um[]) ((Spanned) text).getSpans(0, text.length(), um.class)) != null) {
                    for (um umVar : umVarArr) {
                        if (umVar != null) {
                            TLRPC.Document document = umVar.document;
                            if (document == null) {
                                document = jm.e(this.f1, umVar.getDocumentId());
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
        return Arrays.asList(this.o0, this.p0, this.r0, this.q0);
    }

    public View getRenderInputView() {
        return this.p0;
    }

    public ph9 getRenderView() {
        return this.o0;
    }

    public n64 getSelectedEntity() {
        return this.j0;
    }

    public View getSelectionEntitiesView() {
        return this.q0;
    }

    public View getTextDimView() {
        return this.x0;
    }

    public View getTopLayout() {
        return this.s0;
    }

    public View getWeightChooserView() {
        return this.D0;
    }

    @Override // gjb
    public final boolean h(MotionEvent motionEvent) {
        if (this.Q1) {
            return false;
        }
        if (this.j0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.o0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            l38 l38Var = this.r0;
            if (i >= l38Var.getChildCount()) {
                return;
            }
            View childAt = l38Var.getChildAt(i);
            if (childAt instanceof rw9) {
                if (this.j0 == childAt) {
                    w0();
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(n63.h).withEndAction(new v28(this, (rw9) childAt, (byte) 1)).start();
            }
            i++;
        }
    }

    @Override // l64
    public final boolean i(n64 n64Var) {
        return x0(n64Var, true);
    }

    public abstract void i0();

    public final u87 j0() {
        int i = 0;
        while (true) {
            l38 l38Var = this.r0;
            if (i >= l38Var.getChildCount()) {
                return null;
            }
            View childAt = l38Var.getChildAt(i);
            if (childAt instanceof u87) {
                return (u87) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, ufb ufbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        l38 l38Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        u87 u87Var;
        m87 m87Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        km1 km1Var;
        o2b o2bVar;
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
        q38 q38Var = this;
        k38 k38Var = q38Var.o0;
        int i6 = 0;
        l38 l38Var2 = q38Var.r0;
        byte b2 = 1;
        if (z) {
            createBitmap = k38Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, l38Var2.getMeasuredWidth()), Math.max(1, l38Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                q38Var.G0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < l38Var2.getChildCount(); i++) {
                    if (l38Var2.getChildAt(i) instanceof n64) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = l38Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = l38Var2.getChildAt(i7);
                        if (childAt instanceof n64) {
                            n64 n64Var = (n64) childAt;
                            n64Var.getPosition();
                            jmc jmcVar = new jmc();
                            if (!(n64Var instanceof qd1)) {
                                if (arrayList != null) {
                                    boolean z12 = n64Var instanceof ktb;
                                    int i8 = q38Var.f1;
                                    if (z12) {
                                        jmcVar.a = b2;
                                        ktb ktbVar = (ktb) n64Var;
                                        CharSequence text = ktbVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            l38Var = l38Var2;
                                            um[] umVarArr = (um[]) spanned2.getSpans(i6, text.length(), um.class);
                                            if (umVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < umVarArr.length) {
                                                    um umVar = umVarArr[i9];
                                                    um[] umVarArr2 = umVarArr;
                                                    TLRPC.Document document = umVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = jm.e(i8, umVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        jm.g(i8).e(document);
                                                    }
                                                    imc imcVar = new imc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    imcVar.document_id = umVar.getDocumentId();
                                                    imcVar.document = document;
                                                    imcVar.offset = spanned2.getSpanStart(umVar);
                                                    imcVar.length = spanned2.getSpanEnd(umVar) - imcVar.offset;
                                                    df4.H(i8);
                                                    imcVar.a = df4.L(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(imcVar.a).exists()) {
                                                            break;
                                                        }
                                                        df4.H(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        imcVar.a = df4.L(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean L2 = k97.L2(imcVar.document, z11);
                                                    if (L2 || o0(imcVar.document)) {
                                                        imcVar.c = (byte) (imcVar.c | (L2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (k97.C4(imcVar.document)) {
                                                        imcVar.c = (byte) (imcVar.c | 8);
                                                    }
                                                    jmcVar.k.add(imcVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        q38Var.G0 = q38Var.G0.multiply(valueOf).divide(q38Var.G0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    umVarArr = umVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            l38Var = l38Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        jmcVar.j = text.toString();
                                        jmcVar.b = (byte) ktbVar.getType();
                                        jmcVar.l = ktbVar.getSwatch().a;
                                        jmcVar.m = ktbVar.getTextSize();
                                        jmcVar.n = ktbVar.getTypeface();
                                        jmcVar.p = ktbVar.getAlign();
                                    } else {
                                        l38Var = l38Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (n64Var instanceof mbb) {
                                            jmcVar.a = (byte) 0;
                                            mbb mbbVar = (mbb) n64Var;
                                            fua baseSize = mbbVar.getBaseSize();
                                            jmcVar.f = baseSize.a;
                                            jmcVar.g = baseSize.b;
                                            jmcVar.B = mbbVar.getSticker();
                                            jmcVar.C = mbbVar.getParentObject();
                                            TLRPC.Document sticker = mbbVar.getSticker();
                                            df4.H(uic.t0);
                                            jmcVar.j = df4.L(sticker, null, true, true).getAbsolutePath();
                                            if (k97.L2(sticker, true) || o0(sticker)) {
                                                boolean L22 = k97.L2(sticker, true);
                                                jmcVar.b = (byte) (jmcVar.b | (L22 ? (byte) 1 : (byte) 4));
                                                r21 = (L22 || o0(sticker)) ? mbbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    q38Var.G0 = q38Var.G0.multiply(valueOf2).divide(q38Var.G0.gcd(valueOf2));
                                                }
                                            }
                                            if (k97.C4(sticker)) {
                                                jmcVar.l = -1;
                                                jmcVar.b = (byte) (jmcVar.b | 8);
                                            }
                                            if (mbbVar.v0) {
                                                jmcVar.b = (byte) (jmcVar.b | 2);
                                            }
                                        } else if (n64Var instanceof lg8) {
                                            lg8 lg8Var = (lg8) n64Var;
                                            jmcVar.a = (byte) 2;
                                            fua baseSize2 = lg8Var.getBaseSize();
                                            jmcVar.f = baseSize2.a;
                                            jmcVar.g = baseSize2.b;
                                            jmcVar.j = lg8Var.q(i8);
                                            jmcVar.u = lg8Var.J0;
                                            if (lg8Var.v0) {
                                                jmcVar.b = (byte) (jmcVar.b | 2);
                                            }
                                        } else if (n64Var instanceof ki6) {
                                            ki6 ki6Var = (ki6) n64Var;
                                            ci6 ci6Var = ki6Var.s0;
                                            jmcVar.a = (byte) 3;
                                            jmcVar.b = (byte) ki6Var.getType();
                                            jmcVar.f = ci6Var.getWidth();
                                            jmcVar.g = ci6Var.getHeight();
                                            jmcVar.j = ci6Var.getText();
                                            jmcVar.l = ki6Var.t0 ? ki6Var.getColor() : 0;
                                            jmcVar.Q = ci6Var.E;
                                            jmcVar.O = ki6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = ki6Var.x0;
                                            jmcVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = ci6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                imc imcVar2 = new imc();
                                                imcVar2.document_id = codeEmojiDocument.id;
                                                imcVar2.document = codeEmojiDocument;
                                                df4.H(i8);
                                                imcVar2.a = df4.L(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean L23 = k97.L2(imcVar2.document, true);
                                                if (L23 || o0(imcVar2.document)) {
                                                    imcVar2.c = (byte) (imcVar2.c | (L23 ? (byte) 1 : (byte) 4));
                                                }
                                                jmcVar.k.add(imcVar2);
                                            }
                                        } else if (n64Var instanceof i5d) {
                                            i5d i5dVar = (i5d) n64Var;
                                            ci6 ci6Var2 = i5dVar.s0;
                                            jmcVar.a = (byte) 8;
                                            jmcVar.b = (byte) i5dVar.getType();
                                            jmcVar.f = ci6Var2.getWidth();
                                            jmcVar.g = ci6Var2.getHeight();
                                            jmcVar.j = ci6Var2.getText();
                                            jmcVar.l = i5dVar.t0 ? i5dVar.getColor() : 0;
                                            jmcVar.Q = ci6Var2.E;
                                            jmcVar.P = i5dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = i5dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = ci6Var2.f.getColor();
                                            jmcVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = ci6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                imc imcVar3 = new imc();
                                                imcVar3.document_id = codeEmojiDocument2.id;
                                                imcVar3.document = codeEmojiDocument2;
                                                df4.H(i8);
                                                imcVar3.a = df4.L(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean L24 = k97.L2(imcVar3.document, true);
                                                if (L24 || o0(imcVar3.document)) {
                                                    imcVar3.c = (byte) (imcVar3.c | (L24 ? (byte) 1 : (byte) 4));
                                                }
                                                jmcVar.k.add(imcVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(jmcVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            jmcVar.q = view.getWidth();
                                            jmcVar.r = view.getHeight();
                                            jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                            jmcVar.g = (view.getHeight() * scaleY) / l38Var.getMeasuredHeight();
                                            jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / l38Var.getMeasuredWidth();
                                            jmcVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / l38Var.getMeasuredHeight();
                                            jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            jmcVar.y = ((view.getWidth() / 2.0f) + x) / l38Var.getMeasuredWidth();
                                            jmcVar.z = ((view.getHeight() / 2.0f) + y) / l38Var.getMeasuredHeight();
                                            jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                            jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                            jmcVar.v = scaleX;
                                            if (n64Var instanceof u87) {
                                                z9 = z7;
                                                if (n64Var instanceof mbb) {
                                                    float v = ((mbb) n64Var).z0.v();
                                                    float f = (jmcVar.f / 2.0f) + jmcVar.c;
                                                    float f2 = (jmcVar.g / 2.0f) + jmcVar.d;
                                                    float measuredWidth = l38Var.getMeasuredWidth() / l38Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (jmcVar.f * measuredWidth) / v;
                                                        jmcVar.g = f3;
                                                        jmcVar.r = (int) (jmcVar.q / v);
                                                        jmcVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (jmcVar.g / measuredWidth) * v;
                                                        jmcVar.f = f4;
                                                        jmcVar.q = (int) (jmcVar.r * v);
                                                        jmcVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = jmcVar.N;
                                                    if (mediaArea3 != null && (((z10 = n64Var instanceof ki6)) || (n64Var instanceof i5d) || (n64Var instanceof gb6) || (n64Var instanceof ta9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = jmcVar.c;
                                                        float f6 = jmcVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((jmcVar.g / 2.0f) + jmcVar.d) * 100.0f;
                                                        if (z10) {
                                                            ci6 ci6Var3 = ((ki6) n64Var).s0;
                                                            mediaAreaCoordinates2.w = to9.e((ci6Var3.J << 1) * scaleX, l38Var.getMeasuredWidth(), f6, 100.0f);
                                                            jmcVar.N.coordinates.h = to9.e((ci6Var3.K << 1) * scaleY, l38Var.getMeasuredHeight(), jmcVar.g, 100.0f);
                                                        } else if (n64Var instanceof i5d) {
                                                            ci6 ci6Var4 = ((i5d) n64Var).s0;
                                                            mediaAreaCoordinates2.w = to9.e((ci6Var4.J << 1) * scaleX, l38Var.getMeasuredWidth(), f6, 100.0f);
                                                            jmcVar.N.coordinates.h = to9.e((ci6Var4.K << 1) * scaleY, l38Var.getMeasuredHeight(), jmcVar.g, 100.0f);
                                                        } else if (n64Var instanceof gb6) {
                                                            va6 va6Var = ((gb6) n64Var).s0;
                                                            mediaAreaCoordinates2.w = to9.e((va6Var.f << 1) * scaleX, l38Var.getMeasuredWidth(), f6, 100.0f);
                                                            jmcVar.N.coordinates.h = to9.e((va6Var.h << 1) * scaleY, l38Var.getMeasuredHeight(), jmcVar.g, 100.0f);
                                                        } else if (n64Var instanceof ta9) {
                                                            ta9 ta9Var = (ta9) n64Var;
                                                            float padding = ((ta9Var.getPadding() << 1) * scaleX) / l38Var.getMeasuredWidth();
                                                            float padding2 = ((ta9Var.getPadding() << 1) * scaleX) / l38Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = jmcVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (jmcVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (jmcVar.g - padding2) * 100.0f;
                                                        }
                                                        jmcVar.N.coordinates.rotation = ((-jmcVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((ki6) n64Var).s0.getRadius();
                                                        } else if (n64Var instanceof i5d) {
                                                            radius = ((i5d) n64Var).s0.getRadius();
                                                        } else if (n64Var instanceof gb6) {
                                                            radius = ((gb6) n64Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                u87 u87Var2 = (u87) n64Var;
                                                n87 n87Var = u87Var2.t0;
                                                m87 m87Var2 = u87Var2.s0;
                                                RectF rectF = ul.P;
                                                z9 = z7;
                                                double r = u87Var2.r(rectF);
                                                rectF.offset(m87Var2.getX(), m87Var2.getY());
                                                rectF.offset(n87Var.getX(), n87Var.getY());
                                                jmcVar.N.coordinates.x = (((rectF.centerX() * scaleX) + to9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / l38Var.getMeasuredWidth()) * 100.0f;
                                                jmcVar.N.coordinates.y = (((rectF.centerY() * scaleY) + to9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / l38Var.getMeasuredHeight()) * 100.0f;
                                                jmcVar.N.coordinates.w = ((rectF.width() * scaleX) / l38Var.getMeasuredWidth()) * 100.0f;
                                                jmcVar.N.coordinates.h = ((rectF.height() * scaleY) / l38Var.getMeasuredHeight()) * 100.0f;
                                                jmcVar.N.coordinates.rotation = ((-jmcVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = jmcVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (n64Var instanceof gb6) {
                                                gb6 gb6Var = (gb6) n64Var;
                                                va6 va6Var2 = gb6Var.s0;
                                                jmcVar.a = (byte) 7;
                                                if (va6Var2.e()) {
                                                    jmcVar.b = (byte) va6Var2.getPreviewType();
                                                } else {
                                                    jmcVar.b = (byte) gb6Var.getType();
                                                }
                                                jmcVar.f = va6Var2.getWidth();
                                                jmcVar.g = va6Var2.getHeight();
                                                jmcVar.l = gb6Var.v0 ? gb6Var.getColor() : 0;
                                                jmcVar.Q = va6Var2.e;
                                                jmcVar.a0 = gb6Var.w0;
                                                boolean z13 = va6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = va6Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        rr5.z().L(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    ua6 ua6Var = jmcVar.a0;
                                                    ua6Var.a |= 4;
                                                    ua6Var.i = va6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                jmcVar.N = tL_mediaAreaUrl;
                                                ua6 ua6Var2 = gb6Var.w0;
                                                if (ua6Var2 != null) {
                                                    TLRPC.WebPage webPage = ua6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? gb6Var.w0.c : gb6Var.w0.d.url;
                                                    jmcVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (n64Var instanceof ta9) {
                                                    ta9 ta9Var2 = (ta9) n64Var;
                                                    jmcVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    jmcVar.N = tL_mediaAreaSuggestedReaction;
                                                    wb9 currentReaction = ta9Var2.getCurrentReaction();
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
                                                    jmcVar.N.dark = ta9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = jmcVar.N;
                                                    mediaArea4.flipped = ta9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (n64Var instanceof rw9) {
                                                    rw9 rw9Var = (rw9) n64Var;
                                                    fua baseSize3 = rw9Var.getBaseSize();
                                                    jmcVar.f = baseSize3.a;
                                                    jmcVar.g = baseSize3.b;
                                                    jmcVar.a = (byte) 5;
                                                    if (ufbVar != null) {
                                                        jmcVar.j = ufbVar.o0.getAbsolutePath();
                                                        jmcVar.R = ufbVar.r0;
                                                        long j = ufbVar.q0;
                                                        jmcVar.U = j;
                                                        float f7 = j;
                                                        jmcVar.S = (long) (ufbVar.s0 * f7);
                                                        jmcVar.T = (long) (ufbVar.t0 * f7);
                                                    }
                                                    jmcVar.b = (byte) 4;
                                                    if (rw9Var.t0) {
                                                        jmcVar.b = (byte) 6;
                                                    }
                                                } else if (n64Var instanceof u87) {
                                                    u87 u87Var3 = (u87) n64Var;
                                                    m87 m87Var3 = u87Var3.s0;
                                                    ArrayList arrayList3 = u87Var3.u0;
                                                    n87 n87Var2 = u87Var3.t0;
                                                    jmcVar.a = (byte) 6;
                                                    int width = u87Var3.getWidth();
                                                    jmcVar.q = width;
                                                    jmcVar.f = width;
                                                    int height = u87Var3.getHeight();
                                                    jmcVar.r = height;
                                                    jmcVar.g = height;
                                                    k97 k97Var = arrayList3.size() > 0 ? (k97) arrayList3.get(0) : null;
                                                    if (k97Var != null && (message = k97Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            jmcVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= n87Var2.getChildCount()) {
                                                                    km1Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = n87Var2.getChildAt(i14);
                                                                if (childAt2 instanceof km1) {
                                                                    km1Var = (km1) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (km1Var == null || (o2bVar = km1Var.H0) == null || (imageReceiver3 = o2bVar.d) == null) {
                                                                u87Var = u87Var3;
                                                                m87Var = m87Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (ufbVar != null) {
                                                                        Matrix matrix = ufbVar.n0;
                                                                        if (ufbVar.K) {
                                                                            matrix.reset();
                                                                            if (n87Var2.getChildCount() == 1) {
                                                                                view3 = n87Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof qd2 ? ((qd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, ufbVar.k0), imageReceiver2.O0 / Math.max(1, ufbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((ufbVar.k0 * max) / 2.0f), imageReceiver2.s() - ((ufbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(m87Var.getX(), m87Var.getY());
                                                                                matrix.postTranslate(n87Var2.getX(), n87Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(u87Var.getScaleX(), u87Var.getScaleY(), u87Var.getPivotX(), u87Var.getPivotY());
                                                                                matrix.postRotate(u87Var.getRotation(), u87Var.getPivotX(), u87Var.getPivotY());
                                                                                matrix.postTranslate(u87Var.getX(), u87Var.getY());
                                                                                matrix.postScale(1.0f / l38Var.getWidth(), 1.0f / l38Var.getHeight());
                                                                                matrix.postScale(ufbVar.i0, ufbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(jmcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                jmcVar.q = view.getWidth();
                                                                jmcVar.r = view.getHeight();
                                                                jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                                                jmcVar.g = (view.getHeight() * scaleY2) / l38Var.getMeasuredHeight();
                                                                jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / l38Var.getMeasuredWidth();
                                                                jmcVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / l38Var.getMeasuredHeight();
                                                                jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                jmcVar.y = ((view.getWidth() / 2.0f) + x2) / l38Var.getMeasuredWidth();
                                                                jmcVar.z = ((view.getHeight() / 2.0f) + y2) / l38Var.getMeasuredHeight();
                                                                jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                                                jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                                                jmcVar.v = scaleX;
                                                                if (n64Var instanceof u87) {
                                                                }
                                                                mediaArea = jmcVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) x4b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = ul.M(110.0f);
                                                                    float r2 = imageReceiver3.r() + km1Var.getX() + n87Var2.getX() + km1Var.F0;
                                                                    float s = imageReceiver3.s() + km1Var.getY() + n87Var2.getY() + km1Var.G0;
                                                                    jmc jmcVar2 = new jmc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    jmcVar2.a = (byte) 0;
                                                                    jmcVar2.f = M;
                                                                    jmcVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    jmcVar2.B = document2;
                                                                    jmcVar2.C = starGift;
                                                                    df4.H(uic.t0);
                                                                    jmcVar2.j = df4.M(document2, true).getAbsolutePath();
                                                                    if (k97.L2(document2, true) || o0(document2)) {
                                                                        boolean L25 = k97.L2(document2, true);
                                                                        jmcVar2.b = (byte) (jmcVar2.b | (L25 ? (byte) 1 : (byte) 4));
                                                                        d99 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (L25 || o0(document2))) {
                                                                            r21 = y3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            q38Var.G0 = q38Var.G0.multiply(valueOf3).divide(q38Var.G0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    jmcVar2.q = i15;
                                                                    jmcVar2.r = i15;
                                                                    jmcVar2.f = (M * scaleX2) / l38Var.getMeasuredWidth();
                                                                    jmcVar2.g = (M * scaleY3) / l38Var.getMeasuredHeight();
                                                                    jmcVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    jmcVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float x4 = to9.x(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    u87Var = u87Var3;
                                                                    m87Var = m87Var3;
                                                                    view = childAt;
                                                                    double d2 = x4;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x5 = to9.x(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    jmcVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x5)) + jmcVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x5) + (Math.sin(rotation) * d2) + jmcVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + jmcVar2.c;
                                                                    jmcVar2.c = f9;
                                                                    jmcVar2.d = (f8 * scaleY3) + cos;
                                                                    jmcVar2.c = f9 / l38Var.getMeasuredWidth();
                                                                    jmcVar2.d /= l38Var.getMeasuredHeight();
                                                                    jmcVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    jmcVar2.v = scaleX2;
                                                                    arrayList.add(jmcVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    u87Var = u87Var3;
                                                                    m87Var = m87Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(jmcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                jmcVar.q = view.getWidth();
                                                                jmcVar.r = view.getHeight();
                                                                jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                                                jmcVar.g = (view.getHeight() * scaleY22) / l38Var.getMeasuredHeight();
                                                                jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / l38Var.getMeasuredWidth();
                                                                jmcVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / l38Var.getMeasuredHeight();
                                                                jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                jmcVar.y = ((view.getWidth() / 2.0f) + x22) / l38Var.getMeasuredWidth();
                                                                jmcVar.z = ((view.getHeight() / 2.0f) + y22) / l38Var.getMeasuredHeight();
                                                                jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                                                jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                                                jmcVar.v = scaleX;
                                                                if (n64Var instanceof u87) {
                                                                }
                                                                mediaArea = jmcVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    u87Var = u87Var3;
                                                    m87Var = m87Var3;
                                                    view = childAt;
                                                    if (k97Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        jmcVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) jmcVar.N).channel = qh7.s1(i8).h1(-ufb.p(k97Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) jmcVar.N;
                                                        Boolean C = ufb.C(k97Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? k97Var.k.fwd_from.channel_post : k97Var.f1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        jmcVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(jmcVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    jmcVar.q = view.getWidth();
                                                    jmcVar.r = view.getHeight();
                                                    jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                                    jmcVar.g = (view.getHeight() * scaleY222) / l38Var.getMeasuredHeight();
                                                    jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / l38Var.getMeasuredWidth();
                                                    jmcVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / l38Var.getMeasuredHeight();
                                                    jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    jmcVar.y = ((view.getWidth() / 2.0f) + x222) / l38Var.getMeasuredWidth();
                                                    jmcVar.z = ((view.getHeight() / 2.0f) + y222) / l38Var.getMeasuredHeight();
                                                    jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                                    jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                                    jmcVar.v = scaleX;
                                                    if (n64Var instanceof u87) {
                                                    }
                                                    mediaArea = jmcVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(jmcVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                jmcVar.q = view.getWidth();
                                                jmcVar.r = view.getHeight();
                                                jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                                jmcVar.g = (view.getHeight() * scaleY2222) / l38Var.getMeasuredHeight();
                                                jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / l38Var.getMeasuredWidth();
                                                jmcVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / l38Var.getMeasuredHeight();
                                                jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                jmcVar.y = ((view.getWidth() / 2.0f) + x2222) / l38Var.getMeasuredWidth();
                                                jmcVar.z = ((view.getHeight() / 2.0f) + y2222) / l38Var.getMeasuredHeight();
                                                jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                                jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                                jmcVar.v = scaleX;
                                                if (n64Var instanceof u87) {
                                                }
                                                mediaArea = jmcVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            q38Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            l38Var2 = l38Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(jmcVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    jmcVar.q = view.getWidth();
                                    jmcVar.r = view.getHeight();
                                    jmcVar.f = (view.getWidth() * scaleX) / l38Var.getMeasuredWidth();
                                    jmcVar.g = (view.getHeight() * scaleY22222) / l38Var.getMeasuredHeight();
                                    jmcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / l38Var.getMeasuredWidth();
                                    jmcVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / l38Var.getMeasuredHeight();
                                    jmcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    jmcVar.y = ((view.getWidth() / 2.0f) + x22222) / l38Var.getMeasuredWidth();
                                    jmcVar.z = ((view.getHeight() / 2.0f) + y22222) / l38Var.getMeasuredHeight();
                                    jmcVar.w = jmcVar.q / l38Var.getMeasuredWidth();
                                    jmcVar.x = jmcVar.r / l38Var.getMeasuredHeight();
                                    jmcVar.v = scaleX;
                                    if (n64Var instanceof u87) {
                                    }
                                    mediaArea = jmcVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    l38Var = l38Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && jmcVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / l38Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(jmcVar.c * l38Var.getMeasuredWidth(), jmcVar.d * l38Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((jmcVar.f / 2.0f) / view.getScaleX()) * l38Var.getMeasuredWidth(), ((jmcVar.g / 2.0f) / view.getScaleY()) * l38Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof ktb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof u87) {
                                                    u87 u87Var4 = (u87) view2;
                                                    n87 n87Var3 = u87Var4.t0;
                                                    boolean z14 = true;
                                                    u87Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < n87Var3.getChildCount()) {
                                                        View childAt3 = n87Var3.getChildAt(i17);
                                                        if (childAt3 instanceof qd2) {
                                                            ((qd2) childAt3).Vc = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    u87Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < n87Var3.getChildCount()) {
                                                        View childAt4 = n87Var3.getChildAt(i18);
                                                        if (childAt4 instanceof qd2) {
                                                            ((qd2) childAt4).Vc = z15;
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
                                                Bitmap a = rd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    if4.f(e);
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
                                        q38Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        l38Var2 = l38Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                q38Var = this;
                                b2 = b;
                                i6 = i3;
                                l38Var2 = l38Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((qd1) n64Var).y(l38Var2.getMeasuredWidth(), l38Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        l38Var = l38Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        q38Var = this;
                        b2 = b;
                        i6 = i3;
                        l38Var2 = l38Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = k38Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        q38Var.G0 = BigInteger.ONE;
        i2 = 0;
        while (i < l38Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.d0.a() || this.P1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.U1) {
            D0(0);
        }
        if (z) {
            w44 w44Var = this.T1;
            if (w44Var == null || w44Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T1.getMeasuredHeight());
            ofFloat.addUpdateListener(new l28(this, b));
            this.W1 = true;
            ofFloat.addListener(new e38(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(jb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        w44 w44Var;
        if (!this.U1 && (w44Var = this.T1) != null && w44Var.getVisibility() != 8) {
            this.T1.setVisibility(8);
        }
        int i = this.X1;
        this.X1 = 0;
        if (i != 0) {
            this.o1.a();
        }
    }

    @Override // l64
    public final boolean o() {
        return !(this.j0 instanceof u87);
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ld1 ld1Var = this.K1;
        if (ld1Var != null) {
            ld1Var.f(null);
            md1 md1Var = ld1Var.c;
            if (md1Var != null) {
                md1Var.e();
                ld1Var.c = null;
            }
            ld1Var.a.i(false);
        }
        this.M1.i(false);
        ib9 ib9Var = this.z1;
        if (ib9Var != null) {
            ul.D2(ib9Var);
            this.z1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gd1 gd1Var;
        this.g0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = ul.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.c0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.h0.a;
        n64 n64Var = this.j0;
        if (n64Var != null) {
            n64Var.m();
        }
        measureChild(this.t0, i, i2);
        measureChild(this.D0, i, i2);
        measureChild(this.v0, i, i2);
        ld1 ld1Var = this.K1;
        if (ld1Var != null && (gd1Var = ld1Var.e) != null) {
            gd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.u0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.X1 - this.m1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.s0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), ul.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.g0 = false;
        if (ul.M(20.0f) >= 0 && !this.U1 && !this.W1) {
            this.g0 = true;
            n0();
            this.g0 = false;
        }
        if (ul.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // l64
    public final boolean p() {
        return !this.k0;
    }

    public final void p0(pd8 pd8Var, Integer num) {
        pd8Var.h(num.intValue(), true);
        pd8Var.g();
        setNewColor(num.intValue());
        this.W0.setSelectedColorIndex(pd8Var.d());
        this.t1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.C1) {
            if (this.z1.getReactionsWindow() == null || this.z1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.z1.b();
            return true;
        }
        if (this.b1) {
            C0(false);
            return true;
        }
        if (this.U1) {
            m0(true);
            return true;
        }
        if (!this.k0) {
            return false;
        }
        if (!this.m0) {
            x0(null, true);
            return true;
        }
        this.m0 = false;
        this.o1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }

    @Override // b28
    public final void s(z11 z11Var) {
        boolean z = z11Var instanceof t11;
        t38 t38Var = this.D0;
        if (z || (z11Var instanceof v11)) {
            t38Var.b(0.4f, 1.75f);
        } else {
            t38Var.b(0.05f, 1.0f);
        }
        t38Var.setDrawCenter(!(z11Var instanceof y11));
        k38 k38Var = this.o0;
        if (k38Var.getCurrentBrush() instanceof y11) {
            this.C0 = true;
        }
        k38Var.setBrush(z11Var);
        znb znbVar = this.a1;
        int i = znbVar.a;
        znbVar.a = pd8.e(this.f1).c();
        znbVar.c = this.E0.get();
        y0(znbVar, Integer.valueOf(i), false);
        this.p0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(wm0 wm0Var) {
        this.E1 = wm0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.Q1 != z) {
            this.Q1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            l38 l38Var = this.r0;
            if (i >= l38Var.getChildCount()) {
                return;
            }
            View childAt = l38Var.getChildAt(i);
            if (childAt instanceof mbb) {
                ImageReceiver imageReceiver = ((mbb) childAt).z0;
                d99 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.J(Math.round(((j % y.n()) / y.n()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.y1) {
            this.y1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.k1 = runnable;
    }

    @Override // x18
    public final void t() {
        if (!this.V1 && !this.U1) {
            this.P1 = true;
            f0(true);
            return;
        }
        if (this.U1) {
            n64 n64Var = this.j0;
            if (n64Var instanceof ktb) {
                this.o1.e = true;
                ul.G3(((ktb) n64Var).getEditText());
            }
        }
        D0(!this.U1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.y0;
        L0(1);
        postDelayed(new hl6((Object) this, (byte) 13), 350L);
        f38 f38Var = new f38(this, getContext(), this.g1, i);
        this.O1 = f38Var;
        jjb jjbVar = this.m1;
        Objects.requireNonNull(jjbVar);
        f38Var.s1 = new ox4((Object) jjbVar, (byte) 28);
        boolean[] zArr = {true};
        f38Var.setOnDismissListener(new r26(this, zArr, i, (byte) 1));
        f38Var.u1 = new u28(this);
        f38Var.E0(new r(this, zArr, f38Var, (byte) 2));
        f38Var.show();
        s0(true);
    }

    @Override // l64
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.o0.getParent();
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

    public final void u0(n64 n64Var) {
        this.d0.b(n64Var.getUUID(), new s28(this, n64Var, (byte) 0));
    }

    @Override // kua, kvb
    public final void updateColors() {
        this.e1.setColor(-15132391);
    }

    @Override // l64
    public final int[] v(n64 n64Var) {
        int i = (int) n64Var.getPosition().x;
        int[] iArr = this.S1;
        iArr[0] = i;
        iArr[1] = (int) n64Var.getPosition().y;
        return iArr;
    }

    public final void v0(n64 n64Var) {
        n64 n64Var2 = this.j0;
        if (n64Var == n64Var2 && n64Var2 != null) {
            n64Var2.l(n64Var2.o0, false);
            w0();
            if (n64Var instanceof ktb) {
                ValueAnimator valueAnimator = this.B0;
                if (valueAnimator != null && this.z0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.r0.removeView(n64Var);
        W();
        if (n64Var != null) {
            UUID uuid = n64Var.getUUID();
            xgc xgcVar = this.d0;
            xgcVar.b.remove(uuid);
            xgcVar.c.remove(uuid);
            ul.e3(new wub(xgcVar, (byte) 18));
        }
        t38 t38Var = this.D0;
        pm4 pm4Var = this.E0;
        t38Var.setValueOverride(pm4Var);
        t38Var.setShowPreview(true);
        float f = pm4Var.get();
        znb znbVar = this.a1;
        znbVar.c = f;
        y0(znbVar, null, false);
        if (this.R1 || !(n64Var instanceof rw9)) {
            return;
        }
        kjb kjbVar = ((oib) this).e2;
        zib zibVar = kjbVar.Y0;
        if (zibVar != null) {
            zibVar.s(null, null, true);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            oibVar.h0();
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            ajbVar.setHasRoundVideo(false);
        }
        ufb ufbVar = kjbVar.L1;
        if (ufbVar != null) {
            File file = ufbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ufbVar = kjbVar.L1;
                ufbVar.o0 = null;
            }
            if (ufbVar.p0 != null) {
                try {
                    new File(kjbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                kjbVar.L1.p0 = null;
            }
        }
    }

    @Override // b28
    public final pd8 w() {
        return pd8.e(this.f1);
    }

    public final void w0() {
        x0(null, true);
    }

    public final boolean x0(n64 n64Var, boolean z) {
        boolean z2;
        e0c e0cVar;
        e0c e0cVar2;
        ib9 ib9Var;
        int i;
        boolean z3 = n64Var instanceof ktb;
        byte b = 2;
        if (z3 && ((i = this.z0) != -1 ? i != 2 : this.y0 != 2)) {
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            ktb ktbVar = (ktb) n64Var;
            int gravity = ktbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            z18 z18Var = this.L0;
            z18Var.setAlignment(i2);
            i28 typeface = ktbVar.getTypeface();
            if (typeface != null) {
                z18Var.setTypeface(typeface.a);
            }
            z18Var.e(ktbVar.getType(), true);
            this.u0.invalidate();
        }
        n64 n64Var2 = this.j0;
        if (n64Var2 == null) {
            z2 = false;
        } else {
            if (n64Var2 == n64Var) {
                if (!n64Var.f0) {
                    if (n64Var instanceof ki6) {
                        ki6 ki6Var = (ki6) n64Var;
                        ki6Var.setType((ki6Var.getType() + 1) % ki6Var.getTypesCount());
                        return true;
                    }
                    if (n64Var instanceof i5d) {
                        i5d i5dVar = (i5d) n64Var;
                        i5dVar.setType((i5dVar.getType() + 1) % i5dVar.getTypesCount());
                        return true;
                    }
                    if (n64Var instanceof gb6) {
                        gb6 gb6Var = (gb6) n64Var;
                        va6 va6Var = gb6Var.s0;
                        if (va6Var.e()) {
                            va6Var.setPreviewType(va6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        gb6Var.setType(gb6Var.getNextType());
                        return true;
                    }
                    if (!this.k0) {
                        if (n64Var instanceof ktb) {
                            this.m0 = true;
                            i0();
                            return true;
                        }
                        if (!(n64Var instanceof ta9)) {
                            G0(n64Var2);
                            return true;
                        }
                        ta9 ta9Var = (ta9) n64Var;
                        if (this.C1 && this.A1 == n64Var) {
                            ta9Var.q(true);
                            return true;
                        }
                        ta9 ta9Var2 = this.A1;
                        if (ta9Var2 != null && ta9Var2 != ta9Var && (ib9Var = this.z1) != null) {
                            ib9Var.animate().alpha(0.0f).setListener(new c38(ib9Var, r2));
                            this.z1 = null;
                            this.C1 = false;
                            this.B1 = 0.0f;
                        }
                        if (this.z1 == null) {
                            ib9 ib9Var2 = new ib9(2, this.f1, new tv0(new b83(), b), getContext(), LaunchActivity.Q());
                            this.z1 = ib9Var2;
                            an0 an0Var = new an0(this.E1, ib9Var2, 0, false);
                            this.z1.setPadding(0, ul.M(22.0f), 0, ul.M(22.0f));
                            this.m1.addView(this.z1, n0f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(qo2.o(-16777216, yt7.E1));
                            this.z1.setDelegate(new d38(this, an0Var, paint));
                            this.z1.m(null, null, true);
                        }
                        this.z1.setFragment(LaunchActivity.Q());
                        this.A1 = ta9Var;
                        I0(true);
                        return true;
                    }
                    if (n64Var2 instanceof ktb) {
                        ul.G3(((ktb) n64Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            n64Var2.l(n64Var2.o0, false);
            n64 n64Var3 = this.j0;
            if (n64Var3 instanceof ktb) {
                ((ktb) n64Var3).r();
                if (!z3) {
                    this.k0 = false;
                    ul.v1(((ktb) this.j0).getFocusedView());
                    m0(false);
                }
            } else if ((n64Var3 instanceof rw9) && (e0cVar2 = ((oib) this).e2.a1) != null) {
                e0cVar2.l(false);
            }
            z2 = true;
        }
        n64 n64Var4 = this.j0;
        this.j0 = n64Var;
        if ((n64Var4 instanceof ktb) && TextUtils.isEmpty(((ktb) n64Var4).getText()) && !(n64Var4 instanceof qd1)) {
            v0(n64Var4);
        }
        n64 n64Var5 = this.j0;
        if (n64Var4 != n64Var5 && (n64Var5 instanceof rw9) && (e0cVar = ((oib) this).e2.a1) != null) {
            e0cVar.l(true);
        }
        n64 n64Var6 = this.j0;
        pm4 pm4Var = this.E0;
        znb znbVar = this.a1;
        t38 t38Var = this.D0;
        if (n64Var6 != null) {
            z28 z28Var = this.q0;
            n64Var6.o0 = z28Var;
            n64Var6.l(z28Var, true);
            n64 n64Var7 = this.j0;
            if (n64Var7 instanceof ktb) {
                ktb ktbVar2 = (ktb) n64Var7;
                ktbVar2.getSwatch().c = znbVar.c;
                ktbVar2.B0 = false;
                z0(ktbVar2.getSwatch());
                float f = (int) (this.h0.a / 9.0f);
                setTextWeightRange(ktbVar2);
                t38Var.setValueOverride(new v26(ktbVar2, f, z4 ? (byte) 1 : (byte) 0));
                t38Var.setShowPreview(false);
            } else {
                t38Var.setValueOverride(pm4Var);
                t38Var.setShowPreview(true);
                znbVar.c = pm4Var.get();
                y0(znbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.B0;
            if (valueAnimator2 != null && this.z0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.b1) {
                C0(false);
            }
            L0(0);
            t38Var.setValueOverride(pm4Var);
            t38Var.setShowPreview(true);
            znbVar.c = pm4Var.get();
            y0(znbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(znb znbVar, Integer num, boolean z) {
        znb znbVar2 = this.a1;
        if (znbVar2 != znbVar) {
            znbVar2.a = znbVar.a;
            znbVar2.b = znbVar.b;
            znbVar2.c = znbVar.c;
            int i = this.f1;
            pd8.e(i).h(znbVar.a, true);
            pd8.e(i).j(znbVar.c);
        }
        int i2 = znbVar.a;
        k38 k38Var = this.o0;
        k38Var.setColor(i2);
        k38Var.setBrushSize(znbVar.c);
        int i3 = znbVar2.a;
        if (num == null || num.intValue() == i3) {
            m38 m38Var = this.t0;
            if (m38Var != null) {
                m38Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m54(this, num, i3, (byte) 2));
            duration.start();
        }
        n64 n64Var = this.j0;
        if (n64Var instanceof ktb) {
            if (this.J1) {
                return;
            }
            ((ktb) n64Var).setSwatch(new znb(znbVar.b, znbVar.c, znbVar.a));
            return;
        }
        if (z) {
            if (n64Var instanceof ki6) {
                ((ki6) n64Var).setColor(znbVar.a);
                ((ki6) this.j0).setType(3);
            } else if (n64Var instanceof i5d) {
                ((i5d) n64Var).setColor(znbVar.a);
                ((i5d) this.j0).setType(3);
            } else if (n64Var instanceof gb6) {
                ((gb6) n64Var).setColor(znbVar.a);
                ((gb6) this.j0).setType(0);
            }
        }
    }

    @Override // b28
    public final void z() {
        H0(new t28(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(znb znbVar) {
        y0(znbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
