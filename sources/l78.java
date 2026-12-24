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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class l78 extends pya implements u58, c74, p58, nya, unb {
    public int A0;
    public final boolean A1;
    public float B0;
    public boolean B1;
    public ValueAnimator C0;
    public hf9 C1;
    public boolean D0;
    public te9 D1;
    public final o78 E0;
    public float E1;
    public final zd3 F0;
    public boolean F1;
    public final int G0;
    public boolean G1;
    public BigInteger H0;
    public an0 H1;
    public TextView I0;
    public final v10 I1;
    public TextView J0;
    public final nnb J1;
    public TextView K0;
    public boolean K1;
    public final v58 L0;
    public ObjectAnimator L1;
    public final r58 M0;
    public boolean M1;
    public final d68 N0;
    public final qd1 N1;
    public final ImageView O0;
    public final hkb O1;
    public final LinearLayout P0;
    public final gm3 P1;
    public final TextView Q0;
    public final float[] Q1;
    public final TextView R0;
    public a78 R1;
    public final TextView S0;
    public boolean S1;
    public final TextView T0;
    public boolean T1;
    public final Paint U0;
    public boolean U1;
    public final Paint V0;
    public final int[] V1;
    public float W0;
    public n54 W1;
    public boolean X0;
    public boolean X1;
    public l1b Y0;
    public boolean Y1;
    public final v68 Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final h58 b0;
    public final Paint b1;
    public boolean b2;
    public final m58 c0;
    public final Paint c1;
    public int c2;
    public final Bitmap d0;
    public final vsb d1;
    public int d2;
    public final ylc e0;
    public boolean e1;
    public int e2;
    public final xr3 f0;
    public l1b f1;
    public boolean f2;
    public final ov6 g0;
    public float g1;
    public boolean h0;
    public final Paint h1;
    public jya i0;
    public final int i1;
    public boolean j0;
    public final rr5 j1;
    public e74 k0;
    public o8 k1;
    public boolean l0;
    public k78 l1;
    public int m0;
    public Rect m1;
    public boolean n0;
    public Runnable n1;
    public final boolean o0;
    public Runnable o1;
    public final g78 p0;
    public final wnb p1;
    public final wb q0;
    public AnimatorSet q1;
    public final u68 r0;
    public final w68 r1;
    public final h78 s0;
    public hkb s1;
    public final u68 t0;
    public ArrayList t1;
    public final t68 u0;
    public int u1;
    public final u68 v0;
    public int v1;
    public final FrameLayout w0;
    public dp2 w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final File y1;
    public int z0;
    public final boolean z1;

    public l78(Context context, boolean z, File file, boolean z2, boolean z3, wnb wnbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, hkb hkbVar, int i3, int i4, ov6 ov6Var, an0 an0Var, n83 n83Var, v10 v10Var, nnb nnbVar) {
        super(context, activity);
        v78 v78Var;
        an0 an0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final bnb bnbVar = (bnb) this;
        zd3 zd3Var = new zd3(bnbVar);
        this.F0 = zd3Var;
        Paint paint = new Paint(1);
        this.U0 = paint;
        Paint paint2 = new Paint(1);
        this.V0 = paint2;
        this.a1 = new Paint(1);
        this.b1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.c1 = paint3;
        vsb vsbVar = new vsb(1.0f, 0.016773745f, -1);
        this.d1 = vsbVar;
        this.h1 = new Paint(1);
        gm3 gm3Var = new gm3((Object) bnbVar, (byte) 25);
        this.P1 = gm3Var;
        this.Q1 = new float[2];
        this.T1 = false;
        this.V1 = new int[2];
        new ke7(bnbVar, (byte) 4);
        setDelegate(this);
        this.H1 = an0Var;
        this.I1 = v10Var;
        this.x1 = z;
        this.y1 = file;
        this.z1 = z2;
        this.A1 = z3;
        this.p1 = wnbVar;
        this.u1 = i3;
        this.v1 = i4;
        this.J1 = nnbVar;
        this.i1 = i;
        if (z2 && !z3 && hkbVar != null && hkbVar.L != null && !hkbVar.v()) {
            this.O1 = hkbVar;
            File file2 = hkbVar.L;
            qd1 qd1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new qd1(file2, gm3Var) : null;
            this.N1 = qd1Var;
            if (qd1Var != null) {
                qd1Var.d = new i68(bnbVar, (byte) 0);
            }
        }
        rr5 rr5Var = new rr5(n83Var);
        this.j1 = rr5Var;
        this.g0 = ov6Var;
        this.o0 = context instanceof BubbleActivity;
        hh8 e = hh8.e(i);
        e.i(0, true);
        vsbVar.a = e.c();
        vsbVar.c = e.i;
        xr3 xr3Var = new xr3("Paint", true);
        this.f0 = xr3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        ylc ylcVar = new ylc();
        this.e0 = ylcVar;
        ylcVar.a = new rq6(bnbVar, (byte) 28);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        v78 v78Var2 = new v78(getPaintingSize(), null, i2, an0Var);
        if (hkbVar == null || !hkbVar.u) {
            v78Var = v78Var2;
            an0Var2 = an0Var;
        } else {
            v78Var = v78Var2;
            an0Var2 = null;
        }
        byte b = 1;
        g78 g78Var = new g78(bnbVar, context, v78Var, bitmap, bitmap2, an0Var2);
        this.p0 = g78Var;
        g78Var.setDelegate(new en4((Object) bnbVar, (byte) 18));
        g78Var.setUndoStore(ylcVar);
        g78Var.setQueue(xr3Var);
        g78Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, bnbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        h78 h78Var = new h78(bnbVar, context, new pr4((Object) bnbVar, (byte) 22));
        this.s0 = h78Var;
        this.s1 = hkbVar;
        this.t1 = arrayList;
        if (this.u1 > 0 && this.v1 > 0) {
            B0();
        }
        h78Var.setVisibility(4);
        this.r0 = new u68(bnbVar, context, b);
        u68 u68Var = new u68(bnbVar, context, (byte) 2);
        this.t0 = u68Var;
        u68Var.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        u68Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(u68Var, o6f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        final byte b2 = 1;
        imageView.setBackground(p0c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: j68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                bnb bnbVar2 = bnbVar;
                switch (b3) {
                    case 0:
                        if (!bnbVar2.e1) {
                            if (!bnbVar2.X1) {
                                if (!bnbVar2.l0) {
                                    Runnable runnable = bnbVar2.o1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bnbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bnbVar2.m0(true);
                                break;
                            }
                        } else {
                            bnbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            break;
                        } else {
                            bnbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        break;
                    default:
                        bnbVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        u68Var.addView(imageView, o6f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(p0c.d0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.Q0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131746860, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, o6f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, o6f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 13));
        u68Var.addView(linearLayout, o6f.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.R0 = textView2;
        textView2.setBackground(p0c.d0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(wi6.M0(2131746872, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: j68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                bnb bnbVar2 = bnbVar;
                switch (b32) {
                    case 0:
                        if (!bnbVar2.e1) {
                            if (!bnbVar2.X1) {
                                if (!bnbVar2.l0) {
                                    Runnable runnable = bnbVar2.o1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bnbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bnbVar2.m0(true);
                                break;
                            }
                        } else {
                            bnbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            break;
                        } else {
                            bnbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        break;
                    default:
                        bnbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        u68Var.addView(textView2, o6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setBackground(p0c.d0(822083583, 7, -1));
        textView3.setText(wi6.M0(2131752057, null));
        textView3.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 16.0f);
        final byte b4 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: j68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                bnb bnbVar2 = bnbVar;
                switch (b32) {
                    case 0:
                        if (!bnbVar2.e1) {
                            if (!bnbVar2.X1) {
                                if (!bnbVar2.l0) {
                                    Runnable runnable = bnbVar2.o1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bnbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bnbVar2.m0(true);
                                break;
                            }
                        } else {
                            bnbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            break;
                        } else {
                            bnbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        break;
                    default:
                        bnbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        u68Var.addView(textView3, o6f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setBackground(p0c.d0(822083583, 7, -1));
        textView4.setText(wi6.M0(2131751310, null));
        textView4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 16.0f);
        final byte b5 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: j68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                bnb bnbVar2 = bnbVar;
                switch (b32) {
                    case 0:
                        if (!bnbVar2.e1) {
                            if (!bnbVar2.X1) {
                                if (!bnbVar2.l0) {
                                    Runnable runnable = bnbVar2.o1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bnbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bnbVar2.m0(true);
                                break;
                            }
                        } else {
                            bnbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            break;
                        } else {
                            bnbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        break;
                    default:
                        bnbVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        u68Var.addView(textView4, o6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        t68 t68Var = new t68(bnbVar, context, e);
        this.u0 = t68Var;
        t68Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        t68Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(t68Var, o6f.e(-1, xw7.o1, 80));
        v58 v58Var = new v58(context, (hkbVar == null || hkbVar.v() || hkbVar.u || an0Var == null) ? false : true);
        this.L0 = v58Var;
        v58Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        v58Var.setDelegate(this);
        v58Var.setSelectedIndex(1);
        t68Var.addView(v58Var, o6f.c(48.0f, -1));
        r58 r58Var = new r58(context);
        this.M0 = r58Var;
        r58Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        r58Var.setVisibility(8);
        r58Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: k68
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i5 = i;
                bnb bnbVar2 = bnbVar;
                switch (b7) {
                    case 0:
                        vsb vsbVar2 = bnbVar2.d1;
                        bnbVar2.z0(vsbVar2);
                        hh8.e(i5).j(vsbVar2.c);
                        break;
                    default:
                        bnbVar2.M0.setTypeface(hh8.e(i5).j);
                        break;
                }
            }
        });
        r58Var.setAlignment(hh8.e(i).g);
        t68Var.addView(r58Var, o6f.c(48.0f, -1));
        u68 u68Var2 = new u68(bnbVar, context);
        this.v0 = u68Var2;
        addView(u68Var2, o6f.c(-1.0f, -1));
        d68 d68Var = new d68(context);
        this.N0 = d68Var;
        d68Var.setVisibility(8);
        d68Var.setOnItemClickListener(new wk4(bnbVar, (byte) 16));
        r58Var.setTypefaceListView(d68Var);
        u68Var2.addView(d68Var, o6f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(p0c.u0(p0c.A8, rr5Var));
        v68 v68Var = new v68(bnbVar, context);
        this.Z0 = v68Var;
        v68Var.setVisibility(8);
        v68Var.setColorPalette(hh8.e(i));
        v68Var.setColorListener(new dx(bnbVar, (byte) 11));
        t68Var.addView(v68Var, o6f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        h58 h58Var = new h58(context);
        this.b0 = h58Var;
        h58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        h58Var.setBackground(p0c.d0(1090519039, 1, -1));
        t68Var.addView(h58Var, o6f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        h58Var.setOnClickListener(new View.OnClickListener() { // from class: j68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                bnb bnbVar2 = bnbVar;
                switch (b32) {
                    case 0:
                        if (!bnbVar2.e1) {
                            if (!bnbVar2.X1) {
                                if (!bnbVar2.l0) {
                                    Runnable runnable = bnbVar2.o1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    bnbVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                bnbVar2.m0(true);
                                break;
                            }
                        } else {
                            bnbVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            break;
                        } else {
                            bnbVar2.e0.c();
                            break;
                        }
                        break;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        break;
                    default:
                        bnbVar2.x0(null, true);
                        break;
                }
            }
        });
        m58 m58Var = new m58(context);
        this.c0 = m58Var;
        m58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        m58Var.setBackground(p0c.d0(1090519039, 1, -1));
        m58Var.setOnClickListener(new p25(bnbVar, context, e, (byte) 12));
        t68Var.addView(m58Var, o6f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        o78 o78Var = new o78(context);
        this.E0 = o78Var;
        o78Var.setColorSwatch(vsbVar);
        o78Var.setRenderView(g78Var);
        o78Var.setValueOverride(zd3Var);
        vsbVar.c = zd3Var.get();
        final byte b8 = 0;
        o78Var.setOnUpdate(new Runnable() { // from class: k68
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i5 = i;
                bnb bnbVar2 = bnbVar;
                switch (b72) {
                    case 0:
                        vsb vsbVar2 = bnbVar2.d1;
                        bnbVar2.z0(vsbVar2);
                        hh8.e(i5).j(vsbVar2.c);
                        break;
                    default:
                        bnbVar2.M0.setTypeface(hh8.e(i5).j);
                        break;
                }
            }
        });
        addView(o78Var, o6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w0 = frameLayout;
        addView(frameLayout, o6f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(vsbVar, null, false);
        s((b21) b21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.r1 = new w68(bnbVar, wnbVar, new w85((Object) bnbVar, (Object) wnbVar, (byte) 20));
        b04.y1 = 1;
    }

    public static void A0(hyb hybVar, int i) {
        hybVar.setAlign(i);
        int i2 = 2;
        hybVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = wi6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        hybVar.getEditText().setTextAlignment(i2);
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

    private jya getPaintingSize() {
        jya jyaVar = this.i0;
        if (jyaVar != null) {
            return jyaVar;
        }
        jya jyaVar2 = new jya(1080.0f, 1920.0f);
        this.i0 = jyaVar2;
        return jyaVar2;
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
            h78 h78Var = this.s0;
            if (i >= h78Var.getChildCount()) {
                return;
            }
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof rfb) {
                ImageReceiver imageReceiver = ((rfb) childAt).z0;
                cd9 x = imageReceiver.x();
                fn l = imageReceiver.l();
                boolean z2 = !z;
                imageReceiver.v0 = z2;
                imageReceiver.u0 = z2;
                if (x != null) {
                    if (z) {
                        x.stop();
                    } else {
                        x.start();
                    }
                } else if (l != null) {
                    l.E = z;
                    if (z) {
                        l.x(false);
                        l.stop();
                    } else {
                        l.start();
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        vsb vsbVar = this.d1;
        int i2 = vsbVar.a;
        vsbVar.a = i;
        y0(vsbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            ((hyb) e74Var).setType(i);
        }
        hh8 e = hh8.e(this.i1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(e74 e74Var) {
        boolean z = e74Var instanceof vd1;
        o78 o78Var = this.E0;
        if (z) {
            o78Var.b(0.3f, 1.1f);
        } else {
            o78Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, o6f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(wi6.M0(2131746870, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = p0c.c6;
        rr5 rr5Var = this.j1;
        r1c.R(textView2, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        final byte b2 = 1;
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        final byte b3 = 2;
        this.I0.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ l78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                l78 l78Var = this.b;
                switch (b4) {
                    case 0:
                        l78Var.t0();
                        break;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l78Var.l0) {
                            l78Var.L0(0);
                            break;
                        } else {
                            l78Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.I0, o6f.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(wi6.M0(2131746869, null).toUpperCase());
        r1c.R(this.J0, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ l78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                l78 l78Var = this.b;
                switch (b4) {
                    case 0:
                        l78Var.t0();
                        break;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l78Var.l0) {
                            l78Var.L0(0);
                            break;
                        } else {
                            l78Var.x0(null, true);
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
        this.x0.addView(this.J0, o6f.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(wi6.M0(2131746868, null).toUpperCase());
        r1c.R(this.K0, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: f68
            public final /* synthetic */ l78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                l78 l78Var = this.b;
                switch (b4) {
                    case 0:
                        l78Var.t0();
                        break;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!l78Var.l0) {
                            l78Var.L0(0);
                            break;
                        } else {
                            l78Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.x0.addView(this.K0, o6f.p(0, -2, 1.0f, 16));
    }

    @Override // c74
    public final void A(e74 e74Var) {
        I0(false);
        G0(e74Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, h78] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        dsc dscVar;
        float f;
        e74 e74Var;
        e74 e74Var2;
        py3[] py3VarArr;
        e74 e74Var3;
        ArrayList arrayList = this.t1;
        if (arrayList == null) {
            return;
        }
        hkb hkbVar = this.s1;
        this.s1 = null;
        this.t1 = null;
        int size = arrayList.size();
        boolean z = false;
        vd1 vd1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.s0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            dsc dscVar2 = (dsc) arrayList.get(i2);
            byte b = dscVar2.a;
            if (b == 11) {
                if (vd1Var != null) {
                    vd1Var.u(dscVar2.V, dscVar2.W, dscVar2.j, dscVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    vd1 Y = Y();
                    Y.setType(dscVar2.b);
                    Y.setTypeface(dscVar2.n);
                    Y.setBaseFontSize(dscVar2.m);
                    A0(Y, dscVar2.p);
                    vsb swatch = Y.getSwatch();
                    swatch.a = dscVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(dscVar2.V, dscVar2.W, dscVar2.j, dscVar2.X);
                    f = 1.0f;
                    i = i2;
                    vd1Var = Y;
                    e74Var3 = Y;
                    dscVar = dscVar2;
                    e74Var = e74Var3;
                }
            } else if (b == 0) {
                d78 e0 = e0(dscVar2.C, dscVar2.B);
                if ((dscVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = dscVar2.q;
                layoutParams.height = dscVar2.r;
                f = 1.0f;
                i = i2;
                e74Var3 = e0;
                dscVar = dscVar2;
                e74Var = e74Var3;
            } else {
                if (b == 1) {
                    hyb f0 = f0(z);
                    f0.setType(dscVar2.b);
                    f0.setTypeface(dscVar2.n);
                    f0.setBaseFontSize(dscVar2.m);
                    SpannableString spannableString = new SpannableString(dscVar2.j);
                    ArrayList arrayList2 = dscVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        csc cscVar = (csc) r3.get(r6);
                        Object obj = r3;
                        bn bnVar = new bn(cscVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = cscVar.offset;
                        spannableString.setSpan(bnVar, i3, cscVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = sy3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                        for (py3 py3Var : py3VarArr) {
                            py3Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, dscVar2.p);
                    vsb swatch2 = f0.getSwatch();
                    swatch2.a = dscVar2.l;
                    f0.setSwatch(swatch2);
                    e74Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        dk8 b0 = b0(dscVar2.j, false);
                        b0.J0 = dscVar2.u;
                        b0.D0 = false;
                        if ((dscVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((dscVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = dscVar2.q;
                        layoutParams2.height = dscVar2.r;
                        e74Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = hkbVar.v;
                        boolean z2 = hkbVar.K;
                        this.S1 = true;
                        f = 1.0f;
                        dscVar = dscVar2;
                        e74 c78Var = new c78(this, getContext(), V(), arrayList3, this.H1, z2, this.I1);
                        c78Var.setDelegate(this);
                        r15.addView(c78Var);
                        W();
                        if (dscVar.q > 0 && dscVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = c78Var.getLayoutParams();
                            layoutParams3.width = dscVar.q;
                            layoutParams3.height = dscVar.r;
                        }
                        e74Var = c78Var;
                    } else {
                        dscVar = dscVar2;
                        f = 1.0f;
                        if (b == 3) {
                            bl6 a0 = a0(dscVar.O, dscVar.N);
                            int i4 = dscVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(dscVar.b);
                            e74Var = a0;
                        } else {
                            if (b == 8) {
                                fbd fbdVar = dscVar.P;
                                if (fbdVar != null) {
                                    ibd g0 = g0(fbdVar);
                                    int i5 = dscVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(dscVar.b);
                                    e74Var = g0;
                                }
                            } else if (b == 7) {
                                xd6 Z = Z(dscVar.a0);
                                md6 md6Var = Z.s0;
                                int i6 = dscVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = md6Var.e();
                                int i7 = md6Var.h;
                                int i8 = md6Var.f;
                                if (e) {
                                    md6Var.setPreviewType(dscVar.b);
                                }
                                byte b2 = dscVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    md6Var.d();
                                    dscVar.q = ((int) Math.ceil(md6Var.b0)) + i8 + i8;
                                    dscVar.r = ((int) Math.ceil(md6Var.c0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.v1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    e74Var = Z;
                                }
                            } else if (b == 4) {
                                te9 c0 = c0(false);
                                c0.s(vf9.d(dscVar.N.reaction), false);
                                if (dscVar.N.flipped) {
                                    c0.r(false);
                                }
                                e74Var = c0;
                                if (dscVar.N.dark) {
                                    c0.q(false);
                                    e74Var = c0;
                                }
                            } else if (b == 5 && hkbVar.o0 != null) {
                                k0a d0 = d0(hkbVar.p0, false);
                                xnb xnbVar = ((bnb) this).h2;
                                nnb nnbVar = xnbVar.Y0;
                                if (nnbVar != null) {
                                    nnbVar.x = d0;
                                    ctc ctcVar = nnbVar.y;
                                    if (ctcVar != null) {
                                        ctcVar.z0(d0.w0);
                                    }
                                }
                                onb onbVar = xnbVar.d1;
                                if (onbVar != null) {
                                    onbVar.setHasRoundVideo(true);
                                }
                                e74Var = d0;
                                if ((dscVar.b & 2) != 0) {
                                    boolean z3 = !d0.t0;
                                    d0.t0 = z3;
                                    d0.u0.g(z3, true);
                                    d0.invalidate();
                                    e74Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                dscVar = dscVar2;
                f = 1.0f;
                e74Var = e74Var2;
            }
            e74Var.setX((dscVar.c * this.u1) - (((f - dscVar.v) * dscVar.q) / 2.0f));
            e74Var.setY((dscVar.d * this.v1) - (((f - dscVar.v) * dscVar.r) / 2.0f));
            e74Var.setPosition(new PointF((dscVar.q / 2.0f) + e74Var.getX(), (dscVar.r / 2.0f) + e74Var.getY()));
            e74Var.setScale(dscVar.v);
            e74Var.setRotation((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            l1b l1bVar = this.f1;
            if (l1bVar != null) {
                l1bVar.d();
            }
            l1b l1bVar2 = new l1b(new to4(z ? 0.0f : 1000.0f));
            this.f1 = l1bVar2;
            m1b m1bVar = new m1b();
            m1bVar.i = z ? 1000.0f : 0.0f;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            byte b = 0;
            final boolean[] zArr = {this.r1.c() || this.a2 > 0};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.f1.b(new sv3() { // from class: g68
                @Override // sv3
                public final void a(l1b l1bVar3, float f, float f2) {
                    float f3;
                    l78 l78Var = l78.this;
                    t68 t68Var = l78Var.u0;
                    float f4 = f / 1000.0f;
                    l78Var.g1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(l78Var.g1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(l78Var.g1, 0.25f) / 0.25f));
                    v68 v68Var = l78Var.Z0;
                    float f6 = l78Var.g1;
                    boolean z2 = z;
                    v68Var.J1(z2, f6);
                    m58 m58Var = l78Var.c0;
                    m58Var.setProgress(l78Var.g1);
                    h58 h58Var = l78Var.b0;
                    h58Var.setProgress(l78Var.g1);
                    l78Var.x0.setTranslationY(bm.M(32.0f) * l78Var.g1);
                    AnimatorSet animatorSet = l78Var.q1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = l78Var.g1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        m58Var.setAlpha(bm.V1(f8, f3, f7));
                        h58Var.setAlpha(bm.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        t68Var.setTranslationY(translationY - ((bm.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    t68Var.invalidate();
                    if (viewGroup == l78Var.M0) {
                        l78Var.v0.invalidate();
                    }
                }
            });
            this.f1.a(new h68(this, z, b));
            this.f1.h();
            if (z) {
                v68 v68Var = this.Z0;
                v68Var.setVisibility(0);
                v68Var.setSelectedColorIndex(hh8.e(this.i1).d());
            }
        }
    }

    @Override // p58
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        r58 r58Var = this.M0;
        w68 w68Var = this.r1;
        byte b = 1;
        if (i == 1) {
            n54 n54Var = this.W1;
            boolean z = n54Var != null && n54Var.getVisibility() == 0;
            n54 n54Var2 = this.W1;
            wnb wnbVar = this.p1;
            if (n54Var2 != null && n54Var2.d1 != znc.t0) {
                wnbVar.removeView(n54Var2);
                n54Var2 = null;
                this.W1 = null;
            }
            if (n54Var2 == null) {
                n54 n54Var3 = new n54(null, true, false, false, getContext(), false, null, null, true, this.j1, false, false);
                this.W1 = n54Var3;
                n54Var3.w2 = false;
                n54Var3.V0 = true;
                n54Var3.setVisibility(8);
                if (bm.S1()) {
                    this.W1.setForseMultiwindowLayout(true);
                }
                this.W1.setDelegate(new f78(this));
                wnbVar.addView(this.W1);
            }
            this.W1.setVisibility(0);
            this.X1 = true;
            n54 n54Var4 = this.W1;
            if (this.c2 <= 0) {
                if (bm.S1()) {
                    this.c2 = bm.M(150.0f);
                } else {
                    this.c2 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.d2;
            if (i2 <= 0) {
                if (bm.S1()) {
                    i2 = bm.M(150.0f);
                    this.d2 = i2;
                } else {
                    i2 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.d2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.c2;
            }
            int paddingUnderContainer = wnbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            n54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.S1()) {
                e74 e74Var = this.k0;
                if (e74Var instanceof hyb) {
                    bm.x1(((hyb) e74Var).getEditText());
                }
            }
            this.a2 = paddingUnderContainer;
            w68Var.a();
            requestLayout();
            i02 emojiButton = r58Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(g02.d, true);
            }
            if (!z) {
                if (this.Y1) {
                    this.b2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a2, 0.0f);
                    ofFloat.addUpdateListener(new e68(this, b));
                    ofFloat.addListener(new z68(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            i02 emojiButton2 = r58Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(g02.e, true);
            }
            n54 n54Var5 = this.W1;
            if (n54Var5 != null) {
                this.X1 = false;
                if (bm.D || bm.E) {
                    n54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.a2 = 0;
                w68Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(xd6 xd6Var) {
        vkb vkbVar = new vkb(getContext(), this.j1, this.J1, new w85((Object) this, (Object) xd6Var, (byte) 22));
        if (xd6Var != null) {
            ld6 ld6Var = xd6Var.w0;
            vkbVar.T1 = true;
            bx3 bx3Var = vkbVar.Q1;
            bx3 bx3Var2 = vkbVar.P1;
            if (ld6Var != null) {
                vkbVar.X1 = ld6Var.d;
                vkbVar.Y1 = false;
                bx3Var2.setText(ld6Var.c);
                bx3Var.setText(ld6Var.b);
                vkbVar.d2 = !TextUtils.isEmpty(ld6Var.b);
                vkbVar.e2 = ld6Var.f;
                vkbVar.f2 = ld6Var.e;
            } else {
                bx3Var2.setText("");
                bx3Var.setText("");
                vkbVar.e2 = true;
                vkbVar.f2 = false;
            }
            String M0 = wi6.M0(2131744119, null);
            l61 l61Var = vkbVar.S1;
            l61Var.i(M0, false, true);
            ea4 ea4Var = vkbVar.O1;
            if (ea4Var != null) {
                ea4Var.O(false);
            }
            l61Var.setEnabled(vkbVar.W0(bx3Var2.getText().toString()));
            vkbVar.T1 = false;
        }
        vkbVar.setOnDismissListener(new s68(this, (byte) 1));
        vkbVar.show();
        s0(true);
    }

    public final void F0(bl6 bl6Var, vpc vpcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        u22 u22Var = new u22(getContext(), new b78(this, vpcVar), false, true, false, this.j1);
        u22Var.d3 = new eyf((byte) 22);
        o12 o12Var = u22Var.B2;
        if (bl6Var != null && (messageMedia = bl6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            u22Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        } else if (this.x1) {
            u22Var.x4 = this.z1;
            u22Var.y4 = this.y1;
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        } else {
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        }
        u22Var.setOnDismissListener(new s68(this, (byte) 0));
        u22Var.v0();
        u22Var.show();
    }

    public final void G0(e74 e74Var) {
        byte b = 1;
        if (e74Var instanceof pb7) {
            o8 o8Var = this.k1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.k1.d(true);
            return;
        }
        int[] iArr = this.V1;
        e74Var.getLocationInWindow(iArr);
        float scaleX = e74Var.getScaleX() * e74Var.getWidth();
        h78 h78Var = this.s0;
        float scaleX2 = h78Var.getScaleX() * scaleX;
        float scaleY = h78Var.getScaleY() * e74Var.getScaleY() * e74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new l68(this, e74Var, b), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, l78 l78Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.k1;
        if (o8Var != null && o8Var.isShowing()) {
            this.k1.d(true);
            return;
        }
        if (this.l1 == null) {
            this.m1 = new Rect();
            k78 k78Var = new k78(this, getContext());
            this.l1 = k78Var;
            k78Var.setAnimationEnabled(true);
            this.l1.setOnTouchListener(new c7(this, (byte) 12));
            this.l1.setDispatchKeyEventListener(new o68(this));
            this.l1.setShownFromBottom(true);
        }
        k78 k78Var2 = this.l1;
        k78Var2.a0 = z;
        k78Var2.d();
        runnable.run();
        if (this.k1 == null) {
            o8 o8Var2 = new o8(this.l1, -2, -2);
            this.k1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.k1.setOutsideTouchable(true);
            this.k1.setClippingEnabled(true);
            this.k1.setInputMethodMode(2);
            this.k1.setSoftInputMode(0);
            this.k1.getContentView().setFocusableInTouchMode(true);
            this.k1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.l1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), TLObject.FLAG_31));
        this.k1.setFocusable(true);
        int measuredWidth = i2 - (this.l1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.l1.getMeasuredHeight();
        this.k1.showAtLocation(l78Var, i, measuredWidth, measuredHeight);
        o8.i(this.l1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        k78 k78Var3 = this.l1;
        if (z) {
            k78Var3.setBackgroundDrawable(new dn0(new en0(this.H1, k78Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
        } else {
            k78Var3.setBackgroundDrawable(mutate);
            this.l1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.F1 != z) {
            if (z || this.C1 != null) {
                this.F1 = z;
                byte b = 0;
                if (!z) {
                    this.D1 = null;
                    if (this.C1.getReactionsWindow() != null) {
                        this.C1.getReactionsWindow().e();
                    }
                    this.C1.animate().alpha(0.0f).setDuration(150L).setListener(new z68(this, b)).start();
                    return;
                }
                this.C1.k();
                this.C1.setVisibility(0);
                this.C1.setSelectedReaction(this.D1.getCurrentReaction());
                this.C1.getParent().bringChildToFront(this.C1);
                this.G1 = true;
                this.p1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E1, z ? 1.0f : 0.0f);
                this.C1.setTransitionProgress(this.E1);
                ofFloat.addUpdateListener(new e68(this, (byte) 2));
                ofFloat.addListener(new xk4((byte) 16, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(a73.g);
                ofFloat.start();
            }
        }
    }

    @Override // pya, oya
    public final int J() {
        return this.r1.l - this.p1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.X0 != z) {
            this.X0 = z;
            l1b l1bVar = this.Y0;
            if (l1bVar != null) {
                l1bVar.d();
            }
            l1b l1bVar2 = new l1b(new to4(z ? 0.0f : 1000.0f));
            this.Y0 = l1bVar2;
            m1b m1bVar = new m1b();
            m1bVar.i = z ? 1000.0f : 0.0f;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            if (z) {
                d68 d68Var = this.N0;
                d68Var.setAlpha(0.0f);
                d68Var.setVisibility(0);
            }
            this.Y0.b(new p20(this, (byte) 8));
            this.Y0.a(new h68(this, z, (byte) 1));
            this.Y0.h();
        }
    }

    public final PointF K0(e74 e74Var) {
        float f;
        float f2;
        ov6 ov6Var = this.g0;
        float f3 = ov6Var != null ? 200.0f / ov6Var.c : 200.0f;
        float f4 = 0.2f;
        if (e74Var != null) {
            PointF position = e74Var.getPosition();
            float min = Math.min(e74Var.getHeight(), e74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = ov6Var != null ? 100.0f / ov6Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                h78 h78Var = this.s0;
                if (i2 >= h78Var.getChildCount()) {
                    break;
                }
                View childAt = h78Var.getChildAt(i2);
                if (!(childAt instanceof e74) || (childAt instanceof pb7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((e74) childAt).getPosition();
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

    @Override // nya
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > bm.M(50.0f) && this.Y1 && !bm.E && !bm.S1()) {
            if (z) {
                this.d2 = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.d2).commit();
            } else {
                this.c2 = i;
                pk7.d1().edit().putInt("kbd_height", this.c2).commit();
            }
        }
        boolean z4 = this.X1;
        w68 w68Var = this.r1;
        if (z4) {
            int paddingUnderContainer = this.p1.getPaddingUnderContainer() + (z ? this.d2 : this.c2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = bm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.W1.setLayoutParams(layoutParams);
                this.a2 = layoutParams.height;
                w68Var.a();
                requestLayout();
            }
        }
        if (this.e2 == i && this.f2 == z) {
            return;
        }
        this.e2 = i;
        this.f2 = z;
        boolean z5 = this.Y1;
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            z2 = ((hyb) e74Var).getEditText().isFocused() && w68Var.c();
            this.Y1 = z2;
        } else {
            this.Y1 = false;
            z2 = false;
        }
        if (z2 && this.X1) {
            D0(0);
        }
        if (this.a2 != 0 && !(z3 = this.Y1) && z3 != z5 && !this.X1) {
            this.a2 = 0;
            w68Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.Y1 && this.a2 > 0 && this.b2) {
            this.b2 = false;
        }
        M0();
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
        int i3 = this.i1;
        hh8 e = hh8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = hh8.e(i3).c();
        vsb vsbVar = this.d1;
        vsbVar.a = c;
        this.M1 = i != 2;
        y0(vsbVar, null, false);
        this.M1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.C0 = duration;
        duration.setInterpolator(a73.f);
        this.C0.addUpdateListener(new hl(this, viewGroup3, viewGroup4, (byte) 3));
        this.C0.addListener(new gr1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.C0.start();
    }

    public final void M0() {
        w68 w68Var = this.r1;
        r58 r58Var = this.M0;
        if (r58Var != null) {
            if (w68Var.c()) {
                r58Var.a(R.drawable.input_smile);
            } else if (this.X1) {
                r58Var.a(R.drawable.input_keyboard);
            } else {
                r58Var.a(R.drawable.msg_add);
            }
        }
        boolean z = w68Var.c() || this.X1;
        boolean z2 = !z;
        bm.S3(1.0f, this.R0, z2, false);
        bm.S3(1.0f, this.O0, z2, false);
        bm.S3(1.0f, this.T0, z, false);
        bm.S3(1.0f, this.S0, z, false);
    }

    public final void N0() {
        e74 e74Var;
        ObjectAnimator objectAnimator = this.L1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        w68 w68Var = this.r1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!w68Var.c() || w68Var.d) && this.a2 <= 0) || (e74Var = this.k0) == null) ? 0.0f : view.getScaleY() * (-(e74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.L1 = ofFloat;
        ofFloat.setDuration(350L);
        this.L1.setInterpolator(a73.h);
        this.L1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        byte b = 0;
        if (this.k0 instanceof hyb) {
            w68 w68Var = this.r1;
            if ((w68Var.c() || this.a2 > 0) && !w68Var.d) {
                z = true;
                View view = this.y0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new n68(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.y0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new n68(b, this, z)).start();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new b08(this, view, (byte) 6)).start();
    }

    public final PointF V() {
        h78 h78Var = this.s0;
        int measuredWidth = h78Var.getMeasuredWidth();
        int measuredHeight = h78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.u1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.v1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.z1;
        h78 h78Var = this.s0;
        boolean z2 = true;
        if (!z && !this.B1) {
            int i = 0;
            loop0: while (true) {
                if (i >= h78Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = h78Var.getChildAt(i);
                boolean z3 = childAt instanceof hyb;
                int i2 = this.i1;
                if (z3) {
                    CharSequence text = ((hyb) childAt).getText();
                    if (text instanceof Spanned) {
                        for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(i2, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                qm.g(i2).e(document);
                            }
                            uf4.I(i2);
                            if (hkb.u(document, uf4.M(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof rfb) {
                    TLRPC.Document sticker = ((rfb) childAt).getSticker();
                    uf4.I(i2);
                    if (hkb.u(sticker, uf4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof k0a) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < h78Var.getChildCount(); i3++) {
            View childAt2 = h78Var.getChildAt(i3);
            if (childAt2 instanceof e74) {
                ((e74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        r1c.X(textView, p0c.y8, this.j1);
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

    public final vd1 Y() {
        jya paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vsb(1.0f, this.d1.c, -1));
        float f = paintingSize.a / 9.0f;
        m68 m68Var = new m68(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = m68Var;
        final byte b = 1;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth(this.u1 - bm.M(32.0f));
        vd1Var.setTypeface(hh8.e(this.i1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.N1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final gm3 gm3Var = this.P1;
            Objects.requireNonNull(gm3Var);
            vd1Var.setPositionProvider(new rq6(gm3Var, (byte) 29));
            final byte b2 = 0;
            vd1Var.setOnEditing(new cqc() { // from class: r68
                @Override // cqc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            gm3Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            gm3Var.r0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            vd1Var.setOnSeek(new cqc() { // from class: r68
                @Override // cqc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            gm3Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            gm3Var.r0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.s0.addView(vd1Var, o6f.c(-2.0f, -2));
        A0(vd1Var, 1);
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            vd1Var.j(1.0f / ov6Var.c);
            vd1Var.f(-(ov6Var.k + ov6Var.d));
        }
        return vd1Var;
    }

    public final xd6 Z(ld6 ld6Var) {
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        float measuredWidth = h78Var.getMeasuredWidth() <= 0 ? this.u1 : h78Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        xd6 xd6Var = new xd6(getContext(), K0, this.i1, ld6Var, measuredWidth / 360.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            xd6Var.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            xd6Var.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            xd6Var.setColor(i);
        }
        xd6Var.setDelegate(this);
        xd6Var.setMaxWidth(M);
        h78Var.addView(xd6Var, o6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            xd6Var.j(1.0f / ov6Var.c);
            xd6Var.f(-(ov6Var.k + ov6Var.d));
        }
        return xd6Var;
    }

    @Override // u58, p58
    public final void a() {
        C0(true);
    }

    public final bl6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        float measuredWidth = h78Var.getMeasuredWidth() <= 0 ? this.u1 : h78Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        bl6 bl6Var = new bl6(getContext(), K0, this.i1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            bl6Var.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            bl6Var.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            bl6Var.setColor(i);
        }
        bl6Var.setDelegate(this);
        bl6Var.setMaxWidth(M);
        h78Var.addView(bl6Var, o6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            bl6Var.j(1.0f / ov6Var.c);
            bl6Var.f(-(ov6Var.k + ov6Var.d));
        }
        return bl6Var;
    }

    @Override // oya, h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A8));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.d5));
        hashSet.add(Integer.valueOf(p0c.l5));
        hashSet.add(Integer.valueOf(p0c.tf));
        hashSet.add(Integer.valueOf(p0c.wf));
        hashSet.add(Integer.valueOf(p0c.zf));
        hashSet.add(Integer.valueOf(p0c.Df));
        hashSet.add(Integer.valueOf(p0c.yf));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.vi));
        hashSet.add(Integer.valueOf(p0c.oi));
        hashSet.add(Integer.valueOf(p0c.ni));
        hashSet.add(Integer.valueOf(p0c.pi));
        hashSet.add(Integer.valueOf(p0c.qi));
        hashSet.add(Integer.valueOf(p0c.vf));
        hashSet.add(Integer.valueOf(p0c.uf));
        hashSet.add(Integer.valueOf(p0c.U6));
    }

    @Override // p58
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final dk8 b0(String str, boolean z) {
        float f;
        jya jyaVar;
        this.S1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zf4.g(e, true);
            f = 1.0f;
        }
        h78 h78Var = this.s0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.u1, h78Var.getMeasuredWidth()) * 0.5d);
            jyaVar = new jya(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.v1, h78Var.getMeasuredHeight()) * 0.5d);
            jyaVar = new jya(f * floor2, floor2);
        }
        jya jyaVar2 = jyaVar;
        Pair P0 = bm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = jyaVar2.a;
            jyaVar2.a = jyaVar2.b;
            jyaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        dk8 dk8Var = new dk8(context, V, jyaVar2, str, intValue);
        dk8Var.setDelegate(this);
        h78Var.addView(dk8Var);
        W();
        return dk8Var;
    }

    @Override // p58
    public final void c(int i) {
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            A0((hyb) e74Var, i);
            hh8 e = hh8.e(this.i1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final te9 c0(boolean z) {
        String str;
        jya jyaVar = new jya(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        h78 h78Var = this.s0;
        if (h78Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < h78Var.getChildCount(); i++) {
                    View childAt = h78Var.getChildAt(i);
                    if (t7f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (h78Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (h78Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, h78Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, h78Var.getMeasuredHeight(), 0.0f);
            }
        }
        te9 te9Var = new te9(getContext(), V);
        te9Var.t0 = new emb(te9Var);
        te9Var.u0 = new emb(te9Var);
        te9Var.v0 = new qe9(te9Var);
        te9Var.w0 = new qe9(te9Var);
        gn gnVar = new gn(te9Var);
        te9Var.y0 = gnVar;
        gn gnVar2 = new gn(te9Var);
        te9Var.z0 = gnVar2;
        te9Var.B0 = 1.0f;
        te9Var.s0 = jyaVar;
        gnVar2.f(true, 1.0f);
        gnVar.f(true, 1.0f);
        ArrayList arrayList = uz6.e0(znc.t0).h;
        qe9 qe9Var = te9Var.v0;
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
        vf9 b = vf9.b(str);
        te9Var.x0 = b;
        qe9Var.e(b);
        te9Var.k();
        te9Var.setDelegate(this);
        h78Var.addView(te9Var);
        W();
        if (z) {
            u0(te9Var);
            w0(te9Var);
        }
        return te9Var;
    }

    public final k0a d0(String str, boolean z) {
        this.S1 = true;
        this.U1 = true;
        h0();
        h78 h78Var = this.s0;
        int measuredWidth = h78Var.getMeasuredWidth();
        h78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.u1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        jya jyaVar = new jya(floor, floor);
        k0a k0aVar = new k0a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (jyaVar.b / 2.0f) + bm.M(72.0f)), jyaVar, str);
        k0aVar.setDelegate(this);
        h78Var.addView(k0aVar);
        W();
        byte b = 0;
        if (z) {
            u0(k0aVar);
            post(new p68(this, k0aVar, b));
        }
        this.U1 = false;
        return k0aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.T1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov6 ov6Var;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (ov6Var = this.g0) != null) {
            canvas.save();
            r1 = this.o0 ? 0 : bm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = ov6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ov6Var.e)) / ov6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ov6Var.f)) / ov6Var.c);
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

    public final d78 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            f = -(ov6Var.k + ov6Var.d);
            f2 = 0.75f / ov6Var.c;
        } else {
            f = 0.0f;
        }
        x56 x56Var = new x56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        d78 d78Var = new d78(context, x56Var.a, x56Var.c, x56Var.b, new jya(floor, floor), document, obj);
        boolean L4 = fc7.L4(document);
        ImageReceiver imageReceiver = d78Var.z0;
        if (L4) {
            imageReceiver.o1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        d78Var.setDelegate(this);
        this.s0.addView(d78Var);
        W();
        return d78Var;
    }

    public final hyb f0(boolean z) {
        jya paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        hyb hybVar = new hyb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.d1, this.m0);
        float f = paintingSize.a / 9.0f;
        m68 m68Var = new m68(this, (byte) 0);
        hybVar.y0 = (int) (0.5f * f);
        hybVar.z0 = (int) (f * 2.0f);
        hybVar.A0 = m68Var;
        float f2 = K0.x;
        h78 h78Var = this.s0;
        if (f2 == h78Var.getMeasuredWidth() / 2.0f) {
            hybVar.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            hybVar.setStickyY(2);
        }
        hybVar.setDelegate(this);
        hybVar.setMaxWidth(this.u1 - bm.M(32.0f));
        int i = this.i1;
        hybVar.setTypeface(hh8.e(i).j);
        hybVar.setType(hh8.e(i).h);
        h78Var.addView(hybVar, o6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            hybVar.j(1.0f / ov6Var.c);
            hybVar.f(-(ov6Var.k + ov6Var.d));
        }
        if (z) {
            u0(hybVar);
            hybVar.q();
            x0(hybVar, false);
            hybVar.getFocusedView().requestFocus();
            bm.I3(hybVar.getFocusedView());
            this.l0 = true;
            int i2 = hh8.e(i).g;
            r58 r58Var = this.M0;
            r58Var.d(i2, true);
            r58Var.setOutlineType(hh8.e(i).h);
        }
        return hybVar;
    }

    public final ibd g0(fbd fbdVar) {
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        float measuredWidth = h78Var.getMeasuredWidth() <= 0 ? this.u1 : h78Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - bm.M(58.0f);
        ibd ibdVar = new ibd(getContext(), K0, this.i1, fbdVar, measuredWidth / 240.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            ibdVar.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            ibdVar.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            ibdVar.setColor(i);
        }
        ibdVar.setDelegate(this);
        ibdVar.setMaxWidth(M);
        h78Var.addView(ibdVar, o6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            ibdVar.j(1.0f / ov6Var.c);
            ibdVar.f(-(ov6Var.k + ov6Var.d));
        }
        return ibdVar;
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
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            return ov6Var.d + ov6Var.k;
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
        h78 h78Var = this.s0;
        int childCount = h78Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof rfb) {
                TLRPC.Document sticker = ((rfb) childAt).getSticker();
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
            } else if (childAt instanceof hyb) {
                CharSequence text = ((hyb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.i1, bnVar.getDocumentId());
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

    public ml9 getRenderView() {
        return this.p0;
    }

    public e74 getSelectedEntity() {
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

    @Override // unb
    public final boolean h(MotionEvent motionEvent) {
        if (this.T1) {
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
            h78 h78Var = this.s0;
            if (i >= h78Var.getChildCount()) {
                return;
            }
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof k0a) {
                byte b = 1;
                if (this.k0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(a73.h).withEndAction(new p68(this, (k0a) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // c74
    public final boolean i(e74 e74Var) {
        return x0(e74Var, true);
    }

    public abstract void i0();

    public final pb7 j0() {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i >= h78Var.getChildCount()) {
                return null;
            }
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof pb7) {
                return (pb7) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, hkb hkbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        h78 h78Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        pb7 pb7Var;
        ib7 ib7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        ih2 ih2Var;
        q6b q6bVar;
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
        l78 l78Var = this;
        g78 g78Var = l78Var.p0;
        int i6 = 0;
        h78 h78Var2 = l78Var.s0;
        byte b2 = 1;
        if (z) {
            createBitmap = g78Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, h78Var2.getMeasuredWidth()), Math.max(1, h78Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                l78Var.H0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < h78Var2.getChildCount(); i++) {
                    if (h78Var2.getChildAt(i) instanceof e74) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = h78Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = h78Var2.getChildAt(i7);
                        if (childAt instanceof e74) {
                            e74 e74Var = (e74) childAt;
                            e74Var.getPosition();
                            dsc dscVar = new dsc();
                            if (!(e74Var instanceof vd1)) {
                                if (arrayList != null) {
                                    boolean z12 = e74Var instanceof hyb;
                                    int i8 = l78Var.i1;
                                    if (z12) {
                                        dscVar.a = b2;
                                        hyb hybVar = (hyb) e74Var;
                                        CharSequence text = hybVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            h78Var = h78Var2;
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
                                                    csc cscVar = new csc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    cscVar.document_id = bnVar.getDocumentId();
                                                    cscVar.document = document;
                                                    cscVar.offset = spanned2.getSpanStart(bnVar);
                                                    cscVar.length = spanned2.getSpanEnd(bnVar) - cscVar.offset;
                                                    uf4.I(i8);
                                                    cscVar.a = uf4.M(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(cscVar.a).exists()) {
                                                            break;
                                                        }
                                                        uf4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        cscVar.a = uf4.M(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean Q2 = fc7.Q2(cscVar.document, z11);
                                                    if (Q2 || o0(cscVar.document)) {
                                                        cscVar.c = (byte) (cscVar.c | (Q2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (fc7.L4(cscVar.document)) {
                                                        cscVar.c = (byte) (cscVar.c | 8);
                                                    }
                                                    dscVar.k.add(cscVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        l78Var.H0 = l78Var.H0.multiply(valueOf).divide(l78Var.H0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    bnVarArr = bnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            h78Var = h78Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        dscVar.j = text.toString();
                                        dscVar.b = (byte) hybVar.getType();
                                        dscVar.l = hybVar.getSwatch().a;
                                        dscVar.m = hybVar.getTextSize();
                                        dscVar.n = hybVar.getTypeface();
                                        dscVar.p = hybVar.getAlign();
                                    } else {
                                        h78Var = h78Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (e74Var instanceof rfb) {
                                            dscVar.a = (byte) 0;
                                            rfb rfbVar = (rfb) e74Var;
                                            jya baseSize = rfbVar.getBaseSize();
                                            dscVar.f = baseSize.a;
                                            dscVar.g = baseSize.b;
                                            dscVar.B = rfbVar.getSticker();
                                            dscVar.C = rfbVar.getParentObject();
                                            TLRPC.Document sticker = rfbVar.getSticker();
                                            uf4.I(znc.t0);
                                            dscVar.j = uf4.M(sticker, null, true, true).getAbsolutePath();
                                            if (fc7.Q2(sticker, true) || o0(sticker)) {
                                                boolean Q22 = fc7.Q2(sticker, true);
                                                dscVar.b = (byte) (dscVar.b | (Q22 ? (byte) 1 : (byte) 4));
                                                r21 = (Q22 || o0(sticker)) ? rfbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    l78Var.H0 = l78Var.H0.multiply(valueOf2).divide(l78Var.H0.gcd(valueOf2));
                                                }
                                            }
                                            if (fc7.L4(sticker)) {
                                                dscVar.l = -1;
                                                dscVar.b = (byte) (dscVar.b | 8);
                                            }
                                            if (rfbVar.v0) {
                                                dscVar.b = (byte) (dscVar.b | 2);
                                            }
                                        } else if (e74Var instanceof dk8) {
                                            dk8 dk8Var = (dk8) e74Var;
                                            dscVar.a = (byte) 2;
                                            jya baseSize2 = dk8Var.getBaseSize();
                                            dscVar.f = baseSize2.a;
                                            dscVar.g = baseSize2.b;
                                            dscVar.j = dk8Var.q(i8);
                                            dscVar.u = dk8Var.J0;
                                            if (dk8Var.v0) {
                                                dscVar.b = (byte) (dscVar.b | 2);
                                            }
                                        } else if (e74Var instanceof bl6) {
                                            bl6 bl6Var = (bl6) e74Var;
                                            tk6 tk6Var = bl6Var.s0;
                                            dscVar.a = (byte) 3;
                                            dscVar.b = (byte) bl6Var.getType();
                                            dscVar.f = tk6Var.getWidth();
                                            dscVar.g = tk6Var.getHeight();
                                            dscVar.j = tk6Var.getText();
                                            dscVar.l = bl6Var.t0 ? bl6Var.getColor() : 0;
                                            dscVar.Q = tk6Var.E;
                                            dscVar.O = bl6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = bl6Var.x0;
                                            dscVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = tk6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                csc cscVar2 = new csc();
                                                cscVar2.document_id = codeEmojiDocument.id;
                                                cscVar2.document = codeEmojiDocument;
                                                uf4.I(i8);
                                                cscVar2.a = uf4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean Q23 = fc7.Q2(cscVar2.document, true);
                                                if (Q23 || o0(cscVar2.document)) {
                                                    cscVar2.c = (byte) (cscVar2.c | (Q23 ? (byte) 1 : (byte) 4));
                                                }
                                                dscVar.k.add(cscVar2);
                                            }
                                        } else if (e74Var instanceof ibd) {
                                            ibd ibdVar = (ibd) e74Var;
                                            tk6 tk6Var2 = ibdVar.s0;
                                            dscVar.a = (byte) 8;
                                            dscVar.b = (byte) ibdVar.getType();
                                            dscVar.f = tk6Var2.getWidth();
                                            dscVar.g = tk6Var2.getHeight();
                                            dscVar.j = tk6Var2.getText();
                                            dscVar.l = ibdVar.t0 ? ibdVar.getColor() : 0;
                                            dscVar.Q = tk6Var2.E;
                                            dscVar.P = ibdVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = ibdVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = tk6Var2.f.getColor();
                                            dscVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = tk6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                csc cscVar3 = new csc();
                                                cscVar3.document_id = codeEmojiDocument2.id;
                                                cscVar3.document = codeEmojiDocument2;
                                                uf4.I(i8);
                                                cscVar3.a = uf4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean Q24 = fc7.Q2(cscVar3.document, true);
                                                if (Q24 || o0(cscVar3.document)) {
                                                    cscVar3.c = (byte) (cscVar3.c | (Q24 ? (byte) 1 : (byte) 4));
                                                }
                                                dscVar.k.add(cscVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(dscVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            dscVar.q = view.getWidth();
                                            dscVar.r = view.getHeight();
                                            dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                            dscVar.g = (view.getHeight() * scaleY) / h78Var.getMeasuredHeight();
                                            dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / h78Var.getMeasuredWidth();
                                            dscVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / h78Var.getMeasuredHeight();
                                            dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            dscVar.y = ((view.getWidth() / 2.0f) + x) / h78Var.getMeasuredWidth();
                                            dscVar.z = ((view.getHeight() / 2.0f) + y) / h78Var.getMeasuredHeight();
                                            dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                            dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                            dscVar.v = scaleX;
                                            if (e74Var instanceof pb7) {
                                                z9 = z7;
                                                if (e74Var instanceof rfb) {
                                                    float u = ((rfb) e74Var).z0.u();
                                                    float f = (dscVar.f / 2.0f) + dscVar.c;
                                                    float f2 = (dscVar.g / 2.0f) + dscVar.d;
                                                    float measuredWidth = h78Var.getMeasuredWidth() / h78Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (dscVar.f * measuredWidth) / u;
                                                        dscVar.g = f3;
                                                        dscVar.r = (int) (dscVar.q / u);
                                                        dscVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (dscVar.g / measuredWidth) * u;
                                                        dscVar.f = f4;
                                                        dscVar.q = (int) (dscVar.r * u);
                                                        dscVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = dscVar.N;
                                                    if (mediaArea3 != null && (((z10 = e74Var instanceof bl6)) || (e74Var instanceof ibd) || (e74Var instanceof xd6) || (e74Var instanceof te9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = dscVar.c;
                                                        float f6 = dscVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((dscVar.g / 2.0f) + dscVar.d) * 100.0f;
                                                        if (z10) {
                                                            tk6 tk6Var3 = ((bl6) e74Var).s0;
                                                            mediaAreaCoordinates2.w = nu9.e((tk6Var3.J << 1) * scaleX, h78Var.getMeasuredWidth(), f6, 100.0f);
                                                            dscVar.N.coordinates.h = nu9.e((tk6Var3.K << 1) * scaleY, h78Var.getMeasuredHeight(), dscVar.g, 100.0f);
                                                        } else if (e74Var instanceof ibd) {
                                                            tk6 tk6Var4 = ((ibd) e74Var).s0;
                                                            mediaAreaCoordinates2.w = nu9.e((tk6Var4.J << 1) * scaleX, h78Var.getMeasuredWidth(), f6, 100.0f);
                                                            dscVar.N.coordinates.h = nu9.e((tk6Var4.K << 1) * scaleY, h78Var.getMeasuredHeight(), dscVar.g, 100.0f);
                                                        } else if (e74Var instanceof xd6) {
                                                            md6 md6Var = ((xd6) e74Var).s0;
                                                            mediaAreaCoordinates2.w = nu9.e((md6Var.f << 1) * scaleX, h78Var.getMeasuredWidth(), f6, 100.0f);
                                                            dscVar.N.coordinates.h = nu9.e((md6Var.h << 1) * scaleY, h78Var.getMeasuredHeight(), dscVar.g, 100.0f);
                                                        } else if (e74Var instanceof te9) {
                                                            te9 te9Var = (te9) e74Var;
                                                            float padding = ((te9Var.getPadding() << 1) * scaleX) / h78Var.getMeasuredWidth();
                                                            float padding2 = ((te9Var.getPadding() << 1) * scaleX) / h78Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = dscVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (dscVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (dscVar.g - padding2) * 100.0f;
                                                        }
                                                        dscVar.N.coordinates.rotation = ((-dscVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((bl6) e74Var).s0.getRadius();
                                                        } else if (e74Var instanceof ibd) {
                                                            radius = ((ibd) e74Var).s0.getRadius();
                                                        } else if (e74Var instanceof xd6) {
                                                            radius = ((xd6) e74Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                pb7 pb7Var2 = (pb7) e74Var;
                                                jb7 jb7Var = pb7Var2.t0;
                                                ib7 ib7Var2 = pb7Var2.s0;
                                                RectF rectF = bm.P;
                                                z9 = z7;
                                                double r = pb7Var2.r(rectF);
                                                rectF.offset(ib7Var2.getX(), ib7Var2.getY());
                                                rectF.offset(jb7Var.getX(), jb7Var.getY());
                                                dscVar.N.coordinates.x = (((rectF.centerX() * scaleX) + nu9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / h78Var.getMeasuredWidth()) * 100.0f;
                                                dscVar.N.coordinates.y = (((rectF.centerY() * scaleY) + nu9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / h78Var.getMeasuredHeight()) * 100.0f;
                                                dscVar.N.coordinates.w = ((rectF.width() * scaleX) / h78Var.getMeasuredWidth()) * 100.0f;
                                                dscVar.N.coordinates.h = ((rectF.height() * scaleY) / h78Var.getMeasuredHeight()) * 100.0f;
                                                dscVar.N.coordinates.rotation = ((-dscVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = dscVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (e74Var instanceof xd6) {
                                                xd6 xd6Var = (xd6) e74Var;
                                                md6 md6Var2 = xd6Var.s0;
                                                dscVar.a = (byte) 7;
                                                if (md6Var2.e()) {
                                                    dscVar.b = (byte) md6Var2.getPreviewType();
                                                } else {
                                                    dscVar.b = (byte) xd6Var.getType();
                                                }
                                                dscVar.f = md6Var2.getWidth();
                                                dscVar.g = md6Var2.getHeight();
                                                dscVar.l = xd6Var.v0 ? xd6Var.getColor() : 0;
                                                dscVar.Q = md6Var2.e;
                                                dscVar.a0 = xd6Var.w0;
                                                boolean z13 = md6Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = md6Var2.U;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        fu5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.R, false);
                                                    }
                                                    ld6 ld6Var = dscVar.a0;
                                                    ld6Var.a |= 4;
                                                    ld6Var.i = md6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                dscVar.N = tL_mediaAreaUrl;
                                                ld6 ld6Var2 = xd6Var.w0;
                                                if (ld6Var2 != null) {
                                                    TLRPC.WebPage webPage = ld6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? xd6Var.w0.c : xd6Var.w0.d.url;
                                                    dscVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (e74Var instanceof te9) {
                                                    te9 te9Var2 = (te9) e74Var;
                                                    dscVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    dscVar.N = tL_mediaAreaSuggestedReaction;
                                                    vf9 currentReaction = te9Var2.getCurrentReaction();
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
                                                    dscVar.N.dark = te9Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = dscVar.N;
                                                    mediaArea4.flipped = te9Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (e74Var instanceof k0a) {
                                                    k0a k0aVar = (k0a) e74Var;
                                                    jya baseSize3 = k0aVar.getBaseSize();
                                                    dscVar.f = baseSize3.a;
                                                    dscVar.g = baseSize3.b;
                                                    dscVar.a = (byte) 5;
                                                    if (hkbVar != null) {
                                                        dscVar.j = hkbVar.o0.getAbsolutePath();
                                                        dscVar.R = hkbVar.r0;
                                                        long j = hkbVar.q0;
                                                        dscVar.U = j;
                                                        float f7 = j;
                                                        dscVar.S = (long) (hkbVar.s0 * f7);
                                                        dscVar.T = (long) (hkbVar.t0 * f7);
                                                    }
                                                    dscVar.b = (byte) 4;
                                                    if (k0aVar.t0) {
                                                        dscVar.b = (byte) 6;
                                                    }
                                                } else if (e74Var instanceof pb7) {
                                                    pb7 pb7Var3 = (pb7) e74Var;
                                                    ib7 ib7Var3 = pb7Var3.s0;
                                                    ArrayList arrayList3 = pb7Var3.u0;
                                                    jb7 jb7Var2 = pb7Var3.t0;
                                                    dscVar.a = (byte) 6;
                                                    int width = pb7Var3.getWidth();
                                                    dscVar.q = width;
                                                    dscVar.f = width;
                                                    int height = pb7Var3.getHeight();
                                                    dscVar.r = height;
                                                    dscVar.g = height;
                                                    fc7 fc7Var = arrayList3.size() > 0 ? (fc7) arrayList3.get(0) : null;
                                                    if (fc7Var != null && (message = fc7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            dscVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= jb7Var2.getChildCount()) {
                                                                    ih2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = jb7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof ih2) {
                                                                    ih2Var = (ih2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (ih2Var == null || (q6bVar = ih2Var.E0) == null || (imageReceiver3 = q6bVar.d) == null) {
                                                                pb7Var = pb7Var3;
                                                                ib7Var = ib7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (hkbVar != null) {
                                                                        Matrix matrix = hkbVar.n0;
                                                                        if (hkbVar.K) {
                                                                            matrix.reset();
                                                                            if (jb7Var2.getChildCount() == 1) {
                                                                                view3 = jb7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof yd2 ? ((yd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, hkbVar.k0), imageReceiver2.O0 / Math.max(1, hkbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((hkbVar.k0 * max) / 2.0f), imageReceiver2.r() - ((hkbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(ib7Var.getX(), ib7Var.getY());
                                                                                matrix.postTranslate(jb7Var2.getX(), jb7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(pb7Var.getScaleX(), pb7Var.getScaleY(), pb7Var.getPivotX(), pb7Var.getPivotY());
                                                                                matrix.postRotate(pb7Var.getRotation(), pb7Var.getPivotX(), pb7Var.getPivotY());
                                                                                matrix.postTranslate(pb7Var.getX(), pb7Var.getY());
                                                                                matrix.postScale(1.0f / h78Var.getWidth(), 1.0f / h78Var.getHeight());
                                                                                matrix.postScale(hkbVar.i0, hkbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(dscVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                dscVar.q = view.getWidth();
                                                                dscVar.r = view.getHeight();
                                                                dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                                                dscVar.g = (view.getHeight() * scaleY2) / h78Var.getMeasuredHeight();
                                                                dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / h78Var.getMeasuredWidth();
                                                                dscVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / h78Var.getMeasuredHeight();
                                                                dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                dscVar.y = ((view.getWidth() / 2.0f) + x2) / h78Var.getMeasuredWidth();
                                                                dscVar.z = ((view.getHeight() / 2.0f) + y2) / h78Var.getMeasuredHeight();
                                                                dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                                                dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                                                dscVar.v = scaleX;
                                                                if (e74Var instanceof pb7) {
                                                                }
                                                                mediaArea = dscVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.t0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = bm.M(110.0f);
                                                                    float q = imageReceiver3.q() + ih2Var.getX() + jb7Var2.getX() + ih2Var.z0;
                                                                    float r2 = imageReceiver3.r() + ih2Var.getY() + jb7Var2.getY() + ih2Var.A0;
                                                                    dsc dscVar2 = new dsc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    dscVar2.a = (byte) 0;
                                                                    dscVar2.f = M;
                                                                    dscVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    dscVar2.B = document2;
                                                                    dscVar2.C = starGift;
                                                                    uf4.I(znc.t0);
                                                                    dscVar2.j = uf4.N(document2, true).getAbsolutePath();
                                                                    if (fc7.Q2(document2, true) || o0(document2)) {
                                                                        boolean Q25 = fc7.Q2(document2, true);
                                                                        dscVar2.b = (byte) (dscVar2.b | (Q25 ? (byte) 1 : (byte) 4));
                                                                        cd9 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (Q25 || o0(document2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            l78Var.H0 = l78Var.H0.multiply(valueOf3).divide(l78Var.H0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    dscVar2.q = i15;
                                                                    dscVar2.r = i15;
                                                                    dscVar2.f = (M * scaleX2) / h78Var.getMeasuredWidth();
                                                                    dscVar2.g = (M * scaleY3) / h78Var.getMeasuredHeight();
                                                                    dscVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    dscVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float x5 = nu9.x(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    pb7Var = pb7Var3;
                                                                    ib7Var = ib7Var3;
                                                                    view = childAt;
                                                                    double d2 = x5;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x6 = nu9.x(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    dscVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x6)) + dscVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x6) + (Math.sin(rotation) * d2) + dscVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + dscVar2.c;
                                                                    dscVar2.c = f9;
                                                                    dscVar2.d = (f8 * scaleY3) + cos;
                                                                    dscVar2.c = f9 / h78Var.getMeasuredWidth();
                                                                    dscVar2.d /= h78Var.getMeasuredHeight();
                                                                    dscVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    dscVar2.v = scaleX2;
                                                                    arrayList.add(dscVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    pb7Var = pb7Var3;
                                                                    ib7Var = ib7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(dscVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                dscVar.q = view.getWidth();
                                                                dscVar.r = view.getHeight();
                                                                dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                                                dscVar.g = (view.getHeight() * scaleY22) / h78Var.getMeasuredHeight();
                                                                dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / h78Var.getMeasuredWidth();
                                                                dscVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / h78Var.getMeasuredHeight();
                                                                dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                dscVar.y = ((view.getWidth() / 2.0f) + x22) / h78Var.getMeasuredWidth();
                                                                dscVar.z = ((view.getHeight() / 2.0f) + y22) / h78Var.getMeasuredHeight();
                                                                dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                                                dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                                                dscVar.v = scaleX;
                                                                if (e74Var instanceof pb7) {
                                                                }
                                                                mediaArea = dscVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    pb7Var = pb7Var3;
                                                    ib7Var = ib7Var3;
                                                    view = childAt;
                                                    if (fc7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        dscVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) dscVar.N).channel = pk7.u1(i8).h1(-hkb.p(fc7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) dscVar.N;
                                                        Boolean C = hkb.C(fc7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? fc7Var.k.fwd_from.channel_post : fc7Var.i1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        dscVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(dscVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    dscVar.q = view.getWidth();
                                                    dscVar.r = view.getHeight();
                                                    dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                                    dscVar.g = (view.getHeight() * scaleY222) / h78Var.getMeasuredHeight();
                                                    dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / h78Var.getMeasuredWidth();
                                                    dscVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / h78Var.getMeasuredHeight();
                                                    dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    dscVar.y = ((view.getWidth() / 2.0f) + x222) / h78Var.getMeasuredWidth();
                                                    dscVar.z = ((view.getHeight() / 2.0f) + y222) / h78Var.getMeasuredHeight();
                                                    dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                                    dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                                    dscVar.v = scaleX;
                                                    if (e74Var instanceof pb7) {
                                                    }
                                                    mediaArea = dscVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(dscVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                dscVar.q = view.getWidth();
                                                dscVar.r = view.getHeight();
                                                dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                                dscVar.g = (view.getHeight() * scaleY2222) / h78Var.getMeasuredHeight();
                                                dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / h78Var.getMeasuredWidth();
                                                dscVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / h78Var.getMeasuredHeight();
                                                dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                dscVar.y = ((view.getWidth() / 2.0f) + x2222) / h78Var.getMeasuredWidth();
                                                dscVar.z = ((view.getHeight() / 2.0f) + y2222) / h78Var.getMeasuredHeight();
                                                dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                                dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                                dscVar.v = scaleX;
                                                if (e74Var instanceof pb7) {
                                                }
                                                mediaArea = dscVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            l78Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            h78Var2 = h78Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(dscVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    dscVar.q = view.getWidth();
                                    dscVar.r = view.getHeight();
                                    dscVar.f = (view.getWidth() * scaleX) / h78Var.getMeasuredWidth();
                                    dscVar.g = (view.getHeight() * scaleY22222) / h78Var.getMeasuredHeight();
                                    dscVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / h78Var.getMeasuredWidth();
                                    dscVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / h78Var.getMeasuredHeight();
                                    dscVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    dscVar.y = ((view.getWidth() / 2.0f) + x22222) / h78Var.getMeasuredWidth();
                                    dscVar.z = ((view.getHeight() / 2.0f) + y22222) / h78Var.getMeasuredHeight();
                                    dscVar.w = dscVar.q / h78Var.getMeasuredWidth();
                                    dscVar.x = dscVar.r / h78Var.getMeasuredHeight();
                                    dscVar.v = scaleX;
                                    if (e74Var instanceof pb7) {
                                    }
                                    mediaArea = dscVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    h78Var = h78Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && dscVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / h78Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(dscVar.c * h78Var.getMeasuredWidth(), dscVar.d * h78Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((dscVar.f / 2.0f) / view.getScaleX()) * h78Var.getMeasuredWidth(), ((dscVar.g / 2.0f) / view.getScaleY()) * h78Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof hyb) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof pb7) {
                                                    pb7 pb7Var4 = (pb7) view2;
                                                    jb7 jb7Var3 = pb7Var4.t0;
                                                    boolean z14 = true;
                                                    pb7Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < jb7Var3.getChildCount()) {
                                                        View childAt3 = jb7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof yd2) {
                                                            ((yd2) childAt3).id = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    pb7Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < jb7Var3.getChildCount()) {
                                                        View childAt4 = jb7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof yd2) {
                                                            ((yd2) childAt4).id = z15;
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
                                                Bitmap a = wd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    zf4.f(e);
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
                                        imageReceiver.t0(true, false);
                                        i7 = i5 + 1;
                                        l78Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        h78Var2 = h78Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                l78Var = this;
                                b2 = b;
                                i6 = i3;
                                h78Var2 = h78Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((vd1) e74Var).y(h78Var2.getMeasuredWidth(), h78Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        h78Var = h78Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        l78Var = this;
                        b2 = b;
                        i6 = i3;
                        h78Var2 = h78Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = g78Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        l78Var.H0 = BigInteger.ONE;
        i2 = 0;
        while (i < h78Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.e0.a() || this.S1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.X1) {
            D0(0);
        }
        if (z) {
            n54 n54Var = this.W1;
            if (n54Var == null || n54Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.W1.getMeasuredHeight());
            ofFloat.addUpdateListener(new e68(this, b));
            this.Z1 = true;
            ofFloat.addListener(new z68(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        n54 n54Var;
        if (!this.X1 && (n54Var = this.W1) != null && n54Var.getVisibility() != 8) {
            this.W1.setVisibility(8);
        }
        int i = this.a2;
        this.a2 = 0;
        if (i != 0) {
            this.r1.a();
        }
    }

    @Override // c74
    public final boolean o() {
        return !(this.k0 instanceof pb7);
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.N1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.o(false);
        }
        this.P1.o(false);
        hf9 hf9Var = this.C1;
        if (hf9Var != null) {
            bm.F2(hf9Var);
            this.C1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ld1 ld1Var;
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
        e74 e74Var = this.k0;
        if (e74Var != null) {
            e74Var.m();
        }
        measureChild(this.u0, i, i2);
        measureChild(this.E0, i, i2);
        measureChild(this.w0, i, i2);
        qd1 qd1Var = this.N1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.v0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.a2 - this.p1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        u68 u68Var = this.t0;
        u68Var.setPadding(u68Var.getPaddingLeft(), bm.M(12.0f), u68Var.getPaddingRight(), u68Var.getPaddingBottom());
        measureChild(u68Var, i, i2);
        this.h0 = false;
        if (bm.M(20.0f) >= 0 && !this.X1 && !this.Z1) {
            this.h0 = true;
            n0();
            this.h0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // c74
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(hh8 hh8Var, Integer num) {
        hh8Var.h(num.intValue(), true);
        hh8Var.g();
        setNewColor(num.intValue());
        this.Z0.setSelectedColorIndex(hh8Var.d());
        this.w1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.F1) {
            if (this.C1.getReactionsWindow() == null || this.C1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.C1.b();
            return true;
        }
        if (this.e1) {
            C0(false);
            return true;
        }
        if (this.X1) {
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
        this.r1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }

    @Override // u58
    public final void s(b21 b21Var) {
        boolean z = b21Var instanceof v11;
        o78 o78Var = this.E0;
        if (z || (b21Var instanceof x11)) {
            o78Var.b(0.4f, 1.75f);
        } else {
            o78Var.b(0.05f, 1.0f);
        }
        o78Var.setDrawCenter(!(b21Var instanceof a21));
        g78 g78Var = this.p0;
        if (g78Var.getCurrentBrush() instanceof a21) {
            this.D0 = true;
        }
        g78Var.setBrush(b21Var);
        vsb vsbVar = this.d1;
        int i = vsbVar.a;
        vsbVar.a = hh8.e(this.i1).c();
        vsbVar.c = this.F0.get();
        y0(vsbVar, Integer.valueOf(i), false);
        this.q0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(an0 an0Var) {
        this.H1 = an0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.T1 != z) {
            this.T1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i >= h78Var.getChildCount()) {
                return;
            }
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof rfb) {
                ImageReceiver imageReceiver = ((rfb) childAt).z0;
                cd9 x = imageReceiver.x();
                imageReceiver.l();
                if (x != null) {
                    x.J(Math.round(((j % x.n()) / x.n()) * x.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.B1) {
            this.B1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.o1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.n1 = runnable;
    }

    @Override // p58
    public final void t() {
        if (!this.Y1 && !this.X1) {
            this.S1 = true;
            f0(true);
            return;
        }
        if (this.X1) {
            e74 e74Var = this.k0;
            if (e74Var instanceof hyb) {
                this.r1.e = true;
                bm.I3(((hyb) e74Var).getEditText());
            }
        }
        D0(!this.X1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new ft6((Object) this, (byte) 12), 350L);
        a78 a78Var = new a78(this, getContext(), this.j1, i);
        this.R1 = a78Var;
        wnb wnbVar = this.p1;
        Objects.requireNonNull(wnbVar);
        a78Var.s1 = new ny4((Object) wnbVar, (byte) 28);
        boolean[] zArr = {true};
        a78Var.setOnDismissListener(new g56(this, zArr, i, (byte) 1));
        a78Var.u1 = new o68(this);
        a78Var.F0(new r(this, zArr, a78Var, (byte) 2));
        a78Var.show();
        s0(true);
    }

    @Override // c74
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

    public final void u0(e74 e74Var) {
        this.e0.b(e74Var.getUUID(), new l68(this, e74Var, (byte) 0));
    }

    @Override // oya, h0c
    public final void updateColors() {
        this.h1.setColor(-15132391);
    }

    @Override // c74
    public final int[] v(e74 e74Var) {
        int i = (int) e74Var.getPosition().x;
        int[] iArr = this.V1;
        iArr[0] = i;
        iArr[1] = (int) e74Var.getPosition().y;
        return iArr;
    }

    public final void v0(e74 e74Var) {
        e74 e74Var2 = this.k0;
        if (e74Var == e74Var2 && e74Var2 != null) {
            e74Var2.l(e74Var2.o0, false);
            x0(null, true);
            if (e74Var instanceof hyb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(e74Var);
        W();
        if (e74Var != null) {
            UUID uuid = e74Var.getUUID();
            ylc ylcVar = this.e0;
            ylcVar.b.remove(uuid);
            ylcVar.c.remove(uuid);
            bm.g3(new eyb(ylcVar, (byte) 23));
        }
        o78 o78Var = this.E0;
        zd3 zd3Var = this.F0;
        o78Var.setValueOverride(zd3Var);
        o78Var.setShowPreview(true);
        float f = zd3Var.get();
        vsb vsbVar = this.d1;
        vsbVar.c = f;
        y0(vsbVar, null, false);
        if (this.U1 || !(e74Var instanceof k0a)) {
            return;
        }
        xnb xnbVar = ((bnb) this).h2;
        nnb nnbVar = xnbVar.Y0;
        if (nnbVar != null) {
            nnbVar.s(null, null, true);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            bnbVar.h0();
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            onbVar.setHasRoundVideo(false);
        }
        hkb hkbVar = xnbVar.L1;
        if (hkbVar != null) {
            File file = hkbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                hkbVar = xnbVar.L1;
                hkbVar.o0 = null;
            }
            if (hkbVar.p0 != null) {
                try {
                    new File(xnbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xnbVar.L1.p0 = null;
            }
        }
    }

    @Override // u58
    public final hh8 w() {
        return hh8.e(this.i1);
    }

    public final void w0(e74 e74Var) {
        x0(e74Var, true);
    }

    public final boolean x0(e74 e74Var, boolean z) {
        boolean z2;
        m5c m5cVar;
        m5c m5cVar2;
        hf9 hf9Var;
        int i;
        boolean z3 = e74Var instanceof hyb;
        byte b = 2;
        if (z3 && ((i = this.A0) != -1 ? i != 2 : this.z0 != 2)) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.e1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            hyb hybVar = (hyb) e74Var;
            int gravity = hybVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            r58 r58Var = this.M0;
            r58Var.setAlignment(i2);
            b68 typeface = hybVar.getTypeface();
            if (typeface != null) {
                r58Var.setTypeface(typeface.a);
            }
            r58Var.e(hybVar.getType(), true);
            this.v0.invalidate();
        }
        e74 e74Var2 = this.k0;
        if (e74Var2 == null) {
            z2 = false;
        } else {
            if (e74Var2 == e74Var) {
                if (!e74Var.f0) {
                    if (e74Var instanceof bl6) {
                        bl6 bl6Var = (bl6) e74Var;
                        bl6Var.setType((bl6Var.getType() + 1) % bl6Var.getTypesCount());
                        return true;
                    }
                    if (e74Var instanceof ibd) {
                        ibd ibdVar = (ibd) e74Var;
                        ibdVar.setType((ibdVar.getType() + 1) % ibdVar.getTypesCount());
                        return true;
                    }
                    if (e74Var instanceof xd6) {
                        xd6 xd6Var = (xd6) e74Var;
                        md6 md6Var = xd6Var.s0;
                        if (md6Var.e()) {
                            md6Var.setPreviewType(md6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        xd6Var.setType(xd6Var.getNextType());
                        return true;
                    }
                    if (!this.l0) {
                        if (e74Var instanceof hyb) {
                            this.n0 = true;
                            i0();
                            return true;
                        }
                        if (!(e74Var instanceof te9)) {
                            G0(e74Var2);
                            return true;
                        }
                        te9 te9Var = (te9) e74Var;
                        if (this.F1 && this.D1 == e74Var) {
                            te9Var.q(true);
                            return true;
                        }
                        te9 te9Var2 = this.D1;
                        if (te9Var2 != null && te9Var2 != te9Var && (hf9Var = this.C1) != null) {
                            hf9Var.animate().alpha(0.0f).setListener(new x68(hf9Var, r2));
                            this.C1 = null;
                            this.F1 = false;
                            this.E1 = 0.0f;
                        }
                        if (this.C1 == null) {
                            hf9 hf9Var2 = new hf9(2, this.i1, new uv0(new n83(), b), getContext(), LaunchActivity.R());
                            this.C1 = hf9Var2;
                            en0 en0Var = new en0(this.H1, hf9Var2, 0, false);
                            this.C1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                            this.p1.addView(this.C1, o6f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(fp2.p(-16777216, xw7.E1));
                            this.C1.setDelegate(new y68(this, en0Var, paint));
                            this.C1.m(null, null, true);
                        }
                        this.C1.setFragment(LaunchActivity.R());
                        this.D1 = te9Var;
                        I0(true);
                        return true;
                    }
                    if (e74Var2 instanceof hyb) {
                        bm.I3(((hyb) e74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            e74Var2.l(e74Var2.o0, false);
            e74 e74Var3 = this.k0;
            if (e74Var3 instanceof hyb) {
                ((hyb) e74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.x1(((hyb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((e74Var3 instanceof k0a) && (m5cVar2 = ((bnb) this).h2.a1) != null) {
                m5cVar2.r(false);
            }
            z2 = true;
        }
        e74 e74Var4 = this.k0;
        this.k0 = e74Var;
        if ((e74Var4 instanceof hyb) && TextUtils.isEmpty(((hyb) e74Var4).getText()) && !(e74Var4 instanceof vd1)) {
            v0(e74Var4);
        }
        e74 e74Var5 = this.k0;
        if (e74Var4 != e74Var5 && (e74Var5 instanceof k0a) && (m5cVar = ((bnb) this).h2.a1) != null) {
            m5cVar.r(true);
        }
        e74 e74Var6 = this.k0;
        zd3 zd3Var = this.F0;
        vsb vsbVar = this.d1;
        o78 o78Var = this.E0;
        if (e74Var6 != null) {
            u68 u68Var = this.r0;
            e74Var6.o0 = u68Var;
            e74Var6.l(u68Var, true);
            e74 e74Var7 = this.k0;
            if (e74Var7 instanceof hyb) {
                hyb hybVar2 = (hyb) e74Var7;
                hybVar2.getSwatch().c = vsbVar.c;
                hybVar2.B0 = false;
                z0(hybVar2.getSwatch());
                float f = (int) (this.i0.a / 9.0f);
                setTextWeightRange(hybVar2);
                o78Var.setValueOverride(new l56(hybVar2, f, z4 ? (byte) 1 : (byte) 0));
                o78Var.setShowPreview(false);
            } else {
                o78Var.setValueOverride(zd3Var);
                o78Var.setShowPreview(true);
                vsbVar.c = zd3Var.get();
                y0(vsbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.C0;
            if (valueAnimator2 != null && this.A0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.e1) {
                C0(false);
            }
            L0(0);
            o78Var.setValueOverride(zd3Var);
            o78Var.setShowPreview(true);
            vsbVar.c = zd3Var.get();
            y0(vsbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(vsb vsbVar, Integer num, boolean z) {
        vsb vsbVar2 = this.d1;
        if (vsbVar2 != vsbVar) {
            vsbVar2.a = vsbVar.a;
            vsbVar2.b = vsbVar.b;
            vsbVar2.c = vsbVar.c;
            int i = this.i1;
            hh8.e(i).h(vsbVar.a, true);
            hh8.e(i).j(vsbVar.c);
        }
        int i2 = vsbVar.a;
        g78 g78Var = this.p0;
        g78Var.setColor(i2);
        g78Var.setBrushSize(vsbVar.c);
        int i3 = vsbVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            t68 t68Var = this.u0;
            if (t68Var != null) {
                t68Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new d64(this, num, i3, b));
            duration.start();
        }
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            if (this.M1) {
                return;
            }
            ((hyb) e74Var).setSwatch(new vsb(vsbVar.b, vsbVar.c, vsbVar.a));
            return;
        }
        if (z) {
            if (e74Var instanceof bl6) {
                ((bl6) e74Var).setColor(vsbVar.a);
                ((bl6) this.k0).setType(3);
            } else if (e74Var instanceof ibd) {
                ((ibd) e74Var).setColor(vsbVar.a);
                ((ibd) this.k0).setType(3);
            } else if (e74Var instanceof xd6) {
                ((xd6) e74Var).setColor(vsbVar.a);
                ((xd6) this.k0).setType(0);
            }
        }
    }

    @Override // u58
    public final void z() {
        H0(new m68(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(vsb vsbVar) {
        y0(vsbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
