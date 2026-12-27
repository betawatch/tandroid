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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class sd8 extends c6b implements cc8, bb4, yb8, a6b, ivb {
    public h7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public vl9 F1;
    public boolean G0;
    public hl9 G1;
    public final vd8 H0;
    public float H1;
    public final zo4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public po0 K1;
    public TextView L0;
    public final e30 L1;
    public TextView M0;
    public final bvb M1;
    public TextView N0;
    public boolean N1;
    public final dc8 O0;
    public ObjectAnimator O1;
    public final ac8 P0;
    public boolean P1;
    public final lc8 Q0;
    public final ef1 Q1;
    public final ImageView R0;
    public final urb R1;
    public final LinearLayout S0;
    public final bl3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public id8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public j94 Z1;
    public boolean a1;
    public boolean a2;
    public z8b b1;
    public boolean b2;
    public final dd8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final qb8 e0;
    public final Paint e1;
    public boolean e2;
    public final vb8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final l0c g1;
    public int g2;
    public final lde h0;
    public boolean h1;
    public int h2;
    public final kv3 i0;
    public z8b i1;
    public boolean i2;
    public final l17 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public v5b l0;
    public final int l1;
    public boolean m0;
    public final ww5 m1;
    public db4 n0;
    public o8 n1;
    public boolean o0;
    public rd8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final nd8 s0;
    public final kvb s1;
    public final wb t0;
    public AnimatorSet t1;
    public final cd8 u0;
    public final ed8 u1;
    public final od8 v0;
    public urb v1;
    public final cd8 w0;
    public ArrayList w1;
    public final bd8 x0;
    public int x1;
    public final cd8 y0;
    public int y1;
    public final FrameLayout z0;
    public er2 z1;

    public sd8(Context context, boolean z, File file, boolean z2, boolean z3, kvb kvbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, urb urbVar, int i3, int i4, l17 l17Var, po0 po0Var, ua3 ua3Var, e30 e30Var, bvb bvbVar) {
        super(context, activity);
        l0c l0cVar;
        po0 po0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final qub qubVar = (qub) this;
        zo4 zo4Var = new zo4((Object) qubVar, (byte) 24);
        this.I0 = zo4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        l0c l0cVar2 = new l0c(1.0f, 0.016773745f, -1);
        this.g1 = l0cVar2;
        this.k1 = new Paint(1);
        bl3 bl3Var = new bl3((Object) qubVar, (byte) 25);
        this.S1 = bl3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new ak7(qubVar, (byte) 4);
        setDelegate(this);
        this.K1 = po0Var;
        this.L1 = e30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = kvbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = bvbVar;
        this.l1 = i;
        if (z2 && !z3 && urbVar != null && urbVar.L != null && !urbVar.v()) {
            this.R1 = urbVar;
            File file2 = urbVar.L;
            ef1 ef1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new ef1(file2, bl3Var) : null;
            this.Q1 = ef1Var;
            if (ef1Var != null) {
                ef1Var.d = new qc8(qubVar, (byte) 0);
            }
        }
        ww5 ww5Var = new ww5(ua3Var);
        this.m1 = ww5Var;
        this.j0 = l17Var;
        this.r0 = context instanceof BubbleActivity;
        rn8 e = rn8.e(i);
        e.i(0, true);
        l0cVar2.a = e.c();
        l0cVar2.c = e.i;
        kv3 kv3Var = new kv3("Paint", true);
        this.i0 = kv3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        lde ldeVar = new lde();
        this.h0 = ldeVar;
        ldeVar.a = new ha8(qubVar, (byte) 1);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        ce8 ce8Var = new ce8(getPaintingSize(), null, i2, po0Var);
        if (urbVar == null || !urbVar.u) {
            l0cVar = l0cVar2;
            po0Var2 = po0Var;
        } else {
            l0cVar = l0cVar2;
            po0Var2 = null;
        }
        nd8 nd8Var = new nd8(qubVar, context, ce8Var, bitmap, bitmap2, po0Var2);
        this.s0 = nd8Var;
        nd8Var.setDelegate(new kc5(qubVar, (byte) 15));
        nd8Var.setUndoStore(ldeVar);
        nd8Var.setQueue(kv3Var);
        nd8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, qubVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        od8 od8Var = new od8(qubVar, context, new hk3((Object) qubVar, (byte) 29));
        this.v0 = od8Var;
        this.v1 = urbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        od8Var.setVisibility(4);
        this.u0 = new cd8(qubVar, context, (byte) 1);
        cd8 cd8Var = new cd8(qubVar, context, (byte) 2);
        this.w0 = cd8Var;
        cd8Var.setPadding(an.M(4.0f), an.M(12.0f), an.M(4.0f), an.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        cd8Var.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(cd8Var, tzg.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        final byte b = 1;
        imageView.setBackground(ord.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: rc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                qub qubVar2 = qubVar;
                switch (b2) {
                    case 0:
                        if (!qubVar2.h1) {
                            if (!qubVar2.a2) {
                                if (!qubVar2.o0) {
                                    Runnable runnable = qubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    qubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                qubVar2.m0(true);
                                break;
                            }
                        } else {
                            qubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            break;
                        } else {
                            qubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        break;
                    default:
                        qubVar2.x0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        cd8Var.addView(imageView, tzg.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ord.d0(822083583, 7, -1));
        linearLayout.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, tzg.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, tzg.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new o30((byte) 13));
        cd8Var.addView(linearLayout, tzg.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(ord.d0(822083583, 7, -1));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setText(qo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        final byte b2 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: rc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                qub qubVar2 = qubVar;
                switch (b22) {
                    case 0:
                        if (!qubVar2.h1) {
                            if (!qubVar2.a2) {
                                if (!qubVar2.o0) {
                                    Runnable runnable = qubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    qubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                qubVar2.m0(true);
                                break;
                            }
                        } else {
                            qubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            break;
                        } else {
                            qubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        break;
                    default:
                        qubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        cd8Var.addView(textView2, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(ord.d0(822083583, 7, -1));
        textView3.setText(qo6.M0(2131752024, null));
        textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 16.0f);
        final byte b3 = 3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: rc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                qub qubVar2 = qubVar;
                switch (b22) {
                    case 0:
                        if (!qubVar2.h1) {
                            if (!qubVar2.a2) {
                                if (!qubVar2.o0) {
                                    Runnable runnable = qubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    qubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                qubVar2.m0(true);
                                break;
                            }
                        } else {
                            qubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            break;
                        } else {
                            qubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        break;
                    default:
                        qubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        cd8Var.addView(textView3, tzg.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(ord.d0(822083583, 7, -1));
        textView4.setText(qo6.M0(2131751277, null));
        textView4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 16.0f);
        final byte b4 = 4;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: rc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                qub qubVar2 = qubVar;
                switch (b22) {
                    case 0:
                        if (!qubVar2.h1) {
                            if (!qubVar2.a2) {
                                if (!qubVar2.o0) {
                                    Runnable runnable = qubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    qubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                qubVar2.m0(true);
                                break;
                            }
                        } else {
                            qubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            break;
                        } else {
                            qubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        break;
                    default:
                        qubVar2.x0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        cd8Var.addView(textView4, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        bd8 bd8Var = new bd8(qubVar, context, e);
        this.x0 = bd8Var;
        bd8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), 0);
        bd8Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(bd8Var, tzg.e(-1, e38.o1, 80));
        dc8 dc8Var = new dc8(context, (urbVar == null || urbVar.v() || urbVar.u || po0Var == null) ? false : true);
        this.O0 = dc8Var;
        dc8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        dc8Var.setDelegate(this);
        dc8Var.setSelectedIndex(1);
        bd8Var.addView(dc8Var, tzg.c(48.0f, -1));
        ac8 ac8Var = new ac8(context);
        this.P0 = ac8Var;
        ac8Var.setPadding(an.M(16.0f), 0, an.M(8.0f), 0);
        ac8Var.setVisibility(8);
        ac8Var.setDelegate(this);
        final byte b5 = 1;
        post(new Runnable() { // from class: sc8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i5 = i;
                qub qubVar2 = qubVar;
                switch (b6) {
                    case 0:
                        l0c l0cVar3 = qubVar2.g1;
                        qubVar2.z0(l0cVar3);
                        rn8.e(i5).j(l0cVar3.c);
                        break;
                    default:
                        qubVar2.P0.setTypeface(rn8.e(i5).j);
                        break;
                }
            }
        });
        ac8Var.setAlignment(rn8.e(i).g);
        bd8Var.addView(ac8Var, tzg.c(48.0f, -1));
        cd8 cd8Var2 = new cd8(qubVar, context);
        this.y0 = cd8Var2;
        addView(cd8Var2, tzg.c(-1.0f, -1));
        lc8 lc8Var = new lc8(context);
        this.Q0 = lc8Var;
        lc8Var.setVisibility(8);
        lc8Var.setOnItemClickListener(new uo4(qubVar, (byte) 17));
        ac8Var.setTypefaceListView(lc8Var);
        cd8Var2.addView(lc8Var, tzg.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(ord.u0(ord.A8, ww5Var));
        dd8 dd8Var = new dd8(qubVar, context);
        this.c1 = dd8Var;
        dd8Var.setVisibility(8);
        dd8Var.setColorPalette(rn8.e(i));
        dd8Var.setColorListener(new ey(qubVar, (byte) 11));
        bd8Var.addView(dd8Var, tzg.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qb8 qb8Var = new qb8(context);
        this.e0 = qb8Var;
        qb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qb8Var.setBackground(ord.d0(1090519039, 1, -1));
        bd8Var.addView(qb8Var, tzg.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b6 = 0;
        qb8Var.setOnClickListener(new View.OnClickListener() { // from class: rc8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b6;
                qub qubVar2 = qubVar;
                switch (b22) {
                    case 0:
                        if (!qubVar2.h1) {
                            if (!qubVar2.a2) {
                                if (!qubVar2.o0) {
                                    Runnable runnable = qubVar2.r1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    qubVar2.x0(null, true);
                                    break;
                                }
                            } else {
                                qubVar2.m0(true);
                                break;
                            }
                        } else {
                            qubVar2.C0(false);
                            break;
                        }
                        break;
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            break;
                        } else {
                            qubVar2.h0.c();
                            break;
                        }
                        break;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        break;
                    default:
                        qubVar2.x0(null, true);
                        break;
                }
            }
        });
        vb8 vb8Var = new vb8(context);
        this.f0 = vb8Var;
        vb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        vb8Var.setBackground(ord.d0(1090519039, 1, -1));
        vb8Var.setOnClickListener(new l75(qubVar, context, e, (byte) 12));
        bd8Var.addView(vb8Var, tzg.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        vd8 vd8Var = new vd8(context);
        this.H0 = vd8Var;
        l0c l0cVar3 = l0cVar;
        vd8Var.setColorSwatch(l0cVar3);
        vd8Var.setRenderView(nd8Var);
        vd8Var.setValueOverride(zo4Var);
        l0cVar3.c = zo4Var.get();
        final byte b7 = 0;
        vd8Var.setOnUpdate(new Runnable() { // from class: sc8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i5 = i;
                qub qubVar2 = qubVar;
                switch (b62) {
                    case 0:
                        l0c l0cVar32 = qubVar2.g1;
                        qubVar2.z0(l0cVar32);
                        rn8.e(i5).j(l0cVar32.c);
                        break;
                    default:
                        qubVar2.P0.setTypeface(rn8.e(i5).j);
                        break;
                }
            }
        });
        addView(vd8Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, tzg.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(an.M(2.0f));
        y0(l0cVar3, null, false);
        s((p31) p31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = an.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), an.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new ed8(qubVar, kvbVar, new ee5((Object) qubVar, (Object) kvbVar, (byte) 20));
        y34.B1 = 1;
    }

    public static void A0(hpd hpdVar, int i) {
        hpdVar.setAlign(i);
        int i2 = 2;
        hpdVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = qo6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        hpdVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.C0 == 2 ? this.P0 : this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private v5b getPaintingSize() {
        v5b v5bVar = this.l0;
        if (v5bVar != null) {
            return v5bVar;
        }
        v5b v5bVar2 = new v5b(1080.0f, 1920.0f);
        this.l0 = v5bVar2;
        return v5bVar2;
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
            od8 od8Var = this.v0;
            if (i >= od8Var.getChildCount()) {
                return;
            }
            View childAt = od8Var.getChildAt(i);
            if (childAt instanceof fnb) {
                ImageReceiver imageReceiver = ((fnb) childAt).C0;
                qj9 x = imageReceiver.x();
                fo l = imageReceiver.l();
                boolean z2 = !z;
                imageReceiver.y0 = z2;
                imageReceiver.x0 = z2;
                if (x != null) {
                    if (z) {
                        x.stop();
                    } else {
                        x.start();
                    }
                } else if (l != null) {
                    l.H = z;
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
        l0c l0cVar = this.g1;
        int i2 = l0cVar.a;
        l0cVar.a = i;
        y0(l0cVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cp(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            ((hpd) db4Var).setType(i);
        }
        rn8 e = rn8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(db4 db4Var) {
        boolean z = db4Var instanceof jf1;
        vd8 vd8Var = this.H0;
        if (z) {
            vd8Var.b(0.3f, 1.1f);
        } else {
            vd8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        final byte b = 0;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, tzg.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(qo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = ord.c6;
        ww5 ww5Var = this.m1;
        qsd.R(textView2, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.L0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.L0.setTextColor(-1);
        final byte b2 = 1;
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(an.o());
        this.L0.setSingleLine();
        final byte b3 = 2;
        this.L0.setOnClickListener(new View.OnClickListener(this) { // from class: nc8
            public final /* synthetic */ sd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                sd8 sd8Var = this.b;
                switch (b4) {
                    case 0:
                        sd8Var.t0();
                        break;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sd8Var.o0) {
                            sd8Var.L0(0);
                            break;
                        } else {
                            sd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.L0, tzg.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(qo6.M0(2131746841, null).toUpperCase());
        qsd.R(this.M0, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.M0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: nc8
            public final /* synthetic */ sd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                sd8 sd8Var = this.b;
                switch (b4) {
                    case 0:
                        sd8Var.t0();
                        break;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sd8Var.o0) {
                            sd8Var.L0(0);
                            break;
                        } else {
                            sd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(an.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, tzg.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(qo6.M0(2131746840, null).toUpperCase());
        qsd.R(this.N0, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.N0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(an.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: nc8
            public final /* synthetic */ sd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                sd8 sd8Var = this.b;
                switch (b4) {
                    case 0:
                        sd8Var.t0();
                        break;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            break;
                        }
                        break;
                    default:
                        if (!sd8Var.o0) {
                            sd8Var.L0(0);
                            break;
                        } else {
                            sd8Var.x0(null, true);
                            break;
                        }
                }
            }
        });
        this.A0.addView(this.N0, tzg.p(0, -2, 1.0f, 16));
    }

    @Override // bb4
    public final void A(db4 db4Var) {
        I0(false);
        G0(db4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, od8] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void B0() {
        int i;
        qje qjeVar;
        float f;
        db4 db4Var;
        db4 db4Var2;
        m24[] m24VarArr;
        db4 db4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList == null) {
            return;
        }
        urb urbVar = this.v1;
        this.v1 = null;
        this.w1 = null;
        int size = arrayList.size();
        boolean z = false;
        jf1 jf1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.v0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            qje qjeVar2 = (qje) arrayList.get(i2);
            byte b = qjeVar2.a;
            if (b == 11) {
                if (jf1Var != null) {
                    jf1Var.u(qjeVar2.V, qjeVar2.W, qjeVar2.j, qjeVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    jf1 Y = Y();
                    Y.setType(qjeVar2.b);
                    Y.setTypeface(qjeVar2.n);
                    Y.setBaseFontSize(qjeVar2.m);
                    A0(Y, qjeVar2.p);
                    l0c swatch = Y.getSwatch();
                    swatch.a = qjeVar2.l;
                    Y.setSwatch(swatch);
                    Y.u(qjeVar2.V, qjeVar2.W, qjeVar2.j, qjeVar2.X);
                    f = 1.0f;
                    i = i2;
                    jf1Var = Y;
                    db4Var3 = Y;
                    qjeVar = qjeVar2;
                    db4Var = db4Var3;
                }
            } else if (b == 0) {
                ld8 e0 = e0(qjeVar2.C, qjeVar2.B);
                if ((qjeVar2.b & 2) != 0) {
                    e0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                layoutParams.width = qjeVar2.q;
                layoutParams.height = qjeVar2.r;
                f = 1.0f;
                i = i2;
                db4Var3 = e0;
                qjeVar = qjeVar2;
                db4Var = db4Var3;
            } else {
                if (b == 1) {
                    hpd f0 = f0(z);
                    f0.setType(qjeVar2.b);
                    f0.setTypeface(qjeVar2.n);
                    f0.setBaseFontSize(qjeVar2.m);
                    SpannableString spannableString = new SpannableString(qjeVar2.j);
                    ArrayList arrayList2 = qjeVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        pje pjeVar = (pje) r3.get(r6);
                        Object obj = r3;
                        ao aoVar = new ao(pjeVar.document_id, 1.0f, f0.getFontMetricsInt());
                        int i3 = pjeVar.offset;
                        spannableString.setSpan(aoVar, i3, pjeVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = p24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (m24VarArr = (m24[]) ((Spanned) m).getSpans(0, m.length(), m24.class)) != null) {
                        for (m24 m24Var : m24VarArr) {
                            m24Var.b = 0.85f;
                        }
                    }
                    f0.setText(m);
                    A0(f0, qjeVar2.p);
                    l0c swatch2 = f0.getSwatch();
                    swatch2.a = qjeVar2.l;
                    f0.setSwatch(swatch2);
                    db4Var2 = f0;
                } else {
                    i = i2;
                    if (b == 2) {
                        nq8 b0 = b0(qjeVar2.j, false);
                        b0.M0 = qjeVar2.u;
                        b0.G0 = false;
                        if ((qjeVar2.b & 2) != 0) {
                            b0.r(false);
                        }
                        if ((qjeVar2.b & 16) != 0) {
                            b0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                        layoutParams2.width = qjeVar2.q;
                        layoutParams2.height = qjeVar2.r;
                        db4Var2 = b0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = urbVar.v;
                        boolean z2 = urbVar.K;
                        this.V1 = true;
                        f = 1.0f;
                        qjeVar = qjeVar2;
                        db4 kd8Var = new kd8(this, getContext(), V(), arrayList3, this.K1, z2, this.L1);
                        kd8Var.setDelegate(this);
                        r15.addView(kd8Var);
                        W();
                        if (qjeVar.q > 0 && qjeVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = kd8Var.getLayoutParams();
                            layoutParams3.width = qjeVar.q;
                            layoutParams3.height = qjeVar.r;
                        }
                        db4Var = kd8Var;
                    } else {
                        qjeVar = qjeVar2;
                        f = 1.0f;
                        if (b == 3) {
                            wq6 a0 = a0(qjeVar.O, qjeVar.N);
                            int i4 = qjeVar.l;
                            if (i4 != 0) {
                                a0.setColor(i4);
                            }
                            a0.setType(qjeVar.b);
                            db4Var = a0;
                        } else {
                            if (b == 8) {
                                a4f a4fVar = qjeVar.P;
                                if (a4fVar != null) {
                                    d4f g0 = g0(a4fVar);
                                    int i5 = qjeVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(qjeVar.b);
                                    db4Var = g0;
                                }
                            } else if (b == 7) {
                                sj6 Z = Z(qjeVar.a0);
                                hj6 hj6Var = Z.v0;
                                int i6 = qjeVar.l;
                                if (i6 != 0) {
                                    Z.setColor(i6);
                                }
                                boolean e = hj6Var.e();
                                int i7 = hj6Var.h;
                                int i8 = hj6Var.f;
                                if (e) {
                                    hj6Var.setPreviewType(qjeVar.b);
                                }
                                byte b2 = qjeVar.b;
                                if (b2 == -1) {
                                    Z.setType(3);
                                    hj6Var.d();
                                    qjeVar.q = ((int) Math.ceil(hj6Var.e0)) + i8 + i8;
                                    qjeVar.r = ((int) Math.ceil(hj6Var.f0)) + i7 + i7;
                                    PointF position = Z.getPosition();
                                    position.y = (this.y1 * 0.3f) + position.y;
                                    Z.setPosition(position);
                                } else {
                                    Z.setType(b2);
                                    db4Var = Z;
                                }
                            } else if (b == 4) {
                                hl9 c0 = c0(false);
                                c0.s(jm9.d(qjeVar.N.reaction), false);
                                if (qjeVar.N.flipped) {
                                    c0.r(false);
                                }
                                db4Var = c0;
                                if (qjeVar.N.dark) {
                                    c0.q(false);
                                    db4Var = c0;
                                }
                            } else if (b == 5 && urbVar.o0 != null) {
                                k7a d0 = d0(urbVar.p0, false);
                                lvb lvbVar = ((qub) this).k2;
                                bvb bvbVar = lvbVar.b1;
                                if (bvbVar != null) {
                                    bvbVar.x = d0;
                                    rle rleVar = bvbVar.y;
                                    if (rleVar != null) {
                                        rleVar.z0(d0.z0);
                                    }
                                }
                                cvb cvbVar = lvbVar.g1;
                                if (cvbVar != null) {
                                    cvbVar.setHasRoundVideo(true);
                                }
                                db4Var = d0;
                                if ((qjeVar.b & 2) != 0) {
                                    boolean z3 = !d0.w0;
                                    d0.w0 = z3;
                                    d0.x0.g(z3, true);
                                    d0.invalidate();
                                    db4Var = d0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                qjeVar = qjeVar2;
                f = 1.0f;
                db4Var = db4Var2;
            }
            db4Var.setX((qjeVar.c * this.x1) - (((f - qjeVar.v) * qjeVar.q) / 2.0f));
            db4Var.setY((qjeVar.d * this.y1) - (((f - qjeVar.v) * qjeVar.r) / 2.0f));
            db4Var.setPosition(new PointF((qjeVar.q / 2.0f) + db4Var.getX(), (qjeVar.r / 2.0f) + db4Var.getY()));
            db4Var.setScale(qjeVar.v);
            db4Var.setRotation((float) (((-qjeVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void C0(final boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            z8b z8bVar = this.i1;
            if (z8bVar != null) {
                z8bVar.d();
            }
            z8b z8bVar2 = new z8b(new mt4(z ? 0.0f : 1000.0f));
            this.i1 = z8bVar2;
            a9b a9bVar = new a9b();
            a9bVar.i = z ? 1000.0f : 0.0f;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            byte b = 0;
            final boolean[] zArr = {this.u1.c() || this.d2 > 0};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new gz3() { // from class: oc8
                @Override // gz3
                public final void a(z8b z8bVar3, float f, float f2) {
                    float f3;
                    sd8 sd8Var = sd8.this;
                    bd8 bd8Var = sd8Var.x0;
                    float f4 = f / 1000.0f;
                    sd8Var.j1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(sd8Var.j1, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(sd8Var.j1, 0.25f) / 0.25f));
                    dd8 dd8Var = sd8Var.c1;
                    float f6 = sd8Var.j1;
                    boolean z2 = z;
                    dd8Var.K1(z2, f6);
                    vb8 vb8Var = sd8Var.f0;
                    vb8Var.setProgress(sd8Var.j1);
                    qb8 qb8Var = sd8Var.e0;
                    qb8Var.setProgress(sd8Var.j1);
                    sd8Var.A0.setTranslationY(an.M(32.0f) * sd8Var.j1);
                    AnimatorSet animatorSet = sd8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = sd8Var.j1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        vb8Var.setAlpha(an.V1(f8, f3, f7));
                        qb8Var.setAlpha(an.V1(f8, z2 ? 1.0f : 0.0f, f7));
                        bd8Var.setTranslationY(translationY - ((an.M(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    bd8Var.invalidate();
                    if (viewGroup == sd8Var.P0) {
                        sd8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new pc8(this, z, b));
            this.i1.h();
            if (z) {
                dd8 dd8Var = this.c1;
                dd8Var.setVisibility(0);
                dd8Var.setSelectedColorIndex(rn8.e(this.l1).d());
            }
        }
    }

    @Override // yb8
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        ac8 ac8Var = this.P0;
        ed8 ed8Var = this.u1;
        byte b = 1;
        if (i == 1) {
            j94 j94Var = this.Z1;
            boolean z = j94Var != null && j94Var.getVisibility() == 0;
            j94 j94Var2 = this.Z1;
            kvb kvbVar = this.s1;
            if (j94Var2 != null && j94Var2.g1 != mfe.w0) {
                kvbVar.removeView(j94Var2);
                j94Var2 = null;
                this.Z1 = null;
            }
            if (j94Var2 == null) {
                j94 j94Var3 = new j94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = j94Var3;
                j94Var3.z2 = false;
                j94Var3.Y0 = true;
                j94Var3.setVisibility(8);
                if (an.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new md8(this));
                kvbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            j94 j94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (an.S1()) {
                    this.f2 = an.M(150.0f);
                } else {
                    this.f2 = kq7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = kvbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            j94Var4.setLayoutParams(layoutParams);
            if (!an.E && !an.S1()) {
                db4 db4Var = this.n0;
                if (db4Var instanceof hpd) {
                    an.x1(((hpd) db4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            ed8Var.a();
            requestLayout();
            h22 emojiButton = ac8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(f22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new mc8(this, b));
                    ofFloat.addListener(new hd8(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            h22 emojiButton2 = ac8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(f22.e, true);
            }
            j94 j94Var5 = this.Z1;
            if (j94Var5 != null) {
                this.a2 = false;
                if (an.D || an.E) {
                    j94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                ed8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(sj6 sj6Var) {
        ksb ksbVar = new ksb(getContext(), this.m1, this.M1, new ee5((Object) this, (Object) sj6Var, (byte) 22));
        if (sj6Var != null) {
            gj6 gj6Var = sj6Var.z0;
            ksbVar.W1 = true;
            q04 q04Var = ksbVar.T1;
            q04 q04Var2 = ksbVar.S1;
            if (gj6Var != null) {
                ksbVar.a2 = gj6Var.d;
                ksbVar.b2 = false;
                q04Var2.setText(gj6Var.c);
                q04Var.setText(gj6Var.b);
                ksbVar.g2 = !TextUtils.isEmpty(gj6Var.b);
                ksbVar.h2 = gj6Var.f;
                ksbVar.i2 = gj6Var.e;
            } else {
                q04Var2.setText("");
                q04Var.setText("");
                ksbVar.h2 = true;
                ksbVar.i2 = false;
            }
            String M0 = qo6.M0(2131744091, null);
            z71 z71Var = ksbVar.V1;
            z71Var.i(M0, false, true);
            ke4 ke4Var = ksbVar.R1;
            if (ke4Var != null) {
                ke4Var.O(false);
            }
            z71Var.setEnabled(ksbVar.W0(q04Var2.getText().toString()));
            ksbVar.W1 = false;
        }
        ksbVar.setOnDismissListener(new ad8(this, (byte) 1));
        ksbVar.show();
        s0(true);
    }

    public final void F0(wq6 wq6Var, jhe jheVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        t42 t42Var = new t42(getContext(), new jd8(this, jheVar), false, true, false, this.m1);
        t42Var.g3 = new wph((byte) 23);
        n32 n32Var = t42Var.E2;
        if (wq6Var != null && (messageMedia = wq6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            t42Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        } else if (this.A1) {
            t42Var.A4 = this.C1;
            t42Var.B4 = this.B1;
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        } else {
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        }
        t42Var.setOnDismissListener(new ad8(this, (byte) 0));
        t42Var.v0();
        t42Var.show();
    }

    public final void G0(db4 db4Var) {
        byte b = 1;
        if (db4Var instanceof fh7) {
            o8 o8Var = this.n1;
            if (o8Var == null || !o8Var.isShowing()) {
                return;
            }
            this.n1.d(true);
            return;
        }
        int[] iArr = this.Y1;
        db4Var.getLocationInWindow(iArr);
        float scaleX = db4Var.getScaleX() * db4Var.getWidth();
        od8 od8Var = this.v0;
        float scaleX2 = od8Var.getScaleX() * scaleX;
        float scaleY = od8Var.getScaleY() * db4Var.getScaleY() * db4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new tc8(this, db4Var, b), this, 51, i, i2 - an.M(32.0f), true);
    }

    public final void H0(Runnable runnable, sd8 sd8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            rd8 rd8Var = new rd8(this, getContext());
            this.o1 = rd8Var;
            rd8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new wc8(this));
            this.o1.setShownFromBottom(true);
        }
        rd8 rd8Var2 = this.o1;
        rd8Var2.d0 = z;
        rd8Var2.d();
        runnable.run();
        if (this.n1 == null) {
            o8 o8Var2 = new o8(this.o1, -2, -2);
            this.n1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), TLObject.FLAG_31));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(sd8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        rd8 rd8Var3 = this.o1;
        if (z) {
            rd8Var3.setBackgroundDrawable(new so0(new to0(this.K1, rd8Var3, 5, false), measuredWidth, measuredHeight, mutate, an.O(8.3f)));
        } else {
            rd8Var3.setBackgroundDrawable(mutate);
            this.o1.setBackgroundColor(-14145495);
        }
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                byte b = 0;
                if (!z) {
                    this.G1 = null;
                    if (this.F1.getReactionsWindow() != null) {
                        this.F1.getReactionsWindow().e();
                    }
                    this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new hd8(this, b)).start();
                    return;
                }
                this.F1.k();
                this.F1.setVisibility(0);
                this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                this.F1.getParent().bringChildToFront(this.F1);
                this.J1 = true;
                this.s1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H1, z ? 1.0f : 0.0f);
                this.F1.setTransitionProgress(this.H1);
                ofFloat.addUpdateListener(new mc8(this, (byte) 2));
                ofFloat.addListener(new pp4((byte) 16, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(d93.g);
                ofFloat.start();
            }
        }
    }

    @Override // c6b, b6b
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        if (this.a1 != z) {
            this.a1 = z;
            z8b z8bVar = this.b1;
            if (z8bVar != null) {
                z8bVar.d();
            }
            z8b z8bVar2 = new z8b(new mt4(z ? 0.0f : 1000.0f));
            this.b1 = z8bVar2;
            a9b a9bVar = new a9b();
            a9bVar.i = z ? 1000.0f : 0.0f;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            if (z) {
                lc8 lc8Var = this.Q0;
                lc8Var.setAlpha(0.0f);
                lc8Var.setVisibility(0);
            }
            this.b1.b(new y30(this, (byte) 8));
            this.b1.a(new pc8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(db4 db4Var) {
        float f;
        float f2;
        l17 l17Var = this.j0;
        float f3 = l17Var != null ? 200.0f / l17Var.c : 200.0f;
        float f4 = 0.2f;
        if (db4Var != null) {
            PointF position = db4Var.getPosition();
            float min = Math.min(db4Var.getHeight(), db4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = l17Var != null ? 100.0f / l17Var.c : 100.0f;
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                od8 od8Var = this.v0;
                if (i2 >= od8Var.getChildCount()) {
                    break;
                }
                View childAt = od8Var.getChildAt(i2);
                if (!(childAt instanceof db4) || (childAt instanceof fh7)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((db4) childAt).getPosition();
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
        if (this.C0 == i || this.D0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.C0;
        ViewGroup viewGroup = this.P0;
        ViewGroup viewGroup2 = this.O0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.D0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.l1;
        rn8 e = rn8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = rn8.e(i3).c();
        l0c l0cVar = this.g1;
        l0cVar.a = c;
        this.P1 = i != 2;
        y0(l0cVar, null, false);
        this.P1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.F0 = duration;
        duration.setInterpolator(d93.f);
        this.F0.addUpdateListener(new gm(this, viewGroup3, viewGroup4, (byte) 3));
        this.F0.addListener(new ys1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.F0.start();
    }

    public final void M0() {
        ed8 ed8Var = this.u1;
        ac8 ac8Var = this.P0;
        if (ac8Var != null) {
            if (ed8Var.c()) {
                ac8Var.a(R.drawable.input_smile);
            } else if (this.a2) {
                ac8Var.a(R.drawable.input_keyboard);
            } else {
                ac8Var.a(R.drawable.msg_add);
            }
        }
        boolean z = ed8Var.c() || this.a2;
        boolean z2 = !z;
        an.T3(1.0f, this.U0, z2, false);
        an.T3(1.0f, this.R0, z2, false);
        an.T3(1.0f, this.W0, z, false);
        an.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        db4 db4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        ed8 ed8Var = this.u1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!ed8Var.c() || ed8Var.d) && this.d2 <= 0) || (db4Var = this.n0) == null) ? 0.0f : view.getScaleY() * (-(db4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(d93.h);
        this.O1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O0() {
        boolean z;
        byte b = 0;
        if (this.n0 instanceof hpd) {
            ed8 ed8Var = this.u1;
            if ((ed8Var.c() || this.d2 > 0) && !ed8Var.d) {
                z = true;
                View view = this.B0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vc8(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.B0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vc8(b, this, z)).start();
    }

    @Override // a6b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > an.M(50.0f) && this.b2 && !an.E && !an.S1()) {
            if (z) {
                this.g2 = i;
                kq7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                kq7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        ed8 ed8Var = this.u1;
        if (z4) {
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + (z ? this.g2 : this.f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = an.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                ed8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            z2 = ((hpd) db4Var).getEditText().isFocused() && ed8Var.c();
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            ed8Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new y18(this, view, (byte) 16)).start();
    }

    public final PointF V() {
        od8 od8Var = this.v0;
        int measuredWidth = od8Var.getMeasuredWidth();
        int measuredHeight = od8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        boolean z = this.C1;
        od8 od8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i >= od8Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = od8Var.getChildAt(i);
                boolean z3 = childAt instanceof hpd;
                int i2 = this.l1;
                if (z3) {
                    CharSequence text = ((hpd) childAt).getText();
                    if (text instanceof Spanned) {
                        for (ao aoVar : (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(i2, aoVar.getDocumentId());
                            }
                            if (document != null) {
                                pn.g(i2).e(document);
                            }
                            hk4.I(i2);
                            if (urb.u(document, hk4.M(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof fnb) {
                    TLRPC.Document sticker = ((fnb) childAt).getSticker();
                    hk4.I(i2);
                    if (urb.u(sticker, hk4.M(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof k7a) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < od8Var.getChildCount(); i3++) {
            View childAt2 = od8Var.getChildAt(i3);
            if (childAt2 instanceof db4) {
                ((db4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        qsd.X(textView, ord.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final jf1 Y() {
        v5b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        jf1 jf1Var = new jf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new l0c(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        byte b = 2;
        uc8 uc8Var = new uc8(this, b);
        jf1Var.B0 = (int) (0.5f * f);
        jf1Var.C0 = (int) (f * 2.0f);
        jf1Var.D0 = uc8Var;
        final byte b2 = 1;
        jf1Var.E0 = true;
        jf1Var.setStickyX(2);
        jf1Var.setDelegate(this);
        jf1Var.setMaxWidth(this.x1 - an.M(32.0f));
        jf1Var.setTypeface(rn8.e(this.l1).j);
        jf1Var.setType(3);
        ef1 ef1Var = this.Q1;
        if (ef1Var != null) {
            ef1Var.b(jf1Var);
        } else {
            final bl3 bl3Var = this.S1;
            Objects.requireNonNull(bl3Var);
            jf1Var.setPositionProvider(new ha8(bl3Var, b));
            final byte b3 = 0;
            jf1Var.setOnEditing(new qhe() { // from class: zc8
                @Override // qhe
                public final void a(Object obj) {
                    switch (b3) {
                        case 0:
                            bl3Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            bl3Var.J0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            jf1Var.setOnSeek(new qhe() { // from class: zc8
                @Override // qhe
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            bl3Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            bl3Var.J0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.v0.addView(jf1Var, tzg.c(-2.0f, -2));
        A0(jf1Var, 1);
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            jf1Var.j(1.0f / l17Var.c);
            jf1Var.f(-(l17Var.k + l17Var.d));
        }
        return jf1Var;
    }

    public final sj6 Z(gj6 gj6Var) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        float measuredWidth = od8Var.getMeasuredWidth() <= 0 ? this.x1 : od8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        sj6 sj6Var = new sj6(getContext(), K0, this.l1, gj6Var, measuredWidth / 360.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            sj6Var.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            sj6Var.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            sj6Var.setColor(i);
        }
        sj6Var.setDelegate(this);
        sj6Var.setMaxWidth(M);
        od8Var.addView(sj6Var, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            sj6Var.j(1.0f / l17Var.c);
            sj6Var.f(-(l17Var.k + l17Var.d));
        }
        return sj6Var;
    }

    @Override // cc8, yb8
    public final void a() {
        C0(true);
    }

    public final wq6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        float measuredWidth = od8Var.getMeasuredWidth() <= 0 ? this.x1 : od8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        wq6 wq6Var = new wq6(getContext(), K0, this.l1, messageMedia, mediaArea, measuredWidth / 240.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            wq6Var.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            wq6Var.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            wq6Var.setColor(i);
        }
        wq6Var.setDelegate(this);
        wq6Var.setMaxWidth(M);
        od8Var.addView(wq6Var, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            wq6Var.j(1.0f / l17Var.c);
            wq6Var.f(-(l17Var.k + l17Var.d));
        }
        return wq6Var;
    }

    @Override // b6b, hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A8));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.d5));
        hashSet.add(Integer.valueOf(ord.l5));
        hashSet.add(Integer.valueOf(ord.tf));
        hashSet.add(Integer.valueOf(ord.wf));
        hashSet.add(Integer.valueOf(ord.zf));
        hashSet.add(Integer.valueOf(ord.Df));
        hashSet.add(Integer.valueOf(ord.yf));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.vi));
        hashSet.add(Integer.valueOf(ord.oi));
        hashSet.add(Integer.valueOf(ord.ni));
        hashSet.add(Integer.valueOf(ord.pi));
        hashSet.add(Integer.valueOf(ord.qi));
        hashSet.add(Integer.valueOf(ord.vf));
        hashSet.add(Integer.valueOf(ord.uf));
        hashSet.add(Integer.valueOf(ord.U6));
    }

    @Override // yb8
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final nq8 b0(String str, boolean z) {
        float f;
        v5b v5bVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            mk4.g(e, true);
            f = 1.0f;
        }
        od8 od8Var = this.v0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.x1, od8Var.getMeasuredWidth()) * 0.5d);
            v5bVar = new v5b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, od8Var.getMeasuredHeight()) * 0.5d);
            v5bVar = new v5b(f * floor2, floor2);
        }
        v5b v5bVar2 = v5bVar;
        Pair P0 = an.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = v5bVar2.a;
            v5bVar2.a = v5bVar2.b;
            v5bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        nq8 nq8Var = new nq8(context, V, v5bVar2, str, intValue);
        nq8Var.setDelegate(this);
        od8Var.addView(nq8Var);
        W();
        return nq8Var;
    }

    @Override // yb8
    public final void c(int i) {
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            A0((hpd) db4Var, i);
            rn8 e = rn8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final hl9 c0(boolean z) {
        String str;
        v5b v5bVar = new v5b(an.M(106.0f), an.M(106.0f));
        PointF V = V();
        od8 od8Var = this.v0;
        if (od8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < od8Var.getChildCount(); i++) {
                    View childAt = od8Var.getChildAt(i);
                    if (w0h.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < an.M(6.0f)) {
                        break;
                    }
                }
                V.x = (od8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (od8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, od8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, od8Var.getMeasuredHeight(), 0.0f);
            }
        }
        hl9 hl9Var = new hl9(getContext(), V);
        hl9Var.w0 = new stb(hl9Var);
        hl9Var.x0 = new stb(hl9Var);
        hl9Var.y0 = new el9(hl9Var);
        hl9Var.z0 = new el9(hl9Var);
        go goVar = new go(hl9Var);
        hl9Var.B0 = goVar;
        go goVar2 = new go(hl9Var);
        hl9Var.C0 = goVar2;
        hl9Var.E0 = 1.0f;
        hl9Var.v0 = v5bVar;
        goVar2.f(true, 1.0f);
        goVar.f(true, 1.0f);
        ArrayList arrayList = q57.e0(mfe.w0).h;
        el9 el9Var = hl9Var.y0;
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
        jm9 b = jm9.b(str);
        hl9Var.A0 = b;
        el9Var.e(b);
        hl9Var.k();
        hl9Var.setDelegate(this);
        od8Var.addView(hl9Var);
        W();
        if (z) {
            u0(hl9Var);
            w0(hl9Var);
        }
        return hl9Var;
    }

    public final k7a d0(String str, boolean z) {
        this.V1 = true;
        this.X1 = true;
        h0();
        od8 od8Var = this.v0;
        int measuredWidth = od8Var.getMeasuredWidth();
        od8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        v5b v5bVar = new v5b(floor, floor);
        k7a k7aVar = new k7a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - an.M(16.0f), (v5bVar.b / 2.0f) + an.M(72.0f)), v5bVar, str);
        k7aVar.setDelegate(this);
        od8Var.addView(k7aVar);
        W();
        byte b = 0;
        if (z) {
            u0(k7aVar);
            post(new xc8(this, k7aVar, b));
        }
        this.X1 = false;
        return k7aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l17 l17Var;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (l17Var = this.j0) != null) {
            canvas.save();
            r1 = this.r0 ? 0 : an.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = l17Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * l17Var.e)) / l17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * l17Var.f)) / l17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final ld8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        l17 l17Var = this.j0;
        if (l17Var != null) {
            f = -(l17Var.k + l17Var.d);
            f2 = 0.75f / l17Var.c;
        } else {
            f = 0.0f;
        }
        qb6 qb6Var = new qb6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ld8 ld8Var = new ld8(context, qb6Var.a, qb6Var.c, qb6Var.b, new v5b(floor, floor), document, obj);
        boolean N4 = vh7.N4(document);
        ImageReceiver imageReceiver = ld8Var.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        ld8Var.setDelegate(this);
        this.v0.addView(ld8Var);
        W();
        return ld8Var;
    }

    public final hpd f0(boolean z) {
        v5b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        hpd hpdVar = new hpd(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        uc8 uc8Var = new uc8(this, (byte) 0);
        hpdVar.B0 = (int) (0.5f * f);
        hpdVar.C0 = (int) (f * 2.0f);
        hpdVar.D0 = uc8Var;
        float f2 = K0.x;
        od8 od8Var = this.v0;
        if (f2 == od8Var.getMeasuredWidth() / 2.0f) {
            hpdVar.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            hpdVar.setStickyY(2);
        }
        hpdVar.setDelegate(this);
        hpdVar.setMaxWidth(this.x1 - an.M(32.0f));
        int i = this.l1;
        hpdVar.setTypeface(rn8.e(i).j);
        hpdVar.setType(rn8.e(i).h);
        od8Var.addView(hpdVar, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            hpdVar.j(1.0f / l17Var.c);
            hpdVar.f(-(l17Var.k + l17Var.d));
        }
        if (z) {
            u0(hpdVar);
            hpdVar.q();
            x0(hpdVar, false);
            hpdVar.getFocusedView().requestFocus();
            an.J3(hpdVar.getFocusedView());
            this.o0 = true;
            int i2 = rn8.e(i).g;
            ac8 ac8Var = this.P0;
            ac8Var.d(i2, true);
            ac8Var.setOutlineType(rn8.e(i).h);
        }
        return hpdVar;
    }

    public final d4f g0(a4f a4fVar) {
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        float measuredWidth = od8Var.getMeasuredWidth() <= 0 ? this.x1 : od8Var.getMeasuredWidth();
        int M = ((int) measuredWidth) - an.M(58.0f);
        d4f d4fVar = new d4f(getContext(), K0, this.l1, a4fVar, measuredWidth / 240.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            d4fVar.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            d4fVar.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            d4fVar.setColor(i);
        }
        d4fVar.setDelegate(this);
        d4fVar.setMaxWidth(M);
        od8Var.addView(d4fVar, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            d4fVar.j(1.0f / l17Var.c);
            d4fVar.f(-(l17Var.k + l17Var.d));
        }
        return d4fVar;
    }

    public int getAdditionalBottom() {
        return an.M(24.0f);
    }

    public int getAdditionalTop() {
        return an.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        l17 l17Var = this.j0;
        if (l17Var != null) {
            return l17Var.d + l17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        ao[] aoVarArr;
        od8 od8Var = this.v0;
        int childCount = od8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = od8Var.getChildAt(i);
            if (childAt instanceof fnb) {
                TLRPC.Document sticker = ((fnb) childAt).getSticker();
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
            } else if (childAt instanceof hpd) {
                CharSequence text = ((hpd) childAt).getText();
                if ((text instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) != null) {
                    for (ao aoVar : aoVarArr) {
                        if (aoVar != null) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(this.l1, aoVar.getDocumentId());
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
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public zr9 getRenderView() {
        return this.s0;
    }

    public db4 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override // ivb
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i >= od8Var.getChildCount()) {
                return;
            }
            View childAt = od8Var.getChildAt(i);
            if (childAt instanceof k7a) {
                byte b = 1;
                if (this.n0 == childAt) {
                    x0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(d93.h).withEndAction(new xc8(this, (k7a) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // bb4
    public final boolean i(db4 db4Var) {
        return x0(db4Var, true);
    }

    public abstract void i0();

    public final fh7 j0() {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i >= od8Var.getChildCount()) {
                return null;
            }
            View childAt = od8Var.getChildAt(i);
            if (childAt instanceof fh7) {
                return (fh7) childAt;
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
    public final Bitmap k0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, urb urbVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        od8 od8Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        fh7 fh7Var;
        yg7 yg7Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        gj2 gj2Var;
        ieb iebVar;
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
        sd8 sd8Var = this;
        nd8 nd8Var = sd8Var.s0;
        int i6 = 0;
        od8 od8Var2 = sd8Var.v0;
        byte b2 = 1;
        if (z) {
            createBitmap = nd8Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, od8Var2.getMeasuredWidth()), Math.max(1, od8Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                sd8Var.K0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < od8Var2.getChildCount(); i++) {
                    if (od8Var2.getChildAt(i) instanceof db4) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = od8Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = od8Var2.getChildAt(i7);
                        if (childAt instanceof db4) {
                            db4 db4Var = (db4) childAt;
                            db4Var.getPosition();
                            qje qjeVar = new qje();
                            if (!(db4Var instanceof jf1)) {
                                if (arrayList != null) {
                                    boolean z12 = db4Var instanceof hpd;
                                    int i8 = sd8Var.l1;
                                    if (z12) {
                                        qjeVar.a = b2;
                                        hpd hpdVar = (hpd) db4Var;
                                        CharSequence text = hpdVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            od8Var = od8Var2;
                                            ao[] aoVarArr = (ao[]) spanned2.getSpans(i6, text.length(), ao.class);
                                            if (aoVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < aoVarArr.length) {
                                                    ao aoVar = aoVarArr[i9];
                                                    ao[] aoVarArr2 = aoVarArr;
                                                    TLRPC.Document document = aoVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = pn.e(i8, aoVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        pn.g(i8).e(document);
                                                    }
                                                    pje pjeVar = new pje();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    pjeVar.document_id = aoVar.getDocumentId();
                                                    pjeVar.document = document;
                                                    pjeVar.offset = spanned2.getSpanStart(aoVar);
                                                    pjeVar.length = spanned2.getSpanEnd(aoVar) - pjeVar.offset;
                                                    hk4.I(i8);
                                                    pjeVar.a = hk4.M(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(pjeVar.a).exists()) {
                                                            break;
                                                        }
                                                        hk4.I(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        pjeVar.a = hk4.M(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean U2 = vh7.U2(pjeVar.document, z11);
                                                    if (U2 || o0(pjeVar.document)) {
                                                        pjeVar.c = (byte) (pjeVar.c | (U2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (vh7.N4(pjeVar.document)) {
                                                        pjeVar.c = (byte) (pjeVar.c | 8);
                                                    }
                                                    qjeVar.k.add(pjeVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        sd8Var.K0 = sd8Var.K0.multiply(valueOf).divide(sd8Var.K0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    aoVarArr = aoVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            od8Var = od8Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        qjeVar.j = text.toString();
                                        qjeVar.b = (byte) hpdVar.getType();
                                        qjeVar.l = hpdVar.getSwatch().a;
                                        qjeVar.m = hpdVar.getTextSize();
                                        qjeVar.n = hpdVar.getTypeface();
                                        qjeVar.p = hpdVar.getAlign();
                                    } else {
                                        od8Var = od8Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (db4Var instanceof fnb) {
                                            qjeVar.a = (byte) 0;
                                            fnb fnbVar = (fnb) db4Var;
                                            v5b baseSize = fnbVar.getBaseSize();
                                            qjeVar.f = baseSize.a;
                                            qjeVar.g = baseSize.b;
                                            qjeVar.B = fnbVar.getSticker();
                                            qjeVar.C = fnbVar.getParentObject();
                                            TLRPC.Document sticker = fnbVar.getSticker();
                                            hk4.I(mfe.w0);
                                            qjeVar.j = hk4.M(sticker, null, true, true).getAbsolutePath();
                                            if (vh7.U2(sticker, true) || o0(sticker)) {
                                                boolean U22 = vh7.U2(sticker, true);
                                                qjeVar.b = (byte) (qjeVar.b | (U22 ? (byte) 1 : (byte) 4));
                                                r21 = (U22 || o0(sticker)) ? fnbVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    sd8Var.K0 = sd8Var.K0.multiply(valueOf2).divide(sd8Var.K0.gcd(valueOf2));
                                                }
                                            }
                                            if (vh7.N4(sticker)) {
                                                qjeVar.l = -1;
                                                qjeVar.b = (byte) (qjeVar.b | 8);
                                            }
                                            if (fnbVar.y0) {
                                                qjeVar.b = (byte) (qjeVar.b | 2);
                                            }
                                        } else if (db4Var instanceof nq8) {
                                            nq8 nq8Var = (nq8) db4Var;
                                            qjeVar.a = (byte) 2;
                                            v5b baseSize2 = nq8Var.getBaseSize();
                                            qjeVar.f = baseSize2.a;
                                            qjeVar.g = baseSize2.b;
                                            qjeVar.j = nq8Var.q(i8);
                                            qjeVar.u = nq8Var.M0;
                                            if (nq8Var.y0) {
                                                qjeVar.b = (byte) (qjeVar.b | 2);
                                            }
                                        } else if (db4Var instanceof wq6) {
                                            wq6 wq6Var = (wq6) db4Var;
                                            oq6 oq6Var = wq6Var.v0;
                                            qjeVar.a = (byte) 3;
                                            qjeVar.b = (byte) wq6Var.getType();
                                            qjeVar.f = oq6Var.getWidth();
                                            qjeVar.g = oq6Var.getHeight();
                                            qjeVar.j = oq6Var.getText();
                                            qjeVar.l = wq6Var.w0 ? wq6Var.getColor() : 0;
                                            qjeVar.Q = oq6Var.H;
                                            qjeVar.O = wq6Var.z0;
                                            TL_stories.MediaArea mediaArea2 = wq6Var.A0;
                                            qjeVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = oq6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                pje pjeVar2 = new pje();
                                                pjeVar2.document_id = codeEmojiDocument.id;
                                                pjeVar2.document = codeEmojiDocument;
                                                hk4.I(i8);
                                                pjeVar2.a = hk4.M(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean U23 = vh7.U2(pjeVar2.document, true);
                                                if (U23 || o0(pjeVar2.document)) {
                                                    pjeVar2.c = (byte) (pjeVar2.c | (U23 ? (byte) 1 : (byte) 4));
                                                }
                                                qjeVar.k.add(pjeVar2);
                                            }
                                        } else if (db4Var instanceof d4f) {
                                            d4f d4fVar = (d4f) db4Var;
                                            oq6 oq6Var2 = d4fVar.v0;
                                            qjeVar.a = (byte) 8;
                                            qjeVar.b = (byte) d4fVar.getType();
                                            qjeVar.f = oq6Var2.getWidth();
                                            qjeVar.g = oq6Var2.getHeight();
                                            qjeVar.j = oq6Var2.getText();
                                            qjeVar.l = d4fVar.w0 ? d4fVar.getColor() : 0;
                                            qjeVar.Q = oq6Var2.H;
                                            qjeVar.P = d4fVar.z0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = d4fVar.z0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = oq6Var2.f.getColor();
                                            qjeVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = oq6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                pje pjeVar3 = new pje();
                                                pjeVar3.document_id = codeEmojiDocument2.id;
                                                pjeVar3.document = codeEmojiDocument2;
                                                hk4.I(i8);
                                                pjeVar3.a = hk4.M(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean U24 = vh7.U2(pjeVar3.document, true);
                                                if (U24 || o0(pjeVar3.document)) {
                                                    pjeVar3.c = (byte) (pjeVar3.c | (U24 ? (byte) 1 : (byte) 4));
                                                }
                                                qjeVar.k.add(pjeVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(qjeVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            qjeVar.q = view.getWidth();
                                            qjeVar.r = view.getHeight();
                                            qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                            qjeVar.g = (view.getHeight() * scaleY) / od8Var.getMeasuredHeight();
                                            qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / od8Var.getMeasuredWidth();
                                            qjeVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / od8Var.getMeasuredHeight();
                                            qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            qjeVar.y = ((view.getWidth() / 2.0f) + x) / od8Var.getMeasuredWidth();
                                            qjeVar.z = ((view.getHeight() / 2.0f) + y) / od8Var.getMeasuredHeight();
                                            qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                            qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                            qjeVar.v = scaleX;
                                            if (db4Var instanceof fh7) {
                                                z9 = z7;
                                                if (db4Var instanceof fnb) {
                                                    float u = ((fnb) db4Var).C0.u();
                                                    float f = (qjeVar.f / 2.0f) + qjeVar.c;
                                                    float f2 = (qjeVar.g / 2.0f) + qjeVar.d;
                                                    float measuredWidth = od8Var.getMeasuredWidth() / od8Var.getMeasuredHeight();
                                                    if (u > 1.0f) {
                                                        float f3 = (qjeVar.f * measuredWidth) / u;
                                                        qjeVar.g = f3;
                                                        qjeVar.r = (int) (qjeVar.q / u);
                                                        qjeVar.d = f2 - (f3 / 2.0f);
                                                    } else if (u < 1.0f) {
                                                        float f4 = (qjeVar.g / measuredWidth) * u;
                                                        qjeVar.f = f4;
                                                        qjeVar.q = (int) (qjeVar.r * u);
                                                        qjeVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = qjeVar.N;
                                                    if (mediaArea3 != null && (((z10 = db4Var instanceof wq6)) || (db4Var instanceof d4f) || (db4Var instanceof sj6) || (db4Var instanceof hl9))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = qjeVar.c;
                                                        float f6 = qjeVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((qjeVar.g / 2.0f) + qjeVar.d) * 100.0f;
                                                        if (z10) {
                                                            oq6 oq6Var3 = ((wq6) db4Var).v0;
                                                            mediaAreaCoordinates2.w = de9.u((oq6Var3.M << 1) * scaleX, od8Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjeVar.N.coordinates.h = de9.u((oq6Var3.N << 1) * scaleY, od8Var.getMeasuredHeight(), qjeVar.g, 100.0f);
                                                        } else if (db4Var instanceof d4f) {
                                                            oq6 oq6Var4 = ((d4f) db4Var).v0;
                                                            mediaAreaCoordinates2.w = de9.u((oq6Var4.M << 1) * scaleX, od8Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjeVar.N.coordinates.h = de9.u((oq6Var4.N << 1) * scaleY, od8Var.getMeasuredHeight(), qjeVar.g, 100.0f);
                                                        } else if (db4Var instanceof sj6) {
                                                            hj6 hj6Var = ((sj6) db4Var).v0;
                                                            mediaAreaCoordinates2.w = de9.u((hj6Var.f << 1) * scaleX, od8Var.getMeasuredWidth(), f6, 100.0f);
                                                            qjeVar.N.coordinates.h = de9.u((hj6Var.h << 1) * scaleY, od8Var.getMeasuredHeight(), qjeVar.g, 100.0f);
                                                        } else if (db4Var instanceof hl9) {
                                                            hl9 hl9Var = (hl9) db4Var;
                                                            float padding = ((hl9Var.getPadding() << 1) * scaleX) / od8Var.getMeasuredWidth();
                                                            float padding2 = ((hl9Var.getPadding() << 1) * scaleX) / od8Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = qjeVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (qjeVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (qjeVar.g - padding2) * 100.0f;
                                                        }
                                                        qjeVar.N.coordinates.rotation = ((-qjeVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((wq6) db4Var).v0.getRadius();
                                                        } else if (db4Var instanceof d4f) {
                                                            radius = ((d4f) db4Var).v0.getRadius();
                                                        } else if (db4Var instanceof sj6) {
                                                            radius = ((sj6) db4Var).v0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                fh7 fh7Var2 = (fh7) db4Var;
                                                zg7 zg7Var = fh7Var2.w0;
                                                yg7 yg7Var2 = fh7Var2.v0;
                                                RectF rectF = an.P;
                                                z9 = z7;
                                                double r = fh7Var2.r(rectF);
                                                rectF.offset(yg7Var2.getX(), yg7Var2.getY());
                                                rectF.offset(zg7Var.getX(), zg7Var.getY());
                                                qjeVar.N.coordinates.x = (((rectF.centerX() * scaleX) + ayb.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / od8Var.getMeasuredWidth()) * 100.0f;
                                                qjeVar.N.coordinates.y = (((rectF.centerY() * scaleY) + ayb.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / od8Var.getMeasuredHeight()) * 100.0f;
                                                qjeVar.N.coordinates.w = ((rectF.width() * scaleX) / od8Var.getMeasuredWidth()) * 100.0f;
                                                qjeVar.N.coordinates.h = ((rectF.height() * scaleY) / od8Var.getMeasuredHeight()) * 100.0f;
                                                qjeVar.N.coordinates.rotation = ((-qjeVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = qjeVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (db4Var instanceof sj6) {
                                                sj6 sj6Var = (sj6) db4Var;
                                                hj6 hj6Var2 = sj6Var.v0;
                                                qjeVar.a = (byte) 7;
                                                if (hj6Var2.e()) {
                                                    qjeVar.b = (byte) hj6Var2.getPreviewType();
                                                } else {
                                                    qjeVar.b = (byte) sj6Var.getType();
                                                }
                                                qjeVar.f = hj6Var2.getWidth();
                                                qjeVar.g = hj6Var2.getHeight();
                                                qjeVar.l = sj6Var.y0 ? sj6Var.getColor() : 0;
                                                qjeVar.Q = hj6Var2.e;
                                                qjeVar.a0 = sj6Var.z0;
                                                boolean z13 = hj6Var2.V;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = hj6Var2.a0;
                                                    if (z13 && imageReceiver5.B() && imageReceiver5.m() != null) {
                                                        nz5.z().L(new BitmapDrawable(imageReceiver5.m()), imageReceiver5.U, false);
                                                    }
                                                    gj6 gj6Var = qjeVar.a0;
                                                    gj6Var.a |= 4;
                                                    gj6Var.i = hj6Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                qjeVar.N = tL_mediaAreaUrl;
                                                gj6 gj6Var2 = sj6Var.z0;
                                                if (gj6Var2 != null) {
                                                    TLRPC.WebPage webPage = gj6Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? sj6Var.z0.c : sj6Var.z0.d.url;
                                                    qjeVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (db4Var instanceof hl9) {
                                                    hl9 hl9Var2 = (hl9) db4Var;
                                                    qjeVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    qjeVar.N = tL_mediaAreaSuggestedReaction;
                                                    jm9 currentReaction = hl9Var2.getCurrentReaction();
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
                                                    qjeVar.N.dark = hl9Var2.w0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = qjeVar.N;
                                                    mediaArea4.flipped = hl9Var2.D0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (db4Var instanceof k7a) {
                                                    k7a k7aVar = (k7a) db4Var;
                                                    v5b baseSize3 = k7aVar.getBaseSize();
                                                    qjeVar.f = baseSize3.a;
                                                    qjeVar.g = baseSize3.b;
                                                    qjeVar.a = (byte) 5;
                                                    if (urbVar != null) {
                                                        qjeVar.j = urbVar.o0.getAbsolutePath();
                                                        qjeVar.R = urbVar.r0;
                                                        long j = urbVar.q0;
                                                        qjeVar.U = j;
                                                        float f7 = j;
                                                        qjeVar.S = (long) (urbVar.s0 * f7);
                                                        qjeVar.T = (long) (urbVar.t0 * f7);
                                                    }
                                                    qjeVar.b = (byte) 4;
                                                    if (k7aVar.w0) {
                                                        qjeVar.b = (byte) 6;
                                                    }
                                                } else if (db4Var instanceof fh7) {
                                                    fh7 fh7Var3 = (fh7) db4Var;
                                                    yg7 yg7Var3 = fh7Var3.v0;
                                                    ArrayList arrayList3 = fh7Var3.x0;
                                                    zg7 zg7Var2 = fh7Var3.w0;
                                                    qjeVar.a = (byte) 6;
                                                    int width = fh7Var3.getWidth();
                                                    qjeVar.q = width;
                                                    qjeVar.f = width;
                                                    int height = fh7Var3.getHeight();
                                                    qjeVar.r = height;
                                                    qjeVar.g = height;
                                                    vh7 vh7Var = arrayList3.size() > 0 ? (vh7) arrayList3.get(0) : null;
                                                    if (vh7Var != null && (message = vh7Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            qjeVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= zg7Var2.getChildCount()) {
                                                                    gj2Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = zg7Var2.getChildAt(i14);
                                                                if (childAt2 instanceof gj2) {
                                                                    gj2Var = (gj2) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (gj2Var == null || (iebVar = gj2Var.H0) == null || (imageReceiver3 = iebVar.d) == null) {
                                                                fh7Var = fh7Var3;
                                                                yg7Var = yg7Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (urbVar != null) {
                                                                        Matrix matrix = urbVar.n0;
                                                                        if (urbVar.K) {
                                                                            matrix.reset();
                                                                            if (zg7Var2.getChildCount() == 1) {
                                                                                view3 = zg7Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof wf2 ? ((wf2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.Q0 / Math.max(1, urbVar.k0), imageReceiver2.R0 / Math.max(1, urbVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.q() - ((urbVar.k0 * max) / 2.0f), imageReceiver2.r() - ((urbVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(yg7Var.getX(), yg7Var.getY());
                                                                                matrix.postTranslate(zg7Var2.getX(), zg7Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(fh7Var.getScaleX(), fh7Var.getScaleY(), fh7Var.getPivotX(), fh7Var.getPivotY());
                                                                                matrix.postRotate(fh7Var.getRotation(), fh7Var.getPivotX(), fh7Var.getPivotY());
                                                                                matrix.postTranslate(fh7Var.getX(), fh7Var.getY());
                                                                                matrix.postScale(1.0f / od8Var.getWidth(), 1.0f / od8Var.getHeight());
                                                                                matrix.postScale(urbVar.i0, urbVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(qjeVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                qjeVar.q = view.getWidth();
                                                                qjeVar.r = view.getHeight();
                                                                qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                                                qjeVar.g = (view.getHeight() * scaleY2) / od8Var.getMeasuredHeight();
                                                                qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / od8Var.getMeasuredWidth();
                                                                qjeVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / od8Var.getMeasuredHeight();
                                                                qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                qjeVar.y = ((view.getWidth() / 2.0f) + x2) / od8Var.getMeasuredWidth();
                                                                qjeVar.z = ((view.getHeight() / 2.0f) + y2) / od8Var.getMeasuredHeight();
                                                                qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                                                qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                                                qjeVar.v = scaleX;
                                                                if (db4Var instanceof fh7) {
                                                                }
                                                                mediaArea = qjeVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.u0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float M = an.M(110.0f);
                                                                    float q = imageReceiver3.q() + gj2Var.getX() + zg7Var2.getX() + gj2Var.C0;
                                                                    float r2 = imageReceiver3.r() + gj2Var.getY() + zg7Var2.getY() + gj2Var.D0;
                                                                    qje qjeVar2 = new qje();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    qjeVar2.a = (byte) 0;
                                                                    qjeVar2.f = M;
                                                                    qjeVar2.g = M;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    qjeVar2.B = document2;
                                                                    qjeVar2.C = starGift;
                                                                    hk4.I(mfe.w0);
                                                                    qjeVar2.j = hk4.N(document2, true).getAbsolutePath();
                                                                    if (vh7.U2(document2, true) || o0(document2)) {
                                                                        boolean U25 = vh7.U2(document2, true);
                                                                        qjeVar2.b = (byte) (qjeVar2.b | (U25 ? (byte) 1 : (byte) 4));
                                                                        qj9 x3 = imageReceiver4.x();
                                                                        if (x3 != null && (U25 || o0(document2))) {
                                                                            r21 = x3.n();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            sd8Var.K0 = sd8Var.K0.multiply(valueOf3).divide(sd8Var.K0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x4 = childAt.getX();
                                                                    float y3 = childAt.getY();
                                                                    int i15 = (int) M;
                                                                    qjeVar2.q = i15;
                                                                    qjeVar2.r = i15;
                                                                    qjeVar2.f = (M * scaleX2) / od8Var.getMeasuredWidth();
                                                                    qjeVar2.g = (M * scaleY3) / od8Var.getMeasuredHeight();
                                                                    qjeVar2.c = (childAt.getWidth() / 2.0f) + x4;
                                                                    qjeVar2.d = (childAt.getHeight() / 2.0f) + y3;
                                                                    float x5 = ayb.x(childAt.getWidth(), 2.0f, scaleX2, q * scaleX2);
                                                                    fh7Var = fh7Var3;
                                                                    yg7Var = yg7Var3;
                                                                    view = childAt;
                                                                    double d2 = x5;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x6 = ayb.x(childAt.getHeight(), 2.0f, scaleY3, r2 * scaleY3);
                                                                    qjeVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x6)) + qjeVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x6) + (Math.sin(rotation) * d2) + qjeVar2.d);
                                                                    float f8 = (-M) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + qjeVar2.c;
                                                                    qjeVar2.c = f9;
                                                                    qjeVar2.d = (f8 * scaleY3) + cos;
                                                                    qjeVar2.c = f9 / od8Var.getMeasuredWidth();
                                                                    qjeVar2.d /= od8Var.getMeasuredHeight();
                                                                    qjeVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    qjeVar2.v = scaleX2;
                                                                    arrayList.add(qjeVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    fh7Var = fh7Var3;
                                                                    yg7Var = yg7Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(qjeVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                qjeVar.q = view.getWidth();
                                                                qjeVar.r = view.getHeight();
                                                                qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                                                qjeVar.g = (view.getHeight() * scaleY22) / od8Var.getMeasuredHeight();
                                                                qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / od8Var.getMeasuredWidth();
                                                                qjeVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / od8Var.getMeasuredHeight();
                                                                qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                qjeVar.y = ((view.getWidth() / 2.0f) + x22) / od8Var.getMeasuredWidth();
                                                                qjeVar.z = ((view.getHeight() / 2.0f) + y22) / od8Var.getMeasuredHeight();
                                                                qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                                                qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                                                qjeVar.v = scaleX;
                                                                if (db4Var instanceof fh7) {
                                                                }
                                                                mediaArea = qjeVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    fh7Var = fh7Var3;
                                                    yg7Var = yg7Var3;
                                                    view = childAt;
                                                    if (vh7Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        qjeVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) qjeVar.N).channel = kq7.w1(i8).j1(-urb.p(vh7Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) qjeVar.N;
                                                        Boolean C = urb.C(vh7Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? vh7Var.k.fwd_from.channel_post : vh7Var.i1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        qjeVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(qjeVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    qjeVar.q = view.getWidth();
                                                    qjeVar.r = view.getHeight();
                                                    qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                                    qjeVar.g = (view.getHeight() * scaleY222) / od8Var.getMeasuredHeight();
                                                    qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / od8Var.getMeasuredWidth();
                                                    qjeVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / od8Var.getMeasuredHeight();
                                                    qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    qjeVar.y = ((view.getWidth() / 2.0f) + x222) / od8Var.getMeasuredWidth();
                                                    qjeVar.z = ((view.getHeight() / 2.0f) + y222) / od8Var.getMeasuredHeight();
                                                    qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                                    qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                                    qjeVar.v = scaleX;
                                                    if (db4Var instanceof fh7) {
                                                    }
                                                    mediaArea = qjeVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(qjeVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                qjeVar.q = view.getWidth();
                                                qjeVar.r = view.getHeight();
                                                qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                                qjeVar.g = (view.getHeight() * scaleY2222) / od8Var.getMeasuredHeight();
                                                qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / od8Var.getMeasuredWidth();
                                                qjeVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / od8Var.getMeasuredHeight();
                                                qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                qjeVar.y = ((view.getWidth() / 2.0f) + x2222) / od8Var.getMeasuredWidth();
                                                qjeVar.z = ((view.getHeight() / 2.0f) + y2222) / od8Var.getMeasuredHeight();
                                                qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                                qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                                qjeVar.v = scaleX;
                                                if (db4Var instanceof fh7) {
                                                }
                                                mediaArea = qjeVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            sd8Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            od8Var2 = od8Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(qjeVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    qjeVar.q = view.getWidth();
                                    qjeVar.r = view.getHeight();
                                    qjeVar.f = (view.getWidth() * scaleX) / od8Var.getMeasuredWidth();
                                    qjeVar.g = (view.getHeight() * scaleY22222) / od8Var.getMeasuredHeight();
                                    qjeVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / od8Var.getMeasuredWidth();
                                    qjeVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / od8Var.getMeasuredHeight();
                                    qjeVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    qjeVar.y = ((view.getWidth() / 2.0f) + x22222) / od8Var.getMeasuredWidth();
                                    qjeVar.z = ((view.getHeight() / 2.0f) + y22222) / od8Var.getMeasuredHeight();
                                    qjeVar.w = qjeVar.q / od8Var.getMeasuredWidth();
                                    qjeVar.x = qjeVar.r / od8Var.getMeasuredHeight();
                                    qjeVar.v = scaleX;
                                    if (db4Var instanceof fh7) {
                                    }
                                    mediaArea = qjeVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    od8Var = od8Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && qjeVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / od8Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(qjeVar.c * od8Var.getMeasuredWidth(), qjeVar.d * od8Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((qjeVar.f / 2.0f) / view.getScaleX()) * od8Var.getMeasuredWidth(), ((qjeVar.g / 2.0f) / view.getScaleY()) * od8Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof hpd) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof fh7) {
                                                    fh7 fh7Var4 = (fh7) view2;
                                                    zg7 zg7Var3 = fh7Var4.w0;
                                                    boolean z14 = true;
                                                    fh7Var4.z0 = true;
                                                    int i17 = 0;
                                                    while (i17 < zg7Var3.getChildCount()) {
                                                        View childAt3 = zg7Var3.getChildAt(i17);
                                                        if (childAt3 instanceof wf2) {
                                                            ((wf2) childAt3).rd = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    fh7Var4.z0 = false;
                                                    int i18 = 0;
                                                    while (i18 < zg7Var3.getChildCount()) {
                                                        View childAt4 = zg7Var3.getChildAt(i18);
                                                        if (childAt4 instanceof wf2) {
                                                            ((wf2) childAt4).rd = z15;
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
                                                Bitmap a = y33.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    mk4.f(e);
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
                                        imageReceiver.u0(true, false);
                                        i7 = i5 + 1;
                                        sd8Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        od8Var2 = od8Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                sd8Var = this;
                                b2 = b;
                                i6 = i3;
                                od8Var2 = od8Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((jf1) db4Var).y(od8Var2.getMeasuredWidth(), od8Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        od8Var = od8Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        sd8Var = this;
                        b2 = b;
                        i6 = i3;
                        od8Var2 = od8Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = nd8Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        sd8Var.K0 = BigInteger.ONE;
        i2 = 0;
        while (i < od8Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean l0() {
        return this.h0.a() || this.V1;
    }

    public final void m0(boolean z) {
        byte b = 0;
        if (this.a2) {
            D0(0);
        }
        if (z) {
            j94 j94Var = this.Z1;
            if (j94Var == null || j94Var.getVisibility() != 0) {
                n0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
            ofFloat.addUpdateListener(new mc8(this, b));
            this.c2 = true;
            ofFloat.addListener(new hd8(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void n0() {
        j94 j94Var;
        if (!this.a2 && (j94Var = this.Z1) != null && j94Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override // bb4
    public final boolean o() {
        return !(this.n0 instanceof fh7);
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ef1 ef1Var = this.Q1;
        if (ef1Var != null) {
            ef1Var.f(null);
            ff1 ff1Var = ef1Var.c;
            if (ff1Var != null) {
                ff1Var.e();
                ef1Var.c = null;
            }
            ef1Var.a.r(false);
        }
        this.S1.r(false);
        vl9 vl9Var = this.F1;
        if (vl9Var != null) {
            an.F2(vl9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ze1 ze1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = an.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        db4 db4Var = this.n0;
        if (db4Var != null) {
            db4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        ef1 ef1Var = this.Q1;
        if (ef1Var != null && (ze1Var = ef1Var.e) != null) {
            ze1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), TLObject.FLAG_30));
        cd8 cd8Var = this.w0;
        cd8Var.setPadding(cd8Var.getPaddingLeft(), an.M(12.0f), cd8Var.getPaddingRight(), cd8Var.getPaddingBottom());
        measureChild(cd8Var, i, i2);
        this.k0 = false;
        if (an.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (an.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override // bb4
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(rn8 rn8Var, Integer num) {
        rn8Var.h(num.intValue(), true);
        rn8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(rn8Var.d());
        this.z1 = null;
    }

    public final /* synthetic */ void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() == null || this.F1.getReactionsWindow().r) {
                I0(false);
                return true;
            }
            this.F1.b();
            return true;
        }
        if (this.h1) {
            C0(false);
            return true;
        }
        if (this.a2) {
            m0(true);
            return true;
        }
        if (!this.o0) {
            return false;
        }
        if (!this.q0) {
            x0(null, true);
            return true;
        }
        this.q0 = false;
        this.u1.b(true);
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override // cc8
    public final void s(p31 p31Var) {
        boolean z = p31Var instanceof j31;
        vd8 vd8Var = this.H0;
        if (z || (p31Var instanceof l31)) {
            vd8Var.b(0.4f, 1.75f);
        } else {
            vd8Var.b(0.05f, 1.0f);
        }
        vd8Var.setDrawCenter(!(p31Var instanceof o31));
        nd8 nd8Var = this.s0;
        if (nd8Var.getCurrentBrush() instanceof o31) {
            this.G0 = true;
        }
        nd8Var.setBrush(p31Var);
        l0c l0cVar = this.g1;
        int i = l0cVar.a;
        l0cVar.a = rn8.e(this.l1).c();
        l0cVar.c = this.I0.get();
        y0(l0cVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(po0 po0Var) {
        this.K1 = po0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i >= od8Var.getChildCount()) {
                return;
            }
            View childAt = od8Var.getChildAt(i);
            if (childAt instanceof fnb) {
                ImageReceiver imageReceiver = ((fnb) childAt).C0;
                qj9 x = imageReceiver.x();
                imageReceiver.l();
                if (x != null) {
                    x.J(Math.round(((j % x.n()) / x.n()) * x.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override // yb8
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            db4 db4Var = this.n0;
            if (db4Var instanceof hpd) {
                this.u1.e = true;
                an.J3(((hpd) db4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new w07((Object) this, (byte) 11), 350L);
        id8 id8Var = new id8(this, getContext(), this.m1, i);
        this.U1 = id8Var;
        kvb kvbVar = this.s1;
        Objects.requireNonNull(kvbVar);
        id8Var.v1 = new j35((Object) kvbVar, (byte) 28);
        boolean[] zArr = {true};
        id8Var.setOnDismissListener(new za6(this, zArr, i, (byte) 1));
        id8Var.x1 = new wc8(this);
        id8Var.F0(new q(this, zArr, id8Var, (byte) 2));
        id8Var.show();
        s0(true);
    }

    @Override // bb4
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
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

    public final void u0(db4 db4Var) {
        this.h0.b(db4Var.getUUID(), new tc8(this, db4Var, (byte) 0));
    }

    @Override // b6b, hrd
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override // bb4
    public final int[] v(db4 db4Var) {
        int i = (int) db4Var.getPosition().x;
        int[] iArr = this.Y1;
        iArr[0] = i;
        iArr[1] = (int) db4Var.getPosition().y;
        return iArr;
    }

    public final void v0(db4 db4Var) {
        db4 db4Var2 = this.n0;
        if (db4Var == db4Var2 && db4Var2 != null) {
            db4Var2.l(db4Var2.r0, false);
            x0(null, true);
            if (db4Var instanceof hpd) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(db4Var);
        W();
        if (db4Var != null) {
            UUID uuid = db4Var.getUUID();
            lde ldeVar = this.h0;
            ldeVar.b.remove(uuid);
            ldeVar.c.remove(uuid);
            an.h3(new g8e(ldeVar, (byte) 5));
        }
        vd8 vd8Var = this.H0;
        zo4 zo4Var = this.I0;
        vd8Var.setValueOverride(zo4Var);
        vd8Var.setShowPreview(true);
        float f = zo4Var.get();
        l0c l0cVar = this.g1;
        l0cVar.c = f;
        y0(l0cVar, null, false);
        if (this.X1 || !(db4Var instanceof k7a)) {
            return;
        }
        lvb lvbVar = ((qub) this).k2;
        bvb bvbVar = lvbVar.b1;
        if (bvbVar != null) {
            bvbVar.s(null, null, true);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            qubVar.h0();
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            cvbVar.setHasRoundVideo(false);
        }
        urb urbVar = lvbVar.O1;
        if (urbVar != null) {
            File file = urbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                urbVar = lvbVar.O1;
                urbVar.o0 = null;
            }
            if (urbVar.p0 != null) {
                try {
                    new File(lvbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                lvbVar.O1.p0 = null;
            }
        }
    }

    @Override // cc8
    public final rn8 w() {
        return rn8.e(this.l1);
    }

    public final void w0(db4 db4Var) {
        x0(db4Var, true);
    }

    public final boolean x0(db4 db4Var, boolean z) {
        boolean z2;
        owd owdVar;
        owd owdVar2;
        vl9 vl9Var;
        int i;
        boolean z3 = db4Var instanceof hpd;
        byte b = 2;
        if (z3 && ((i = this.D0) != -1 ? i != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            hpd hpdVar = (hpd) db4Var;
            int gravity = hpdVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ac8 ac8Var = this.P0;
            ac8Var.setAlignment(i2);
            jc8 typeface = hpdVar.getTypeface();
            if (typeface != null) {
                ac8Var.setTypeface(typeface.a);
            }
            ac8Var.e(hpdVar.getType(), true);
            this.y0.invalidate();
        }
        db4 db4Var2 = this.n0;
        if (db4Var2 == null) {
            z2 = false;
        } else {
            if (db4Var2 == db4Var) {
                if (!db4Var.i0) {
                    if (db4Var instanceof wq6) {
                        wq6 wq6Var = (wq6) db4Var;
                        wq6Var.setType((wq6Var.getType() + 1) % wq6Var.getTypesCount());
                        return true;
                    }
                    if (db4Var instanceof d4f) {
                        d4f d4fVar = (d4f) db4Var;
                        d4fVar.setType((d4fVar.getType() + 1) % d4fVar.getTypesCount());
                        return true;
                    }
                    if (db4Var instanceof sj6) {
                        sj6 sj6Var = (sj6) db4Var;
                        hj6 hj6Var = sj6Var.v0;
                        if (hj6Var.e()) {
                            hj6Var.setPreviewType(hj6Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        sj6Var.setType(sj6Var.getNextType());
                        return true;
                    }
                    if (!this.o0) {
                        if (db4Var instanceof hpd) {
                            this.q0 = true;
                            i0();
                            return true;
                        }
                        if (!(db4Var instanceof hl9)) {
                            G0(db4Var2);
                            return true;
                        }
                        hl9 hl9Var = (hl9) db4Var;
                        if (this.I1 && this.G1 == db4Var) {
                            hl9Var.q(true);
                            return true;
                        }
                        hl9 hl9Var2 = this.G1;
                        if (hl9Var2 != null && hl9Var2 != hl9Var && (vl9Var = this.F1) != null) {
                            vl9Var.animate().alpha(0.0f).setListener(new fd8(vl9Var, r2));
                            this.F1 = null;
                            this.I1 = false;
                            this.H1 = 0.0f;
                        }
                        if (this.F1 == null) {
                            vl9 vl9Var2 = new vl9(2, this.l1, new gx0(new ua3(), b), getContext(), LaunchActivity.R());
                            this.F1 = vl9Var2;
                            to0 to0Var = new to0(this.K1, vl9Var2, 0, false);
                            this.F1.setPadding(0, an.M(22.0f), 0, an.M(22.0f));
                            this.s1.addView(this.F1, tzg.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(gr2.p(-16777216, e38.E1));
                            this.F1.setDelegate(new gd8(this, to0Var, paint));
                            this.F1.m(null, null, true);
                        }
                        this.F1.setFragment(LaunchActivity.R());
                        this.G1 = hl9Var;
                        I0(true);
                        return true;
                    }
                    if (db4Var2 instanceof hpd) {
                        an.J3(((hpd) db4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            db4Var2.l(db4Var2.r0, false);
            db4 db4Var3 = this.n0;
            if (db4Var3 instanceof hpd) {
                ((hpd) db4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    an.x1(((hpd) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((db4Var3 instanceof k7a) && (owdVar2 = ((qub) this).k2.d1) != null) {
                owdVar2.r(false);
            }
            z2 = true;
        }
        db4 db4Var4 = this.n0;
        this.n0 = db4Var;
        if ((db4Var4 instanceof hpd) && TextUtils.isEmpty(((hpd) db4Var4).getText()) && !(db4Var4 instanceof jf1)) {
            v0(db4Var4);
        }
        db4 db4Var5 = this.n0;
        if (db4Var4 != db4Var5 && (db4Var5 instanceof k7a) && (owdVar = ((qub) this).k2.d1) != null) {
            owdVar.r(true);
        }
        db4 db4Var6 = this.n0;
        zo4 zo4Var = this.I0;
        l0c l0cVar = this.g1;
        vd8 vd8Var = this.H0;
        if (db4Var6 != null) {
            cd8 cd8Var = this.u0;
            db4Var6.r0 = cd8Var;
            db4Var6.l(cd8Var, true);
            db4 db4Var7 = this.n0;
            if (db4Var7 instanceof hpd) {
                hpd hpdVar2 = (hpd) db4Var7;
                hpdVar2.getSwatch().c = l0cVar.c;
                hpdVar2.E0 = false;
                z0(hpdVar2.getSwatch());
                float f = (int) (this.l0.a / 9.0f);
                setTextWeightRange(hpdVar2);
                vd8Var.setValueOverride(new eb6(hpdVar2, f, z4 ? (byte) 1 : (byte) 0));
                vd8Var.setShowPreview(false);
            } else {
                vd8Var.setValueOverride(zo4Var);
                vd8Var.setShowPreview(true);
                l0cVar.c = zo4Var.get();
                y0(l0cVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            vd8Var.setValueOverride(zo4Var);
            vd8Var.setShowPreview(true);
            l0cVar.c = zo4Var.get();
            y0(l0cVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(l0c l0cVar, Integer num, boolean z) {
        l0c l0cVar2 = this.g1;
        if (l0cVar2 != l0cVar) {
            l0cVar2.a = l0cVar.a;
            l0cVar2.b = l0cVar.b;
            l0cVar2.c = l0cVar.c;
            int i = this.l1;
            rn8.e(i).h(l0cVar.a, true);
            rn8.e(i).j(l0cVar.c);
        }
        int i2 = l0cVar.a;
        nd8 nd8Var = this.s0;
        nd8Var.setColor(i2);
        nd8Var.setBrushSize(l0cVar.c);
        int i3 = l0cVar2.a;
        byte b = 3;
        if (num == null || num.intValue() == i3) {
            bd8 bd8Var = this.x0;
            if (bd8Var != null) {
                bd8Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new z94(this, num, i3, b));
            duration.start();
        }
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            if (this.P1) {
                return;
            }
            ((hpd) db4Var).setSwatch(new l0c(l0cVar.b, l0cVar.c, l0cVar.a));
            return;
        }
        if (z) {
            if (db4Var instanceof wq6) {
                ((wq6) db4Var).setColor(l0cVar.a);
                ((wq6) this.n0).setType(3);
            } else if (db4Var instanceof d4f) {
                ((d4f) db4Var).setColor(l0cVar.a);
                ((d4f) this.n0).setType(3);
            } else if (db4Var instanceof sj6) {
                ((sj6) db4Var).setColor(l0cVar.a);
                ((sj6) this.n0).setType(0);
            }
        }
    }

    @Override // cc8
    public final void z() {
        H0(new uc8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(l0c l0cVar) {
        y0(l0cVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
