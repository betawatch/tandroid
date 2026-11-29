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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class mz7 extends spa implements wx7, k54, sx7, qpa, oeb {
    public boolean A0;
    public Runnable A1;
    public int B0;
    public Runnable B1;
    public boolean C0;
    public final reb C1;
    public final boolean D0;
    public AnimatorSet D1;
    public final gz7 E0;
    public final wy7 E1;
    public final tb F0;
    public zab F1;
    public final uy7 G0;
    public ArrayList G1;
    public final hz7 H0;
    public int H1;
    public final FrameLayout I0;
    public int I1;
    public final iz7 J0;
    public zn2 J1;
    public final uy7 K0;
    public final boolean K1;
    public final FrameLayout L0;
    public final File L1;
    public f7 M0;
    public final boolean M1;
    public final View N0;
    public final boolean N1;
    public int O0;
    public boolean O1;
    public int P0;
    public x69 P1;
    public float Q0;
    public i69 Q1;
    public ValueAnimator R0;
    public float R1;
    public boolean S0;
    public boolean S1;
    public final pz7 T0;
    public boolean T1;
    public final tk3 U0;
    public tm0 U1;
    public final int V0;
    public final n10 V1;
    public BigInteger W0;
    public final heb W1;
    public TextView X0;
    public boolean X1;
    public TextView Y0;
    public ObjectAnimator Y1;
    public TextView Z0;
    public boolean Z1;
    public final xx7 a1;
    public final id1 a2;
    public final ux7 b1;
    public final zab b2;
    public final fy7 c1;
    public final dj4 c2;
    public final ImageView d1;
    public final float[] d2;
    public final TextView e1;
    public az7 e2;
    public final TextView f1;
    public boolean f2;
    public final TextView g1;
    public boolean g2;
    public final Paint h1;
    public boolean h2;
    public final Paint i1;
    public final int[] i2;
    public float j1;
    public t34 j2;
    public boolean k1;
    public boolean k2;
    public qsa l1;
    public boolean l2;
    public final vy7 m1;
    public boolean m2;
    public final Paint n1;
    public int n2;
    public final Paint o1;
    public boolean o2;
    public final Paint p1;
    public int p2;
    public final kx7 q0;
    public final ijb q1;
    public int q2;
    public final px7 r0;
    public boolean r1;
    public int r2;
    public final Bitmap s0;
    public qsa s1;
    public boolean s2;
    public final dcc t0;
    public float t1;
    public final bq3 u0;
    public final Paint u1;
    public final dq6 v0;
    public final int v1;
    public boolean w0;
    public final om5 w1;
    public kpa x0;
    public m8 x1;
    public boolean y0;
    public lz7 y1;
    public m54 z0;
    public Rect z1;

    public mz7(Context context, boolean z, File file, boolean z2, boolean z3, reb rebVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zab zabVar, int i3, int i4, dq6 dq6Var, tm0 tm0Var, f73 f73Var, n10 n10Var, heb hebVar) {
        super(context, activity);
        wz7 wz7Var;
        tm0 tm0Var2;
        int i5;
        this.O0 = 0;
        this.P0 = -1;
        final wdb wdbVar = (wdb) this;
        tk3 tk3Var = new tk3((Object) wdbVar, (byte) 25);
        this.U0 = tk3Var;
        Paint paint = new Paint(1);
        this.h1 = paint;
        Paint paint2 = new Paint(1);
        this.i1 = paint2;
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.p1 = paint3;
        ijb ijbVar = new ijb(1.0f, 0.016773745f, -1);
        this.q1 = ijbVar;
        this.u1 = new Paint(1);
        dj4 dj4Var = new dj4((Object) wdbVar, (byte) 22);
        this.c2 = dj4Var;
        this.d2 = new float[2];
        this.g2 = false;
        this.i2 = new int[2];
        new pk7(wdbVar, (byte) 3);
        setDelegate(this);
        this.U1 = tm0Var;
        this.V1 = n10Var;
        this.K1 = z;
        this.L1 = file;
        this.M1 = z2;
        this.N1 = z3;
        this.C1 = rebVar;
        this.H1 = i3;
        this.I1 = i4;
        this.W1 = hebVar;
        this.v1 = i;
        if (z2 && !z3 && zabVar != null && zabVar.L != null && !zabVar.v()) {
            this.b2 = zabVar;
            File file2 = zabVar.L;
            id1 id1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && xo3.h()) ? new id1(file2, dj4Var) : null;
            this.a2 = id1Var;
            if (id1Var != null) {
                id1Var.d = new ky7(wdbVar, (byte) 0);
            }
        }
        om5 om5Var = new om5(f73Var);
        this.w1 = om5Var;
        this.v0 = dq6Var;
        this.D0 = context instanceof BubbleActivity;
        j98 e = j98.e(i);
        e.i(0, true);
        ijbVar.a = e.c();
        ijbVar.c = e.i;
        bq3 bq3Var = new bq3("Paint", true);
        this.u0 = bq3Var;
        this.s0 = bitmap;
        this.V0 = i2;
        dcc dccVar = new dcc();
        this.t0 = dccVar;
        dccVar.a = new lh6(wdbVar, (byte) 28);
        View view = new View(context);
        this.N0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        wz7 wz7Var2 = new wz7(getPaintingSize(), null, i2, tm0Var);
        if (zabVar == null || !zabVar.u) {
            wz7Var = wz7Var2;
            tm0Var2 = tm0Var;
        } else {
            wz7Var = wz7Var2;
            tm0Var2 = null;
        }
        gz7 gz7Var = new gz7(wdbVar, context, wz7Var, bitmap, bitmap2, tm0Var2);
        this.E0 = gz7Var;
        byte b = 21;
        gz7Var.setDelegate(new a54(wdbVar, b));
        gz7Var.setUndoStore(dccVar);
        gz7Var.setQueue(bq3Var);
        gz7Var.setVisibility(4);
        tb tbVar = new tb((byte) 23, context, wdbVar);
        this.F0 = tbVar;
        tbVar.setVisibility(4);
        hz7 hz7Var = new hz7(wdbVar, context, new ci4(wdbVar, b));
        this.H0 = hz7Var;
        this.F1 = zabVar;
        this.G1 = arrayList;
        if (this.H1 > 0 && this.I1 > 0) {
            G0();
        }
        hz7Var.setVisibility(4);
        this.G0 = new uy7(wdbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        frameLayout.setPadding(hm.L(4.0f), hm.L(12.0f), hm.L(4.0f), hm.L(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{TLObject.FLAG_30, 0}));
        addView(frameLayout, dve.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.d1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
        final byte b2 = 1;
        imageView.setBackground(brb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ly7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                wdb wdbVar2 = wdbVar;
                switch (b3) {
                    case 0:
                        if (!wdbVar2.r1) {
                            if (!wdbVar2.k2) {
                                if (!wdbVar2.A0) {
                                    Runnable runnable = wdbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    wdbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                wdbVar2.s0(true);
                                break;
                            }
                        } else {
                            wdbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        gz7 gz7Var2 = wdbVar2.E0;
                        if (gz7Var2 != null && (gz7Var2.getCurrentBrush() instanceof u11)) {
                            gz7Var2.b();
                            wdbVar2.a1.setSelectedIndex(1);
                            wdbVar2.s((v11) v11.a.get(0));
                            break;
                        } else {
                            wdbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        gz7 gz7Var3 = wdbVar2.E0;
                        dcc dccVar2 = wdbVar2.t0;
                        if (dccVar2.a()) {
                            if (gz7Var3 != null && (gz7Var3.getCurrentBrush() instanceof u11)) {
                                gz7Var3.b();
                                wdbVar2.a1.setSelectedIndex(1);
                                wdbVar2.s((v11) v11.a.get(0));
                            }
                            if (gz7Var3 != null) {
                                gz7Var3.a();
                            }
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            wdbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        m54 m54Var = wdbVar2.z0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (wdbVar2.k2) {
                            wdbVar2.s0(false);
                        }
                        wdbVar2.B0(wdbVar2.z0);
                        wdbVar2.C0(null, true);
                        break;
                    default:
                        wdbVar2.C0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, dve.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(brb.f0(822083583, 7, -1));
        linearLayout.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131746962, null));
        linearLayout.addView(te4.k(context, R.drawable.photo_zoomout), dve.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, dve.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new x10((byte) 12));
        frameLayout.addView(linearLayout, dve.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.e1 = textView2;
        textView2.setBackground(brb.f0(822083583, 7, -1));
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setText(nd6.M0(2131746974, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 16.0f);
        final byte b3 = 2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: ly7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                wdb wdbVar2 = wdbVar;
                switch (b32) {
                    case 0:
                        if (!wdbVar2.r1) {
                            if (!wdbVar2.k2) {
                                if (!wdbVar2.A0) {
                                    Runnable runnable = wdbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    wdbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                wdbVar2.s0(true);
                                break;
                            }
                        } else {
                            wdbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        gz7 gz7Var2 = wdbVar2.E0;
                        if (gz7Var2 != null && (gz7Var2.getCurrentBrush() instanceof u11)) {
                            gz7Var2.b();
                            wdbVar2.a1.setSelectedIndex(1);
                            wdbVar2.s((v11) v11.a.get(0));
                            break;
                        } else {
                            wdbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        gz7 gz7Var3 = wdbVar2.E0;
                        dcc dccVar2 = wdbVar2.t0;
                        if (dccVar2.a()) {
                            if (gz7Var3 != null && (gz7Var3.getCurrentBrush() instanceof u11)) {
                                gz7Var3.b();
                                wdbVar2.a1.setSelectedIndex(1);
                                wdbVar2.s((v11) v11.a.get(0));
                            }
                            if (gz7Var3 != null) {
                                gz7Var3.a();
                            }
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            wdbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        m54 m54Var = wdbVar2.z0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (wdbVar2.k2) {
                            wdbVar2.s0(false);
                        }
                        wdbVar2.B0(wdbVar2.z0);
                        wdbVar2.C0(null, true);
                        break;
                    default:
                        wdbVar2.C0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = um8.l(frameLayout, textView2, dve.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.f1 = l;
        l.setBackground(brb.f0(822083583, 7, -1));
        l.setText(nd6.M0(2131752034, null));
        l.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(hm.o());
        l.setTextSize(1, 16.0f);
        final byte b4 = 3;
        l.setOnClickListener(new View.OnClickListener() { // from class: ly7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                wdb wdbVar2 = wdbVar;
                switch (b32) {
                    case 0:
                        if (!wdbVar2.r1) {
                            if (!wdbVar2.k2) {
                                if (!wdbVar2.A0) {
                                    Runnable runnable = wdbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    wdbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                wdbVar2.s0(true);
                                break;
                            }
                        } else {
                            wdbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        gz7 gz7Var2 = wdbVar2.E0;
                        if (gz7Var2 != null && (gz7Var2.getCurrentBrush() instanceof u11)) {
                            gz7Var2.b();
                            wdbVar2.a1.setSelectedIndex(1);
                            wdbVar2.s((v11) v11.a.get(0));
                            break;
                        } else {
                            wdbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        gz7 gz7Var3 = wdbVar2.E0;
                        dcc dccVar2 = wdbVar2.t0;
                        if (dccVar2.a()) {
                            if (gz7Var3 != null && (gz7Var3.getCurrentBrush() instanceof u11)) {
                                gz7Var3.b();
                                wdbVar2.a1.setSelectedIndex(1);
                                wdbVar2.s((v11) v11.a.get(0));
                            }
                            if (gz7Var3 != null) {
                                gz7Var3.a();
                            }
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            wdbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        m54 m54Var = wdbVar2.z0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (wdbVar2.k2) {
                            wdbVar2.s0(false);
                        }
                        wdbVar2.B0(wdbVar2.z0);
                        wdbVar2.C0(null, true);
                        break;
                    default:
                        wdbVar2.C0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = um8.l(frameLayout, l, dve.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.g1 = l2;
        l2.setBackground(brb.f0(822083583, 7, -1));
        l2.setText(nd6.M0(2131751287, null));
        l2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(hm.o());
        l2.setTextSize(1, 16.0f);
        final byte b5 = 4;
        l2.setOnClickListener(new View.OnClickListener() { // from class: ly7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                wdb wdbVar2 = wdbVar;
                switch (b32) {
                    case 0:
                        if (!wdbVar2.r1) {
                            if (!wdbVar2.k2) {
                                if (!wdbVar2.A0) {
                                    Runnable runnable = wdbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    wdbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                wdbVar2.s0(true);
                                break;
                            }
                        } else {
                            wdbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        gz7 gz7Var2 = wdbVar2.E0;
                        if (gz7Var2 != null && (gz7Var2.getCurrentBrush() instanceof u11)) {
                            gz7Var2.b();
                            wdbVar2.a1.setSelectedIndex(1);
                            wdbVar2.s((v11) v11.a.get(0));
                            break;
                        } else {
                            wdbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        gz7 gz7Var3 = wdbVar2.E0;
                        dcc dccVar2 = wdbVar2.t0;
                        if (dccVar2.a()) {
                            if (gz7Var3 != null && (gz7Var3.getCurrentBrush() instanceof u11)) {
                                gz7Var3.b();
                                wdbVar2.a1.setSelectedIndex(1);
                                wdbVar2.s((v11) v11.a.get(0));
                            }
                            if (gz7Var3 != null) {
                                gz7Var3.a();
                            }
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            wdbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        m54 m54Var = wdbVar2.z0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (wdbVar2.k2) {
                            wdbVar2.s0(false);
                        }
                        wdbVar2.B0(wdbVar2.z0);
                        wdbVar2.C0(null, true);
                        break;
                    default:
                        wdbVar2.C0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, dve.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        iz7 iz7Var = new iz7(wdbVar, context, e);
        this.J0 = iz7Var;
        iz7Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), 0);
        iz7Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(iz7Var, dve.e(-1, op7.o1, 80));
        xx7 xx7Var = new xx7(context, (zabVar == null || zabVar.v() || zabVar.u || tm0Var == null) ? false : true);
        this.a1 = xx7Var;
        xx7Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        xx7Var.setDelegate(this);
        xx7Var.setSelectedIndex(1);
        iz7Var.addView(xx7Var, dve.c(48.0f, -1));
        ux7 ux7Var = new ux7(context);
        this.b1 = ux7Var;
        ux7Var.setPadding(hm.L(16.0f), 0, hm.L(8.0f), 0);
        ux7Var.setVisibility(8);
        ux7Var.setDelegate(this);
        final byte b6 = 1;
        post(new Runnable() { // from class: my7
            @Override // java.lang.Runnable
            public final void run() {
                byte b7 = b6;
                int i6 = i;
                wdb wdbVar2 = wdbVar;
                switch (b7) {
                    case 0:
                        ijb ijbVar2 = wdbVar2.q1;
                        wdbVar2.E0(ijbVar2);
                        j98.e(i6).j(ijbVar2.c);
                        break;
                    default:
                        wdbVar2.b1.setTypeface(j98.e(i6).j);
                        break;
                }
            }
        });
        ux7Var.setAlignment(j98.e(i).g);
        iz7Var.addView(ux7Var, dve.c(48.0f, -1));
        uy7 uy7Var = new uy7(wdbVar, context, (byte) 0);
        this.K0 = uy7Var;
        addView(uy7Var, dve.c(-1.0f, -1));
        fy7 fy7Var = new fy7(context);
        this.c1 = fy7Var;
        fy7Var.setVisibility(8);
        fy7Var.setOnItemClickListener(new mh4(wdbVar, (byte) 16));
        ux7Var.setTypefaceListView(fy7Var);
        uy7Var.addView(fy7Var, dve.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(brb.v0(brb.G8, om5Var));
        vy7 vy7Var = new vy7(wdbVar, context);
        this.m1 = vy7Var;
        vy7Var.setVisibility(8);
        vy7Var.setColorPalette(j98.e(i));
        vy7Var.setColorListener(new gx(wdbVar, (byte) 11));
        iz7Var.addView(vy7Var, dve.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        kx7 kx7Var = new kx7(context);
        this.q0 = kx7Var;
        kx7Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        kx7Var.setBackground(brb.f0(1090519039, 1, -1));
        iz7Var.addView(kx7Var, dve.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        final byte b7 = 0;
        kx7Var.setOnClickListener(new View.OnClickListener() { // from class: ly7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b7;
                wdb wdbVar2 = wdbVar;
                switch (b32) {
                    case 0:
                        if (!wdbVar2.r1) {
                            if (!wdbVar2.k2) {
                                if (!wdbVar2.A0) {
                                    Runnable runnable = wdbVar2.B1;
                                    if (runnable != null) {
                                        runnable.run();
                                        break;
                                    }
                                } else {
                                    wdbVar2.C0(null, true);
                                    break;
                                }
                            } else {
                                wdbVar2.s0(true);
                                break;
                            }
                        } else {
                            wdbVar2.H0(false);
                            break;
                        }
                        break;
                    case 1:
                        gz7 gz7Var2 = wdbVar2.E0;
                        if (gz7Var2 != null && (gz7Var2.getCurrentBrush() instanceof u11)) {
                            gz7Var2.b();
                            wdbVar2.a1.setSelectedIndex(1);
                            wdbVar2.s((v11) v11.a.get(0));
                            break;
                        } else {
                            wdbVar2.t0.c();
                            break;
                        }
                        break;
                    case 2:
                        gz7 gz7Var3 = wdbVar2.E0;
                        dcc dccVar2 = wdbVar2.t0;
                        if (dccVar2.a()) {
                            if (gz7Var3 != null && (gz7Var3.getCurrentBrush() instanceof u11)) {
                                gz7Var3.b();
                                wdbVar2.a1.setSelectedIndex(1);
                                wdbVar2.s((v11) v11.a.get(0));
                            }
                            if (gz7Var3 != null) {
                                gz7Var3.a();
                            }
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            wdbVar2.H0.removeAllViews();
                            break;
                        }
                        break;
                    case 3:
                        m54 m54Var = wdbVar2.z0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (wdbVar2.k2) {
                            wdbVar2.s0(false);
                        }
                        wdbVar2.B0(wdbVar2.z0);
                        wdbVar2.C0(null, true);
                        break;
                    default:
                        wdbVar2.C0(null, true);
                        break;
                }
            }
        });
        px7 px7Var = new px7(context);
        this.r0 = px7Var;
        px7Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        px7Var.setBackground(brb.f0(1090519039, 1, -1));
        px7Var.setOnClickListener(new ey4(wdbVar, context, e, (byte) 12));
        iz7Var.addView(px7Var, dve.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        pz7 pz7Var = new pz7(context);
        this.T0 = pz7Var;
        pz7Var.setColorSwatch(ijbVar);
        pz7Var.setRenderView(gz7Var);
        pz7Var.setValueOverride(tk3Var);
        ijbVar.c = tk3Var.get();
        final byte b8 = 0;
        pz7Var.setOnUpdate(new Runnable() { // from class: my7
            @Override // java.lang.Runnable
            public final void run() {
                byte b72 = b8;
                int i6 = i;
                wdb wdbVar2 = wdbVar;
                switch (b72) {
                    case 0:
                        ijb ijbVar2 = wdbVar2.q1;
                        wdbVar2.E0(ijbVar2);
                        j98.e(i6).j(ijbVar2.c);
                        break;
                    default:
                        wdbVar2.b1.setTypeface(j98.e(i6).j);
                        break;
                }
            }
        });
        addView(pz7Var, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L0 = frameLayout2;
        addView(frameLayout2, dve.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hm.L(2.0f));
        D0(ijbVar, null, false);
        s((v11) v11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = hm.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), hm.L(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.E1 = new wy7(wdbVar, rebVar, new i45(wdbVar, rebVar, (byte) 16));
        fy3.C1 = i5;
    }

    public static void F0(tob tobVar, int i) {
        tobVar.setAlign(i);
        int i2 = 2;
        tobVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = nd6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        tobVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.O0 == 2 ? this.b1 : this.a1;
    }

    private int getFrameRotation() {
        int i = this.V0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private kpa getPaintingSize() {
        kpa kpaVar = this.x0;
        if (kpaVar != null) {
            return kpaVar;
        }
        kpa kpaVar2 = new kpa(1080.0f, 1920.0f);
        this.x0 = kpaVar2;
        return kpaVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            hz7 hz7Var = this.H0;
            if (i >= hz7Var.getChildCount()) {
                return;
            }
            View childAt = hz7Var.getChildAt(i);
            if (childAt instanceof s6b) {
                ImageReceiver imageReceiver = ((s6b) childAt).z0;
                q49 y = imageReceiver.y();
                ln m = imageReceiver.m();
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
        ijb ijbVar = this.q1;
        int i2 = ijbVar.a;
        ijbVar.a = i;
        D0(ijbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.B0 = i;
        m54 m54Var = this.z0;
        if (m54Var instanceof tob) {
            ((tob) m54Var).setType(i);
        }
        j98 e = j98.e(this.v1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.b1.e(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(m54 m54Var) {
        boolean z = m54Var instanceof md1;
        pz7 pz7Var = this.T0;
        if (z) {
            pz7Var.b(0.3f, 1.1f);
        } else {
            pz7Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.M0 = f7Var;
        final byte b = 0;
        f7Var.setClipToPadding(false);
        this.M0.setOrientation(0);
        this.J0.addView(this.M0, dve.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.X0 = textView;
        textView.setText(nd6.M0(2131746972, null).toUpperCase());
        TextView textView2 = this.X0;
        int i = brb.i6;
        om5 om5Var = this.w1;
        asb.R(textView2, brb.f0(brb.v0(i, om5Var), 7, -1), null, asb.M(i), om5Var);
        this.X0.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.X0.setTextColor(-1);
        final byte b2 = 1;
        this.X0.setTextSize(1, 14.0f);
        this.X0.setGravity(1);
        this.X0.setTypeface(hm.o());
        this.X0.setSingleLine();
        final byte b3 = 2;
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: hy7
            public final /* synthetic */ mz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                mz7 mz7Var = this.b;
                switch (b4) {
                    case 0:
                        mz7Var.z0();
                        break;
                    case 1:
                        mz7Var.Q0(2);
                        if (!(mz7Var.z0 instanceof tob)) {
                            mz7Var.f2 = true;
                            mz7Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!mz7Var.A0) {
                            mz7Var.Q0(0);
                            break;
                        } else {
                            mz7Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.X0, dve.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.Y0 = textView3;
        textView3.setText(nd6.M0(2131746971, null).toUpperCase());
        asb.R(this.Y0, brb.f0(brb.v0(i, om5Var), 7, -1), null, asb.M(i), om5Var);
        this.Y0.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.Y0.setOnClickListener(new View.OnClickListener(this) { // from class: hy7
            public final /* synthetic */ mz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                mz7 mz7Var = this.b;
                switch (b4) {
                    case 0:
                        mz7Var.z0();
                        break;
                    case 1:
                        mz7Var.Q0(2);
                        if (!(mz7Var.z0 instanceof tob)) {
                            mz7Var.f2 = true;
                            mz7Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!mz7Var.A0) {
                            mz7Var.Q0(0);
                            break;
                        } else {
                            mz7Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.Y0.setTextColor(-1);
        this.Y0.setTextSize(1, 14.0f);
        this.Y0.setGravity(1);
        this.Y0.setTypeface(hm.o());
        this.Y0.setAlpha(0.6f);
        this.Y0.setSingleLine();
        this.M0.addView(this.Y0, dve.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.Z0 = textView4;
        textView4.setText(nd6.M0(2131746970, null).toUpperCase());
        asb.R(this.Z0, brb.f0(brb.v0(i, om5Var), 7, -1), null, asb.M(i), om5Var);
        this.Z0.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.Z0.setTextColor(-1);
        this.Z0.setTextSize(1, 14.0f);
        this.Z0.setGravity(1);
        this.Z0.setTypeface(hm.o());
        this.Z0.setAlpha(0.6f);
        this.Z0.setSingleLine();
        this.Z0.setOnClickListener(new View.OnClickListener(this) { // from class: hy7
            public final /* synthetic */ mz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                mz7 mz7Var = this.b;
                switch (b4) {
                    case 0:
                        mz7Var.z0();
                        break;
                    case 1:
                        mz7Var.Q0(2);
                        if (!(mz7Var.z0 instanceof tob)) {
                            mz7Var.f2 = true;
                            mz7Var.l0(true);
                            break;
                        }
                        break;
                    default:
                        if (!mz7Var.A0) {
                            mz7Var.Q0(0);
                            break;
                        } else {
                            mz7Var.C0(null, true);
                            break;
                        }
                }
            }
        });
        this.M0.addView(this.Z0, dve.l(1.0f, 0, -2));
    }

    public static boolean u0(TLRPC.Document document) {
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

    @Override // k54
    public final void A(m54 m54Var) {
        N0(false);
        L0(m54Var);
    }

    public final void A0(m54 m54Var) {
        this.t0.b(m54Var.getUUID(), new ny7(this, m54Var, (byte) 0));
    }

    public final void B0(m54 m54Var) {
        m54 m54Var2 = this.z0;
        if (m54Var == m54Var2 && m54Var2 != null) {
            m54Var2.l(m54Var2.o0, false);
            C0(null, true);
            if (m54Var instanceof tob) {
                ValueAnimator valueAnimator = this.R0;
                if (valueAnimator != null && this.P0 != 0) {
                    valueAnimator.cancel();
                }
                Q0(0);
            }
        }
        this.H0.removeView(m54Var);
        c0();
        if (m54Var != null) {
            UUID uuid = m54Var.getUUID();
            dcc dccVar = this.t0;
            dccVar.b.remove(uuid);
            dccVar.c.remove(uuid);
            hm.c3(new l0c(dccVar, (byte) 10));
        }
        pz7 pz7Var = this.T0;
        tk3 tk3Var = this.U0;
        pz7Var.setValueOverride(tk3Var);
        pz7Var.setShowPreview(true);
        float f = tk3Var.get();
        ijb ijbVar = this.q1;
        ijbVar.c = f;
        D0(ijbVar, null, false);
        if (this.h2 || !(m54Var instanceof hs9)) {
            return;
        }
        seb sebVar = ((wdb) this).u2;
        heb hebVar = sebVar.Y0;
        if (hebVar != null) {
            hebVar.s(null, null, true);
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            wdbVar.n0();
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null) {
            iebVar.setHasRoundVideo(false);
        }
        zab zabVar = sebVar.L1;
        if (zabVar != null) {
            File file = zabVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zabVar = sebVar.L1;
                zabVar.o0 = null;
            }
            if (zabVar.p0 != null) {
                try {
                    new File(sebVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                sebVar.L1.p0 = null;
            }
        }
    }

    public final boolean C0(m54 m54Var, boolean z) {
        boolean z2;
        mvb mvbVar;
        mvb mvbVar2;
        x69 x69Var;
        int i;
        boolean z3 = m54Var instanceof tob;
        byte b = 2;
        if (z3 && ((i = this.P0) != -1 ? i != 2 : this.O0 != 2)) {
            ValueAnimator valueAnimator = this.R0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(2);
        }
        boolean z4 = true;
        z4 = true;
        if (z3 && z) {
            tob tobVar = (tob) m54Var;
            int gravity = tobVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ux7 ux7Var = this.b1;
            ux7Var.setAlignment(i2);
            dy7 typeface = tobVar.getTypeface();
            if (typeface != null) {
                ux7Var.setTypeface(typeface.a);
            }
            ux7Var.e(tobVar.getType(), true);
            this.K0.invalidate();
        }
        m54 m54Var2 = this.z0;
        if (m54Var2 == null) {
            z2 = false;
        } else {
            if (m54Var2 == m54Var) {
                if (!m54Var.f0) {
                    if (m54Var instanceof sf6) {
                        sf6 sf6Var = (sf6) m54Var;
                        sf6Var.setType((sf6Var.getType() + 1) % sf6Var.getTypesCount());
                        return true;
                    }
                    if (m54Var instanceof d0d) {
                        d0d d0dVar = (d0d) m54Var;
                        d0dVar.setType((d0dVar.getType() + 1) % d0dVar.getTypesCount());
                        return true;
                    }
                    if (m54Var instanceof q86) {
                        q86 q86Var = (q86) m54Var;
                        f86 f86Var = q86Var.s0;
                        if (f86Var.e()) {
                            f86Var.setPreviewType(f86Var.getPreviewType() == 0 ? (byte) 1 : (byte) 0);
                            return true;
                        }
                        q86Var.setType(q86Var.getNextType());
                        return true;
                    }
                    if (!this.A0) {
                        if (m54Var instanceof tob) {
                            this.C0 = true;
                            o0();
                            return true;
                        }
                        if (!(m54Var instanceof i69)) {
                            L0(m54Var2);
                            return true;
                        }
                        i69 i69Var = (i69) m54Var;
                        if (this.S1 && this.Q1 == m54Var) {
                            i69Var.q(true);
                            return true;
                        }
                        i69 i69Var2 = this.Q1;
                        if (i69Var2 != null && i69Var2 != i69Var && (x69Var = this.P1) != null) {
                            x69Var.animate().alpha(0.0f).setListener(new xy7(x69Var, r2));
                            this.P1 = null;
                            this.S1 = false;
                            this.R1 = 0.0f;
                        }
                        if (this.P1 == null) {
                            x69 x69Var2 = new x69(2, this.v1, new pv0(new f73(), b), getContext(), LaunchActivity.Q());
                            this.P1 = x69Var2;
                            xm0 xm0Var = new xm0(this.U1, x69Var2, 0, false);
                            this.P1.setPadding(0, hm.L(22.0f), 0, hm.L(22.0f));
                            this.C1.addView(this.P1, dve.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                            Paint paint = new Paint(1);
                            paint.setColor(co2.p(-16777216, op7.E1));
                            this.P1.setDelegate(new yy7(this, xm0Var, paint));
                            this.P1.m(null, null, true);
                        }
                        this.P1.setFragment(LaunchActivity.Q());
                        this.Q1 = i69Var;
                        N0(true);
                        return true;
                    }
                    if (m54Var2 instanceof tob) {
                        hm.E3(((tob) m54Var2).getFocusedView());
                        s0(false);
                    }
                }
                return true;
            }
            m54Var2.l(m54Var2.o0, false);
            m54 m54Var3 = this.z0;
            if (m54Var3 instanceof tob) {
                ((tob) m54Var3).r();
                if (!z3) {
                    this.A0 = false;
                    hm.t1(((tob) this.z0).getFocusedView());
                    s0(false);
                }
            } else if ((m54Var3 instanceof hs9) && (mvbVar2 = ((wdb) this).u2.a1) != null) {
                mvbVar2.l(false);
            }
            z2 = true;
        }
        m54 m54Var4 = this.z0;
        this.z0 = m54Var;
        if ((m54Var4 instanceof tob) && TextUtils.isEmpty(((tob) m54Var4).getText()) && !(m54Var4 instanceof md1)) {
            B0(m54Var4);
        }
        m54 m54Var5 = this.z0;
        if (m54Var4 != m54Var5 && (m54Var5 instanceof hs9) && (mvbVar = ((wdb) this).u2.a1) != null) {
            mvbVar.l(true);
        }
        m54 m54Var6 = this.z0;
        tk3 tk3Var = this.U0;
        ijb ijbVar = this.q1;
        pz7 pz7Var = this.T0;
        if (m54Var6 != null) {
            uy7 uy7Var = this.G0;
            m54Var6.o0 = uy7Var;
            m54Var6.l(uy7Var, true);
            m54 m54Var7 = this.z0;
            if (m54Var7 instanceof tob) {
                tob tobVar2 = (tob) m54Var7;
                tobVar2.getSwatch().c = ijbVar.c;
                tobVar2.B0 = false;
                E0(tobVar2.getSwatch());
                float f = (int) (this.x0.a / 9.0f);
                setTextWeightRange(tobVar2);
                pz7Var.setValueOverride(new g06(tobVar2, f, z4 ? (byte) 1 : (byte) 0));
                pz7Var.setShowPreview(false);
            } else {
                pz7Var.setValueOverride(tk3Var);
                pz7Var.setShowPreview(true);
                ijbVar.c = tk3Var.get();
                D0(ijbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.R0;
            if (valueAnimator2 != null && this.P0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(0);
            pz7Var.setValueOverride(tk3Var);
            pz7Var.setShowPreview(true);
            ijbVar.c = tk3Var.get();
            D0(ijbVar, null, false);
            z4 = z2;
        }
        T0();
        return z4;
    }

    @Override // sx7
    public final void D() {
        O0(true);
    }

    public final void D0(ijb ijbVar, Integer num, boolean z) {
        ijb ijbVar2 = this.q1;
        if (ijbVar2 != ijbVar) {
            ijbVar2.a = ijbVar.a;
            ijbVar2.b = ijbVar.b;
            ijbVar2.c = ijbVar.c;
            int i = this.v1;
            j98.e(i).h(ijbVar.a, true);
            j98.e(i).j(ijbVar.c);
        }
        int i2 = ijbVar.a;
        gz7 gz7Var = this.E0;
        gz7Var.setColor(i2);
        gz7Var.setBrushSize(ijbVar.c);
        int i3 = ijbVar2.a;
        if (num == null || num.intValue() == i3) {
            iz7 iz7Var = this.J0;
            if (iz7Var != null) {
                iz7Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new j44(this, num, i3, (byte) 2));
            duration.start();
        }
        m54 m54Var = this.z0;
        if (m54Var instanceof tob) {
            if (this.Z1) {
                return;
            }
            ((tob) m54Var).setSwatch(new ijb(ijbVar.b, ijbVar.c, ijbVar.a));
            return;
        }
        if (z) {
            if (m54Var instanceof sf6) {
                ((sf6) m54Var).setColor(ijbVar.a);
                ((sf6) this.z0).setType(3);
            } else if (m54Var instanceof d0d) {
                ((d0d) m54Var).setColor(ijbVar.a);
                ((d0d) this.z0).setType(3);
            } else if (m54Var instanceof q86) {
                ((q86) m54Var).setColor(ijbVar.a);
                ((q86) this.z0).setType(0);
            }
        }
    }

    public final void E0(ijb ijbVar) {
        D0(ijbVar, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, android.view.ViewGroup, hz7] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public final void G0() {
        int i;
        ohc ohcVar;
        float f;
        m54 m54Var;
        m54 m54Var2;
        rw3[] rw3VarArr;
        m54 m54Var3;
        ArrayList arrayList = this.G1;
        if (arrayList == null) {
            return;
        }
        zab zabVar = this.F1;
        this.F1 = null;
        this.G1 = null;
        int size = arrayList.size();
        boolean z = false;
        md1 md1Var = null;
        int i2 = 0;
        while (true) {
            ?? r15 = this.H0;
            if (i2 >= size) {
                r15.setVisibility(z ? 1 : 0);
                return;
            }
            ohc ohcVar2 = (ohc) arrayList.get(i2);
            byte b = ohcVar2.a;
            if (b == 11) {
                if (md1Var != null) {
                    md1Var.u(ohcVar2.V, ohcVar2.W, ohcVar2.j, ohcVar2.X);
                    i = i2;
                    i2 = i + 1;
                    z = false;
                } else {
                    md1 e0 = e0();
                    e0.setType(ohcVar2.b);
                    e0.setTypeface(ohcVar2.n);
                    e0.setBaseFontSize(ohcVar2.m);
                    F0(e0, ohcVar2.p);
                    ijb swatch = e0.getSwatch();
                    swatch.a = ohcVar2.l;
                    e0.setSwatch(swatch);
                    e0.u(ohcVar2.V, ohcVar2.W, ohcVar2.j, ohcVar2.X);
                    f = 1.0f;
                    i = i2;
                    md1Var = e0;
                    m54Var3 = e0;
                    ohcVar = ohcVar2;
                    m54Var = m54Var3;
                }
            } else if (b == 0) {
                dz7 k0 = k0(ohcVar2.C, ohcVar2.B);
                if ((ohcVar2.b & 2) != 0) {
                    k0.r(z);
                }
                ViewGroup.LayoutParams layoutParams = k0.getLayoutParams();
                layoutParams.width = ohcVar2.q;
                layoutParams.height = ohcVar2.r;
                f = 1.0f;
                i = i2;
                m54Var3 = k0;
                ohcVar = ohcVar2;
                m54Var = m54Var3;
            } else {
                if (b == 1) {
                    tob l0 = l0(z);
                    l0.setType(ohcVar2.b);
                    l0.setTypeface(ohcVar2.n);
                    l0.setBaseFontSize(ohcVar2.m);
                    SpannableString spannableString = new SpannableString(ohcVar2.j);
                    ArrayList arrayList2 = ohcVar2.k;
                    int size2 = arrayList2.size();
                    ?? r3 = arrayList2;
                    for (?? r6 = z; r6 < size2; r6++) {
                        nhc nhcVar = (nhc) r3.get(r6);
                        Object obj = r3;
                        hn hnVar = new hn(nhcVar.document_id, 1.0f, l0.getFontMetricsInt());
                        int i3 = nhcVar.offset;
                        spannableString.setSpan(hnVar, i3, nhcVar.length + i3, 33);
                        i2 = i2;
                        r3 = obj;
                    }
                    i = i2;
                    CharSequence m = uw3.m(spannableString, l0.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                        for (rw3 rw3Var : rw3VarArr) {
                            rw3Var.b = 0.85f;
                        }
                    }
                    l0.setText(m);
                    F0(l0, ohcVar2.p);
                    ijb swatch2 = l0.getSwatch();
                    swatch2.a = ohcVar2.l;
                    l0.setSwatch(swatch2);
                    m54Var2 = l0;
                } else {
                    i = i2;
                    if (b == 2) {
                        ec8 h0 = h0(ohcVar2.j, false);
                        h0.J0 = ohcVar2.u;
                        h0.D0 = false;
                        if ((ohcVar2.b & 2) != 0) {
                            h0.r(false);
                        }
                        if ((ohcVar2.b & 16) != 0) {
                            h0.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = h0.getLayoutParams();
                        layoutParams2.width = ohcVar2.q;
                        layoutParams2.height = ohcVar2.r;
                        m54Var2 = h0;
                    } else if (b == 6) {
                        ArrayList arrayList3 = zabVar.v;
                        boolean z2 = zabVar.K;
                        this.f2 = true;
                        f = 1.0f;
                        ohcVar = ohcVar2;
                        m54 cz7Var = new cz7(this, getContext(), b0(), arrayList3, this.U1, z2, this.V1);
                        cz7Var.setDelegate(this);
                        r15.addView(cz7Var);
                        c0();
                        if (ohcVar.q > 0 && ohcVar.r > 0) {
                            ViewGroup.LayoutParams layoutParams3 = cz7Var.getLayoutParams();
                            layoutParams3.width = ohcVar.q;
                            layoutParams3.height = ohcVar.r;
                        }
                        m54Var = cz7Var;
                    } else {
                        ohcVar = ohcVar2;
                        f = 1.0f;
                        if (b == 3) {
                            sf6 g0 = g0(ohcVar.O, ohcVar.N);
                            int i4 = ohcVar.l;
                            if (i4 != 0) {
                                g0.setColor(i4);
                            }
                            g0.setType(ohcVar.b);
                            m54Var = g0;
                        } else {
                            if (b == 8) {
                                a0d a0dVar = ohcVar.P;
                                if (a0dVar != null) {
                                    d0d m0 = m0(a0dVar);
                                    int i5 = ohcVar.l;
                                    if (i5 != 0) {
                                        m0.setColor(i5);
                                    }
                                    m0.setType(ohcVar.b);
                                    m54Var = m0;
                                }
                            } else if (b == 7) {
                                q86 f0 = f0(ohcVar.a0);
                                f86 f86Var = f0.s0;
                                int i6 = ohcVar.l;
                                if (i6 != 0) {
                                    f0.setColor(i6);
                                }
                                boolean e = f86Var.e();
                                int i7 = f86Var.h;
                                int i8 = f86Var.f;
                                if (e) {
                                    f86Var.setPreviewType(ohcVar.b);
                                }
                                byte b2 = ohcVar.b;
                                if (b2 == -1) {
                                    f0.setType(3);
                                    f86Var.d();
                                    ohcVar.q = ((int) Math.ceil(f86Var.b0)) + i8 + i8;
                                    ohcVar.r = ((int) Math.ceil(f86Var.c0)) + i7 + i7;
                                    PointF position = f0.getPosition();
                                    position.y = (this.I1 * 0.3f) + position.y;
                                    f0.setPosition(position);
                                } else {
                                    f0.setType(b2);
                                    m54Var = f0;
                                }
                            } else if (b == 4) {
                                i69 i0 = i0(false);
                                i0.s(l79.d(ohcVar.N.reaction), false);
                                if (ohcVar.N.flipped) {
                                    i0.r(false);
                                }
                                m54Var = i0;
                                if (ohcVar.N.dark) {
                                    i0.q(false);
                                    m54Var = i0;
                                }
                            } else if (b == 5 && zabVar.o0 != null) {
                                hs9 j0 = j0(zabVar.p0, false);
                                seb sebVar = ((wdb) this).u2;
                                heb hebVar = sebVar.Y0;
                                if (hebVar != null) {
                                    hebVar.x = j0;
                                    mic micVar = hebVar.y;
                                    if (micVar != null) {
                                        micVar.z0(j0.w0);
                                    }
                                }
                                ieb iebVar = sebVar.d1;
                                if (iebVar != null) {
                                    iebVar.setHasRoundVideo(true);
                                }
                                m54Var = j0;
                                if ((ohcVar.b & 2) != 0) {
                                    boolean z3 = !j0.t0;
                                    j0.t0 = z3;
                                    j0.u0.f(z3, true);
                                    j0.invalidate();
                                    m54Var = j0;
                                }
                            }
                            i2 = i + 1;
                            z = false;
                        }
                    }
                }
                ohcVar = ohcVar2;
                f = 1.0f;
                m54Var = m54Var2;
            }
            m54Var.setX((ohcVar.c * this.H1) - (((f - ohcVar.v) * ohcVar.q) / 2.0f));
            m54Var.setY((ohcVar.d * this.I1) - (((f - ohcVar.v) * ohcVar.r) / 2.0f));
            m54Var.setPosition(new PointF((ohcVar.q / 2.0f) + m54Var.getX(), (ohcVar.r / 2.0f) + m54Var.getY()));
            m54Var.setScale(ohcVar.v);
            m54Var.setRotation((float) (((-ohcVar.e) / 3.141592653589793d) * 180.0d));
            i2 = i + 1;
            z = false;
        }
    }

    public final void H0(final boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            qsa qsaVar = this.s1;
            if (qsaVar != null) {
                qsaVar.d();
            }
            qsa qsaVar2 = new qsa(new bm4(z ? 0.0f : 1000.0f));
            this.s1 = qsaVar2;
            rsa rsaVar = new rsa();
            rsaVar.i = z ? 1000.0f : 0.0f;
            rsaVar.b(1250.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            byte b = 0;
            final boolean[] zArr = {this.E1.c() || this.n2 > 0};
            final float translationY = this.J0.getTranslationY();
            final float alpha = this.r0.getAlpha();
            final ViewGroup barView = getBarView();
            this.s1.b(new zt3() { // from class: iy7
                @Override // zt3
                public final void a(qsa qsaVar3, float f, float f2) {
                    float f3;
                    mz7 mz7Var = mz7.this;
                    iz7 iz7Var = mz7Var.J0;
                    float f4 = f / 1000.0f;
                    mz7Var.t1 = f4;
                    float f5 = ((1.0f - f4) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f5);
                    viewGroup.setScaleY(f5);
                    viewGroup.setTranslationY((Math.min(mz7Var.t1, 0.25f) * hm.L(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(mz7Var.t1, 0.25f) / 0.25f));
                    vy7 vy7Var = mz7Var.m1;
                    float f6 = mz7Var.t1;
                    boolean z2 = z;
                    vy7Var.D1(z2, f6);
                    px7 px7Var = mz7Var.r0;
                    px7Var.setProgress(mz7Var.t1);
                    kx7 kx7Var = mz7Var.q0;
                    kx7Var.setProgress(mz7Var.t1);
                    mz7Var.M0.setTranslationY(hm.L(32.0f) * mz7Var.t1);
                    AnimatorSet animatorSet = mz7Var.D1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f7 = mz7Var.t1;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f7 = 1.0f - f7;
                            f3 = 0.0f;
                        }
                        float f8 = alpha;
                        px7Var.setAlpha(hm.R1(f8, f3, f7));
                        kx7Var.setAlpha(hm.R1(f8, z2 ? 1.0f : 0.0f, f7));
                        iz7Var.setTranslationY(translationY - ((hm.L(39.0f) * f7) * (z2 ? 1 : -1)));
                    }
                    iz7Var.invalidate();
                    if (viewGroup == mz7Var.b1) {
                        mz7Var.K0.invalidate();
                    }
                }
            });
            this.s1.a(new jy7(this, z, b));
            this.s1.h();
            if (z) {
                vy7 vy7Var = this.m1;
                vy7Var.setVisibility(0);
                vy7Var.setSelectedColorIndex(j98.e(this.v1).d());
            }
        }
    }

    public final void I0(int i) {
        ux7 ux7Var = this.b1;
        wy7 wy7Var = this.E1;
        byte b = 1;
        if (i == 1) {
            t34 t34Var = this.j2;
            boolean z = t34Var != null && t34Var.getVisibility() == 0;
            t34 t34Var2 = this.j2;
            reb rebVar = this.C1;
            if (t34Var2 != null && t34Var2.d1 != aec.t0) {
                rebVar.removeView(t34Var2);
                t34Var2 = null;
                this.j2 = null;
            }
            if (t34Var2 == null) {
                t34 t34Var3 = new t34(null, true, false, false, getContext(), false, null, null, true, this.w1, false, false);
                this.j2 = t34Var3;
                t34Var3.x2 = false;
                t34Var3.V0 = true;
                t34Var3.setVisibility(8);
                if (hm.O1()) {
                    this.j2.setForseMultiwindowLayout(true);
                }
                this.j2.setDelegate(new fz7(this));
                rebVar.addView(this.j2);
            }
            this.j2.setVisibility(0);
            this.k2 = true;
            t34 t34Var4 = this.j2;
            if (this.p2 <= 0) {
                if (hm.O1()) {
                    this.p2 = hm.L(150.0f);
                } else {
                    this.p2 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                }
            }
            int i2 = this.q2;
            if (i2 <= 0) {
                if (hm.O1()) {
                    i2 = hm.L(150.0f);
                    this.q2 = i2;
                } else {
                    i2 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                    this.q2 = i2;
                }
            }
            Point point = hm.q;
            if (point.x <= point.y) {
                i2 = this.p2;
            }
            int paddingUnderContainer = rebVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t34Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            t34Var4.setLayoutParams(layoutParams);
            if (!hm.E && !hm.O1()) {
                m54 m54Var = this.z0;
                if (m54Var instanceof tob) {
                    hm.t1(((tob) m54Var).getEditText());
                }
            }
            this.n2 = paddingUnderContainer;
            wy7Var.a();
            requestLayout();
            h02 emojiButton = ux7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(f02.d, true);
            }
            if (!z) {
                if (this.l2) {
                    this.o2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n2, 0.0f);
                    ofFloat.addUpdateListener(new gy7(this, b));
                    ofFloat.addListener(new zy7(this, b));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                }
            }
        } else {
            h02 emojiButton2 = ux7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(f02.e, true);
            }
            t34 t34Var5 = this.j2;
            if (t34Var5 != null) {
                this.k2 = false;
                if (hm.D || hm.E) {
                    t34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n2 = 0;
                wy7Var.a();
            }
            requestLayout();
        }
        R0();
    }

    public final void J0(q86 q86Var) {
        pbb pbbVar = new pbb(getContext(), this.w1, this.W1, new i45(this, q86Var, (byte) 18));
        if (q86Var != null) {
            e86 e86Var = q86Var.w0;
            pbbVar.X1 = true;
            iv3 iv3Var = pbbVar.U1;
            iv3 iv3Var2 = pbbVar.T1;
            if (e86Var != null) {
                pbbVar.b2 = e86Var.d;
                pbbVar.c2 = false;
                iv3Var2.setText(e86Var.c);
                iv3Var.setText(e86Var.b);
                pbbVar.h2 = !TextUtils.isEmpty(e86Var.b);
                pbbVar.i2 = e86Var.f;
                pbbVar.j2 = e86Var.e;
            } else {
                iv3Var2.setText("");
                iv3Var.setText("");
                pbbVar.i2 = true;
                pbbVar.j2 = false;
            }
            String M0 = nd6.M0(2131744263, null);
            c61 c61Var = pbbVar.W1;
            c61Var.i(M0, false, true);
            l84 l84Var = pbbVar.S1;
            if (l84Var != null) {
                l84Var.O(false);
            }
            c61Var.setEnabled(pbbVar.b1(iv3Var2.getText().toString()));
            pbbVar.X1 = false;
        }
        pbbVar.setOnDismissListener(new ty7(this, (byte) 1));
        pbbVar.show();
        y0(true);
    }

    public final void K0(sf6 sf6Var, kfc kfcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        o22 o22Var = new o22(getContext(), new bz7(this, kfcVar), false, true, false, this.w1);
        o22Var.W3 = new bnf((byte) 22);
        l12 l12Var = o22Var.u3;
        if (sf6Var != null && (messageMedia = sf6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            o22Var.x4 = new double[]{geoPoint.lat, geoPoint._long};
            o22Var.I1 = true;
            l12Var.setVisibility(8);
        } else if (this.K1) {
            o22Var.v4 = this.M1;
            o22Var.w4 = this.L1;
            o22Var.I1 = true;
            l12Var.setVisibility(8);
        } else {
            o22Var.I1 = true;
            l12Var.setVisibility(8);
        }
        o22Var.setOnDismissListener(new ty7(this, (byte) 0));
        o22Var.a1();
        o22Var.show();
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > hm.L(50.0f) && this.l2 && !hm.E && !hm.O1()) {
            if (z) {
                this.q2 = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.q2).commit();
            } else {
                this.p2 = i;
                ye7.e1().edit().putInt("kbd_height", this.p2).commit();
            }
        }
        boolean z4 = this.k2;
        wy7 wy7Var = this.E1;
        if (z4) {
            int paddingUnderContainer = this.C1.getPaddingUnderContainer() + (z ? this.q2 : this.p2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j2.getLayoutParams();
            int i2 = layoutParams.width;
            int i3 = hm.q.x;
            if (i2 != i3 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i3;
                layoutParams.height = paddingUnderContainer;
                this.j2.setLayoutParams(layoutParams);
                this.n2 = layoutParams.height;
                wy7Var.a();
                requestLayout();
            }
        }
        if (this.r2 == i && this.s2 == z) {
            return;
        }
        this.r2 = i;
        this.s2 = z;
        boolean z5 = this.l2;
        m54 m54Var = this.z0;
        if (m54Var instanceof tob) {
            z2 = ((tob) m54Var).getEditText().isFocused() && wy7Var.c();
            this.l2 = z2;
        } else {
            this.l2 = false;
            z2 = false;
        }
        if (z2 && this.k2) {
            I0(0);
        }
        if (this.n2 != 0 && !(z3 = this.l2) && z3 != z5 && !this.k2) {
            this.n2 = 0;
            wy7Var.a();
            requestLayout();
        }
        T0();
        if (z5 && !this.l2 && this.n2 > 0 && this.o2) {
            this.o2 = false;
        }
        R0();
    }

    public final void L0(m54 m54Var) {
        byte b = 1;
        if (m54Var instanceof c67) {
            m8 m8Var = this.x1;
            if (m8Var == null || !m8Var.isShowing()) {
                return;
            }
            this.x1.d(true);
            return;
        }
        int[] iArr = this.i2;
        m54Var.getLocationInWindow(iArr);
        float scaleX = m54Var.getScaleX() * m54Var.getWidth();
        hz7 hz7Var = this.H0;
        float scaleX2 = hz7Var.getScaleX() * scaleX;
        float scaleY = hz7Var.getScaleY() * m54Var.getScaleY() * m54Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY / 2.0f) + iArr[1]);
        iArr[1] = i2;
        M0(new ny7(this, m54Var, b), this, 51, i, i2 - hm.L(32.0f), true);
    }

    public final void M0(Runnable runnable, mz7 mz7Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.x1;
        if (m8Var != null && m8Var.isShowing()) {
            this.x1.d(true);
            return;
        }
        if (this.y1 == null) {
            this.z1 = new Rect();
            lz7 lz7Var = new lz7(this, getContext());
            this.y1 = lz7Var;
            lz7Var.setAnimationEnabled(true);
            this.y1.setOnTouchListener(new a7(this, (byte) 12));
            this.y1.setDispatchKeyEventListener(new py7(this));
            this.y1.setShownFromBottom(true);
        }
        lz7 lz7Var2 = this.y1;
        lz7Var2.a0 = z;
        lz7Var2.d();
        runnable.run();
        if (this.x1 == null) {
            m8 m8Var2 = new m8(this.y1, -2, -2);
            this.x1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.x1.setOutsideTouchable(true);
            this.x1.setClippingEnabled(true);
            this.x1.setInputMethodMode(2);
            this.x1.setSoftInputMode(0);
            this.x1.getContentView().setFocusableInTouchMode(true);
            this.x1.setOnDismissListener(new x6(this, (byte) 6));
        }
        this.y1.measure(View.MeasureSpec.makeMeasureSpec(hm.L(10000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(10000.0f), TLObject.FLAG_31));
        this.x1.setFocusable(true);
        int measuredWidth = i2 - (this.y1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.y1.getMeasuredHeight();
        this.x1.showAtLocation(mz7Var, i, measuredWidth, measuredHeight);
        m8.i(this.y1);
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert3).mutate();
        lz7 lz7Var3 = this.y1;
        if (z) {
            lz7Var3.setBackgroundDrawable(new wm0(new xm0(this.U1, lz7Var3, 5, false), measuredWidth, measuredHeight, mutate, hm.N(8.3f)));
        } else {
            lz7Var3.setBackgroundDrawable(mutate);
            this.y1.setBackgroundColor(-14145495);
        }
    }

    public final void N0(boolean z) {
        if (this.S1 != z) {
            if (z || this.P1 != null) {
                this.S1 = z;
                byte b = 0;
                if (!z) {
                    this.Q1 = null;
                    if (this.P1.getReactionsWindow() != null) {
                        this.P1.getReactionsWindow().e();
                    }
                    this.P1.animate().alpha(0.0f).setDuration(150L).setListener(new zy7(this, b)).start();
                    return;
                }
                this.P1.k();
                this.P1.setVisibility(0);
                this.P1.setSelectedReaction(this.Q1.getCurrentReaction());
                this.P1.getParent().bringChildToFront(this.P1);
                this.T1 = true;
                this.C1.invalidate();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R1, z ? 1.0f : 0.0f);
                this.P1.setTransitionProgress(this.R1);
                ofFloat.addUpdateListener(new gy7(this, (byte) 2));
                ofFloat.addListener(new kg4((byte) 17, this, z));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(r53.g);
                ofFloat.start();
            }
        }
    }

    public final void O0(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            qsa qsaVar = this.l1;
            if (qsaVar != null) {
                qsaVar.d();
            }
            qsa qsaVar2 = new qsa(new bm4(z ? 0.0f : 1000.0f));
            this.l1 = qsaVar2;
            rsa rsaVar = new rsa();
            rsaVar.i = z ? 1000.0f : 0.0f;
            rsaVar.b(1250.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            if (z) {
                fy7 fy7Var = this.c1;
                fy7Var.setAlpha(0.0f);
                fy7Var.setVisibility(0);
            }
            this.l1.b(new h20(this, (byte) 9));
            this.l1.a(new jy7(this, z, (byte) 1));
            this.l1.h();
        }
    }

    public final PointF P0(m54 m54Var) {
        float f;
        float f2;
        dq6 dq6Var = this.v0;
        float f3 = dq6Var != null ? 200.0f / dq6Var.c : 200.0f;
        float f4 = 0.2f;
        if (m54Var != null) {
            PointF position = m54Var.getPosition();
            float min = Math.min(m54Var.getHeight(), m54Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = dq6Var != null ? 100.0f / dq6Var.c : 100.0f;
        PointF b0 = b0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                hz7 hz7Var = this.H0;
                if (i2 >= hz7Var.getChildCount()) {
                    break;
                }
                View childAt = hz7Var.getChildAt(i2);
                if (!(childAt instanceof m54) || (childAt instanceof c67)) {
                    f = f4;
                    f2 = f5;
                } else {
                    PointF position2 = ((m54) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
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
            b0 = new PointF(b0.x + f3, b0.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return b0;
    }

    @Override // spa, rpa
    public final int Q() {
        return this.E1.l - this.C1.getBottomPadding2();
    }

    public final void Q0(int i) {
        if (this.O0 == i || this.P0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.O0;
        ViewGroup viewGroup = this.b1;
        ViewGroup viewGroup2 = this.a1;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.P0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.v1;
        j98 e = j98.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = j98.e(i3).c();
        ijb ijbVar = this.q1;
        ijbVar.a = c;
        this.Z1 = i != 2;
        D0(ijbVar, null, false);
        this.Z1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.R0 = duration;
        duration.setInterpolator(r53.f);
        this.R0.addUpdateListener(new nl(this, viewGroup3, viewGroup4, (byte) 3));
        this.R0.addListener(new er1(this, viewGroup3, viewGroup4, i, (byte) 4));
        this.R0.start();
    }

    public final void R0() {
        wy7 wy7Var = this.E1;
        ux7 ux7Var = this.b1;
        if (ux7Var != null) {
            if (wy7Var.c()) {
                ux7Var.a(R.drawable.input_smile);
            } else if (this.k2) {
                ux7Var.a(R.drawable.input_keyboard);
            } else {
                ux7Var.a(R.drawable.msg_add);
            }
        }
        boolean z = wy7Var.c() || this.k2;
        boolean z2 = !z;
        hm.O3(1.0f, this.e1, z2, false);
        hm.O3(1.0f, this.d1, z2, false);
        hm.O3(1.0f, this.g1, z, false);
        hm.O3(1.0f, this.f1, z, false);
    }

    public final void S0() {
        m54 m54Var;
        ObjectAnimator objectAnimator = this.Y1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.E0.getParent();
        if (view == null) {
            return;
        }
        wy7 wy7Var = this.E1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, (((!wy7Var.c() || wy7Var.d) && this.n2 <= 0) || (m54Var = this.z0) == null) ? 0.0f : view.getScaleY() * (-(m54Var.getPosition().y - (view.getMeasuredHeight() * 0.3f))));
        this.Y1 = ofFloat;
        ofFloat.setDuration(350L);
        this.Y1.setInterpolator(r53.h);
        this.Y1.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0() {
        boolean z;
        byte b = 1;
        if (this.z0 instanceof tob) {
            wy7 wy7Var = this.E1;
            if ((wy7Var.c() || this.n2 > 0) && !wy7Var.d) {
                z = true;
                View view = this.N0;
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new g4d(b, this, z)).start();
            }
        }
        z = false;
        View view2 = this.N0;
        view2.animate().cancel();
        view2.setVisibility(0);
        view2.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new g4d(b, this, z)).start();
    }

    @Override // wx7, sx7
    public final void a() {
        H0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new vn7(this, view, (byte) 14)).start();
    }

    @Override // rpa, tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G8));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.j5));
        hashSet.add(Integer.valueOf(brb.r5));
        hashSet.add(Integer.valueOf(brb.zf));
        hashSet.add(Integer.valueOf(brb.Cf));
        hashSet.add(Integer.valueOf(brb.Ff));
        hashSet.add(Integer.valueOf(brb.Jf));
        hashSet.add(Integer.valueOf(brb.Ef));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Di));
        hashSet.add(Integer.valueOf(brb.wi));
        hashSet.add(Integer.valueOf(brb.vi));
        hashSet.add(Integer.valueOf(brb.xi));
        hashSet.add(Integer.valueOf(brb.yi));
        hashSet.add(Integer.valueOf(brb.Bf));
        hashSet.add(Integer.valueOf(brb.Af));
        hashSet.add(Integer.valueOf(brb.a7));
    }

    @Override // sx7
    public final void b() {
        setTextType((this.B0 + 1) % 4);
    }

    public final PointF b0() {
        hz7 hz7Var = this.H0;
        int measuredWidth = hz7Var.getMeasuredWidth();
        int measuredHeight = hz7Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.I1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override // sx7
    public final void c(int i) {
        m54 m54Var = this.z0;
        if (m54Var instanceof tob) {
            F0((tob) m54Var, i);
            j98 e = j98.e(this.v1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0() {
        boolean z = this.M1;
        hz7 hz7Var = this.H0;
        boolean z2 = true;
        if (!z && !this.O1) {
            int i = 0;
            loop0: while (true) {
                if (i >= hz7Var.getChildCount()) {
                    z2 = false;
                    break;
                }
                View childAt = hz7Var.getChildAt(i);
                boolean z3 = childAt instanceof tob;
                int i2 = this.v1;
                if (z3) {
                    CharSequence text = ((tob) childAt).getText();
                    if (text instanceof Spanned) {
                        for (hn hnVar : (hn[]) ((Spanned) text).getSpans(0, text.length(), hn.class)) {
                            TLRPC.Document document = hnVar.document;
                            if (document == null) {
                                document = wm.e(i2, hnVar.getDocumentId());
                            }
                            if (document != null) {
                                wm.g(i2).e(document);
                            }
                            ad4.G(i2);
                            if (zab.u(document, ad4.J(document, null, true, true).getAbsolutePath())) {
                                break loop0;
                            }
                        }
                    } else {
                        continue;
                    }
                    i++;
                } else if (childAt instanceof s6b) {
                    TLRPC.Document sticker = ((s6b) childAt).getSticker();
                    ad4.G(i2);
                    if (zab.u(sticker, ad4.J(sticker, null, true, true).getAbsolutePath())) {
                        break;
                    } else {
                        i++;
                    }
                } else if (childAt instanceof hs9) {
                    break;
                } else {
                    i++;
                }
            }
        }
        for (int i3 = 0; i3 < hz7Var.getChildCount(); i3++) {
            View childAt2 = hz7Var.getChildAt(i3);
            if (childAt2 instanceof m54) {
                ((m54) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView d0(int i, String str) {
        TextView textView = new TextView(getContext());
        asb.X(textView, brb.E8, this.w1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hm.o());
        textView.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dq6 dq6Var;
        if ((view == this.E0 || view == this.F0 || view == this.H0 || view == this.G0) && (dq6Var = this.v0) != null) {
            canvas.save();
            r1 = this.D0 ? 0 : hm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = dq6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * dq6Var.e)) / dq6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * dq6Var.f)) / dq6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - hm.L(48.0f))) - scaleY) / 2.0f) + hm.L(8.0f) + r1 + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final md1 e0() {
        kpa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        md1 md1Var = new md1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new ijb(1.0f, this.q1.c, -1));
        float f = paintingSize.a / 9.0f;
        oy7 oy7Var = new oy7(this, (byte) 2);
        md1Var.y0 = (int) (0.5f * f);
        md1Var.z0 = (int) (f * 2.0f);
        md1Var.A0 = oy7Var;
        final byte b = 1;
        md1Var.B0 = true;
        md1Var.setStickyX(2);
        md1Var.setDelegate(this);
        md1Var.setMaxWidth(this.H1 - hm.L(32.0f));
        md1Var.setTypeface(j98.e(this.v1).j);
        md1Var.setType(3);
        id1 id1Var = this.a2;
        if (id1Var != null) {
            id1Var.b(md1Var);
        } else {
            final dj4 dj4Var = this.c2;
            Objects.requireNonNull(dj4Var);
            md1Var.setPositionProvider(new lh6(dj4Var, (byte) 29));
            final byte b2 = 0;
            md1Var.setOnEditing(new rfc() { // from class: sy7
                @Override // rfc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            dj4Var.j(((Boolean) obj).booleanValue());
                            break;
                        default:
                            dj4Var.K(((Long) obj).longValue());
                            break;
                    }
                }
            });
            md1Var.setOnSeek(new rfc() { // from class: sy7
                @Override // rfc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            dj4Var.j(((Boolean) obj).booleanValue());
                            break;
                        default:
                            dj4Var.K(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.H0.addView(md1Var, dve.c(-2.0f, -2));
        F0(md1Var, 1);
        c0();
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            md1Var.j(1.0f / dq6Var.c);
            md1Var.f(-(dq6Var.k + dq6Var.d));
        }
        return md1Var;
    }

    public final q86 f0(e86 e86Var) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        hz7 hz7Var = this.H0;
        float measuredWidth = hz7Var.getMeasuredWidth() <= 0 ? this.H1 : hz7Var.getMeasuredWidth();
        int L = ((int) measuredWidth) - hm.L(58.0f);
        q86 q86Var = new q86(getContext(), P0, this.v1, e86Var, measuredWidth / 360.0f, L);
        if (P0.x == hz7Var.getMeasuredWidth() / 2.0f) {
            q86Var.setStickyX(2);
        }
        if (P0.y == hz7Var.getMeasuredHeight() / 2.0f) {
            q86Var.setStickyY(2);
        }
        ijb ijbVar = this.q1;
        if (ijbVar != null && (i = ijbVar.a) != -47814) {
            q86Var.setColor(i);
        }
        q86Var.setDelegate(this);
        q86Var.setMaxWidth(L);
        hz7Var.addView(q86Var, dve.c(-2.0f, -2));
        c0();
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            q86Var.j(1.0f / dq6Var.c);
            q86Var.f(-(dq6Var.k + dq6Var.d));
        }
        return q86Var;
    }

    public final sf6 g0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        hz7 hz7Var = this.H0;
        float measuredWidth = hz7Var.getMeasuredWidth() <= 0 ? this.H1 : hz7Var.getMeasuredWidth();
        int L = ((int) measuredWidth) - hm.L(58.0f);
        sf6 sf6Var = new sf6(getContext(), P0, this.v1, messageMedia, mediaArea, measuredWidth / 240.0f, L);
        if (P0.x == hz7Var.getMeasuredWidth() / 2.0f) {
            sf6Var.setStickyX(2);
        }
        if (P0.y == hz7Var.getMeasuredHeight() / 2.0f) {
            sf6Var.setStickyY(2);
        }
        ijb ijbVar = this.q1;
        if (ijbVar != null && (i = ijbVar.a) != -47814) {
            sf6Var.setColor(i);
        }
        sf6Var.setDelegate(this);
        sf6Var.setMaxWidth(L);
        hz7Var.addView(sf6Var, dve.c(-2.0f, -2));
        c0();
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            sf6Var.j(1.0f / dq6Var.c);
            sf6Var.f(-(dq6Var.k + dq6Var.d));
        }
        return sf6Var;
    }

    public int getAdditionalBottom() {
        return hm.L(24.0f);
    }

    public int getAdditionalTop() {
        return hm.L(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.E0.c(true, false);
    }

    public View getBottomLayout() {
        return this.J0;
    }

    public View getCancelView() {
        return this.q0;
    }

    public float getCropRotation() {
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            return dq6Var.d + dq6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.r0;
    }

    public View getEntitiesView() {
        return this.H0;
    }

    public long getLcm() {
        return this.W0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        hn[] hnVarArr;
        hz7 hz7Var = this.H0;
        int childCount = hz7Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = hz7Var.getChildAt(i);
            if (childAt instanceof s6b) {
                TLRPC.Document sticker = ((s6b) childAt).getSticker();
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
            } else if (childAt instanceof tob) {
                CharSequence text = ((tob) childAt).getText();
                if ((text instanceof Spanned) && (hnVarArr = (hn[]) ((Spanned) text).getSpans(0, text.length(), hn.class)) != null) {
                    for (hn hnVar : hnVarArr) {
                        if (hnVar != null) {
                            TLRPC.Document document = hnVar.document;
                            if (document == null) {
                                document = wm.e(this.v1, hnVar.getDocumentId());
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
        return Arrays.asList(this.E0, this.F0, this.H0, this.G0);
    }

    public View getRenderInputView() {
        return this.F0;
    }

    public hd9 getRenderView() {
        return this.E0;
    }

    public m54 getSelectedEntity() {
        return this.z0;
    }

    public View getSelectionEntitiesView() {
        return this.G0;
    }

    public View getTextDimView() {
        return this.N0;
    }

    public View getTopLayout() {
        return this.I0;
    }

    public View getWeightChooserView() {
        return this.T0;
    }

    @Override // oeb
    public final boolean h(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        if (this.z0 != null) {
            C0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.E0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final ec8 h0(String str, boolean z) {
        float f;
        kpa kpaVar;
        this.f2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            fd4.g(e, true);
            f = 1.0f;
        }
        hz7 hz7Var = this.H0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(Math.max(this.H1, hz7Var.getMeasuredWidth()) * 0.5d);
            kpaVar = new kpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.I1, hz7Var.getMeasuredHeight()) * 0.5d);
            kpaVar = new kpa(f * floor2, floor2);
        }
        kpa kpaVar2 = kpaVar;
        Pair N0 = hm.N0(str);
        if ((((Integer) N0.first).intValue() / 90) % 2 == 1) {
            float f2 = kpaVar2.a;
            kpaVar2.a = kpaVar2.b;
            kpaVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) N0.first).intValue();
        ((Integer) N0.second).getClass();
        ec8 ec8Var = new ec8(context, b0, kpaVar2, str, intValue);
        ec8Var.setDelegate(this);
        hz7Var.addView(ec8Var);
        c0();
        return ec8Var;
    }

    @Override // k54
    public final boolean i(m54 m54Var) {
        return C0(m54Var, true);
    }

    public final i69 i0(boolean z) {
        String str;
        kpa kpaVar = new kpa(hm.L(106.0f), hm.L(106.0f));
        PointF b0 = b0();
        hz7 hz7Var = this.H0;
        if (hz7Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < hz7Var.getChildCount(); i++) {
                    View childAt = hz7Var.getChildAt(i);
                    if (nwe.a(b0.x, b0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < hm.L(6.0f)) {
                        break;
                    }
                }
                b0.x = (hz7Var.getMeasuredWidth() * 0.05f) + b0.x;
                b0.y = (hz7Var.getMeasuredHeight() * 0.05f) + b0.y;
                b0.x = Utilities.i(b0.x, hz7Var.getMeasuredWidth(), 0.0f);
                b0.y = Utilities.i(b0.y, hz7Var.getMeasuredHeight(), 0.0f);
            }
        }
        i69 i69Var = new i69(getContext(), b0);
        i69Var.t0 = new zcb(i69Var);
        i69Var.u0 = new zcb(i69Var);
        i69Var.v0 = new f69(i69Var);
        i69Var.w0 = new f69(i69Var);
        mn mnVar = new mn(i69Var);
        i69Var.y0 = mnVar;
        mn mnVar2 = new mn(i69Var);
        i69Var.z0 = mnVar2;
        i69Var.B0 = 1.0f;
        i69Var.s0 = kpaVar;
        mnVar2.e(true, 1.0f);
        mnVar.e(true, 1.0f);
        ArrayList arrayList = iu6.d0(aec.t0).h;
        f69 f69Var = i69Var.v0;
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
        l79 b = l79.b(str);
        i69Var.x0 = b;
        f69Var.e(b);
        i69Var.k();
        i69Var.setDelegate(this);
        hz7Var.addView(i69Var);
        c0();
        if (z) {
            A0(i69Var);
            C0(i69Var, true);
        }
        return i69Var;
    }

    public final hs9 j0(String str, boolean z) {
        this.f2 = true;
        this.h2 = true;
        n0();
        hz7 hz7Var = this.H0;
        int measuredWidth = hz7Var.getMeasuredWidth();
        hz7Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        float floor = (float) Math.floor(0.43f * r1);
        kpa kpaVar = new kpa(floor, floor);
        hs9 hs9Var = new hs9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - hm.L(16.0f), (kpaVar.b / 2.0f) + hm.L(72.0f)), kpaVar, str);
        hs9Var.setDelegate(this);
        hz7Var.addView(hs9Var);
        c0();
        byte b = 0;
        if (z) {
            A0(hs9Var);
            post(new qy7(this, hs9Var, b));
        }
        this.h2 = false;
        return hs9Var;
    }

    public final dz7 k0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            f = -(dq6Var.k + dq6Var.d);
            f2 = 0.75f / dq6Var.c;
        } else {
            f = 0.0f;
        }
        s06 s06Var = new s06(b0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        dz7 dz7Var = new dz7(context, s06Var.a, s06Var.c, s06Var.b, new kpa(floor, floor), document, obj);
        boolean B4 = s67.B4(document);
        ImageReceiver imageReceiver = dz7Var.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        dz7Var.setDelegate(this);
        this.H0.addView(dz7Var);
        c0();
        return dz7Var;
    }

    public final tob l0(boolean z) {
        kpa paintingSize = getPaintingSize();
        PointF P0 = P0(null);
        tob tobVar = new tob(getContext(), P0, (int) (paintingSize.a / 9.0f), "", this.q1, this.B0);
        float f = paintingSize.a / 9.0f;
        oy7 oy7Var = new oy7(this, (byte) 0);
        tobVar.y0 = (int) (0.5f * f);
        tobVar.z0 = (int) (f * 2.0f);
        tobVar.A0 = oy7Var;
        float f2 = P0.x;
        hz7 hz7Var = this.H0;
        if (f2 == hz7Var.getMeasuredWidth() / 2.0f) {
            tobVar.setStickyX(2);
        }
        if (P0.y == hz7Var.getMeasuredHeight() / 2.0f) {
            tobVar.setStickyY(2);
        }
        tobVar.setDelegate(this);
        tobVar.setMaxWidth(this.H1 - hm.L(32.0f));
        int i = this.v1;
        tobVar.setTypeface(j98.e(i).j);
        tobVar.setType(j98.e(i).h);
        hz7Var.addView(tobVar, dve.c(-2.0f, -2));
        c0();
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            tobVar.j(1.0f / dq6Var.c);
            tobVar.f(-(dq6Var.k + dq6Var.d));
        }
        if (z) {
            A0(tobVar);
            tobVar.q();
            C0(tobVar, false);
            tobVar.getFocusedView().requestFocus();
            hm.E3(tobVar.getFocusedView());
            this.A0 = true;
            int i2 = j98.e(i).g;
            ux7 ux7Var = this.b1;
            ux7Var.d(i2, true);
            ux7Var.setOutlineType(j98.e(i).h);
        }
        return tobVar;
    }

    public final d0d m0(a0d a0dVar) {
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        hz7 hz7Var = this.H0;
        float measuredWidth = hz7Var.getMeasuredWidth() <= 0 ? this.H1 : hz7Var.getMeasuredWidth();
        int L = ((int) measuredWidth) - hm.L(58.0f);
        d0d d0dVar = new d0d(getContext(), P0, this.v1, a0dVar, measuredWidth / 240.0f, L);
        if (P0.x == hz7Var.getMeasuredWidth() / 2.0f) {
            d0dVar.setStickyX(2);
        }
        if (P0.y == hz7Var.getMeasuredHeight() / 2.0f) {
            d0dVar.setStickyY(2);
        }
        ijb ijbVar = this.q1;
        if (ijbVar != null && (i = ijbVar.a) != -47814) {
            d0dVar.setColor(i);
        }
        d0dVar.setDelegate(this);
        d0dVar.setMaxWidth(L);
        hz7Var.addView(d0dVar, dve.c(-2.0f, -2));
        c0();
        dq6 dq6Var = this.v0;
        if (dq6Var != null) {
            d0dVar.j(1.0f / dq6Var.c);
            d0dVar.f(-(dq6Var.k + dq6Var.d));
        }
        return d0dVar;
    }

    public final void n0() {
        int i = 0;
        while (true) {
            hz7 hz7Var = this.H0;
            if (i >= hz7Var.getChildCount()) {
                return;
            }
            View childAt = hz7Var.getChildAt(i);
            if (childAt instanceof hs9) {
                byte b = 1;
                if (this.z0 == childAt) {
                    C0(null, true);
                }
                childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(r53.h).withEndAction(new qy7(this, (hs9) childAt, b)).start();
            }
            i++;
        }
    }

    @Override // k54
    public final boolean o() {
        return !(this.z0 instanceof c67);
    }

    public abstract void o0();

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        id1 id1Var = this.a2;
        if (id1Var != null) {
            id1Var.f(null);
            je4 je4Var = id1Var.c;
            if (je4Var != null) {
                je4Var.f = null;
                v31 v31Var = (v31) je4Var.g;
                if (v31Var != null) {
                    v31Var.b();
                    je4Var.g = null;
                }
                id1Var.c = null;
            }
            id1Var.a.j(false);
        }
        this.c2.j(false);
        x69 x69Var = this.P1;
        if (x69Var != null) {
            hm.B2(x69Var);
            this.P1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dd1 dd1Var;
        this.w0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = hm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.s0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.x0.a;
        m54 m54Var = this.z0;
        if (m54Var != null) {
            m54Var.m();
        }
        measureChild(this.J0, i, i2);
        measureChild(this.T0, i, i2);
        measureChild(this.L0, i, i2);
        id1 id1Var = this.a2;
        if (id1Var != null && (dd1Var = id1Var.e) != null) {
            dd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.K0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.n2 - this.C1.getPaddingUnderContainer(), Q()), TLObject.FLAG_30));
        FrameLayout frameLayout = this.I0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), hm.L(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.w0 = false;
        if (hm.L(20.0f) >= 0 && !this.k2 && !this.m2) {
            this.w0 = true;
            t0();
            this.w0 = false;
        }
        if (hm.L(20.0f) >= 0) {
            return;
        }
        t0();
    }

    @Override // k54
    public final boolean p() {
        return !this.A0;
    }

    public final c67 p0() {
        int i = 0;
        while (true) {
            hz7 hz7Var = this.H0;
            if (i >= hz7Var.getChildCount()) {
                return null;
            }
            View childAt = hz7Var.getChildAt(i);
            if (childAt instanceof c67) {
                return (c67) childAt;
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
    public final Bitmap q0(ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, zab zabVar) {
        Bitmap bitmap;
        Bitmap createBitmap;
        int i;
        int i2;
        int i3;
        hz7 hz7Var;
        int i4;
        int i5;
        byte b;
        View view;
        boolean z5;
        boolean z6;
        ImageReceiver imageReceiver;
        Canvas canvas;
        View view2;
        c67 c67Var;
        u57 u57Var;
        boolean z7;
        ImageReceiver imageReceiver2;
        View view3;
        boolean z8;
        TLRPC.Message message;
        dm1 dm1Var;
        uxa uxaVar;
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
        mz7 mz7Var = this;
        gz7 gz7Var = mz7Var.E0;
        int i6 = 0;
        hz7 hz7Var2 = mz7Var.H0;
        byte b2 = 1;
        if (z) {
            createBitmap = gz7Var.c(false, z4);
        } else if (z3) {
            createBitmap = Bitmap.createBitmap(Math.max(1, hz7Var2.getMeasuredWidth()), Math.max(1, hz7Var2.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        } else {
            if (!z2) {
                bitmap = null;
                mz7Var.W0 = BigInteger.ONE;
                i2 = 0;
                for (i = 0; i < hz7Var2.getChildCount(); i++) {
                    if (hz7Var2.getChildAt(i) instanceof m54) {
                        i2++;
                    }
                }
                if (i2 > 0) {
                    int childCount = hz7Var2.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount) {
                        View childAt = hz7Var2.getChildAt(i7);
                        if (childAt instanceof m54) {
                            m54 m54Var = (m54) childAt;
                            m54Var.getPosition();
                            ohc ohcVar = new ohc();
                            if (!(m54Var instanceof md1)) {
                                if (arrayList != null) {
                                    boolean z12 = m54Var instanceof tob;
                                    int i8 = mz7Var.v1;
                                    if (z12) {
                                        ohcVar.a = b2;
                                        tob tobVar = (tob) m54Var;
                                        CharSequence text = tobVar.getText();
                                        if (text instanceof Spanned) {
                                            Spanned spanned2 = (Spanned) text;
                                            hz7Var = hz7Var2;
                                            hn[] hnVarArr = (hn[]) spanned2.getSpans(i6, text.length(), hn.class);
                                            if (hnVarArr != null) {
                                                int i9 = i6;
                                                while (i9 < hnVarArr.length) {
                                                    hn hnVar = hnVarArr[i9];
                                                    hn[] hnVarArr2 = hnVarArr;
                                                    TLRPC.Document document = hnVar.document;
                                                    int i10 = i9;
                                                    if (document == null) {
                                                        document = wm.e(i8, hnVar.getDocumentId());
                                                    }
                                                    if (document != null) {
                                                        wm.g(i8).e(document);
                                                    }
                                                    nhc nhcVar = new nhc();
                                                    int i11 = childCount;
                                                    int i12 = i7;
                                                    nhcVar.document_id = hnVar.getDocumentId();
                                                    nhcVar.document = document;
                                                    nhcVar.offset = spanned2.getSpanStart(hnVar);
                                                    nhcVar.length = spanned2.getSpanEnd(hnVar) - nhcVar.offset;
                                                    ad4.G(i8);
                                                    nhcVar.a = ad4.J(document, null, true, true).getAbsolutePath();
                                                    int i13 = 0;
                                                    while (document != null) {
                                                        ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                                                        if (arrayList2 == null || arrayList2.isEmpty() || new File(nhcVar.a).exists()) {
                                                            break;
                                                        }
                                                        ad4.G(i8);
                                                        spanned = spanned2;
                                                        z11 = true;
                                                        nhcVar.a = ad4.J(document.thumbs.get(i13), null, true, true).getAbsolutePath();
                                                        i13++;
                                                        if (i13 >= document.thumbs.size()) {
                                                            break;
                                                        }
                                                        spanned2 = spanned;
                                                    }
                                                    spanned = spanned2;
                                                    z11 = true;
                                                    boolean K2 = s67.K2(nhcVar.document, z11);
                                                    if (K2 || u0(nhcVar.document)) {
                                                        nhcVar.c = (byte) (nhcVar.c | (K2 ? (byte) 1 : (byte) 4));
                                                    }
                                                    if (s67.B4(nhcVar.document)) {
                                                        nhcVar.c = (byte) (nhcVar.c | 8);
                                                    }
                                                    ohcVar.k.add(nhcVar);
                                                    if (document != null) {
                                                        BigInteger valueOf = BigInteger.valueOf(5000L);
                                                        mz7Var.W0 = mz7Var.W0.multiply(valueOf).divide(mz7Var.W0.gcd(valueOf));
                                                    }
                                                    i9 = i10 + 1;
                                                    hnVarArr = hnVarArr2;
                                                    childCount = i11;
                                                    i7 = i12;
                                                    spanned2 = spanned;
                                                }
                                            }
                                        } else {
                                            hz7Var = hz7Var2;
                                        }
                                        i4 = childCount;
                                        i5 = i7;
                                        ohcVar.j = text.toString();
                                        ohcVar.b = (byte) tobVar.getType();
                                        ohcVar.l = tobVar.getSwatch().a;
                                        ohcVar.m = tobVar.getTextSize();
                                        ohcVar.n = tobVar.getTypeface();
                                        ohcVar.p = tobVar.getAlign();
                                    } else {
                                        hz7Var = hz7Var2;
                                        i4 = childCount;
                                        i5 = i7;
                                        if (m54Var instanceof s6b) {
                                            ohcVar.a = (byte) 0;
                                            s6b s6bVar = (s6b) m54Var;
                                            kpa baseSize = s6bVar.getBaseSize();
                                            ohcVar.f = baseSize.a;
                                            ohcVar.g = baseSize.b;
                                            ohcVar.B = s6bVar.getSticker();
                                            ohcVar.C = s6bVar.getParentObject();
                                            TLRPC.Document sticker = s6bVar.getSticker();
                                            ad4.G(aec.t0);
                                            ohcVar.j = ad4.J(sticker, null, true, true).getAbsolutePath();
                                            if (s67.K2(sticker, true) || u0(sticker)) {
                                                boolean K22 = s67.K2(sticker, true);
                                                ohcVar.b = (byte) (ohcVar.b | (K22 ? (byte) 1 : (byte) 4));
                                                r21 = (K22 || u0(sticker)) ? s6bVar.getDuration() : 5000L;
                                                if (r21 != 0) {
                                                    BigInteger valueOf2 = BigInteger.valueOf(r21);
                                                    mz7Var.W0 = mz7Var.W0.multiply(valueOf2).divide(mz7Var.W0.gcd(valueOf2));
                                                }
                                            }
                                            if (s67.B4(sticker)) {
                                                ohcVar.l = -1;
                                                ohcVar.b = (byte) (ohcVar.b | 8);
                                            }
                                            if (s6bVar.v0) {
                                                ohcVar.b = (byte) (ohcVar.b | 2);
                                            }
                                        } else if (m54Var instanceof ec8) {
                                            ec8 ec8Var = (ec8) m54Var;
                                            ohcVar.a = (byte) 2;
                                            kpa baseSize2 = ec8Var.getBaseSize();
                                            ohcVar.f = baseSize2.a;
                                            ohcVar.g = baseSize2.b;
                                            ohcVar.j = ec8Var.q(i8);
                                            ohcVar.u = ec8Var.J0;
                                            if (ec8Var.v0) {
                                                ohcVar.b = (byte) (ohcVar.b | 2);
                                            }
                                        } else if (m54Var instanceof sf6) {
                                            sf6 sf6Var = (sf6) m54Var;
                                            kf6 kf6Var = sf6Var.s0;
                                            ohcVar.a = (byte) 3;
                                            ohcVar.b = (byte) sf6Var.getType();
                                            ohcVar.f = kf6Var.getWidth();
                                            ohcVar.g = kf6Var.getHeight();
                                            ohcVar.j = kf6Var.getText();
                                            ohcVar.l = sf6Var.t0 ? sf6Var.getColor() : 0;
                                            ohcVar.Q = kf6Var.E;
                                            ohcVar.O = sf6Var.w0;
                                            TL_stories.MediaArea mediaArea2 = sf6Var.x0;
                                            ohcVar.N = mediaArea2;
                                            mediaArea2.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument = kf6Var.getCodeEmojiDocument();
                                            if (codeEmojiDocument != null) {
                                                nhc nhcVar2 = new nhc();
                                                nhcVar2.document_id = codeEmojiDocument.id;
                                                nhcVar2.document = codeEmojiDocument;
                                                ad4.G(i8);
                                                nhcVar2.a = ad4.J(codeEmojiDocument, null, true, true).getAbsolutePath();
                                                boolean K23 = s67.K2(nhcVar2.document, true);
                                                if (K23 || u0(nhcVar2.document)) {
                                                    nhcVar2.c = (byte) (nhcVar2.c | (K23 ? (byte) 1 : (byte) 4));
                                                }
                                                ohcVar.k.add(nhcVar2);
                                            }
                                        } else if (m54Var instanceof d0d) {
                                            d0d d0dVar = (d0d) m54Var;
                                            kf6 kf6Var2 = d0dVar.s0;
                                            ohcVar.a = (byte) 8;
                                            ohcVar.b = (byte) d0dVar.getType();
                                            ohcVar.f = kf6Var2.getWidth();
                                            ohcVar.g = kf6Var2.getHeight();
                                            ohcVar.j = kf6Var2.getText();
                                            ohcVar.l = d0dVar.t0 ? d0dVar.getColor() : 0;
                                            ohcVar.Q = kf6Var2.E;
                                            ohcVar.P = d0dVar.w0;
                                            TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = new TL_stories.TL_mediaAreaWeather();
                                            tL_mediaAreaWeather.emoji = d0dVar.w0.c;
                                            tL_mediaAreaWeather.temperature_c = Math.round(r4.d);
                                            tL_mediaAreaWeather.color = kf6Var2.f.getColor();
                                            ohcVar.N = tL_mediaAreaWeather;
                                            tL_mediaAreaWeather.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                            TLRPC.Document codeEmojiDocument2 = kf6Var2.getCodeEmojiDocument();
                                            if (codeEmojiDocument2 != null) {
                                                nhc nhcVar3 = new nhc();
                                                nhcVar3.document_id = codeEmojiDocument2.id;
                                                nhcVar3.document = codeEmojiDocument2;
                                                ad4.G(i8);
                                                nhcVar3.a = ad4.J(codeEmojiDocument2, null, true, true).getAbsolutePath();
                                                boolean K24 = s67.K2(nhcVar3.document, true);
                                                if (K24 || u0(nhcVar3.document)) {
                                                    nhcVar3.c = (byte) (nhcVar3.c | (K24 ? (byte) 1 : (byte) 4));
                                                }
                                                ohcVar.k.add(nhcVar3);
                                            }
                                            view = childAt;
                                            z7 = false;
                                            z8 = false;
                                            imageReceiver = null;
                                            arrayList.add(ohcVar);
                                            scaleX = view.getScaleX();
                                            float scaleY = view.getScaleY();
                                            float x = view.getX();
                                            float y = view.getY();
                                            ohcVar.q = view.getWidth();
                                            ohcVar.r = view.getHeight();
                                            ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                            ohcVar.g = (view.getHeight() * scaleY) / hz7Var.getMeasuredHeight();
                                            ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x) / hz7Var.getMeasuredWidth();
                                            ohcVar.d = ((((1.0f - scaleY) * view.getHeight()) / 2.0f) + y) / hz7Var.getMeasuredHeight();
                                            ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                            ohcVar.y = ((view.getWidth() / 2.0f) + x) / hz7Var.getMeasuredWidth();
                                            ohcVar.z = ((view.getHeight() / 2.0f) + y) / hz7Var.getMeasuredHeight();
                                            ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                            ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                            ohcVar.v = scaleX;
                                            if (m54Var instanceof c67) {
                                                z9 = z7;
                                                if (m54Var instanceof s6b) {
                                                    float v = ((s6b) m54Var).z0.v();
                                                    float f = (ohcVar.f / 2.0f) + ohcVar.c;
                                                    float f2 = (ohcVar.g / 2.0f) + ohcVar.d;
                                                    float measuredWidth = hz7Var.getMeasuredWidth() / hz7Var.getMeasuredHeight();
                                                    if (v > 1.0f) {
                                                        float f3 = (ohcVar.f * measuredWidth) / v;
                                                        ohcVar.g = f3;
                                                        ohcVar.r = (int) (ohcVar.q / v);
                                                        ohcVar.d = f2 - (f3 / 2.0f);
                                                    } else if (v < 1.0f) {
                                                        float f4 = (ohcVar.g / measuredWidth) * v;
                                                        ohcVar.f = f4;
                                                        ohcVar.q = (int) (ohcVar.r * v);
                                                        ohcVar.c = f - (f4 / 2.0f);
                                                    }
                                                } else {
                                                    TL_stories.MediaArea mediaArea3 = ohcVar.N;
                                                    if (mediaArea3 != null && (((z10 = m54Var instanceof sf6)) || (m54Var instanceof d0d) || (m54Var instanceof q86) || (m54Var instanceof i69))) {
                                                        TL_stories.MediaAreaCoordinates mediaAreaCoordinates2 = mediaArea3.coordinates;
                                                        float f5 = ohcVar.c;
                                                        float f6 = ohcVar.f;
                                                        mediaAreaCoordinates2.x = ((f6 / 2.0f) + f5) * 100.0f;
                                                        mediaAreaCoordinates2.y = ((ohcVar.g / 2.0f) + ohcVar.d) * 100.0f;
                                                        if (z10) {
                                                            kf6 kf6Var3 = ((sf6) m54Var).s0;
                                                            mediaAreaCoordinates2.w = mk9.e((kf6Var3.J << 1) * scaleX, hz7Var.getMeasuredWidth(), f6, 100.0f);
                                                            ohcVar.N.coordinates.h = mk9.e((kf6Var3.K << 1) * scaleY, hz7Var.getMeasuredHeight(), ohcVar.g, 100.0f);
                                                        } else if (m54Var instanceof d0d) {
                                                            kf6 kf6Var4 = ((d0d) m54Var).s0;
                                                            mediaAreaCoordinates2.w = mk9.e((kf6Var4.J << 1) * scaleX, hz7Var.getMeasuredWidth(), f6, 100.0f);
                                                            ohcVar.N.coordinates.h = mk9.e((kf6Var4.K << 1) * scaleY, hz7Var.getMeasuredHeight(), ohcVar.g, 100.0f);
                                                        } else if (m54Var instanceof q86) {
                                                            f86 f86Var = ((q86) m54Var).s0;
                                                            mediaAreaCoordinates2.w = mk9.e((f86Var.f << 1) * scaleX, hz7Var.getMeasuredWidth(), f6, 100.0f);
                                                            ohcVar.N.coordinates.h = mk9.e((f86Var.h << 1) * scaleY, hz7Var.getMeasuredHeight(), ohcVar.g, 100.0f);
                                                        } else if (m54Var instanceof i69) {
                                                            i69 i69Var = (i69) m54Var;
                                                            float padding = ((i69Var.getPadding() << 1) * scaleX) / hz7Var.getMeasuredWidth();
                                                            float padding2 = ((i69Var.getPadding() << 1) * scaleX) / hz7Var.getMeasuredHeight();
                                                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates3 = ohcVar.N.coordinates;
                                                            mediaAreaCoordinates3.w = (ohcVar.f - padding) * 100.0f;
                                                            mediaAreaCoordinates3.h = (ohcVar.g - padding2) * 100.0f;
                                                        }
                                                        ohcVar.N.coordinates.rotation = ((-ohcVar.e) / 3.141592653589793d) * 180.0d;
                                                        if (z10) {
                                                            radius = ((sf6) m54Var).s0.getRadius();
                                                        } else if (m54Var instanceof d0d) {
                                                            radius = ((d0d) m54Var).s0.getRadius();
                                                        } else if (m54Var instanceof q86) {
                                                            radius = ((q86) m54Var).s0.getRadius();
                                                        }
                                                        d = radius;
                                                    }
                                                }
                                                d = -1.0d;
                                            } else {
                                                c67 c67Var2 = (c67) m54Var;
                                                v57 v57Var = c67Var2.t0;
                                                u57 u57Var2 = c67Var2.s0;
                                                RectF rectF = hm.P;
                                                z9 = z7;
                                                double r = c67Var2.r(rectF);
                                                rectF.offset(u57Var2.getX(), u57Var2.getY());
                                                rectF.offset(v57Var.getX(), v57Var.getY());
                                                ohcVar.N.coordinates.x = (((rectF.centerX() * scaleX) + mk9.x(view.getWidth(), 2.0f, scaleX, (view.getWidth() / 2.0f) + x)) / hz7Var.getMeasuredWidth()) * 100.0f;
                                                ohcVar.N.coordinates.y = (((rectF.centerY() * scaleY) + mk9.x(view.getHeight(), 2.0f, scaleY, (view.getHeight() / 2.0f) + y)) / hz7Var.getMeasuredHeight()) * 100.0f;
                                                ohcVar.N.coordinates.w = ((rectF.width() * scaleX) / hz7Var.getMeasuredWidth()) * 100.0f;
                                                ohcVar.N.coordinates.h = ((rectF.height() * scaleY) / hz7Var.getMeasuredHeight()) * 100.0f;
                                                ohcVar.N.coordinates.rotation = ((-ohcVar.e) / 3.141592653589793d) * 180.0d;
                                                d = r;
                                            }
                                            mediaArea = ohcVar.N;
                                            if (mediaArea != null && (mediaAreaCoordinates = mediaArea.coordinates) != null && d > 0.0d) {
                                                mediaAreaCoordinates.flags |= 1;
                                                mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                            }
                                            z5 = z8;
                                            z6 = z9;
                                        } else {
                                            if (m54Var instanceof q86) {
                                                q86 q86Var = (q86) m54Var;
                                                f86 f86Var2 = q86Var.s0;
                                                ohcVar.a = (byte) 7;
                                                if (f86Var2.e()) {
                                                    ohcVar.b = (byte) f86Var2.getPreviewType();
                                                } else {
                                                    ohcVar.b = (byte) q86Var.getType();
                                                }
                                                ohcVar.f = f86Var2.getWidth();
                                                ohcVar.g = f86Var2.getHeight();
                                                ohcVar.l = q86Var.v0 ? q86Var.getColor() : 0;
                                                ohcVar.Q = f86Var2.e;
                                                ohcVar.a0 = q86Var.w0;
                                                boolean z13 = f86Var2.S;
                                                if (z13) {
                                                    ImageReceiver imageReceiver5 = f86Var2.U;
                                                    if (z13 && imageReceiver5.C() && imageReceiver5.n() != null) {
                                                        dp5.z().K(new BitmapDrawable(imageReceiver5.n()), imageReceiver5.R, false);
                                                    }
                                                    e86 e86Var = ohcVar.a0;
                                                    e86Var.a |= 4;
                                                    e86Var.i = f86Var2.getPhotoSide();
                                                }
                                                TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = new TL_stories.TL_mediaAreaUrl();
                                                ohcVar.N = tL_mediaAreaUrl;
                                                e86 e86Var2 = q86Var.w0;
                                                if (e86Var2 != null) {
                                                    TLRPC.WebPage webPage = e86Var2.d;
                                                    tL_mediaAreaUrl.url = (webPage == null || TextUtils.isEmpty(webPage.url)) ? q86Var.w0.c : q86Var.w0.d.url;
                                                    ohcVar.N.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                }
                                            } else {
                                                if (m54Var instanceof i69) {
                                                    i69 i69Var2 = (i69) m54Var;
                                                    ohcVar.a = (byte) 4;
                                                    TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = new TL_stories.TL_mediaAreaSuggestedReaction();
                                                    ohcVar.N = tL_mediaAreaSuggestedReaction;
                                                    l79 currentReaction = i69Var2.getCurrentReaction();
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
                                                    ohcVar.N.dark = i69Var2.t0.a == 1;
                                                    TL_stories.MediaArea mediaArea4 = ohcVar.N;
                                                    mediaArea4.flipped = i69Var2.A0;
                                                    mediaArea4.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                } else if (m54Var instanceof hs9) {
                                                    hs9 hs9Var = (hs9) m54Var;
                                                    kpa baseSize3 = hs9Var.getBaseSize();
                                                    ohcVar.f = baseSize3.a;
                                                    ohcVar.g = baseSize3.b;
                                                    ohcVar.a = (byte) 5;
                                                    if (zabVar != null) {
                                                        ohcVar.j = zabVar.o0.getAbsolutePath();
                                                        ohcVar.R = zabVar.r0;
                                                        long j = zabVar.q0;
                                                        ohcVar.U = j;
                                                        float f7 = j;
                                                        ohcVar.S = (long) (zabVar.s0 * f7);
                                                        ohcVar.T = (long) (zabVar.t0 * f7);
                                                    }
                                                    ohcVar.b = (byte) 4;
                                                    if (hs9Var.t0) {
                                                        ohcVar.b = (byte) 6;
                                                    }
                                                } else if (m54Var instanceof c67) {
                                                    c67 c67Var3 = (c67) m54Var;
                                                    u57 u57Var3 = c67Var3.s0;
                                                    ArrayList arrayList3 = c67Var3.u0;
                                                    v57 v57Var2 = c67Var3.t0;
                                                    ohcVar.a = (byte) 6;
                                                    int width = c67Var3.getWidth();
                                                    ohcVar.q = width;
                                                    ohcVar.f = width;
                                                    int height = c67Var3.getHeight();
                                                    ohcVar.r = height;
                                                    ohcVar.g = height;
                                                    s67 s67Var = arrayList3.size() > 0 ? (s67) arrayList3.get(0) : null;
                                                    if (s67Var != null && (message = s67Var.k) != null) {
                                                        TLRPC.MessageAction messageAction = message.action;
                                                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                                                            TL_stories.TL_mediaAreaStarGift tL_mediaAreaStarGift = new TL_stories.TL_mediaAreaStarGift();
                                                            ohcVar.N = tL_mediaAreaStarGift;
                                                            tL_mediaAreaStarGift.slug = starGift.slug;
                                                            tL_mediaAreaStarGift.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= v57Var2.getChildCount()) {
                                                                    dm1Var = null;
                                                                    break;
                                                                }
                                                                View childAt2 = v57Var2.getChildAt(i14);
                                                                if (childAt2 instanceof dm1) {
                                                                    dm1Var = (dm1) childAt2;
                                                                    break;
                                                                }
                                                                i14++;
                                                            }
                                                            if (dm1Var == null || (uxaVar = dm1Var.I0) == null || (imageReceiver3 = uxaVar.d) == null) {
                                                                c67Var = c67Var3;
                                                                u57Var = u57Var3;
                                                                view = childAt;
                                                                imageReceiver = null;
                                                                if (z3) {
                                                                    if (zabVar != null) {
                                                                        Matrix matrix = zabVar.n0;
                                                                        if (zabVar.K) {
                                                                            matrix.reset();
                                                                            if (v57Var2.getChildCount() == 1) {
                                                                                view3 = v57Var2.getChildAt(0);
                                                                                imageReceiver2 = view3 instanceof bd2 ? ((bd2) view3).getPhotoImage() : null;
                                                                            } else {
                                                                                imageReceiver2 = null;
                                                                                view3 = null;
                                                                            }
                                                                            if (imageReceiver2 != null) {
                                                                                float max = Math.max(imageReceiver2.N0 / Math.max(1, zabVar.k0), imageReceiver2.O0 / Math.max(1, zabVar.l0));
                                                                                matrix.postScale(max, max);
                                                                                matrix.postTranslate(imageReceiver2.r() - ((zabVar.k0 * max) / 2.0f), imageReceiver2.s() - ((zabVar.l0 * max) / 2.0f));
                                                                                matrix.postTranslate(u57Var.getX(), u57Var.getY());
                                                                                matrix.postTranslate(v57Var2.getX(), v57Var2.getY());
                                                                                matrix.postTranslate(view3.getX(), view3.getY());
                                                                                matrix.postScale(c67Var.getScaleX(), c67Var.getScaleY(), c67Var.getPivotX(), c67Var.getPivotY());
                                                                                matrix.postRotate(c67Var.getRotation(), c67Var.getPivotX(), c67Var.getPivotY());
                                                                                matrix.postTranslate(c67Var.getX(), c67Var.getY());
                                                                                matrix.postScale(1.0f / hz7Var.getWidth(), 1.0f / hz7Var.getHeight());
                                                                                matrix.postScale(zabVar.i0, zabVar.j0);
                                                                            }
                                                                        }
                                                                    }
                                                                    z7 = false;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                z8 = true;
                                                                arrayList.add(ohcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY2 = view.getScaleY();
                                                                float x2 = view.getX();
                                                                float y2 = view.getY();
                                                                ohcVar.q = view.getWidth();
                                                                ohcVar.r = view.getHeight();
                                                                ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                                                ohcVar.g = (view.getHeight() * scaleY2) / hz7Var.getMeasuredHeight();
                                                                ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2) / hz7Var.getMeasuredWidth();
                                                                ohcVar.d = ((((1.0f - scaleY2) * view.getHeight()) / 2.0f) + y2) / hz7Var.getMeasuredHeight();
                                                                ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                ohcVar.y = ((view.getWidth() / 2.0f) + x2) / hz7Var.getMeasuredWidth();
                                                                ohcVar.z = ((view.getHeight() / 2.0f) + y2) / hz7Var.getMeasuredHeight();
                                                                ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                                                ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                                                ohcVar.v = scaleX;
                                                                if (m54Var instanceof c67) {
                                                                }
                                                                mediaArea = ohcVar.N;
                                                                if (mediaArea != null) {
                                                                    mediaAreaCoordinates.flags |= 1;
                                                                    mediaAreaCoordinates.radius = ((scaleX * d) / view.getWidth()) * 100.0d;
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            } else {
                                                                imageReceiver3.v0(false, false);
                                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) e0b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
                                                                if (stargiftattributemodel != null) {
                                                                    float L = hm.L(110.0f);
                                                                    float r2 = imageReceiver3.r() + dm1Var.getX() + v57Var2.getX() + dm1Var.G0;
                                                                    float s = imageReceiver3.s() + dm1Var.getY() + v57Var2.getY() + dm1Var.H0;
                                                                    ohc ohcVar2 = new ohc();
                                                                    imageReceiver4 = imageReceiver3;
                                                                    ohcVar2.a = (byte) 0;
                                                                    ohcVar2.f = L;
                                                                    ohcVar2.g = L;
                                                                    TLRPC.Document document2 = stargiftattributemodel.document;
                                                                    ohcVar2.B = document2;
                                                                    ohcVar2.C = starGift;
                                                                    ad4.G(aec.t0);
                                                                    ohcVar2.j = ad4.K(document2, true).getAbsolutePath();
                                                                    if (s67.K2(document2, true) || u0(document2)) {
                                                                        boolean K25 = s67.K2(document2, true);
                                                                        ohcVar2.b = (byte) (ohcVar2.b | (K25 ? (byte) 1 : (byte) 4));
                                                                        q49 y3 = imageReceiver4.y();
                                                                        if (y3 != null && (K25 || u0(document2))) {
                                                                            r21 = y3.m();
                                                                        }
                                                                        if (r21 != 0) {
                                                                            BigInteger valueOf3 = BigInteger.valueOf(r21);
                                                                            mz7Var.W0 = mz7Var.W0.multiply(valueOf3).divide(mz7Var.W0.gcd(valueOf3));
                                                                        }
                                                                    }
                                                                    float scaleX2 = childAt.getScaleX();
                                                                    float scaleY3 = childAt.getScaleY();
                                                                    float x3 = childAt.getX();
                                                                    float y4 = childAt.getY();
                                                                    int i15 = (int) L;
                                                                    ohcVar2.q = i15;
                                                                    ohcVar2.r = i15;
                                                                    ohcVar2.f = (L * scaleX2) / hz7Var.getMeasuredWidth();
                                                                    ohcVar2.g = (L * scaleY3) / hz7Var.getMeasuredHeight();
                                                                    ohcVar2.c = (childAt.getWidth() / 2.0f) + x3;
                                                                    ohcVar2.d = (childAt.getHeight() / 2.0f) + y4;
                                                                    float x4 = mk9.x(childAt.getWidth(), 2.0f, scaleX2, r2 * scaleX2);
                                                                    c67Var = c67Var3;
                                                                    u57Var = u57Var3;
                                                                    view = childAt;
                                                                    double d2 = x4;
                                                                    double rotation = (float) ((childAt.getRotation() / 180.0f) * 3.141592653589793d);
                                                                    double x5 = mk9.x(childAt.getHeight(), 2.0f, scaleY3, s * scaleY3);
                                                                    ohcVar2.c = (float) (((Math.cos(rotation) * d2) - (Math.sin(rotation) * x5)) + ohcVar2.c);
                                                                    float cos = (float) ((Math.cos(rotation) * x5) + (Math.sin(rotation) * d2) + ohcVar2.d);
                                                                    float f8 = (-L) / 2.0f;
                                                                    float f9 = (f8 * scaleX2) + ohcVar2.c;
                                                                    ohcVar2.c = f9;
                                                                    ohcVar2.d = (f8 * scaleY3) + cos;
                                                                    ohcVar2.c = f9 / hz7Var.getMeasuredWidth();
                                                                    ohcVar2.d /= hz7Var.getMeasuredHeight();
                                                                    ohcVar2.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                    ohcVar2.v = scaleX2;
                                                                    arrayList.add(ohcVar2);
                                                                } else {
                                                                    imageReceiver4 = imageReceiver3;
                                                                    c67Var = c67Var3;
                                                                    u57Var = u57Var3;
                                                                    view = childAt;
                                                                }
                                                                imageReceiver = imageReceiver4;
                                                                if (z3) {
                                                                }
                                                                z8 = true;
                                                                arrayList.add(ohcVar);
                                                                scaleX = view.getScaleX();
                                                                float scaleY22 = view.getScaleY();
                                                                float x22 = view.getX();
                                                                float y22 = view.getY();
                                                                ohcVar.q = view.getWidth();
                                                                ohcVar.r = view.getHeight();
                                                                ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                                                ohcVar.g = (view.getHeight() * scaleY22) / hz7Var.getMeasuredHeight();
                                                                ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22) / hz7Var.getMeasuredWidth();
                                                                ohcVar.d = ((((1.0f - scaleY22) * view.getHeight()) / 2.0f) + y22) / hz7Var.getMeasuredHeight();
                                                                ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                                ohcVar.y = ((view.getWidth() / 2.0f) + x22) / hz7Var.getMeasuredWidth();
                                                                ohcVar.z = ((view.getHeight() / 2.0f) + y22) / hz7Var.getMeasuredHeight();
                                                                ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                                                ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                                                ohcVar.v = scaleX;
                                                                if (m54Var instanceof c67) {
                                                                }
                                                                mediaArea = ohcVar.N;
                                                                if (mediaArea != null) {
                                                                }
                                                                z5 = z8;
                                                                z6 = z9;
                                                            }
                                                        }
                                                    }
                                                    c67Var = c67Var3;
                                                    u57Var = u57Var3;
                                                    view = childAt;
                                                    if (s67Var != null) {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        ohcVar.N = tL_inputMediaAreaChannelPost;
                                                        tL_inputMediaAreaChannelPost.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                        ((TL_stories.TL_inputMediaAreaChannelPost) ohcVar.N).channel = ye7.t1(i8).i1(-zab.p(s67Var));
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost2 = (TL_stories.TL_inputMediaAreaChannelPost) ohcVar.N;
                                                        Boolean C = zab.C(s67Var);
                                                        tL_inputMediaAreaChannelPost2.msg_id = C == null ? 0 : C.booleanValue() ? s67Var.k.fwd_from.channel_post : s67Var.e1();
                                                    } else {
                                                        TL_stories.TL_inputMediaAreaChannelPost tL_inputMediaAreaChannelPost3 = new TL_stories.TL_inputMediaAreaChannelPost();
                                                        ohcVar.N = tL_inputMediaAreaChannelPost3;
                                                        tL_inputMediaAreaChannelPost3.coordinates = new TL_stories.TL_mediaAreaCoordinates();
                                                    }
                                                    imageReceiver = null;
                                                    if (z3) {
                                                    }
                                                    z8 = true;
                                                    arrayList.add(ohcVar);
                                                    scaleX = view.getScaleX();
                                                    float scaleY222 = view.getScaleY();
                                                    float x222 = view.getX();
                                                    float y222 = view.getY();
                                                    ohcVar.q = view.getWidth();
                                                    ohcVar.r = view.getHeight();
                                                    ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                                    ohcVar.g = (view.getHeight() * scaleY222) / hz7Var.getMeasuredHeight();
                                                    ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x222) / hz7Var.getMeasuredWidth();
                                                    ohcVar.d = ((((1.0f - scaleY222) * view.getHeight()) / 2.0f) + y222) / hz7Var.getMeasuredHeight();
                                                    ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                    ohcVar.y = ((view.getWidth() / 2.0f) + x222) / hz7Var.getMeasuredWidth();
                                                    ohcVar.z = ((view.getHeight() / 2.0f) + y222) / hz7Var.getMeasuredHeight();
                                                    ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                                    ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                                    ohcVar.v = scaleX;
                                                    if (m54Var instanceof c67) {
                                                    }
                                                    mediaArea = ohcVar.N;
                                                    if (mediaArea != null) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                }
                                                view = childAt;
                                                z7 = true;
                                                z8 = true;
                                                imageReceiver = null;
                                                arrayList.add(ohcVar);
                                                scaleX = view.getScaleX();
                                                float scaleY2222 = view.getScaleY();
                                                float x2222 = view.getX();
                                                float y2222 = view.getY();
                                                ohcVar.q = view.getWidth();
                                                ohcVar.r = view.getHeight();
                                                ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                                ohcVar.g = (view.getHeight() * scaleY2222) / hz7Var.getMeasuredHeight();
                                                ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x2222) / hz7Var.getMeasuredWidth();
                                                ohcVar.d = ((((1.0f - scaleY2222) * view.getHeight()) / 2.0f) + y2222) / hz7Var.getMeasuredHeight();
                                                ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                                ohcVar.y = ((view.getWidth() / 2.0f) + x2222) / hz7Var.getMeasuredWidth();
                                                ohcVar.z = ((view.getHeight() / 2.0f) + y2222) / hz7Var.getMeasuredHeight();
                                                ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                                ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                                ohcVar.v = scaleX;
                                                if (m54Var instanceof c67) {
                                                }
                                                mediaArea = ohcVar.N;
                                                if (mediaArea != null) {
                                                }
                                                z5 = z8;
                                                z6 = z9;
                                            }
                                            b = 1;
                                            i3 = 0;
                                            i7 = i5 + 1;
                                            mz7Var = this;
                                            b2 = b;
                                            i6 = i3;
                                            hz7Var2 = hz7Var;
                                            childCount = i4;
                                        }
                                    }
                                    view = childAt;
                                    z7 = false;
                                    z8 = true;
                                    imageReceiver = null;
                                    arrayList.add(ohcVar);
                                    scaleX = view.getScaleX();
                                    float scaleY22222 = view.getScaleY();
                                    float x22222 = view.getX();
                                    float y22222 = view.getY();
                                    ohcVar.q = view.getWidth();
                                    ohcVar.r = view.getHeight();
                                    ohcVar.f = (view.getWidth() * scaleX) / hz7Var.getMeasuredWidth();
                                    ohcVar.g = (view.getHeight() * scaleY22222) / hz7Var.getMeasuredHeight();
                                    ohcVar.c = ((((1.0f - scaleX) * view.getWidth()) / 2.0f) + x22222) / hz7Var.getMeasuredWidth();
                                    ohcVar.d = ((((1.0f - scaleY22222) * view.getHeight()) / 2.0f) + y22222) / hz7Var.getMeasuredHeight();
                                    ohcVar.e = (float) ((-view.getRotation()) * 0.017453292519943295d);
                                    ohcVar.y = ((view.getWidth() / 2.0f) + x22222) / hz7Var.getMeasuredWidth();
                                    ohcVar.z = ((view.getHeight() / 2.0f) + y22222) / hz7Var.getMeasuredHeight();
                                    ohcVar.w = ohcVar.q / hz7Var.getMeasuredWidth();
                                    ohcVar.x = ohcVar.r / hz7Var.getMeasuredHeight();
                                    ohcVar.v = scaleX;
                                    if (m54Var instanceof c67) {
                                    }
                                    mediaArea = ohcVar.N;
                                    if (mediaArea != null) {
                                    }
                                    z5 = z8;
                                    z6 = z9;
                                } else {
                                    hz7Var = hz7Var2;
                                    i4 = childCount;
                                    i5 = i7;
                                    view = childAt;
                                    z5 = true;
                                    z6 = false;
                                    imageReceiver = null;
                                }
                                if (z5 && ((z2 || (z3 && ohcVar.a == 6)) && bitmap != null)) {
                                    Canvas canvas2 = new Canvas(bitmap);
                                    float width2 = bitmap.getWidth() / hz7Var.getMeasuredWidth();
                                    int i16 = 0;
                                    while (i16 < 2) {
                                        Canvas canvas3 = i16 == 0 ? canvas2 : null;
                                        if (canvas3 == null || (i16 == 0 && z6)) {
                                            canvas = canvas2;
                                            view2 = view;
                                        } else {
                                            canvas3.save();
                                            canvas3.scale(width2, width2);
                                            canvas3.translate(ohcVar.c * hz7Var.getMeasuredWidth(), ohcVar.d * hz7Var.getMeasuredHeight());
                                            canvas3.scale(view.getScaleX(), view.getScaleY());
                                            canvas3.rotate(view.getRotation(), ((ohcVar.f / 2.0f) / view.getScaleX()) * hz7Var.getMeasuredWidth(), ((ohcVar.g / 2.0f) / view.getScaleY()) * hz7Var.getMeasuredHeight());
                                            view2 = view;
                                            if (!(view2 instanceof tob) || view2.getHeight() <= 0 || view2.getWidth() <= 0) {
                                                canvas = canvas2;
                                                if (view2 instanceof c67) {
                                                    c67 c67Var4 = (c67) view2;
                                                    v57 v57Var3 = c67Var4.t0;
                                                    boolean z14 = true;
                                                    c67Var4.w0 = true;
                                                    int i17 = 0;
                                                    while (i17 < v57Var3.getChildCount()) {
                                                        View childAt3 = v57Var3.getChildAt(i17);
                                                        if (childAt3 instanceof bd2) {
                                                            ((bd2) childAt3).Uc = z14;
                                                        }
                                                        i17++;
                                                        z14 = true;
                                                    }
                                                    view2.draw(canvas3);
                                                    boolean z15 = false;
                                                    c67Var4.w0 = false;
                                                    int i18 = 0;
                                                    while (i18 < v57Var3.getChildCount()) {
                                                        View childAt4 = v57Var3.getChildAt(i18);
                                                        if (childAt4 instanceof bd2) {
                                                            ((bd2) childAt4).Uc = z15;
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
                                                Bitmap a = nd1.a(scaleX3, scaleY4);
                                                Canvas canvas4 = new Canvas(a);
                                                canvas = canvas2;
                                                canvas4.scale(view2.getScaleX(), view2.getScaleY());
                                                view2.draw(canvas4);
                                                canvas3.scale(1.0f / view2.getScaleX(), 1.0f / view2.getScaleY());
                                                canvas3.drawBitmap(a, (Rect) null, new Rect(0, 0, scaleX3, scaleY4), new Paint(3));
                                                try {
                                                    canvas4.setBitmap(null);
                                                } catch (Exception e) {
                                                    fd4.f(e);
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
                                        mz7Var = this;
                                        b2 = b;
                                        i6 = i3;
                                        hz7Var2 = hz7Var;
                                        childCount = i4;
                                    }
                                }
                                b = 1;
                                i3 = 0;
                                i7 = i5 + 1;
                                mz7Var = this;
                                b2 = b;
                                i6 = i3;
                                hz7Var2 = hz7Var;
                                childCount = i4;
                            } else if (arrayList != null) {
                                ((md1) m54Var).y(hz7Var2.getMeasuredWidth(), hz7Var2.getMeasuredHeight(), arrayList);
                            }
                        }
                        i3 = i6;
                        hz7Var = hz7Var2;
                        i4 = childCount;
                        i5 = i7;
                        b = b2;
                        i7 = i5 + 1;
                        mz7Var = this;
                        b2 = b;
                        i6 = i3;
                        hz7Var2 = hz7Var;
                        childCount = i4;
                    }
                }
                return bitmap;
            }
            Bitmap c = gz7Var.c(false, false);
            createBitmap = c != null ? Bitmap.createBitmap(c.getWidth(), c.getHeight(), Bitmap.Config.ARGB_8888) : null;
        }
        bitmap = createBitmap;
        mz7Var.W0 = BigInteger.ONE;
        i2 = 0;
        while (i < hz7Var2.getChildCount()) {
        }
        if (i2 > 0) {
        }
        return bitmap;
    }

    public final boolean r0() {
        return this.t0.a() || this.f2;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }

    @Override // wx7
    public final void s(v11 v11Var) {
        boolean z = v11Var instanceof p11;
        pz7 pz7Var = this.T0;
        if (z || (v11Var instanceof r11)) {
            pz7Var.b(0.4f, 1.75f);
        } else {
            pz7Var.b(0.05f, 1.0f);
        }
        pz7Var.setDrawCenter(!(v11Var instanceof u11));
        gz7 gz7Var = this.E0;
        if (gz7Var.getCurrentBrush() instanceof u11) {
            this.S0 = true;
        }
        gz7Var.setBrush(v11Var);
        ijb ijbVar = this.q1;
        int i = ijbVar.a;
        ijbVar.a = j98.e(this.v1).c();
        ijbVar.c = this.U0.get();
        D0(ijbVar, Integer.valueOf(i), false);
        this.F0.invalidate();
    }

    public final void s0(boolean z) {
        byte b = 0;
        if (this.k2) {
            I0(0);
        }
        if (z) {
            t34 t34Var = this.j2;
            if (t34Var == null || t34Var.getVisibility() != 0) {
                t0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.j2.getMeasuredHeight());
            ofFloat.addUpdateListener(new gy7(this, b));
            this.m2 = true;
            ofFloat.addListener(new zy7(this, (byte) 2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    public void setBlurManager(tm0 tm0Var) {
        this.U1 = tm0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.g2 != z) {
            this.g2 = z;
            if (z) {
                C0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            hz7 hz7Var = this.H0;
            if (i >= hz7Var.getChildCount()) {
                return;
            }
            View childAt = hz7Var.getChildAt(i);
            if (childAt instanceof s6b) {
                ImageReceiver imageReceiver = ((s6b) childAt).z0;
                q49 y = imageReceiver.y();
                imageReceiver.m();
                if (y != null) {
                    y.I(Math.round(((j % y.m()) / y.m()) * y.e[0]), true, false);
                }
            }
            i++;
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.O1) {
            this.O1 = z;
            c0();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.B1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.A1 = runnable;
    }

    @Override // sx7
    public final void t() {
        if (!this.l2 && !this.k2) {
            this.f2 = true;
            l0(true);
            return;
        }
        if (this.k2) {
            m54 m54Var = this.z0;
            if (m54Var instanceof tob) {
                this.E1.e = true;
                hm.E3(((tob) m54Var).getEditText());
            }
        }
        I0(!this.k2 ? 1 : 0);
    }

    public final void t0() {
        t34 t34Var;
        if (!this.k2 && (t34Var = this.j2) != null && t34Var.getVisibility() != 8) {
            this.j2.setVisibility(8);
        }
        int i = this.n2;
        this.n2 = 0;
        if (i != 0) {
            this.E1.a();
        }
    }

    @Override // k54
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.E0.getParent();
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

    @Override // rpa, tqb
    public final void updateColors() {
        this.u1.setColor(-15132391);
    }

    @Override // k54
    public final int[] v(m54 m54Var) {
        int i = (int) m54Var.getPosition().x;
        int[] iArr = this.i2;
        iArr[0] = i;
        iArr[1] = (int) m54Var.getPosition().y;
        return iArr;
    }

    public final void v0(j98 j98Var, Integer num) {
        j98Var.h(num.intValue(), true);
        j98Var.g();
        setNewColor(num.intValue());
        this.m1.setSelectedColorIndex(j98Var.d());
        this.J1 = null;
    }

    @Override // wx7
    public final j98 w() {
        return j98.e(this.v1);
    }

    public final /* synthetic */ void w0(Integer num) {
        setNewColor(num.intValue());
        H0(false);
    }

    public final boolean x0() {
        if (this.S1) {
            if (this.P1.getReactionsWindow() == null || this.P1.getReactionsWindow().r) {
                N0(false);
                return true;
            }
            this.P1.b();
            return true;
        }
        if (this.r1) {
            H0(false);
            return true;
        }
        if (this.k2) {
            s0(true);
            return true;
        }
        if (!this.A0) {
            return false;
        }
        if (!this.C0) {
            C0(null, true);
            return true;
        }
        this.C0 = false;
        this.E1.b(true);
        return false;
    }

    public abstract void y0(boolean z);

    @Override // wx7
    public final void z() {
        M0(new oy7(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0() {
        int i = this.O0;
        Q0(1);
        postDelayed(new qi6((Object) this, (byte) 13), 350L);
        az7 az7Var = new az7(this, getContext(), this.w1, i);
        this.e2 = az7Var;
        reb rebVar = this.C1;
        Objects.requireNonNull(rebVar);
        az7Var.w1 = new iv4((Object) rebVar, (byte) 26);
        boolean[] zArr = {true};
        az7Var.setOnDismissListener(new c06(this, zArr, i, (byte) 1));
        az7Var.y1 = new py7(this);
        az7Var.K0(new r(this, zArr, az7Var, (byte) 2));
        az7Var.show();
        y0(true);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
