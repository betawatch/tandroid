// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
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
import java.nio.ByteBuffer;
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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class i36 extends lua implements b28, l64, x18, jua, ut7 {
    public avb A0;
    public w26 A1;
    public final FrameLayout B0;
    public final pm4 B1;
    public final e36 C0;
    public boolean C1;
    public final ld D0;
    public final zm D1;
    public final FrameLayout E0;
    public final Paint E1;
    public h7 F0;
    public final Paint F1;
    public int G0;
    public lm0 G1;
    public int H0;
    public final float[] H1;
    public float I0;
    public final int[] I1;
    public ValueAnimator J0;
    public w44 J1;
    public boolean K0;
    public boolean K1;
    public final t38 L0;
    public boolean L1;
    public final ad3 M0;
    public boolean M1;
    public ArrayList N0;
    public int N1;
    public final int O0;
    public int O1;
    public BigInteger P0;
    public int P1;
    public TextView Q0;
    public int Q1;
    public TextView R0;
    public boolean R1;
    public TextView S0;
    public final c28 T0;
    public final z18 U0;
    public final k28 V0;
    public final ImageView W0;
    public final LinearLayout X0;
    public final TextView Y0;
    public final TextView Z0;
    public final p18 a0;
    public final TextView a1;
    public final u18 b0;
    public final Paint b1;
    public float c0;
    public final Paint c1;
    public final Bitmap d0;
    public float d1;
    public final Bitmap e0;
    public boolean e1;
    public final xgc f0;
    public jxa f1;
    public final br3 g0;
    public final d36 g1;
    public final us6 h0;
    public final Paint h1;
    public float i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final znb k1;
    public float l0;
    public boolean l1;
    public float m0;
    public jxa m1;
    public float n0;
    public float n1;
    public float o0;
    public final Paint o1;
    public boolean p0;
    public final int p1;
    public float q0;
    public final j26 q1;
    public fua r0;
    public o8 r1;
    public n64 s0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout s1;
    public boolean t0;
    public Rect t1;
    public int u0;
    public Runnable u1;
    public final boolean v0;
    public final pd8 v1;
    public final b36 w0;
    public boolean w1;
    public final vb x0;
    public float x1;
    public final b6 y0;
    public boolean y1;
    public final c36 z0;
    public final ld1 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, lg8] */
    /* JADX WARN: Type inference failed for: r1v22, types: [ktb] */
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, mbb, y26] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, b28, i36, jua, kua, x18] */
    /* JADX WARN: Type inference failed for: r5v3, types: [j26] */
    public i36(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, us6 us6Var, og8 og8Var, final nvb nvbVar) {
        super(context, activity);
        int i3;
        vx3[] vx3VarArr;
        qd1 qd1Var;
        ArrayList arrayList2 = arrayList;
        boolean z = false;
        this.G0 = 0;
        this.H0 = -1;
        final zi8 zi8Var = (zi8) this;
        this.M0 = new ad3((Object) zi8Var, (byte) 17);
        byte b = 1;
        this.b1 = new Paint(1);
        this.c1 = new Paint(1);
        this.h1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        znb znbVar = new znb(1.0f, 0.016773745f, -1);
        this.k1 = znbVar;
        this.o1 = new Paint(1);
        pm4 pm4Var = new pm4(zi8Var);
        this.B1 = pm4Var;
        this.C1 = false;
        this.D1 = new zm(350L, (View) this, n63.h);
        this.E1 = new Paint(1);
        Paint paint = new Paint(1);
        this.F1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        byte b2 = 2;
        this.H1 = new float[2];
        this.I1 = new int[2];
        new lw3(zi8Var, (byte) 20);
        setDelegate(this);
        this.p1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        ld1 ld1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.H(i)) ? new ld1(captionsVideoFile, pm4Var) : null;
        this.z1 = ld1Var;
        if (ld1Var != null) {
            ld1Var.d = new dd5(zi8Var, (byte) 25);
        }
        this.q1 = new nvb() { // from class: j26
            @Override // nvb
            public final boolean b() {
                return svb.I.o();
            }

            @Override // nvb
            public final void c(float f, float f2, int i4, int i5) {
                svb.q(f, f2, i4, i5);
            }

            @Override // nvb
            public final ColorFilter d() {
                return svb.v3;
            }

            @Override // nvb
            public final Paint e(String str) {
                return svb.U0(str);
            }

            @Override // nvb
            public final boolean f() {
                return fma.C0;
            }

            @Override // nvb
            public final int g(int i4) {
                return j(i4);
            }

            @Override // nvb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // nvb
            public final boolean h() {
                return false;
            }

            @Override // nvb
            public final int j(int i4) {
                if (i4 == svb.G8) {
                    return -14145495;
                }
                if (i4 == svb.E8) {
                    return -1;
                }
                if (i4 == svb.h5) {
                    return -14737633;
                }
                if (i4 == svb.j5) {
                    return -592138;
                }
                if (i4 == svb.r5) {
                    return -8553091;
                }
                if (i4 == svb.zf) {
                    return -16777216;
                }
                if (i4 == svb.Cf) {
                    return -1610612736;
                }
                if (i4 == svb.Ff || i4 == svb.Jf || i4 == svb.Ef) {
                    return -9539985;
                }
                if (i4 == svb.G6) {
                    return -1;
                }
                int i5 = svb.Bi;
                if (i4 == i5) {
                    return -11754001;
                }
                if (i4 == svb.i6) {
                    return 536870911;
                }
                if (i4 == svb.ui || i4 == svb.ti || i4 == svb.vi) {
                    return -1;
                }
                if (i4 == svb.wi) {
                    return 352321535;
                }
                if (i4 == svb.Bf || i4 == i5) {
                    return -7895161;
                }
                if (i4 == svb.Af) {
                    return 780633991;
                }
                if (i4 == svb.a7) {
                    return -15921907;
                }
                if (i4 == svb.m7) {
                    return -12500671;
                }
                if (i4 == svb.l7) {
                    return -13133079;
                }
                if (i4 == svb.n7) {
                    return -1;
                }
                if (i4 == svb.d6) {
                    return -15198183;
                }
                if (i4 == svb.d7) {
                    return -16777216;
                }
                nvb nvbVar2 = nvb.this;
                return nvbVar2 != null ? nvbVar2.j(i4) : svb.x0(null, i4, false);
            }

            @Override // nvb
            public final int l(int i4) {
                return j(i4);
            }

            @Override // nvb
            public final nvb i() {
                return this;
            }

            @Override // nvb
            public final void k(int i4, int i5) {
            }
        };
        this.h0 = us6Var;
        this.v0 = context instanceof BubbleActivity;
        pd8 e = pd8.e(i);
        this.v1 = e;
        e.i(0, true);
        znbVar.a = e.c();
        znbVar.c = e.i;
        br3 br3Var = new br3("Paint", true);
        this.g0 = br3Var;
        this.d0 = bitmap;
        this.e0 = bitmap2;
        this.O0 = i2;
        xgc xgcVar = new xgc();
        this.f0 = xgcVar;
        xgcVar.a = new d45((Object) zi8Var, (byte) 16);
        b36 b36Var = new b36(zi8Var, context, new a48(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.w0 = b36Var;
        b36Var.setDelegate(new et4(zi8Var, og8Var, z, (byte) 5));
        b36Var.setUndoStore(xgcVar);
        b36Var.setQueue(br3Var);
        b36Var.setVisibility(4);
        addView(b36Var, n0f.e(-1, -1, 51));
        vb vbVar = new vb((byte) 19, context, zi8Var);
        this.x0 = vbVar;
        vbVar.setVisibility(4);
        addView(vbVar, n0f.e(-1, -1, 51));
        c36 c36Var = new c36(zi8Var, context, new kt4((Object) zi8Var, (byte) 9));
        this.z0 = c36Var;
        addView(c36Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i4 = 0;
            qd1 qd1Var2 = null;
            while (i4 < size) {
                jmc jmcVar = (jmc) arrayList2.get(i4);
                byte b3 = jmcVar.a;
                if (b3 == 0) {
                    ?? Y = Y(jmcVar.C, jmcVar.B, z);
                    if ((jmcVar.b & b2) != 0) {
                        Y.r(z);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = jmcVar.q;
                    layoutParams.height = jmcVar.r;
                    i3 = size;
                    qd1Var = Y;
                } else if (b3 != 11) {
                    i3 = size;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(jmcVar.b);
                        Z.setTypeface(jmcVar.n);
                        Z.setBaseFontSize(jmcVar.m);
                        SpannableString spannableString = new SpannableString(jmcVar.j);
                        ArrayList arrayList3 = jmcVar.k;
                        int i5 = 0;
                        for (int size2 = arrayList3.size(); i5 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            imc imcVar = (imc) obj;
                            um umVar = new um(imcVar.document_id, Z.getFontMetricsInt());
                            int i6 = imcVar.offset;
                            spannableString.setSpan(umVar, i6, imcVar.length + i6, 33);
                        }
                        CharSequence m = yx3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (vx3VarArr = (vx3[]) ((Spanned) m).getSpans(0, m.length(), vx3.class)) != null) {
                            for (vx3 vx3Var : vx3VarArr) {
                                vx3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, jmcVar.p);
                        znb swatch = Z.getSwatch();
                        swatch.a = jmcVar.l;
                        Z.setSwatch(swatch);
                        qd1Var = Z;
                    } else if (b3 == 2) {
                        ?? X = X(jmcVar.j, false);
                        X.D0 = false;
                        if ((jmcVar.b & 2) != 0) {
                            X.r(false);
                        }
                        if ((jmcVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = jmcVar.q;
                        layoutParams2.height = jmcVar.r;
                        qd1Var = X;
                    } else {
                        i4++;
                        arrayList2 = arrayList;
                        size = i3;
                        z = false;
                        b2 = 2;
                        b = 1;
                    }
                } else if (qd1Var2 != null) {
                    i3 = size;
                    qd1Var2.u(jmcVar.V, jmcVar.W, jmcVar.j, jmcVar.X);
                    i4++;
                    arrayList2 = arrayList;
                    size = i3;
                    z = false;
                    b2 = 2;
                    b = 1;
                } else {
                    i3 = size;
                    qd1 W = W();
                    W.setType(jmcVar.b);
                    W.setTypeface(jmcVar.n);
                    W.setBaseFontSize(jmcVar.m);
                    q0(W, jmcVar.p);
                    znb swatch2 = W.getSwatch();
                    swatch2.a = jmcVar.l;
                    W.setSwatch(swatch2);
                    W.u(jmcVar.V, jmcVar.W, jmcVar.j, jmcVar.X);
                    qd1Var2 = W;
                    qd1Var = W;
                }
                qd1Var.setX((jmcVar.c * this.r0.a) - (((1.0f - jmcVar.v) * jmcVar.q) / 2.0f));
                qd1Var.setY((jmcVar.d * this.r0.b) - (((1.0f - jmcVar.v) * jmcVar.r) / 2.0f));
                qd1Var.setPosition(new PointF((jmcVar.q / 2.0f) + qd1Var.getX(), (jmcVar.r / 2.0f) + qd1Var.getY()));
                qd1Var.setScale(jmcVar.v);
                qd1Var.setRotation((float) (((-jmcVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                arrayList2 = arrayList;
                size = i3;
                z = false;
                b2 = 2;
                b = 1;
            }
        }
        this.z0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.y0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.B0 = frameLayout;
        frameLayout.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, n0f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
        imageView.setBackground(svb.f0(1090519039, 1, -1));
        final byte b4 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: k26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                zi8 zi8Var2 = zi8Var;
                switch (b5) {
                    case 0:
                        b36 b36Var2 = zi8Var2.w0;
                        if (b36Var2 != null && (b36Var2.getCurrentBrush() instanceof y11)) {
                            b36Var2.b();
                            zi8Var2.T0.setSelectedIndex(1);
                            zi8Var2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            zi8Var2.f0.c();
                            break;
                        }
                        break;
                    case 1:
                        b36 b36Var3 = zi8Var2.w0;
                        xgc xgcVar2 = zi8Var2.f0;
                        if (xgcVar2.a()) {
                            if (b36Var3 != null && (b36Var3.getCurrentBrush() instanceof y11)) {
                                b36Var3.b();
                                zi8Var2.T0.setSelectedIndex(1);
                                zi8Var2.s((z11) z11.a.get(0));
                            }
                            b36Var3.a();
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            zi8Var2.z0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        n64 n64Var = zi8Var2.s0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (zi8Var2.K1) {
                            zi8Var2.c0(false);
                        }
                        zi8Var2.m0(zi8Var2.s0);
                        zi8Var2.n0(null, true);
                        break;
                    default:
                        zi8Var2.n0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, n0f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.X0 = linearLayout;
        linearLayout.setOrientation(0);
        byte b5 = 7;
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
        linearLayout.setOnClickListener(new b20((byte) 8));
        frameLayout.addView(linearLayout, n0f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Y0 = textView2;
        textView2.setBackground(svb.f0(822083583, 7, -1));
        textView2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        textView2.setText(fg6.M0(2131746954, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(ul.o());
        final byte b6 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: k26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                zi8 zi8Var2 = zi8Var;
                switch (b52) {
                    case 0:
                        b36 b36Var2 = zi8Var2.w0;
                        if (b36Var2 != null && (b36Var2.getCurrentBrush() instanceof y11)) {
                            b36Var2.b();
                            zi8Var2.T0.setSelectedIndex(1);
                            zi8Var2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            zi8Var2.f0.c();
                            break;
                        }
                        break;
                    case 1:
                        b36 b36Var3 = zi8Var2.w0;
                        xgc xgcVar2 = zi8Var2.f0;
                        if (xgcVar2.a()) {
                            if (b36Var3 != null && (b36Var3.getCurrentBrush() instanceof y11)) {
                                b36Var3.b();
                                zi8Var2.T0.setSelectedIndex(1);
                                zi8Var2.s((z11) z11.a.get(0));
                            }
                            b36Var3.a();
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            zi8Var2.z0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        n64 n64Var = zi8Var2.s0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (zi8Var2.K1) {
                            zi8Var2.c0(false);
                        }
                        zi8Var2.m0(zi8Var2.s0);
                        zi8Var2.n0(null, true);
                        break;
                    default:
                        zi8Var2.n0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = er8.l(frameLayout, textView2, n0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Z0 = l;
        l.setBackground(svb.f0(822083583, 7, -1));
        l.setText(fg6.M0(2131752059, null));
        l.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(ul.o());
        l.setTextSize(1, 16.0f);
        final byte b7 = 2;
        l.setOnClickListener(new View.OnClickListener() { // from class: k26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b7;
                zi8 zi8Var2 = zi8Var;
                switch (b52) {
                    case 0:
                        b36 b36Var2 = zi8Var2.w0;
                        if (b36Var2 != null && (b36Var2.getCurrentBrush() instanceof y11)) {
                            b36Var2.b();
                            zi8Var2.T0.setSelectedIndex(1);
                            zi8Var2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            zi8Var2.f0.c();
                            break;
                        }
                        break;
                    case 1:
                        b36 b36Var3 = zi8Var2.w0;
                        xgc xgcVar2 = zi8Var2.f0;
                        if (xgcVar2.a()) {
                            if (b36Var3 != null && (b36Var3.getCurrentBrush() instanceof y11)) {
                                b36Var3.b();
                                zi8Var2.T0.setSelectedIndex(1);
                                zi8Var2.s((z11) z11.a.get(0));
                            }
                            b36Var3.a();
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            zi8Var2.z0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        n64 n64Var = zi8Var2.s0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (zi8Var2.K1) {
                            zi8Var2.c0(false);
                        }
                        zi8Var2.m0(zi8Var2.s0);
                        zi8Var2.n0(null, true);
                        break;
                    default:
                        zi8Var2.n0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = er8.l(frameLayout, l, n0f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.a1 = l2;
        l2.setBackground(svb.f0(822083583, 7, -1));
        l2.setText(fg6.M0(2131751312, null));
        l2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(ul.o());
        l2.setTextSize(1, 16.0f);
        final byte b8 = 3;
        l2.setOnClickListener(new View.OnClickListener() { // from class: k26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b8;
                zi8 zi8Var2 = zi8Var;
                switch (b52) {
                    case 0:
                        b36 b36Var2 = zi8Var2.w0;
                        if (b36Var2 != null && (b36Var2.getCurrentBrush() instanceof y11)) {
                            b36Var2.b();
                            zi8Var2.T0.setSelectedIndex(1);
                            zi8Var2.s((z11) z11.a.get(0));
                            break;
                        } else {
                            zi8Var2.f0.c();
                            break;
                        }
                        break;
                    case 1:
                        b36 b36Var3 = zi8Var2.w0;
                        xgc xgcVar2 = zi8Var2.f0;
                        if (xgcVar2.a()) {
                            if (b36Var3 != null && (b36Var3.getCurrentBrush() instanceof y11)) {
                                b36Var3.b();
                                zi8Var2.T0.setSelectedIndex(1);
                                zi8Var2.s((z11) z11.a.get(0));
                            }
                            b36Var3.a();
                            xgcVar2.c.clear();
                            xgcVar2.b.clear();
                            ul.e3(new wub(xgcVar2, (byte) 18));
                            zi8Var2.z0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        n64 n64Var = zi8Var2.s0;
                        if (n64Var instanceof ktb) {
                            ul.v1(((ktb) n64Var).getFocusedView());
                        }
                        if (zi8Var2.K1) {
                            zi8Var2.c0(false);
                        }
                        zi8Var2.m0(zi8Var2.s0);
                        zi8Var2.n0(null, true);
                        break;
                    default:
                        zi8Var2.n0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, n0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        e36 e36Var = new e36(zi8Var, context);
        this.C0 = e36Var;
        e36Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), 0);
        e36Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(e36Var, n0f.e(-1, yt7.o1, 80));
        c28 c28Var = new c28(context, bitmap2 != null);
        this.T0 = c28Var;
        c28Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        c28Var.setDelegate(this);
        c28Var.setSelectedIndex(1);
        e36Var.addView(c28Var, n0f.c(48.0f, -1));
        z18 z18Var = new z18(context);
        this.U0 = z18Var;
        z18Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        z18Var.setVisibility(8);
        z18Var.setDelegate(this);
        z18Var.setAlignment(pd8.e(i).g);
        e36Var.addView(z18Var, n0f.c(48.0f, -1));
        ld ldVar = new ld(zi8Var, context);
        this.D0 = ldVar;
        addView(ldVar, n0f.c(-1.0f, -1));
        k28 k28Var = new k28(context);
        this.V0 = k28Var;
        k28Var.setVisibility(8);
        k28Var.setOnItemClickListener(new hk4(zi8Var, b5));
        z18Var.setTypefaceListView(k28Var);
        ldVar.addView(k28Var, n0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.b1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b1.setColor(1728053247);
        this.b1.setStrokeWidth(Math.max(2, ul.M(1.0f)));
        this.c1.setColor(svb.w0(svb.G8, this.q1));
        d36 d36Var = new d36(zi8Var, context);
        this.g1 = d36Var;
        d36Var.setVisibility(8);
        d36Var.setColorPalette(pd8.e(i));
        d36Var.setColorListener(new l26(zi8Var, (byte) 0));
        e36Var.addView(d36Var, n0f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        p18 p18Var = new p18(context);
        this.a0 = p18Var;
        p18Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        p18Var.setBackground(svb.f0(1090519039, 1, -1));
        e36Var.addView(p18Var, n0f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        u18 u18Var = new u18(context);
        this.b0 = u18Var;
        u18Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        u18Var.setBackground(svb.f0(1090519039, 1, -1));
        u18Var.setOnClickListener(new j05(zi8Var, context, bitmap2, (byte) 5));
        e36Var.addView(u18Var, n0f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t38 t38Var = new t38(context);
        this.L0 = t38Var;
        t38Var.setColorSwatch(this.k1);
        t38Var.setRenderView(this.w0);
        t38Var.setValueOverride(this.M0);
        this.k1.c = this.M0.get();
        t38Var.setOnUpdate(new kn3((Object) zi8Var, i, (byte) 18));
        addView(t38Var, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E0 = frameLayout2;
        addView(frameLayout2, n0f.c(-1.0f, -1));
        this.j1.setStyle(style);
        this.j1.setStrokeWidth(ul.M(2.0f));
        o0(this.k1, null);
        s((z11) z11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = ul.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), ul.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.G0 == 2 ? this.U0 : this.T0;
    }

    private int getFrameRotation() {
        int i = this.O0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private fua getPaintingSize() {
        fua fuaVar = this.r0;
        if (fuaVar != null) {
            return fuaVar;
        }
        Bitmap bitmap = this.d0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = fma.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        fua fuaVar2 = new fua(width, height);
        float f = i;
        fuaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        fuaVar2.b = floor;
        if (floor > f) {
            fuaVar2.b = f;
            fuaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.r0 = fuaVar2;
        return fuaVar2;
    }

    public static void q0(ktb ktbVar, int i) {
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
    public void setNewColor(int i) {
        znb znbVar = this.k1;
        int i2 = znbVar.a;
        znbVar.a = i;
        o0(znbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new un(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.u0 = i;
        n64 n64Var = this.s0;
        if (n64Var instanceof ktb) {
            ((ktb) n64Var).setType(i);
        }
        pd8 e = pd8.e(this.p1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.U0.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(n64 n64Var) {
        boolean z = n64Var instanceof qd1;
        t38 t38Var = this.L0;
        if (z) {
            t38Var.b(0.3f, 1.1f);
        } else {
            t38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.F0 = h7Var;
        h7Var.setClipToPadding(false);
        this.F0.setOrientation(0);
        this.C0.addView(this.F0, n0f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.Q0 = textView;
        textView.setText(fg6.M0(2131746952, null).toUpperCase());
        TextView textView2 = this.Q0;
        int i = svb.i6;
        j26 j26Var = this.q1;
        qwb.R(textView2, svb.f0(svb.w0(i, j26Var), 7, -1), null, qwb.M(i), j26Var);
        this.Q0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.Q0.setTextColor(-1);
        this.Q0.setTextSize(1, 14.0f);
        this.Q0.setGravity(1);
        this.Q0.setTypeface(ul.o());
        this.Q0.setSingleLine();
        this.Q0.setOnClickListener(new i26(this, (byte) 0));
        this.F0.addView(this.Q0, n0f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.R0 = textView3;
        textView3.setText(fg6.M0(2131746951, null).toUpperCase());
        qwb.R(this.R0, svb.f0(svb.w0(i, j26Var), 7, -1), null, qwb.M(i), j26Var);
        this.R0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.R0.setOnClickListener(new i26(this, (byte) 1));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(ul.o());
        this.R0.setAlpha(0.6f);
        this.R0.setSingleLine();
        this.F0.addView(this.R0, n0f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.S0 = textView4;
        textView4.setText(fg6.M0(2131746950, null).toUpperCase());
        qwb.R(this.S0, svb.f0(svb.w0(i, j26Var), 7, -1), null, qwb.M(i), j26Var);
        this.S0.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(ul.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.S0.setOnClickListener(new i26(this, (byte) 4));
        this.F0.addView(this.S0, n0f.l(1.0f, 0, -2));
    }

    @Override // l64
    public final void A(n64 n64Var) {
        int[] b0 = b0(n64Var);
        u0(new t26(this, n64Var, (byte) 2), this, 51, b0[0], b0[1] - ul.M(32.0f));
    }

    @Override // x18
    public final void D() {
        v0(true);
    }

    @Override // jua
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > ul.M(50.0f) && this.L1 && !ul.E && !ul.Q1()) {
            if (z) {
                this.P1 = i;
                qh7.d1().edit().putInt("kbd_height_land3", this.P1).commit();
            } else {
                this.O1 = i;
                qh7.d1().edit().putInt("kbd_height", this.O1).commit();
            }
        }
        if (this.K1) {
            int i2 = z ? this.P1 : this.O1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = ul.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.J1.setLayoutParams(layoutParams);
                this.N1 = layoutParams.height;
                requestLayout();
                c26 c26Var = ((zi8) this).T1.L1;
                if (c26Var != null) {
                    c26Var.a();
                }
                getHeight();
            }
        }
        if (this.Q1 == i && this.R1 == z) {
            getHeight();
            return;
        }
        this.Q1 = i;
        this.R1 = z;
        boolean z4 = this.L1;
        n64 n64Var = this.s0;
        if (n64Var instanceof ktb) {
            z2 = ((ktb) n64Var).getEditText().isFocused() && i > 0;
            this.L1 = z2;
        } else {
            this.L1 = false;
            z2 = false;
        }
        if (z2 && this.K1) {
            t0(0);
        }
        if (this.N1 != 0 && !(z3 = this.L1) && z3 != z4 && !this.K1) {
            this.N1 = 0;
            requestLayout();
            c26 c26Var2 = ((zi8) this).T1.L1;
            if (c26Var2 != null) {
                c26Var2.a();
            }
        }
        getHeight();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new t26(this, (n64) view, (byte) 1)).start();
    }

    public final PointF V() {
        fua paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.h0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) er8.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final qd1 W() {
        ((zi8) this).T1.h0.isFocusable();
        fua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        qd1 qd1Var = new qd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new znb(1.0f, this.k1.c, -1));
        float f = paintingSize.a / 9.0f;
        m26 m26Var = new m26(this, (byte) 2);
        qd1Var.y0 = (int) (0.5f * f);
        qd1Var.z0 = (int) (f * 2.0f);
        qd1Var.A0 = m26Var;
        final byte b = 1;
        qd1Var.B0 = true;
        qd1Var.setStickyX(2);
        qd1Var.setDelegate(this);
        qd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        qd1Var.setTypeface(pd8.e(this.p1).j);
        qd1Var.setType(3);
        ld1 ld1Var = this.z1;
        if (ld1Var != null) {
            ld1Var.b(qd1Var);
        } else {
            final pm4 pm4Var = this.B1;
            Objects.requireNonNull(pm4Var);
            qd1Var.setPositionProvider(new d45((Object) pm4Var, (byte) 18));
            final byte b2 = 0;
            qd1Var.setOnEditing(new mkc() { // from class: u26
                @Override // mkc
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            pm4Var.i(((Boolean) obj).booleanValue());
                            break;
                        default:
                            pm4Var.P(((Long) obj).longValue());
                            break;
                    }
                }
            });
            qd1Var.setOnSeek(new mkc() { // from class: u26
                @Override // mkc
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            pm4Var.i(((Boolean) obj).booleanValue());
                            break;
                        default:
                            pm4Var.P(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.z0.addView(qd1Var, n0f.c(-2.0f, -2));
        q0(qd1Var, 1);
        us6 us6Var = this.h0;
        if (us6Var != null) {
            qd1Var.j(1.0f / us6Var.c);
            qd1Var.f(-(us6Var.k + us6Var.d));
        }
        return qd1Var;
    }

    public final lg8 X(String str, boolean z) {
        float f;
        fua fuaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            if4.g(e, true);
            f = 1.0f;
        }
        c36 c36Var = this.z0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(c36Var.getMeasuredWidth() * 0.5d);
            fuaVar = new fua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(c36Var.getMeasuredHeight() * 0.5d);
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
        c36Var.addView(lg8Var);
        if (z) {
            l0(lg8Var);
            n0(lg8Var, true);
        }
        return lg8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y26 Y(Object obj, TLRPC.Document document, boolean z) {
        TLRPC.TL_maskCoords tL_maskCoords;
        float f;
        h36 h36Var;
        double d;
        h36 h36Var2;
        PointF pointF;
        boolean C4;
        ArrayList arrayList;
        ff8 ff8Var;
        h36 h36Var3;
        int i;
        float f2;
        int i2 = 0;
        while (true) {
            if (i2 >= document.attributes.size()) {
                tL_maskCoords = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                tL_maskCoords = documentAttribute.mask_coords;
                break;
            }
            i2++;
        }
        float f3 = 0.75f;
        us6 us6Var = this.h0;
        if (us6Var != null) {
            f = -(us6Var.k + us6Var.d);
            f3 = 0.75f / us6Var.c;
        } else {
            f = 0.0f;
        }
        h36 h36Var4 = new h36(V(), f3, f);
        c36 c36Var = this.z0;
        if (tL_maskCoords == null || (arrayList = this.N0) == null || arrayList.size() == 0) {
            h36Var = h36Var4;
            d = 0.5d;
        } else {
            int i3 = tL_maskCoords.n;
            long j = document.id;
            if (i3 >= 0 && i3 <= 3 && !this.N0.isEmpty()) {
                int size = this.N0.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    ff8 ff8Var2 = (ff8) this.N0.get(nextInt);
                    if (ff8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = ff8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < c36Var.getChildCount()) {
                            View childAt = c36Var.getChildAt(i5);
                            ff8 ff8Var3 = ff8Var2;
                            if (childAt instanceof mbb) {
                                mbb mbbVar = (mbb) childAt;
                                if (mbbVar.getAnchor() == i3) {
                                    PointF position = mbbVar.getPosition();
                                    h36Var3 = h36Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == mbbVar.getSticker().id || this.N0.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    ff8Var2 = ff8Var3;
                                    h36Var4 = h36Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            h36Var3 = h36Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            ff8Var2 = ff8Var3;
                            h36Var4 = h36Var3;
                            size = i;
                            f4 = f2;
                        }
                        h36Var = h36Var4;
                        ff8Var = ff8Var2;
                        break loop1;
                    }
                    h36Var3 = h36Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    h36Var4 = h36Var3;
                    size = i;
                }
            }
            h36Var = h36Var4;
            d = 0.5d;
            ff8Var = null;
            if (ff8Var != null) {
                PointF a = ff8Var.a(i3);
                float f5 = i3 == 1 ? ff8Var.e : ff8Var.a;
                float f6 = ff8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * tL_maskCoords.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * tL_maskCoords.x);
                float cos = (float) (Math.cos(d2) * d3 * tL_maskCoords.x);
                double d4 = radians + 1.5707963267948966d;
                h36Var2 = new h36(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * tL_maskCoords.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * tL_maskCoords.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                fua fuaVar = new fua(floor2, floor2);
                pointF = h36Var2.a;
                y26 y26Var = new y26(this, context, pointF, h36Var2.c, h36Var2.b, fuaVar, document, obj);
                C4 = k97.C4(document);
                ImageReceiver imageReceiver = y26Var.z0;
                if (C4) {
                    imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.m0(12);
                if (pointF.x == c36Var.getMeasuredWidth() / 2.0f) {
                    y26Var.setStickyX(2);
                }
                if (pointF.y == c36Var.getMeasuredHeight() / 2.0f) {
                    y26Var.setStickyY(2);
                }
                y26Var.setDelegate(this);
                c36Var.addView(y26Var);
                if (z) {
                    l0(y26Var);
                    n0(y26Var, true);
                }
                return y26Var;
            }
        }
        h36Var2 = h36Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        fua fuaVar2 = new fua(floor22, floor22);
        pointF = h36Var2.a;
        y26 y26Var2 = new y26(this, context2, pointF, h36Var2.c, h36Var2.b, fuaVar2, document, obj);
        C4 = k97.C4(document);
        ImageReceiver imageReceiver2 = y26Var2.z0;
        if (C4) {
        }
        imageReceiver2.m0(12);
        if (pointF.x == c36Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == c36Var.getMeasuredHeight() / 2.0f) {
        }
        y26Var2.setDelegate(this);
        c36Var.addView(y26Var2);
        if (z) {
        }
        return y26Var2;
    }

    public final ktb Z(boolean z) {
        ((zi8) this).T1.h0.isFocusable();
        fua paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        ktb ktbVar = new ktb(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.k1, this.u0);
        float f = paintingSize.a / 9.0f;
        m26 m26Var = new m26(this, (byte) 3);
        ktbVar.y0 = (int) (0.5f * f);
        ktbVar.z0 = (int) (f * 2.0f);
        ktbVar.A0 = m26Var;
        float f2 = x0.x;
        c36 c36Var = this.z0;
        if (f2 == c36Var.getMeasuredWidth() / 2.0f) {
            ktbVar.setStickyX(2);
        }
        if (x0.y == c36Var.getMeasuredHeight() / 2.0f) {
            ktbVar.setStickyY(2);
        }
        ktbVar.setDelegate(this);
        ktbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.p1;
        ktbVar.setTypeface(pd8.e(i).j);
        ktbVar.setType(pd8.e(i).h);
        c36Var.addView(ktbVar, n0f.c(-2.0f, -2));
        us6 us6Var = this.h0;
        if (us6Var != null) {
            ktbVar.j(1.0f / us6Var.c);
            ktbVar.f(-(us6Var.k + us6Var.d));
        }
        if (z) {
            l0(ktbVar);
            ktbVar.q();
            n0(ktbVar, false);
            ktbVar.getFocusedView().requestFocus();
            ul.G3(ktbVar.getFocusedView());
            this.t0 = true;
            int i2 = pd8.e(i).g;
            z18 z18Var = this.U0;
            z18Var.d(i2, true);
            z18Var.setOutlineType(pd8.e(i).h);
        }
        return ktbVar;
    }

    @Override // b28, x18
    public final void a() {
        s0(true);
    }

    public final void a0() {
        n64 n64Var = this.s0;
        if (!(n64Var instanceof ktb) || this.t0) {
            return;
        }
        ktb ktbVar = (ktb) n64Var;
        if (ktbVar instanceof qd1) {
            qd1 qd1Var = (qd1) ktbVar;
            qd1Var.z();
            if (qd1Var.E0 == null) {
                return;
            }
        }
        this.t0 = true;
        ktbVar.q();
        View focusedView = ktbVar.getFocusedView();
        focusedView.requestFocus();
        ul.G3(focusedView);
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
        hashSet.add(Integer.valueOf(svb.m7));
        hashSet.add(Integer.valueOf(svb.l7));
        hashSet.add(Integer.valueOf(svb.n7));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.d7));
    }

    @Override // x18
    public final void b() {
        setTextType((this.u0 + 1) % 4);
    }

    public final int[] b0(n64 n64Var) {
        float[] fArr = this.H1;
        fArr[0] = n64Var.getWidth() / 2.0f;
        fArr[1] = n64Var.getHeight() / 2.0f;
        n64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + n64Var.getLeft();
        fArr[1] = fArr[1] + n64Var.getTop();
        Object parent = n64Var.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            parent = view.getParent();
        }
        int round = Math.round(fArr[0]);
        int[] iArr = this.I1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        float f = iArr[0];
        Point point = ul.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) er8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override // x18
    public final void c(int i) {
        n64 n64Var = this.s0;
        if (n64Var instanceof ktb) {
            q0((ktb) n64Var, i);
            pd8 e = pd8.e(this.p1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        byte b = 0;
        if (this.K1) {
            t0(0);
        }
        if (z) {
            w44 w44Var = this.J1;
            if (w44Var == null || w44Var.getVisibility() != 0) {
                d0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.J1.getMeasuredHeight());
            ofFloat.addUpdateListener(new n26(this, b));
            this.M1 = true;
            ofFloat.addListener(new z26(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(jb.w);
            ofFloat.start();
        }
    }

    public final void d0() {
        w44 w44Var;
        c26 c26Var;
        if (this.N1 > 0 && (c26Var = ((zi8) this).T1.L1) != null) {
            c26Var.a();
        }
        if (!this.K1 && (w44Var = this.J1) != null && w44Var.getVisibility() != 8) {
            this.J1.setVisibility(8);
        }
        this.N1 = 0;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c36 c36Var;
        ktb ktbVar;
        String str;
        if (i != yt7.H5 || (c36Var = this.z0) == null) {
            return;
        }
        for (int i3 = 0; i3 < c36Var.getChildCount(); i3++) {
            View childAt = c36Var.getChildAt(i3);
            if ((childAt instanceof ktb) && (str = (ktbVar = (ktb) childAt).C0) != null) {
                ktbVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        us6 us6Var;
        b6 b6Var;
        c36 c36Var = this.z0;
        if (view == c36Var) {
            float d = this.D1.d(this.w1);
            if (d > 0.0f) {
                float M = ul.M(24.0f * d);
                int r1 = svb.r1(d, 1090519039);
                Paint paint = this.E1;
                paint.setShadowLayer(M, 0.0f, 0.0f, r1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
                canvas.translate(c36Var.getX(), c36Var.getY());
                canvas.scale(c36Var.getScaleX(), c36Var.getScaleY(), c36Var.getWidth() / 2.0f, c36Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, c36Var.getWidth(), c36Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, c36Var.getWidth(), c36Var.getHeight(), this.F1);
                canvas.restore();
            }
        }
        if ((view == this.w0 || view == this.x0 || ((view == c36Var && c36Var.getClipChildren()) || (view == (b6Var = this.y0) && b6Var.getClipChildren()))) && (us6Var = this.h0) != null) {
            canvas.save();
            r10 = this.v0 ? 0 : ul.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = us6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * us6Var.e)) / us6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * us6Var.f)) / us6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.l0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.N1) - currentActionBarHeight) - ul.M(48.0f))) - scaleY) / 2.0f) + ul.M(8.0f) + r10 + this.m0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r10 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r10 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e0() {
        Bitmap bitmap = this.e0;
        g43 g43Var = null;
        try {
            try {
                na4 na4Var = new na4(getContext());
                na4Var.g(1);
                na4Var.f(1);
                na4Var.b = false;
                oa4 a = na4Var.a();
                if (a.c.k()) {
                    uo3 uo3Var = new uo3((byte) 4);
                    ud0 ud0Var = (ud0) uo3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    uo3Var.d = bitmap;
                    ud0Var.a = width;
                    ud0Var.b = height;
                    ud0Var.c = getFrameRotation();
                    if (((ByteBuffer) uo3Var.c) == null && ((Bitmap) uo3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(uo3Var);
                        ArrayList arrayList = new ArrayList();
                        fua paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            ma4 ma4Var = (ma4) h.get(h.keyAt(i));
                            int i2 = this.O0;
                            ff8 ff8Var = new ff8(ma4Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (ff8Var.d != null) {
                                arrayList.add(ff8Var);
                            }
                        }
                        this.N0 = arrayList;
                    } catch (Throwable th) {
                        if4.g(th, true);
                    }
                } else if (j21.a) {
                    if4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                if4.g(e, true);
                if (0 != 0) {
                    g43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                g43Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        pd8 pd8Var = this.v1;
        pd8Var.h(intValue, true);
        pd8Var.g();
        setNewColor(num.intValue());
        int d = pd8Var.d();
        d36 d36Var = this.g1;
        d36Var.setSelectedColorIndex(d);
        d36Var.getAdapter().f();
    }

    public final /* synthetic */ void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return ul.M(24.0f);
    }

    public int getAdditionalTop() {
        return ul.M(48.0f);
    }

    public View getCancelView() {
        return this.a0;
    }

    public long getCaptionsTrimEnd() {
        return 0L;
    }

    public long getCaptionsTrimStart() {
        return 0L;
    }

    public File getCaptionsVideoFile() {
        return null;
    }

    public long getCaptionsVideoPosition() {
        return 0L;
    }

    public float getCropRotation() {
        us6 us6Var = this.h0;
        if (us6Var != null) {
            return us6Var.d + us6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.b0;
    }

    public long getLcm() {
        return this.P0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        um[] umVarArr;
        c36 c36Var = this.z0;
        int childCount = c36Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = c36Var.getChildAt(i);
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
                                document = jm.e(this.p1, umVar.getDocumentId());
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
        return this.c0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ph9 getRenderView() {
        return this.w0;
    }

    public float getSelectedEntityBottom() {
        n64 n64Var = this.s0;
        c36 c36Var = this.z0;
        if (n64Var == null) {
            return getY() + c36Var.getMeasuredHeight();
        }
        n64Var.getLocationInWindow(new int[2]);
        return (c36Var.getScaleY() * this.s0.getHeight()) + r2[1];
    }

    public avb getThanosEffect() {
        if (!avb.c()) {
            return null;
        }
        if (this.A0 == null) {
            avb avbVar = new avb(getContext(), new m26(this, (byte) 0));
            this.A0 = avbVar;
            addView(avbVar);
        }
        return this.A0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.s0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        b36 b36Var = this.w0;
        float translationX = ((x - b36Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / b36Var.getScaleX();
        float y = ((((motionEvent.getY() - b36Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + ul.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / b36Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-b36Var.getRotation());
        double d2 = y;
        float measuredWidth = (b36Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (b36Var.getMeasuredHeight() / 2.0f) + ((float) er8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        b36Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        n64 n64Var;
        n64 n64Var2 = this.s0;
        if (n64Var2 != null) {
            PointF x0 = x0(n64Var2);
            n64 n64Var3 = this.s0;
            boolean z = n64Var3 instanceof mbb;
            c36 c36Var = this.z0;
            if (z) {
                mbb mbbVar = new mbb(getContext(), (mbb) this.s0, x0);
                mbbVar.setDelegate(this);
                c36Var.addView(mbbVar);
                n64Var = mbbVar;
            } else if (n64Var3 instanceof ktb) {
                ktb ktbVar = new ktb(getContext(), (ktb) this.s0, x0);
                ktbVar.setDelegate(this);
                ktbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                c36Var.addView(ktbVar, n0f.c(-2.0f, -2));
                n64Var = ktbVar;
            } else {
                n64Var = null;
            }
            l0(n64Var);
            n0(n64Var, true);
        }
        o8 o8Var = this.r1;
        if (o8Var == null || !o8Var.isShowing()) {
            return;
        }
        this.r1.d(true);
    }

    @Override // l64
    public final boolean i(n64 n64Var) {
        return n0(n64Var, true);
    }

    public final void i0(boolean z) {
        if (this.G0 == 0) {
            this.L0.setLayerType(z ? 2 : 0, null);
            this.C0.setLayerType(z ? 2 : 0, null);
            this.B0.setLayerType(z ? 2 : 0, null);
        }
    }

    public final boolean j0() {
        if (this.l1) {
            s0(false);
            return true;
        }
        if (this.K1) {
            c0(true);
            return true;
        }
        if (!this.t0) {
            return false;
        }
        n0(null, true);
        return true;
    }

    public abstract void k0(boolean z);

    public final void l0(n64 n64Var) {
        if (n64Var == null) {
            return;
        }
        this.f0.b(n64Var.getUUID(), new t26(this, n64Var, (byte) 0));
    }

    public final void m0(n64 n64Var) {
        n64 n64Var2 = this.s0;
        if (n64Var == n64Var2 && n64Var2 != null) {
            n64Var2.l(n64Var2.o0, false);
            this.s0 = null;
            if (n64Var instanceof ktb) {
                ValueAnimator valueAnimator = this.J0;
                if (valueAnimator != null && this.H0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.z0.removeView(n64Var);
        if (n64Var != null) {
            UUID uuid = n64Var.getUUID();
            xgc xgcVar = this.f0;
            xgcVar.b.remove(uuid);
            xgcVar.c.remove(uuid);
            ul.e3(new wub(xgcVar, (byte) 18));
        }
        t38 t38Var = this.L0;
        ad3 ad3Var = this.M0;
        t38Var.setValueOverride(ad3Var);
        t38Var.setShowPreview(true);
        float f = ad3Var.get();
        znb znbVar = this.k1;
        znbVar.c = f;
        o0(znbVar, null);
    }

    public final boolean n0(n64 n64Var, boolean z) {
        i36 i36Var;
        boolean z2;
        int i;
        boolean z3 = n64Var instanceof ktb;
        byte b = 2;
        byte b2 = 0;
        if (z3 && ((i = this.H0) != -1 ? i != 2 : this.G0 != 2)) {
            ValueAnimator valueAnimator = this.J0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.l1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            ktb ktbVar = (ktb) n64Var;
            int gravity = ktbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            z18 z18Var = this.U0;
            z18Var.setAlignment(i2);
            z18Var.setTypeface(ktbVar.getTypeface().a);
            z18Var.e(ktbVar.getType(), true);
            this.D0.invalidate();
        }
        n64 n64Var2 = this.s0;
        if (n64Var2 == null) {
            i36Var = this;
            z2 = false;
        } else {
            if (n64Var2 == n64Var) {
                boolean z4 = this.t0;
                if (!z4 && (n64Var2 instanceof qd1) && !n64Var.f0) {
                    a0();
                    return true;
                }
                if (!z4) {
                    int[] b0 = b0(n64Var2);
                    u0(new t26(this, n64Var2, b), this, 51, b0[0], b0[1] - ul.M(32.0f));
                    return true;
                }
                if (n64Var2 instanceof ktb) {
                    ul.G3(((ktb) n64Var2).getFocusedView());
                    c0(false);
                }
                return true;
            }
            i36Var = this;
            n64Var2.l(n64Var2.o0, false);
            n64 n64Var3 = i36Var.s0;
            if (n64Var3 instanceof ktb) {
                ((ktb) n64Var3).r();
                if (!z3) {
                    i36Var.t0 = false;
                    ul.v1(((ktb) i36Var.s0).getFocusedView());
                    i36Var.c0(false);
                }
            }
            z2 = true;
        }
        n64 n64Var4 = i36Var.s0;
        i36Var.s0 = n64Var;
        if ((n64Var4 instanceof ktb) && TextUtils.isEmpty(((ktb) n64Var4).getText()) && !(n64Var4 instanceof qd1)) {
            i36Var.m0(n64Var4);
        }
        n64 n64Var5 = i36Var.s0;
        ad3 ad3Var = i36Var.M0;
        znb znbVar = i36Var.k1;
        t38 t38Var = i36Var.L0;
        if (n64Var5 == null) {
            ValueAnimator valueAnimator2 = i36Var.J0;
            if (valueAnimator2 != null && i36Var.H0 != 0) {
                valueAnimator2.cancel();
            }
            if (i36Var.l1) {
                i36Var.s0(false);
            }
            i36Var.y0(0);
            t38Var.setValueOverride(ad3Var);
            t38Var.setShowPreview(true);
            znbVar.c = ad3Var.get();
            i36Var.o0(znbVar, null);
            return z2;
        }
        b6 b6Var = i36Var.y0;
        n64Var5.o0 = b6Var;
        n64Var5.l(b6Var, true);
        i36Var.z0.bringChildToFront(i36Var.s0);
        n64 n64Var6 = i36Var.s0;
        if (!(n64Var6 instanceof ktb)) {
            t38Var.setValueOverride(ad3Var);
            t38Var.setShowPreview(true);
            znbVar.c = ad3Var.get();
            i36Var.o0(znbVar, null);
            return true;
        }
        ktb ktbVar2 = (ktb) n64Var6;
        ktbVar2.B0 = false;
        ktbVar2.getSwatch().c = znbVar.c;
        i36Var.o0(ktbVar2.getSwatch(), null);
        float f = (int) (i36Var.r0.a / 9.0f);
        i36Var.setTextWeightRange(ktbVar2);
        t38Var.setValueOverride(new v26(ktbVar2, f, b2));
        t38Var.setShowPreview(false);
        return true;
    }

    @Override // l64
    public final boolean o() {
        return true;
    }

    public final void o0(znb znbVar, Integer num) {
        byte b = 1;
        znb znbVar2 = this.k1;
        if (znbVar2 != znbVar) {
            znbVar2.a = znbVar.a;
            znbVar2.b = znbVar.b;
            znbVar2.c = znbVar.c;
            int i = this.p1;
            pd8.e(i).h(znbVar.a, true);
            pd8.e(i).j(znbVar.c);
        }
        int i2 = znbVar.a;
        b36 b36Var = this.w0;
        b36Var.setColor(i2);
        b36Var.setBrushSize(znbVar.c);
        int i3 = znbVar2.a;
        if (num == null || num.intValue() == i3) {
            e36 e36Var = this.C0;
            if (e36Var != null) {
                e36Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m54(this, num, i3, b));
            duration.start();
        }
        n64 n64Var = this.s0;
        if (!(n64Var instanceof ktb) || this.y1) {
            return;
        }
        ((ktb) n64Var).setSwatch(new znb(znbVar.b, znbVar.c, znbVar.a));
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.H5);
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ld1 ld1Var = this.z1;
        if (ld1Var != null) {
            ld1Var.f(null);
            md1 md1Var = ld1Var.c;
            if (md1Var != null) {
                md1Var.e();
                ld1Var.c = null;
            }
            ld1Var.a.i(false);
        }
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.H5);
    }

    @Override // lua, kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.J1 != null) {
            int measuredHeight = ul.Q1() ? i6 - this.J1.getMeasuredHeight() : (J() + i6) - this.J1.getMeasuredHeight();
            w44 w44Var = this.J1;
            w44Var.layout(0, measuredHeight, w44Var.getMeasuredWidth(), this.J1.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.v0 ? 0 : ul.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        b36 b36Var = this.w0;
        int ceil = (int) Math.ceil((i5 - b36Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + to9.w(8.0f, (((i6 - currentActionBarHeight) - ul.M(48.0f)) - b36Var.getMeasuredHeight()) / 2, i7);
        b36Var.layout(ceil, additionalTop, b36Var.getMeasuredWidth() + ceil, b36Var.getMeasuredHeight() + additionalTop);
        vb vbVar = this.x0;
        vbVar.layout(ceil, additionalTop, vbVar.getMeasuredWidth() + ceil, vbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = b36Var.getMeasuredWidth();
        c36 c36Var = this.z0;
        int measuredWidth2 = ((measuredWidth - c36Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((b36Var.getMeasuredHeight() - c36Var.getMeasuredHeight()) / 2) + additionalTop;
        c36Var.layout(measuredWidth2, measuredHeight2, c36Var.getMeasuredWidth() + measuredWidth2, c36Var.getMeasuredHeight() + measuredHeight2);
        avb avbVar = this.A0;
        if (avbVar != null) {
            avbVar.layout(measuredWidth2, measuredHeight2, c36Var.getMeasuredWidth() + measuredWidth2, c36Var.getMeasuredHeight() + measuredHeight2);
        }
        b6 b6Var = this.y0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        gd1 gd1Var;
        this.p0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((ul.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - ul.M(48.0f);
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - ul.M(48.0f);
            f = size;
        }
        float f2 = size;
        float floor = (float) Math.floor((f2 * currentActionBarHeight) / f);
        float f3 = currentActionBarHeight2;
        if (floor > f3) {
            f2 = (float) Math.floor((f * f3) / currentActionBarHeight);
            floor = f3;
        }
        int i3 = (int) f2;
        int i4 = (int) floor;
        this.w0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        float f4 = f2 / this.r0.a;
        this.q0 = f4;
        c36 c36Var = this.z0;
        c36Var.setScaleX(f4);
        c36Var.setScaleY(this.q0);
        c36Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, TLObject.FLAG_30));
        avb avbVar = this.A0;
        if (avbVar != null) {
            avbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, TLObject.FLAG_30));
            this.A0.setScaleX(this.q0);
            this.A0.setScaleY(this.q0);
        }
        z0();
        this.y0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.C0, i, i2);
        measureChild(this.L0, i, i2);
        ld1 ld1Var = this.z1;
        if (ld1Var != null && (gd1Var = ld1Var.e) != null) {
            gd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.E0, i, i2);
        measureChild(this.D0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.N1), TLObject.FLAG_30));
        FrameLayout frameLayout = this.B0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), ul.M(12.0f) + ul.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.p0 = false;
        if (ul.M(20.0f) >= 0 && !this.K1 && !this.M1) {
            this.p0 = true;
            d0();
            this.p0 = false;
        }
        if (ul.M(20.0f) < 0) {
            d0();
        }
        w44 w44Var = this.J1;
        if (w44Var != null) {
            measureChild(w44Var, i, i2);
        }
    }

    @Override // l64
    public final boolean p() {
        return !this.t0;
    }

    public final void p0(float f) {
        this.c0 = f;
        this.B0.setTranslationY(-f);
        this.C0.setTranslationY(f);
    }

    public final void r0(float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        this.i0 = f;
        this.n0 = f4;
        this.o0 = f5;
        this.j0 = f2;
        this.k0 = f3;
        this.l0 = f2;
        float f11 = f3 + 0.0f;
        this.m0 = f11;
        int i = 0;
        while (i < 4) {
            View view = i == 0 ? this.z0 : i == 1 ? this.y0 : i == 2 ? this.w0 : this.x0;
            us6 us6Var = this.h0;
            if (us6Var != null) {
                float f12 = us6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = us6Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (us6Var.e * r12)), f5 / ((int) (us6Var.f * r13)));
                f7 = f12 * max;
                float C = pvb.C(us6Var.a, measuredWidth, f, max);
                float f13 = us6Var.c;
                f8 = (C * f13) + f2;
                f6 = 1.0f;
                f9 = (us6Var.b * measuredHeight * f * max * f13) + f11;
                f10 = us6Var.d + i2;
            } else {
                f6 = 1.0f;
                f7 = i == 0 ? this.q0 * 1.0f : 1.0f;
                f8 = f2;
                f9 = f11;
                f10 = 0.0f;
            }
            float f14 = ((-this.N1) / 2.0f) + f9;
            float f15 = f * f7;
            if (Float.isNaN(f15)) {
                f15 = f6;
            }
            view.setScaleX(f15);
            view.setScaleY(f15);
            view.setTranslationX(f8);
            view.setTranslationY(f14);
            view.setRotation(f10);
            view.invalidate();
            i++;
        }
        z0();
        invalidate();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p0) {
            return;
        }
        super.requestLayout();
    }

    @Override // b28
    public final void s(z11 z11Var) {
        boolean z = z11Var instanceof t11;
        t38 t38Var = this.L0;
        if (z || (z11Var instanceof v11)) {
            t38Var.b(0.4f, 1.75f);
        } else {
            t38Var.b(0.05f, 1.0f);
        }
        t38Var.setDrawCenter(!(z11Var instanceof y11));
        b36 b36Var = this.w0;
        if (b36Var.getCurrentBrush() instanceof y11) {
            this.K0 = true;
        }
        b36Var.setBrush(z11Var);
        znb znbVar = this.k1;
        int i = znbVar.a;
        znbVar.a = pd8.e(this.p1).c();
        znbVar.c = this.M0.get();
        o0(znbVar, Integer.valueOf(i));
        this.x0.invalidate();
    }

    public final void s0(final boolean z) {
        if (this.l1 != z) {
            this.l1 = z;
            jxa jxaVar = this.m1;
            if (jxaVar != null) {
                jxaVar.d();
            }
            jxa jxaVar2 = new jxa(new ao4(z ? 0.0f : 1000.0f));
            this.m1 = jxaVar2;
            kxa kxaVar = new kxa();
            kxaVar.i = z ? 1000.0f : 0.0f;
            kxaVar.b(1250.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            byte b = 1;
            final boolean[] zArr = {this.L1 || this.K1};
            final float translationY = this.C0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.m1.b(new yu3() { // from class: s26
                @Override // yu3
                public final void a(jxa jxaVar3, float f, float f2) {
                    i36 i36Var = i36.this;
                    e36 e36Var = i36Var.C0;
                    float f3 = f / 1000.0f;
                    i36Var.n1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(i36Var.n1, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(i36Var.n1, 0.25f) / 0.25f));
                    d36 d36Var = i36Var.g1;
                    float f5 = i36Var.n1;
                    boolean z2 = z;
                    d36Var.I1(z2, f5);
                    i36Var.b0.setProgress(i36Var.n1);
                    i36Var.a0.setProgress(i36Var.n1);
                    i36Var.F0.setTranslationY(ul.M(32.0f) * i36Var.n1);
                    if (zArr[0]) {
                        float f6 = i36Var.n1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        e36Var.setTranslationY(translationY - ((ul.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    e36Var.invalidate();
                    if (viewGroup == i36Var.U0) {
                        i36Var.D0.invalidate();
                    }
                }
            });
            this.m1.a(new q26(this, z, b));
            this.m1.h();
            if (z) {
                d36 d36Var = this.g1;
                d36Var.setVisibility(0);
                d36Var.setSelectedColorIndex(pd8.e(this.p1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(lm0 lm0Var) {
        lm0Var.r(ul.M(4.0f));
        this.G1 = lm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.w1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.G0 == 0) {
            this.L0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.u1 = runnable;
    }

    @Override // x18
    public final void t() {
        c26 c26Var;
        if (!this.L1 && !this.K1) {
            Z(true);
            return;
        }
        boolean z = this.K1;
        if (z && (c26Var = ((zi8) this).T1.L1) != null) {
            c26Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            n64 n64Var = this.s0;
            if (n64Var instanceof ktb) {
                ul.G3(((ktb) n64Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        z18 z18Var = this.U0;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            o02 emojiButton = z18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(m02.e, true);
            }
            w44 w44Var = this.J1;
            if (w44Var != null) {
                this.K1 = false;
                if (ul.D || ul.E) {
                    w44Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.N1 = 0;
            }
            c26 c26Var = ((zi8) this).T1.L1;
            if (c26Var != null) {
                c26Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        w44 w44Var2 = this.J1;
        boolean z = w44Var2 != null && w44Var2.getVisibility() == 0;
        w44 w44Var3 = this.J1;
        if (w44Var3 != null && w44Var3.d1 != uic.t0) {
            removeView(w44Var3);
            w44Var3 = null;
            this.J1 = null;
        }
        if (w44Var3 == null) {
            w44 w44Var4 = new w44(null, true, false, false, getContext(), false, null, null, true, this.q1, false, false);
            this.J1 = w44Var4;
            w44Var4.V0 = true;
            w44Var4.setVisibility(8);
            if (ul.Q1()) {
                this.J1.setForseMultiwindowLayout(true);
            }
            this.J1.setDelegate(new a36(this));
            addView(this.J1);
        }
        this.J1.setVisibility(0);
        this.K1 = true;
        w44 w44Var5 = this.J1;
        if (this.O1 <= 0) {
            if (ul.Q1()) {
                this.O1 = ul.M(150.0f);
            } else {
                this.O1 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
            }
        }
        int i2 = this.P1;
        if (i2 <= 0) {
            if (ul.Q1()) {
                i2 = ul.M(150.0f);
                this.P1 = i2;
            } else {
                i2 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
                this.P1 = i2;
            }
        }
        Point point = ul.q;
        if (point.x <= point.y) {
            i2 = this.O1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w44Var5.getLayoutParams();
        layoutParams.height = i2;
        w44Var5.setLayoutParams(layoutParams);
        if (!ul.E && !ul.Q1()) {
            n64 n64Var = this.s0;
            if (n64Var instanceof ktb) {
                ul.v1(((ktb) n64Var).getEditText());
            }
        }
        this.N1 = i2;
        requestLayout();
        c26 c26Var2 = ((zi8) this).T1.L1;
        if (c26Var2 != null) {
            c26Var2.a();
        }
        o02 emojiButton2 = z18Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(m02.d, true);
        }
        getHeight();
        if (z || this.L1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N1, 0.0f);
        ofFloat.addUpdateListener(new n26(this, b2));
        ofFloat.addListener(new z26(this, b));
        ofFloat.start();
    }

    @Override // l64
    public final void u(float f, float f2, float[] fArr) {
        Point point = ul.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) er8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, i36 i36Var, int i, int i2, int i3) {
        o8 o8Var = this.r1;
        if (o8Var != null && o8Var.isShowing()) {
            this.r1.d(true);
            return;
        }
        if (this.s1 == null) {
            this.t1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.q1);
            this.s1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.s1.setBackgroundColor(-14145495);
            this.s1.setOnTouchListener(new c7(this, (byte) 8));
            this.s1.setDispatchKeyEventListener(new p26(this));
            this.s1.setShownFromBottom(true);
        }
        this.s1.d();
        runnable.run();
        if (this.r1 == null) {
            o8 o8Var2 = new o8(this.s1, -2, -2);
            this.r1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.r1.setOutsideTouchable(true);
            this.r1.setClippingEnabled(true);
            this.r1.setInputMethodMode(2);
            this.r1.setSoftInputMode(0);
            this.r1.getContentView().setFocusableInTouchMode(true);
            this.r1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.s1.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
        this.r1.setFocusable(true);
        this.r1.showAtLocation(i36Var, i, i2 - (this.s1.getMeasuredWidth() / 2), i3 - this.s1.getMeasuredHeight());
        o8.i(this.s1);
    }

    @Override // kua, kvb
    public final void updateColors() {
        this.o1.setColor(-15132391);
    }

    @Override // l64
    public final int[] v(n64 n64Var) {
        return b0(n64Var);
    }

    public final void v0(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            jxa jxaVar = this.f1;
            if (jxaVar != null) {
                jxaVar.d();
            }
            jxa jxaVar2 = new jxa(new ao4(z ? 0.0f : 1000.0f));
            this.f1 = jxaVar2;
            kxa kxaVar = new kxa();
            kxaVar.i = z ? 1000.0f : 0.0f;
            kxaVar.b(1250.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            byte b = 0;
            if (z) {
                k28 k28Var = this.V0;
                k28Var.setAlpha(0.0f);
                k28Var.setVisibility(0);
            }
            this.f1.b(new l20(this, (byte) 5));
            this.f1.a(new q26(this, z, b));
            this.f1.h();
        }
    }

    @Override // b28
    public final pd8 w() {
        return pd8.e(this.p1);
    }

    public final void w0() {
        ld1 ld1Var = this.z1;
        if (ld1Var != null) {
            ld1Var.b.c();
            md1 md1Var = ld1Var.c;
            if (md1Var != null) {
                md1Var.e();
                ld1Var.c = null;
            }
        }
        this.w0.h();
        this.z0.setVisibility(8);
        this.y0.setVisibility(8);
        this.g0.postRunnable(new no3((byte) 20));
    }

    public final PointF x0(n64 n64Var) {
        us6 us6Var = this.h0;
        float f = us6Var != null ? 200.0f / us6Var.c : 200.0f;
        if (n64Var != null) {
            PointF position = n64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = us6Var != null ? 100.0f / us6Var.c : 100.0f;
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                c36 c36Var = this.z0;
                if (i >= c36Var.getChildCount()) {
                    break;
                }
                View childAt = c36Var.getChildAt(i);
                if (childAt instanceof n64) {
                    PointF position2 = ((n64) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return V;
            }
            V = new PointF(V.x + f, V.y + f);
        }
    }

    public final void y0(int i) {
        if (this.G0 == i || this.H0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.G0;
        ViewGroup viewGroup = this.U0;
        ViewGroup viewGroup2 = this.T0;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.H0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.p1;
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
        znb znbVar = this.k1;
        znbVar.a = c;
        this.y1 = i != 2;
        o0(znbVar, null);
        this.y1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.J0 = duration;
        duration.setInterpolator(n63.f);
        this.J0.addUpdateListener(new id(this, viewGroup3, viewGroup4, (byte) 3));
        this.J0.addListener(new lr1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.J0.start();
    }

    @Override // b28
    public final void z() {
        u0(new m26(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            c36 c36Var = this.z0;
            if (i >= c36Var.getChildCount()) {
                return;
            }
            View childAt = c36Var.getChildAt(i);
            if (childAt != this.s0) {
                if (childAt instanceof n64) {
                    n64 n64Var = (n64) childAt;
                    if (!n64Var.n0 && n64Var.l0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((n64) childAt).m();
            i++;
        }
    }

    @Override // l64
    public final void B(boolean z) {
    }

    @Override // l64
    public final void C() {
    }

    @Override // l64
    public final void d(boolean z) {
    }

    @Override // l64
    public final void e(boolean z) {
    }

    @Override // l64
    public final void f() {
    }

    @Override // l64
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // l64
    public final void j(boolean z) {
    }

    @Override // l64
    public final void x() {
    }
}
