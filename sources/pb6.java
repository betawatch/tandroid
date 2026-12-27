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
import java.io.Serializable;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class pb6 extends d5b implements cb8, ab4, ya8, b5b, m28 {
    public final ib6 A0;
    public final rm8 A1;
    public final wb B0;
    public boolean B1;
    public final b6 C0;
    public float C1;
    public final jb6 D0;
    public boolean D1;
    public opd E0;
    public final df1 E1;
    public final kb6 F0;
    public db6 F1;
    public final lb6 G0;
    public final jc5 G1;
    public final kb6 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final go I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public eo0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public i94 O1;
    public final vc8 P0;
    public boolean P1;
    public final gk3 Q0;
    public boolean Q1;
    public ArrayList R0;
    public boolean R1;
    public final int S0;
    public int S1;
    public BigInteger T0;
    public int T1;
    public TextView U0;
    public int U1;
    public TextView V0;
    public int V1;
    public TextView W0;
    public boolean W1;
    public final db8 X0;
    public final ab8 Y0;
    public final lb8 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final qa8 e0;
    public final TextView e1;
    public final va8 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final zbe j0;
    public boolean j1;
    public final jv3 k0;
    public a8b k1;
    public final x07 l0;
    public final bb6 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final ezb p1;
    public float q0;
    public boolean q1;
    public float r0;
    public a8b r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public w4b v0;
    public final pa6 v1;
    public cb4 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [int] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, np8] */
    /* JADX WARN: Type inference failed for: r1v22, types: [ynd] */
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, fb6, gmb] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, kb6] */
    /* JADX WARN: Type inference failed for: r26v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, b5b, c5b, cb8, pb6, ya8] */
    /* JADX WARN: Type inference failed for: r5v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [pa6] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v58 */
    public pb6(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, x07 x07Var, qp8 qp8Var, final bqd bqdVar) {
        super(context, activity);
        byte b;
        df1 df1Var;
        int i3;
        int i4;
        l24[] l24VarArr;
        if1 if1Var;
        boolean z = false;
        this.K0 = 0;
        this.L0 = -1;
        final bs8 bs8Var = (bs8) this;
        this.Q0 = new gk3((Object) bs8Var, (byte) 18);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        ezb ezbVar = new ezb(1.0f, 0.016773745f, -1);
        this.p1 = ezbVar;
        this.t1 = new Paint(1);
        jc5 jc5Var = new jc5(bs8Var, (byte) 5);
        this.G1 = jc5Var;
        this.H1 = false;
        this.I1 = new go(350L, (View) this, c93.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        byte b2 = 20;
        new t04(bs8Var, b2);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            b = 2;
            df1Var = new df1(captionsVideoFile, jc5Var);
        } else {
            b = 2;
            df1Var = null;
        }
        this.E1 = df1Var;
        byte b3 = 4;
        if (df1Var != null) {
            df1Var.d = new k46(bs8Var, b3);
        }
        this.v1 = new bqd() { // from class: pa6
            @Override // bqd
            public final boolean a() {
                return fqd.I.o();
            }

            @Override // bqd
            public final ColorFilter b() {
                return fqd.p3;
            }

            @Override // bqd
            public final Paint c(String str) {
                return fqd.W0(str);
            }

            @Override // bqd
            public final fqa d() {
                return fqd.X;
            }

            @Override // bqd
            public final boolean e() {
                return pwa.B0;
            }

            @Override // bqd
            public final int f(int i5) {
                return h(i5);
            }

            @Override // bqd
            public final boolean g() {
                return false;
            }

            @Override // bqd
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // bqd
            public final int h(int i5) {
                if (i5 == fqd.A8) {
                    return -14145495;
                }
                if (i5 == fqd.y8) {
                    return -1;
                }
                if (i5 == fqd.b5) {
                    return -14737633;
                }
                if (i5 == fqd.d5) {
                    return -592138;
                }
                if (i5 == fqd.l5) {
                    return -8553091;
                }
                if (i5 == fqd.tf) {
                    return -16777216;
                }
                if (i5 == fqd.wf) {
                    return -1610612736;
                }
                if (i5 == fqd.zf || i5 == fqd.Df || i5 == fqd.yf) {
                    return -9539985;
                }
                if (i5 == fqd.A6) {
                    return -1;
                }
                int i6 = fqd.vi;
                if (i5 == i6) {
                    return -11754001;
                }
                if (i5 == fqd.c6) {
                    return 536870911;
                }
                if (i5 == fqd.oi || i5 == fqd.ni || i5 == fqd.pi) {
                    return -1;
                }
                if (i5 == fqd.qi) {
                    return 352321535;
                }
                if (i5 == fqd.vf || i5 == i6) {
                    return -7895161;
                }
                if (i5 == fqd.uf) {
                    return 780633991;
                }
                if (i5 == fqd.U6) {
                    return -15921907;
                }
                if (i5 == fqd.g7) {
                    return -12500671;
                }
                if (i5 == fqd.f7) {
                    return -13133079;
                }
                if (i5 == fqd.h7) {
                    return -1;
                }
                if (i5 == fqd.X5) {
                    return -15198183;
                }
                if (i5 == fqd.X6) {
                    return -16777216;
                }
                bqd bqdVar2 = bqd.this;
                return bqdVar2 != null ? bqdVar2.h(i5) : fqd.v0(null, i5, false);
            }

            @Override // bqd
            public final int j(int i5) {
                return h(i5);
            }

            @Override // bqd
            public final void i(int i5, int i6) {
            }
        };
        this.l0 = x07Var;
        this.z0 = context instanceof BubbleActivity;
        rm8 e = rm8.e(i);
        this.A1 = e;
        e.i(0, true);
        ezbVar.a = e.c();
        ezbVar.c = e.i;
        jv3 jv3Var = new jv3("Paint", true);
        this.k0 = jv3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        zbe zbeVar = new zbe();
        this.j0 = zbeVar;
        zbeVar.a = new s55(bs8Var, b2);
        ib6 ib6Var = new ib6(bs8Var, context, new cd8(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = ib6Var;
        ib6Var.setDelegate(new si4(bs8Var, qp8Var, z, (byte) 9));
        ib6Var.setUndoStore(zbeVar);
        ib6Var.setQueue(jv3Var);
        ib6Var.setVisibility(4);
        addView(ib6Var, hyg.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, bs8Var);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, hyg.e(-1, -1, 51));
        jb6 jb6Var = new jb6(bs8Var, context, new al3((Object) bs8Var, (byte) 15));
        this.D0 = jb6Var;
        addView(jb6Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            if1 if1Var2 = null;
            while (i5 < size) {
                bie bieVar = (bie) arrayList.get(i5);
                byte b4 = bieVar.a;
                if (b4 == 0) {
                    ?? Y = Y(bieVar.C, bieVar.B, z);
                    if ((bieVar.b & 2) != 0) {
                        Y.r(z);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = bieVar.q;
                    layoutParams.height = bieVar.r;
                    i4 = size;
                    i3 = i5;
                    if1Var = Y;
                } else if (b4 != 11) {
                    i3 = i5;
                    if (b4 == 1) {
                        ?? Z = Z(z);
                        Z.setType(bieVar.b);
                        Z.setTypeface(bieVar.n);
                        Z.setBaseFontSize(bieVar.m);
                        SpannableString spannableString = new SpannableString(bieVar.j);
                        ArrayList arrayList2 = bieVar.k;
                        int size2 = arrayList2.size();
                        ?? r5 = arrayList2;
                        for (?? r12 = z; r12 < size2; r12++) {
                            aie aieVar = (aie) r5.get(r12);
                            Object obj = r5;
                            ao aoVar = new ao(aieVar.document_id, Z.getFontMetricsInt());
                            int i6 = aieVar.offset;
                            spannableString.setSpan(aoVar, i6, aieVar.length + i6, 33);
                            size = size;
                            r5 = obj;
                        }
                        i4 = size;
                        CharSequence m = o24.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (l24VarArr = (l24[]) ((Spanned) m).getSpans(0, m.length(), l24.class)) != null) {
                            for (l24 l24Var : l24VarArr) {
                                l24Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        r0(Z, bieVar.p);
                        ezb swatch = Z.getSwatch();
                        swatch.a = bieVar.l;
                        Z.setSwatch(swatch);
                        if1Var = Z;
                    } else {
                        i4 = size;
                        byte b5 = b;
                        if (b4 == b5) {
                            ?? X = X(bieVar.j, false);
                            X.G0 = false;
                            if ((bieVar.b & b5) != 0) {
                                X.r(false);
                            }
                            if ((bieVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = bieVar.q;
                            layoutParams2.height = bieVar.r;
                            if1Var = X;
                        } else {
                            i5 = i3 + 1;
                            size = i4;
                            z = false;
                            b = 2;
                        }
                    }
                } else if (if1Var2 != null) {
                    i3 = i5;
                    if1Var2.u(bieVar.V, bieVar.W, bieVar.j, bieVar.X);
                    i4 = size;
                    i5 = i3 + 1;
                    size = i4;
                    z = false;
                    b = 2;
                } else {
                    i3 = i5;
                    if1 W = W();
                    W.setType(bieVar.b);
                    W.setTypeface(bieVar.n);
                    W.setBaseFontSize(bieVar.m);
                    r0(W, bieVar.p);
                    ezb swatch2 = W.getSwatch();
                    swatch2.a = bieVar.l;
                    W.setSwatch(swatch2);
                    W.u(bieVar.V, bieVar.W, bieVar.j, bieVar.X);
                    i4 = size;
                    if1Var2 = W;
                    if1Var = W;
                }
                if1Var.setX((bieVar.c * this.v0.a) - (((1.0f - bieVar.v) * bieVar.q) / 2.0f));
                if1Var.setY((bieVar.d * this.v0.b) - (((1.0f - bieVar.v) * bieVar.r) / 2.0f));
                if1Var.setPosition(new PointF((bieVar.q / 2.0f) + if1Var.getX(), (bieVar.r / 2.0f) + if1Var.getY()));
                if1Var.setScale(bieVar.v);
                if1Var.setRotation((float) (((-bieVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i3 + 1;
                size = i4;
                z = false;
                b = 2;
            }
        }
        this.D0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 19);
        this.C0 = b6Var;
        addView(b6Var);
        ?? kb6Var = new kb6(bs8Var, context, (byte) 0);
        this.F0 = kb6Var;
        kb6Var.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        kb6Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(kb6Var, hyg.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        imageView.setBackground(fqd.d0(1090519039, 1, -1));
        final byte b6 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qa6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b7 = b6;
                bs8 bs8Var2 = bs8Var;
                switch (b7) {
                    case 0:
                        ib6 ib6Var2 = bs8Var2.A0;
                        if (ib6Var2 != null && (ib6Var2.getCurrentBrush() instanceof n31)) {
                            ib6Var2.b();
                            bs8Var2.X0.setSelectedIndex(1);
                            bs8Var2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            bs8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        ib6 ib6Var3 = bs8Var2.A0;
                        zbe zbeVar2 = bs8Var2.j0;
                        if (zbeVar2.a()) {
                            if (ib6Var3 != null && (ib6Var3.getCurrentBrush() instanceof n31)) {
                                ib6Var3.b();
                                bs8Var2.X0.setSelectedIndex(1);
                                bs8Var2.s((o31) o31.a.get(0));
                            }
                            ib6Var3.a();
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            bs8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        cb4 cb4Var = bs8Var2.w0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (bs8Var2.P1) {
                            bs8Var2.d0(false);
                        }
                        bs8Var2.n0(bs8Var2.w0);
                        bs8Var2.o0(null, true);
                        break;
                    default:
                        bs8Var2.o0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        kb6Var.addView(imageView, hyg.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(fqd.d0(822083583, 7, -1));
        linearLayout.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, hyg.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, hyg.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new o30((byte) 8));
        kb6Var.addView(linearLayout, hyg.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(fqd.d0(822083583, 7, -1));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setText(oo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        final byte b7 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: qa6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b7;
                bs8 bs8Var2 = bs8Var;
                switch (b72) {
                    case 0:
                        ib6 ib6Var2 = bs8Var2.A0;
                        if (ib6Var2 != null && (ib6Var2.getCurrentBrush() instanceof n31)) {
                            ib6Var2.b();
                            bs8Var2.X0.setSelectedIndex(1);
                            bs8Var2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            bs8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        ib6 ib6Var3 = bs8Var2.A0;
                        zbe zbeVar2 = bs8Var2.j0;
                        if (zbeVar2.a()) {
                            if (ib6Var3 != null && (ib6Var3.getCurrentBrush() instanceof n31)) {
                                ib6Var3.b();
                                bs8Var2.X0.setSelectedIndex(1);
                                bs8Var2.s((o31) o31.a.get(0));
                            }
                            ib6Var3.a();
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            bs8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        cb4 cb4Var = bs8Var2.w0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (bs8Var2.P1) {
                            bs8Var2.d0(false);
                        }
                        bs8Var2.n0(bs8Var2.w0);
                        bs8Var2.o0(null, true);
                        break;
                    default:
                        bs8Var2.o0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        kb6Var.addView(textView2, hyg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(fqd.d0(822083583, 7, -1));
        textView3.setText(oo6.M0(2131752024, null));
        textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 16.0f);
        final byte b8 = 2;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: qa6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b8;
                bs8 bs8Var2 = bs8Var;
                switch (b72) {
                    case 0:
                        ib6 ib6Var2 = bs8Var2.A0;
                        if (ib6Var2 != null && (ib6Var2.getCurrentBrush() instanceof n31)) {
                            ib6Var2.b();
                            bs8Var2.X0.setSelectedIndex(1);
                            bs8Var2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            bs8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        ib6 ib6Var3 = bs8Var2.A0;
                        zbe zbeVar2 = bs8Var2.j0;
                        if (zbeVar2.a()) {
                            if (ib6Var3 != null && (ib6Var3.getCurrentBrush() instanceof n31)) {
                                ib6Var3.b();
                                bs8Var2.X0.setSelectedIndex(1);
                                bs8Var2.s((o31) o31.a.get(0));
                            }
                            ib6Var3.a();
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            bs8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        cb4 cb4Var = bs8Var2.w0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (bs8Var2.P1) {
                            bs8Var2.d0(false);
                        }
                        bs8Var2.n0(bs8Var2.w0);
                        bs8Var2.o0(null, true);
                        break;
                    default:
                        bs8Var2.o0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        kb6Var.addView(textView3, hyg.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(fqd.d0(822083583, 7, -1));
        textView4.setText(oo6.M0(2131751277, null));
        textView4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 16.0f);
        final byte b9 = 3;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: qa6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b9;
                bs8 bs8Var2 = bs8Var;
                switch (b72) {
                    case 0:
                        ib6 ib6Var2 = bs8Var2.A0;
                        if (ib6Var2 != null && (ib6Var2.getCurrentBrush() instanceof n31)) {
                            ib6Var2.b();
                            bs8Var2.X0.setSelectedIndex(1);
                            bs8Var2.s((o31) o31.a.get(0));
                            break;
                        } else {
                            bs8Var2.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        ib6 ib6Var3 = bs8Var2.A0;
                        zbe zbeVar2 = bs8Var2.j0;
                        if (zbeVar2.a()) {
                            if (ib6Var3 != null && (ib6Var3.getCurrentBrush() instanceof n31)) {
                                ib6Var3.b();
                                bs8Var2.X0.setSelectedIndex(1);
                                bs8Var2.s((o31) o31.a.get(0));
                            }
                            ib6Var3.a();
                            zbeVar2.c.clear();
                            zbeVar2.b.clear();
                            an.h3(new u6e(zbeVar2, (byte) 5));
                            bs8Var2.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        cb4 cb4Var = bs8Var2.w0;
                        if (cb4Var instanceof ynd) {
                            an.x1(((ynd) cb4Var).getFocusedView());
                        }
                        if (bs8Var2.P1) {
                            bs8Var2.d0(false);
                        }
                        bs8Var2.n0(bs8Var2.w0);
                        bs8Var2.o0(null, true);
                        break;
                    default:
                        bs8Var2.o0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        kb6Var.addView(textView4, hyg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        lb6 lb6Var = new lb6(bs8Var, context);
        this.G0 = lb6Var;
        lb6Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), 0);
        lb6Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(lb6Var, hyg.e(-1, q28.o1, 80));
        db8 db8Var = new db8(context, bitmap2 != null);
        this.X0 = db8Var;
        db8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        db8Var.setDelegate(this);
        db8Var.setSelectedIndex(1);
        lb6Var.addView(db8Var, hyg.c(48.0f, -1));
        ab8 ab8Var = new ab8(context);
        this.Y0 = ab8Var;
        ab8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        ab8Var.setVisibility(8);
        ab8Var.setDelegate(this);
        ab8Var.setAlignment(rm8.e(i).g);
        lb6Var.addView(ab8Var, hyg.c(48.0f, -1));
        kb6 kb6Var2 = new kb6(bs8Var, context, (byte) 1);
        this.H0 = kb6Var2;
        addView(kb6Var2, hyg.c(-1.0f, -1));
        lb8 lb8Var = new lb8(context);
        this.Z0 = lb8Var;
        lb8Var.setVisibility(8);
        lb8Var.setOnItemClickListener(new to4(bs8Var, (byte) 9));
        ab8Var.setTypefaceListView(lb8Var);
        kb6Var2.addView(lb8Var, hyg.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, an.M(1.0f)));
        this.h1.setColor(fqd.u0(fqd.A8, this.v1));
        bb6 bb6Var = new bb6(bs8Var, context);
        this.l1 = bb6Var;
        bb6Var.setVisibility(8);
        bb6Var.setColorPalette(rm8.e(i));
        bb6Var.setColorListener(new ra6(bs8Var, (byte) 0));
        lb6Var.addView(bb6Var, hyg.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qa8 qa8Var = new qa8(context);
        this.e0 = qa8Var;
        qa8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qa8Var.setBackground(fqd.d0(1090519039, 1, -1));
        lb6Var.addView(qa8Var, hyg.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        va8 va8Var = new va8(context);
        this.f0 = va8Var;
        va8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        va8Var.setBackground(fqd.d0(1090519039, 1, -1));
        va8Var.setOnClickListener(new k75(bs8Var, context, bitmap2, (byte) 5));
        lb6Var.addView(va8Var, hyg.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        vc8 vc8Var = new vc8(context);
        this.P0 = vc8Var;
        vc8Var.setColorSwatch(this.p1);
        vc8Var.setRenderView(this.A0);
        vc8Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        vc8Var.setOnUpdate(new e53((Object) bs8Var, i, (byte) 18));
        addView(vc8Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, hyg.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(an.M(2.0f));
        p0(this.p1, null);
        s((o31) o31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = an.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), an.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.K0 == 2 ? this.Y0 : this.X0;
    }

    private int getFrameRotation() {
        int i = this.S0;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private w4b getPaintingSize() {
        w4b w4bVar = this.v0;
        if (w4bVar != null) {
            return w4bVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = pwa.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        w4b w4bVar2 = new w4b(width, height);
        float f = i;
        w4bVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        w4bVar2.b = floor;
        if (floor > f) {
            w4bVar2.b = f;
            w4bVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = w4bVar2;
        return w4bVar2;
    }

    public static void r0(ynd yndVar, int i) {
        yndVar.setAlign(i);
        int i2 = 2;
        yndVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = oo6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        yndVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        ezb ezbVar = this.p1;
        int i2 = ezbVar.a;
        ezbVar.a = i;
        p0(ezbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cp(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        cb4 cb4Var = this.w0;
        if (cb4Var instanceof ynd) {
            ((ynd) cb4Var).setType(i);
        }
        rm8 e = rm8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(cb4 cb4Var) {
        boolean z = cb4Var instanceof if1;
        vc8 vc8Var = this.P0;
        if (z) {
            vc8Var.b(0.3f, 1.1f);
        } else {
            vc8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, hyg.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(oo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = fqd.c6;
        pa6 pa6Var = this.v1;
        hrd.R(textView2, fqd.d0(fqd.u0(i, pa6Var), 7, -1), null, hrd.M(i), pa6Var);
        this.U0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(an.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new oa6(this, (byte) 0));
        this.J0.addView(this.U0, hyg.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(oo6.M0(2131746841, null).toUpperCase());
        hrd.R(this.V0, fqd.d0(fqd.u0(i, pa6Var), 7, -1), null, hrd.M(i), pa6Var);
        this.V0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.V0.setOnClickListener(new oa6(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(an.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, hyg.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(oo6.M0(2131746840, null).toUpperCase());
        hrd.R(this.W0, fqd.d0(fqd.u0(i, pa6Var), 7, -1), null, hrd.M(i), pa6Var);
        this.W0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(an.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new oa6(this, (byte) 4));
        this.J0.addView(this.W0, hyg.p(0, -2, 1.0f, 16));
    }

    @Override // ab4
    public final void A(cb4 cb4Var) {
        int[] b0 = b0(cb4Var);
        v0(new za6(this, cb4Var, (byte) 2), this, 51, b0[0], b0[1] - an.M(32.0f));
    }

    public final void A0() {
        int i = 0;
        while (true) {
            jb6 jb6Var = this.D0;
            if (i >= jb6Var.getChildCount()) {
                return;
            }
            View childAt = jb6Var.getChildAt(i);
            if (childAt != this.w0) {
                if (childAt instanceof cb4) {
                    cb4 cb4Var = (cb4) childAt;
                    if (!cb4Var.q0 && cb4Var.o0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((cb4) childAt).m();
            i++;
        }
    }

    @Override // ya8
    public final void D() {
        w0(true);
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > an.M(50.0f) && this.Q1 && !an.E && !an.S1()) {
            if (z) {
                this.U1 = i;
                wp7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                wp7.f1().edit().putInt("kbd_height", this.T1).commit();
            }
        }
        if (this.P1) {
            int i2 = z ? this.U1 : this.T1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = an.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                ia6 ia6Var = ((bs8) this).Y1.O1;
                if (ia6Var != null) {
                    ia6Var.a();
                }
                getHeight();
            }
        }
        if (this.V1 == i && this.W1 == z) {
            getHeight();
            return;
        }
        this.V1 = i;
        this.W1 = z;
        boolean z4 = this.Q1;
        cb4 cb4Var = this.w0;
        if (cb4Var instanceof ynd) {
            z2 = ((ynd) cb4Var).getEditText().isFocused() && i > 0;
            this.Q1 = z2;
        } else {
            this.Q1 = false;
            z2 = false;
        }
        if (z2 && this.P1) {
            u0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            ia6 ia6Var2 = ((bs8) this).Y1.O1;
            if (ia6Var2 != null) {
                ia6Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new za6(this, (cb4) view, (byte) 1)).start();
    }

    public final PointF V() {
        w4b paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) g09.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final if1 W() {
        ((bs8) this).Y1.k0.isFocusable();
        w4b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        if1 if1Var = new if1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new ezb(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        sa6 sa6Var = new sa6(this, (byte) 2);
        if1Var.B0 = (int) (0.5f * f);
        if1Var.C0 = (int) (f * 2.0f);
        if1Var.D0 = sa6Var;
        final byte b = 1;
        if1Var.E0 = true;
        if1Var.setStickyX(2);
        if1Var.setDelegate(this);
        if1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        if1Var.setTypeface(rm8.e(this.u1).j);
        if1Var.setType(3);
        df1 df1Var = this.E1;
        if (df1Var != null) {
            df1Var.b(if1Var);
        } else {
            final jc5 jc5Var = this.G1;
            Objects.requireNonNull(jc5Var);
            if1Var.setPositionProvider(new s55((Object) jc5Var, (byte) 22));
            final byte b2 = 0;
            if1Var.setOnEditing(new ege() { // from class: ab6
                @Override // ege
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            jc5Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            jc5Var.I0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            if1Var.setOnSeek(new ege() { // from class: ab6
                @Override // ege
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            jc5Var.r(((Boolean) obj).booleanValue());
                            break;
                        default:
                            jc5Var.I0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.D0.addView(if1Var, hyg.c(-2.0f, -2));
        r0(if1Var, 1);
        x07 x07Var = this.l0;
        if (x07Var != null) {
            if1Var.j(1.0f / x07Var.c);
            if1Var.f(-(x07Var.k + x07Var.d));
        }
        return if1Var;
    }

    public final np8 X(String str, boolean z) {
        float f;
        w4b w4bVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            lk4.g(e, true);
            f = 1.0f;
        }
        jb6 jb6Var = this.D0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(jb6Var.getMeasuredWidth() * 0.5d);
            w4bVar = new w4b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(jb6Var.getMeasuredHeight() * 0.5d);
            w4bVar = new w4b(f * floor2, floor2);
        }
        w4b w4bVar2 = w4bVar;
        Pair P0 = an.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = w4bVar2.a;
            w4bVar2.a = w4bVar2.b;
            w4bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        np8 np8Var = new np8(context, V, w4bVar2, str, intValue);
        np8Var.setDelegate(this);
        jb6Var.addView(np8Var);
        if (z) {
            m0(np8Var);
            o0(np8Var, true);
        }
        return np8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fb6 Y(Object obj, TLRPC.Document document, boolean z) {
        p4c p4cVar;
        float f;
        ob6 ob6Var;
        double d;
        ob6 ob6Var2;
        PointF pointF;
        boolean N4;
        ArrayList arrayList;
        go8 go8Var;
        ob6 ob6Var3;
        int i;
        float f2;
        int i2 = 0;
        while (true) {
            if (i2 >= document.attributes.size()) {
                p4cVar = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                p4cVar = documentAttribute.mask_coords;
                break;
            }
            i2++;
        }
        float f3 = 0.75f;
        x07 x07Var = this.l0;
        if (x07Var != null) {
            f = -(x07Var.k + x07Var.d);
            f3 = 0.75f / x07Var.c;
        } else {
            f = 0.0f;
        }
        ob6 ob6Var4 = new ob6(V(), f3, f);
        jb6 jb6Var = this.D0;
        if (p4cVar == null || (arrayList = this.R0) == null || arrayList.size() == 0) {
            ob6Var = ob6Var4;
            d = 0.5d;
        } else {
            int i3 = p4cVar.n;
            long j = document.id;
            if (i3 >= 0 && i3 <= 3 && !this.R0.isEmpty()) {
                int size = this.R0.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    go8 go8Var2 = (go8) this.R0.get(nextInt);
                    if (go8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = go8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < jb6Var.getChildCount()) {
                            View childAt = jb6Var.getChildAt(i5);
                            go8 go8Var3 = go8Var2;
                            if (childAt instanceof gmb) {
                                gmb gmbVar = (gmb) childAt;
                                if (gmbVar.getAnchor() == i3) {
                                    PointF position = gmbVar.getPosition();
                                    ob6Var3 = ob6Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == gmbVar.getSticker().id || this.R0.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    go8Var2 = go8Var3;
                                    ob6Var4 = ob6Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            ob6Var3 = ob6Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            go8Var2 = go8Var3;
                            ob6Var4 = ob6Var3;
                            size = i;
                            f4 = f2;
                        }
                        ob6Var = ob6Var4;
                        go8Var = go8Var2;
                        break loop1;
                    }
                    ob6Var3 = ob6Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    ob6Var4 = ob6Var3;
                    size = i;
                }
            }
            ob6Var = ob6Var4;
            d = 0.5d;
            go8Var = null;
            if (go8Var != null) {
                PointF a = go8Var.a(i3);
                float f5 = i3 == 1 ? go8Var.e : go8Var.a;
                float f6 = go8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * p4cVar.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * p4cVar.x);
                float cos = (float) (Math.cos(d2) * d3 * p4cVar.x);
                double d4 = radians + 1.5707963267948966d;
                ob6Var2 = new ob6(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * p4cVar.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * p4cVar.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                w4b w4bVar = new w4b(floor2, floor2);
                pointF = ob6Var2.a;
                fb6 fb6Var = new fb6(this, context, pointF, ob6Var2.c, ob6Var2.b, w4bVar, document, obj);
                N4 = hh7.N4(document);
                ImageReceiver imageReceiver = fb6Var.C0;
                if (N4) {
                    imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.l0(12);
                if (pointF.x == jb6Var.getMeasuredWidth() / 2.0f) {
                    fb6Var.setStickyX(2);
                }
                if (pointF.y == jb6Var.getMeasuredHeight() / 2.0f) {
                    fb6Var.setStickyY(2);
                }
                fb6Var.setDelegate(this);
                jb6Var.addView(fb6Var);
                if (z) {
                    m0(fb6Var);
                    o0(fb6Var, true);
                }
                return fb6Var;
            }
        }
        ob6Var2 = ob6Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        w4b w4bVar2 = new w4b(floor22, floor22);
        pointF = ob6Var2.a;
        fb6 fb6Var2 = new fb6(this, context2, pointF, ob6Var2.c, ob6Var2.b, w4bVar2, document, obj);
        N4 = hh7.N4(document);
        ImageReceiver imageReceiver2 = fb6Var2.C0;
        if (N4) {
        }
        imageReceiver2.l0(12);
        if (pointF.x == jb6Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == jb6Var.getMeasuredHeight() / 2.0f) {
        }
        fb6Var2.setDelegate(this);
        jb6Var.addView(fb6Var2);
        if (z) {
        }
        return fb6Var2;
    }

    public final ynd Z(boolean z) {
        ((bs8) this).Y1.k0.isFocusable();
        w4b paintingSize = getPaintingSize();
        PointF y0 = y0(null);
        ynd yndVar = new ynd(getContext(), y0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        sa6 sa6Var = new sa6(this, (byte) 3);
        yndVar.B0 = (int) (0.5f * f);
        yndVar.C0 = (int) (f * 2.0f);
        yndVar.D0 = sa6Var;
        float f2 = y0.x;
        jb6 jb6Var = this.D0;
        if (f2 == jb6Var.getMeasuredWidth() / 2.0f) {
            yndVar.setStickyX(2);
        }
        if (y0.y == jb6Var.getMeasuredHeight() / 2.0f) {
            yndVar.setStickyY(2);
        }
        yndVar.setDelegate(this);
        yndVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        yndVar.setTypeface(rm8.e(i).j);
        yndVar.setType(rm8.e(i).h);
        jb6Var.addView(yndVar, hyg.c(-2.0f, -2));
        x07 x07Var = this.l0;
        if (x07Var != null) {
            yndVar.j(1.0f / x07Var.c);
            yndVar.f(-(x07Var.k + x07Var.d));
        }
        if (z) {
            m0(yndVar);
            yndVar.q();
            o0(yndVar, false);
            yndVar.getFocusedView().requestFocus();
            an.J3(yndVar.getFocusedView());
            this.x0 = true;
            int i2 = rm8.e(i).g;
            ab8 ab8Var = this.Y0;
            ab8Var.d(i2, true);
            ab8Var.setOutlineType(rm8.e(i).h);
        }
        return yndVar;
    }

    @Override // cb8, ya8
    public final void a() {
        t0(true);
    }

    public final void a0() {
        cb4 cb4Var = this.w0;
        if (!(cb4Var instanceof ynd) || this.x0) {
            return;
        }
        ynd yndVar = (ynd) cb4Var;
        if (yndVar instanceof if1) {
            if1 if1Var = (if1) yndVar;
            if1Var.z();
            if (if1Var.H0 == null) {
                return;
            }
        }
        this.x0 = true;
        yndVar.q();
        View focusedView = yndVar.getFocusedView();
        focusedView.requestFocus();
        an.J3(focusedView);
    }

    @Override // c5b, ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A8));
        hashSet.add(Integer.valueOf(fqd.b5));
        hashSet.add(Integer.valueOf(fqd.d5));
        hashSet.add(Integer.valueOf(fqd.l5));
        hashSet.add(Integer.valueOf(fqd.tf));
        hashSet.add(Integer.valueOf(fqd.wf));
        hashSet.add(Integer.valueOf(fqd.zf));
        hashSet.add(Integer.valueOf(fqd.Df));
        hashSet.add(Integer.valueOf(fqd.yf));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.vi));
        hashSet.add(Integer.valueOf(fqd.oi));
        hashSet.add(Integer.valueOf(fqd.ni));
        hashSet.add(Integer.valueOf(fqd.pi));
        hashSet.add(Integer.valueOf(fqd.qi));
        hashSet.add(Integer.valueOf(fqd.vf));
        hashSet.add(Integer.valueOf(fqd.uf));
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.g7));
        hashSet.add(Integer.valueOf(fqd.f7));
        hashSet.add(Integer.valueOf(fqd.h7));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.X6));
    }

    @Override // ya8
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(cb4 cb4Var) {
        float[] fArr = this.M1;
        fArr[0] = cb4Var.getWidth() / 2.0f;
        fArr[1] = cb4Var.getHeight() / 2.0f;
        cb4Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + cb4Var.getLeft();
        fArr[1] = fArr[1] + cb4Var.getTop();
        Object parent = cb4Var.getParent();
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
        int[] iArr = this.N1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        float f = iArr[0];
        Point point = an.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) g09.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override // ya8
    public final void c(int i) {
        cb4 cb4Var = this.w0;
        if (cb4Var instanceof ynd) {
            r0((ynd) cb4Var, i);
            rm8 e = rm8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final int c0(boolean z) {
        return this.S1;
    }

    public final void d0(boolean z) {
        byte b = 0;
        if (this.P1) {
            u0(0);
        }
        if (z) {
            i94 i94Var = this.O1;
            if (i94Var == null || i94Var.getVisibility() != 0) {
                e0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
            ofFloat.addUpdateListener(new ta6(this, b));
            this.R1 = true;
            ofFloat.addListener(new gb6(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jb6 jb6Var;
        ynd yndVar;
        String str;
        if (i != q28.L5 || (jb6Var = this.D0) == null) {
            return;
        }
        for (int i3 = 0; i3 < jb6Var.getChildCount(); i3++) {
            View childAt = jb6Var.getChildAt(i3);
            if ((childAt instanceof ynd) && (str = (yndVar = (ynd) childAt).F0) != null) {
                yndVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x07 x07Var;
        b6 b6Var;
        jb6 jb6Var = this.D0;
        if (view == jb6Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                float M = an.M(24.0f * e);
                int q1 = fqd.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(M, 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
                canvas.translate(jb6Var.getX(), jb6Var.getY());
                canvas.scale(jb6Var.getScaleX(), jb6Var.getScaleY(), jb6Var.getWidth() / 2.0f, jb6Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, jb6Var.getWidth(), jb6Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, jb6Var.getWidth(), jb6Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == jb6Var && jb6Var.getClipChildren()) || (view == (b6Var = this.C0) && b6Var.getClipChildren()))) && (x07Var = this.l0) != null) {
            canvas.save();
            r10 = this.z0 ? 0 : an.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = x07Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * x07Var.e)) / x07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * x07Var.f)) / x07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + r10 + this.q0;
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
        i94 i94Var;
        ia6 ia6Var;
        if (this.S1 > 0 && (ia6Var = ((bs8) this).Y1.O1) != null) {
            ia6Var.a();
        }
        if (!this.P1 && (i94Var = this.O1) != null && i94Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    public final void f0() {
        Bitmap bitmap = this.i0;
        w63 w63Var = null;
        try {
            try {
                qf4 qf4Var = new qf4(getContext());
                qf4Var.g(1);
                qf4Var.f(1);
                qf4Var.b = false;
                rf4 a = qf4Var.a();
                if (a.c.k()) {
                    s63 s63Var = new s63((byte) 9);
                    jf0 jf0Var = (jf0) s63Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    s63Var.d = bitmap;
                    jf0Var.a = width;
                    jf0Var.b = height;
                    jf0Var.c = getFrameRotation();
                    if (((ByteBuffer) s63Var.c) == null && ((Bitmap) s63Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(s63Var);
                        ArrayList arrayList = new ArrayList();
                        w4b paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            pf4 pf4Var = (pf4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            go8 go8Var = new go8(pf4Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (go8Var.d != null) {
                                arrayList.add(go8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                } else if (z31.a) {
                    lk4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                lk4.g(e, true);
                if (0 != 0) {
                    w63Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                w63Var.d();
            }
            throw th2;
        }
    }

    public final void g0(Integer num) {
        int intValue = num.intValue();
        rm8 rm8Var = this.A1;
        rm8Var.h(intValue, true);
        rm8Var.g();
        setNewColor(num.intValue());
        int d = rm8Var.d();
        bb6 bb6Var = this.l1;
        bb6Var.setSelectedColorIndex(d);
        bb6Var.getAdapter().f();
    }

    public int getAdditionalBottom() {
        return an.M(24.0f);
    }

    public int getAdditionalTop() {
        return an.M(48.0f);
    }

    public View getCancelView() {
        return this.e0;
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
        x07 x07Var = this.l0;
        if (x07Var != null) {
            return x07Var.d + x07Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        ao[] aoVarArr;
        jb6 jb6Var = this.D0;
        int childCount = jb6Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = jb6Var.getChildAt(i);
            if (childAt instanceof gmb) {
                TLRPC.Document sticker = ((gmb) childAt).getSticker();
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
            } else if (childAt instanceof ynd) {
                CharSequence text = ((ynd) childAt).getText();
                if ((text instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) != null) {
                    for (ao aoVar : aoVarArr) {
                        if (aoVar != null) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(this.u1, aoVar.getDocumentId());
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
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ar9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        cb4 cb4Var = this.w0;
        jb6 jb6Var = this.D0;
        if (cb4Var == null) {
            return getY() + jb6Var.getMeasuredHeight();
        }
        cb4Var.getLocationInWindow(new int[2]);
        return (jb6Var.getScaleY() * this.w0.getHeight()) + r2[1];
    }

    public opd getThanosEffect() {
        if (!opd.c()) {
            return null;
        }
        if (this.E0 == null) {
            opd opdVar = new opd(getContext(), new sa6(this, (byte) 0));
            this.E0 = opdVar;
            addView(opdVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            o0(null, true);
        }
        float x = motionEvent.getX();
        ib6 ib6Var = this.A0;
        float translationX = ((x - ib6Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ib6Var.getScaleX();
        float y = ((((motionEvent.getY() - ib6Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + an.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / ib6Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ib6Var.getRotation());
        double d2 = y;
        float measuredWidth = (ib6Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ib6Var.getMeasuredHeight() / 2.0f) + ((float) g09.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ib6Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final /* synthetic */ void h0(Integer num) {
        setNewColor(num.intValue());
        t0(false);
    }

    @Override // ab4
    public final boolean i(cb4 cb4Var) {
        return o0(cb4Var, true);
    }

    public final void i0() {
        cb4 cb4Var;
        cb4 cb4Var2 = this.w0;
        if (cb4Var2 != null) {
            PointF y0 = y0(cb4Var2);
            cb4 cb4Var3 = this.w0;
            boolean z = cb4Var3 instanceof gmb;
            jb6 jb6Var = this.D0;
            if (z) {
                gmb gmbVar = new gmb(getContext(), (gmb) this.w0, y0);
                gmbVar.setDelegate(this);
                jb6Var.addView(gmbVar);
                cb4Var = gmbVar;
            } else if (cb4Var3 instanceof ynd) {
                ynd yndVar = new ynd(getContext(), (ynd) this.w0, y0);
                yndVar.setDelegate(this);
                yndVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                jb6Var.addView(yndVar, hyg.c(-2.0f, -2));
                cb4Var = yndVar;
            } else {
                cb4Var = null;
            }
            m0(cb4Var);
            o0(cb4Var, true);
        }
        o8 o8Var = this.w1;
        if (o8Var == null || !o8Var.isShowing()) {
            return;
        }
        this.w1.d(true);
    }

    public final void j0(boolean z) {
        if (this.K0 == 0) {
            this.P0.setLayerType(z ? 2 : 0, null);
            this.G0.setLayerType(z ? 2 : 0, null);
            this.F0.setLayerType(z ? 2 : 0, null);
        }
    }

    public final boolean k0() {
        if (this.q1) {
            t0(false);
            return true;
        }
        if (this.P1) {
            d0(true);
            return true;
        }
        if (!this.x0) {
            return false;
        }
        o0(null, true);
        return true;
    }

    public abstract void l0(boolean z);

    public final void m0(cb4 cb4Var) {
        if (cb4Var == null) {
            return;
        }
        this.j0.b(cb4Var.getUUID(), new za6(this, cb4Var, (byte) 0));
    }

    public final void n0(cb4 cb4Var) {
        cb4 cb4Var2 = this.w0;
        if (cb4Var == cb4Var2 && cb4Var2 != null) {
            cb4Var2.l(cb4Var2.r0, false);
            this.w0 = null;
            if (cb4Var instanceof ynd) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                z0(0);
            }
        }
        this.D0.removeView(cb4Var);
        if (cb4Var != null) {
            UUID uuid = cb4Var.getUUID();
            zbe zbeVar = this.j0;
            zbeVar.b.remove(uuid);
            zbeVar.c.remove(uuid);
            an.h3(new u6e(zbeVar, (byte) 5));
        }
        vc8 vc8Var = this.P0;
        gk3 gk3Var = this.Q0;
        vc8Var.setValueOverride(gk3Var);
        vc8Var.setShowPreview(true);
        float f = gk3Var.get();
        ezb ezbVar = this.p1;
        ezbVar.c = f;
        p0(ezbVar, null);
    }

    @Override // ab4
    public final boolean o() {
        return true;
    }

    public final boolean o0(cb4 cb4Var, boolean z) {
        pb6 pb6Var;
        boolean z2;
        int i;
        boolean z3 = cb4Var instanceof ynd;
        byte b = 2;
        byte b2 = 0;
        if (z3 && ((i = this.L0) != -1 ? i != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                t0(false);
            }
            z0(2);
        }
        if (z3 && z) {
            ynd yndVar = (ynd) cb4Var;
            int gravity = yndVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            ab8 ab8Var = this.Y0;
            ab8Var.setAlignment(i2);
            ab8Var.setTypeface(yndVar.getTypeface().a);
            ab8Var.e(yndVar.getType(), true);
            this.H0.invalidate();
        }
        cb4 cb4Var2 = this.w0;
        if (cb4Var2 == null) {
            pb6Var = this;
            z2 = false;
        } else {
            if (cb4Var2 == cb4Var) {
                boolean z4 = this.x0;
                if (!z4 && (cb4Var2 instanceof if1) && !cb4Var.i0) {
                    a0();
                    return true;
                }
                if (!z4) {
                    int[] b0 = b0(cb4Var2);
                    v0(new za6(this, cb4Var2, b), this, 51, b0[0], b0[1] - an.M(32.0f));
                    return true;
                }
                if (cb4Var2 instanceof ynd) {
                    an.J3(((ynd) cb4Var2).getFocusedView());
                    d0(false);
                }
                return true;
            }
            pb6Var = this;
            cb4Var2.l(cb4Var2.r0, false);
            cb4 cb4Var3 = pb6Var.w0;
            if (cb4Var3 instanceof ynd) {
                ((ynd) cb4Var3).r();
                if (!z3) {
                    pb6Var.x0 = false;
                    an.x1(((ynd) pb6Var.w0).getFocusedView());
                    pb6Var.d0(false);
                }
            }
            z2 = true;
        }
        cb4 cb4Var4 = pb6Var.w0;
        pb6Var.w0 = cb4Var;
        if ((cb4Var4 instanceof ynd) && TextUtils.isEmpty(((ynd) cb4Var4).getText()) && !(cb4Var4 instanceof if1)) {
            pb6Var.n0(cb4Var4);
        }
        cb4 cb4Var5 = pb6Var.w0;
        gk3 gk3Var = pb6Var.Q0;
        ezb ezbVar = pb6Var.p1;
        vc8 vc8Var = pb6Var.P0;
        if (cb4Var5 == null) {
            ValueAnimator valueAnimator2 = pb6Var.N0;
            if (valueAnimator2 != null && pb6Var.L0 != 0) {
                valueAnimator2.cancel();
            }
            if (pb6Var.q1) {
                pb6Var.t0(false);
            }
            pb6Var.z0(0);
            vc8Var.setValueOverride(gk3Var);
            vc8Var.setShowPreview(true);
            ezbVar.c = gk3Var.get();
            pb6Var.p0(ezbVar, null);
            return z2;
        }
        b6 b6Var = pb6Var.C0;
        cb4Var5.r0 = b6Var;
        cb4Var5.l(b6Var, true);
        pb6Var.D0.bringChildToFront(pb6Var.w0);
        cb4 cb4Var6 = pb6Var.w0;
        if (!(cb4Var6 instanceof ynd)) {
            vc8Var.setValueOverride(gk3Var);
            vc8Var.setShowPreview(true);
            ezbVar.c = gk3Var.get();
            pb6Var.p0(ezbVar, null);
            return true;
        }
        ynd yndVar2 = (ynd) cb4Var6;
        yndVar2.E0 = false;
        yndVar2.getSwatch().c = ezbVar.c;
        pb6Var.p0(yndVar2.getSwatch(), null);
        float f = (int) (pb6Var.v0.a / 9.0f);
        pb6Var.setTextWeightRange(yndVar2);
        vc8Var.setValueOverride(new cb6(yndVar2, f, b2));
        vc8Var.setShowPreview(false);
        return true;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.L5);
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        df1 df1Var = this.E1;
        if (df1Var != null) {
            df1Var.f(null);
            ef1 ef1Var = df1Var.c;
            if (ef1Var != null) {
                ef1Var.e();
                df1Var.c = null;
            }
            df1Var.a.r(false);
        }
        super.onDetachedFromWindow();
        q28.e().n(this, q28.L5);
    }

    @Override // d5b, c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.O1 != null) {
            int measuredHeight = an.S1() ? i6 - this.O1.getMeasuredHeight() : (J() + i6) - this.O1.getMeasuredHeight();
            i94 i94Var = this.O1;
            i94Var.layout(0, measuredHeight, i94Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.z0 ? 0 : an.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        ib6 ib6Var = this.A0;
        int ceil = (int) Math.ceil((i5 - ib6Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + dd9.v(8.0f, (((i6 - currentActionBarHeight) - an.M(48.0f)) - ib6Var.getMeasuredHeight()) / 2, i7);
        ib6Var.layout(ceil, additionalTop, ib6Var.getMeasuredWidth() + ceil, ib6Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = ib6Var.getMeasuredWidth();
        jb6 jb6Var = this.D0;
        int measuredWidth2 = ((measuredWidth - jb6Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((ib6Var.getMeasuredHeight() - jb6Var.getMeasuredHeight()) / 2) + additionalTop;
        jb6Var.layout(measuredWidth2, measuredHeight2, jb6Var.getMeasuredWidth() + measuredWidth2, jb6Var.getMeasuredHeight() + measuredHeight2);
        opd opdVar = this.E0;
        if (opdVar != null) {
            opdVar.layout(measuredWidth2, measuredHeight2, jb6Var.getMeasuredWidth() + measuredWidth2, jb6Var.getMeasuredHeight() + measuredHeight2);
        }
        b6 b6Var = this.C0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ye1 ye1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((an.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - an.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - an.M(48.0f);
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
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        this.B0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        float f4 = f2 / this.v0.a;
        this.u0 = f4;
        jb6 jb6Var = this.D0;
        jb6Var.setScaleX(f4);
        jb6Var.setScaleY(this.u0);
        jb6Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
        opd opdVar = this.E0;
        if (opdVar != null) {
            opdVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        A0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        df1 df1Var = this.E1;
        if (df1Var != null && (ye1Var = df1Var.e) != null) {
            ye1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), TLObject.FLAG_30));
        kb6 kb6Var = this.F0;
        kb6Var.setPadding(kb6Var.getPaddingLeft(), an.M(12.0f) + an.m, kb6Var.getPaddingRight(), kb6Var.getPaddingBottom());
        measureChild(kb6Var, i, i2);
        this.t0 = false;
        if (an.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            e0();
            this.t0 = false;
        }
        if (an.M(20.0f) < 0) {
            e0();
        }
        i94 i94Var = this.O1;
        if (i94Var != null) {
            measureChild(i94Var, i, i2);
        }
    }

    @Override // ab4
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(ezb ezbVar, Integer num) {
        ezb ezbVar2 = this.p1;
        if (ezbVar2 != ezbVar) {
            ezbVar2.a = ezbVar.a;
            ezbVar2.b = ezbVar.b;
            ezbVar2.c = ezbVar.c;
            int i = this.u1;
            rm8.e(i).h(ezbVar.a, true);
            rm8.e(i).j(ezbVar.c);
        }
        int i2 = ezbVar.a;
        ib6 ib6Var = this.A0;
        ib6Var.setColor(i2);
        ib6Var.setBrushSize(ezbVar.c);
        int i3 = ezbVar2.a;
        if (num == null || num.intValue() == i3) {
            lb6 lb6Var = this.G0;
            if (lb6Var != null) {
                lb6Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new y94((ViewGroup) this, (Serializable) num, i3, (byte) 2));
            duration.start();
        }
        cb4 cb4Var = this.w0;
        if (!(cb4Var instanceof ynd) || this.D1) {
            return;
        }
        ((ynd) cb4Var).setSwatch(new ezb(ezbVar.b, ezbVar.c, ezbVar.a));
    }

    public final void q0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override // cb8
    public final void s(o31 o31Var) {
        boolean z = o31Var instanceof i31;
        vc8 vc8Var = this.P0;
        if (z || (o31Var instanceof k31)) {
            vc8Var.b(0.4f, 1.75f);
        } else {
            vc8Var.b(0.05f, 1.0f);
        }
        vc8Var.setDrawCenter(!(o31Var instanceof n31));
        ib6 ib6Var = this.A0;
        if (ib6Var.getCurrentBrush() instanceof n31) {
            this.O0 = true;
        }
        ib6Var.setBrush(o31Var);
        ezb ezbVar = this.p1;
        int i = ezbVar.a;
        ezbVar.a = rm8.e(this.u1).c();
        ezbVar.c = this.Q0.get();
        p0(ezbVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        this.m0 = f;
        this.r0 = f4;
        this.s0 = f5;
        this.n0 = f2;
        this.o0 = f3;
        this.p0 = f2;
        float f11 = f3 + 0.0f;
        this.q0 = f11;
        int i = 0;
        while (i < 4) {
            View view = i == 0 ? this.D0 : i == 1 ? this.C0 : i == 2 ? this.A0 : this.B0;
            x07 x07Var = this.l0;
            if (x07Var != null) {
                float f12 = x07Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = x07Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (x07Var.e * r12)), f5 / ((int) (x07Var.f * r13)));
                f7 = f12 * max;
                float C = uwb.C(x07Var.a, measuredWidth, f, max);
                float f13 = x07Var.c;
                f8 = (C * f13) + f2;
                f6 = 1.0f;
                f9 = (x07Var.b * measuredHeight * f * max * f13) + f11;
                f10 = x07Var.d + i2;
            } else {
                f6 = 1.0f;
                f7 = i == 0 ? this.u0 * 1.0f : 1.0f;
                f8 = f2;
                f9 = f11;
                f10 = 0.0f;
            }
            float f14 = ((-this.S1) / 2.0f) + f9;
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
        A0();
        invalidate();
    }

    public void setBlurredBackgroundDrawableForTools(eo0 eo0Var) {
        eo0Var.r(an.M(4.0f));
        this.L1 = eo0Var;
    }

    public void setDrawShadow(boolean z) {
        this.B1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.K0 == 0) {
            this.P0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.z1 = runnable;
    }

    @Override // ya8
    public final void t() {
        ia6 ia6Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (ia6Var = ((bs8) this).Y1.O1) != null) {
            ia6Var.e = true;
        }
        u0(!z ? 1 : 0);
        if (z) {
            cb4 cb4Var = this.w0;
            if (cb4Var instanceof ynd) {
                an.J3(((ynd) cb4Var).getEditText());
            }
        }
    }

    public final void t0(final boolean z) {
        if (this.q1 != z) {
            this.q1 = z;
            a8b a8bVar = this.r1;
            if (a8bVar != null) {
                a8bVar.d();
            }
            a8b a8bVar2 = new a8b(new lt4(z ? 0.0f : 1000.0f));
            this.r1 = a8bVar2;
            b8b b8bVar = new b8b();
            b8bVar.i = z ? 1000.0f : 0.0f;
            b8bVar.b(1250.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            byte b = 1;
            final boolean[] zArr = {this.Q1 || this.P1};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new fz3() { // from class: ya6
                @Override // fz3
                public final void a(a8b a8bVar3, float f, float f2) {
                    pb6 pb6Var = pb6.this;
                    lb6 lb6Var = pb6Var.G0;
                    float f3 = f / 1000.0f;
                    pb6Var.s1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(pb6Var.s1, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(pb6Var.s1, 0.25f) / 0.25f));
                    bb6 bb6Var = pb6Var.l1;
                    float f5 = pb6Var.s1;
                    boolean z2 = z;
                    bb6Var.K1(z2, f5);
                    pb6Var.f0.setProgress(pb6Var.s1);
                    pb6Var.e0.setProgress(pb6Var.s1);
                    pb6Var.J0.setTranslationY(an.M(32.0f) * pb6Var.s1);
                    if (zArr[0]) {
                        float f6 = pb6Var.s1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        lb6Var.setTranslationY(translationY - ((an.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    lb6Var.invalidate();
                    if (viewGroup == pb6Var.Y0) {
                        pb6Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new wa6(this, z, b));
            this.r1.h();
            if (z) {
                bb6 bb6Var = this.l1;
                bb6Var.setVisibility(0);
                bb6Var.setSelectedColorIndex(rm8.e(this.u1).d());
            }
        }
    }

    @Override // ab4
    public final void u(float f, float f2, float[] fArr) {
        Point point = an.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) g09.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(int i) {
        ab8 ab8Var = this.Y0;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            g22 emojiButton = ab8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(e22.e, true);
            }
            i94 i94Var = this.O1;
            if (i94Var != null) {
                this.P1 = false;
                if (an.D || an.E) {
                    i94Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.S1 = 0;
            }
            ia6 ia6Var = ((bs8) this).Y1.O1;
            if (ia6Var != null) {
                ia6Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        i94 i94Var2 = this.O1;
        boolean z = i94Var2 != null && i94Var2.getVisibility() == 0;
        i94 i94Var3 = this.O1;
        if (i94Var3 != null && i94Var3.g1 != aee.w0) {
            removeView(i94Var3);
            i94Var3 = null;
            this.O1 = null;
        }
        if (i94Var3 == null) {
            i94 i94Var4 = new i94(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
            this.O1 = i94Var4;
            i94Var4.Y0 = true;
            i94Var4.setVisibility(8);
            if (an.S1()) {
                this.O1.setForseMultiwindowLayout(true);
            }
            this.O1.setDelegate(new hb6(this));
            addView(this.O1);
        }
        this.O1.setVisibility(0);
        this.P1 = true;
        i94 i94Var5 = this.O1;
        if (this.T1 <= 0) {
            if (an.S1()) {
                this.T1 = an.M(150.0f);
            } else {
                this.T1 = wp7.f1().getInt("kbd_height", an.M(200.0f));
            }
        }
        int i2 = this.U1;
        if (i2 <= 0) {
            if (an.S1()) {
                i2 = an.M(150.0f);
                this.U1 = i2;
            } else {
                i2 = wp7.f1().getInt("kbd_height_land3", an.M(200.0f));
                this.U1 = i2;
            }
        }
        Point point = an.q;
        if (point.x <= point.y) {
            i2 = this.T1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i94Var5.getLayoutParams();
        layoutParams.height = i2;
        i94Var5.setLayoutParams(layoutParams);
        if (!an.E && !an.S1()) {
            cb4 cb4Var = this.w0;
            if (cb4Var instanceof ynd) {
                an.x1(((ynd) cb4Var).getEditText());
            }
        }
        this.S1 = i2;
        requestLayout();
        ia6 ia6Var2 = ((bs8) this).Y1.O1;
        if (ia6Var2 != null) {
            ia6Var2.a();
        }
        g22 emojiButton2 = ab8Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(e22.d, true);
        }
        getHeight();
        if (z || this.Q1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
        ofFloat.addUpdateListener(new ta6(this, b2));
        ofFloat.addListener(new gb6(this, b));
        ofFloat.start();
    }

    @Override // c5b, ypd
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override // ab4
    public final int[] v(cb4 cb4Var) {
        return b0(cb4Var);
    }

    public final void v0(Runnable runnable, pb6 pb6Var, int i, int i2, int i3) {
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
            return;
        }
        if (this.x1 == null) {
            this.y1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.v1);
            this.x1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.x1.setBackgroundColor(-14145495);
            this.x1.setOnTouchListener(new c7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new va6(this));
            this.x1.setShownFromBottom(true);
        }
        this.x1.d();
        runnable.run();
        if (this.w1 == null) {
            o8 o8Var2 = new o8(this.x1, -2, -2);
            this.w1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.w1.setOutsideTouchable(true);
            this.w1.setClippingEnabled(true);
            this.w1.setInputMethodMode(2);
            this.w1.setSoftInputMode(0);
            this.w1.getContentView().setFocusableInTouchMode(true);
            this.w1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(pb6Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override // cb8
    public final rm8 w() {
        return rm8.e(this.u1);
    }

    public final void w0(boolean z) {
        if (this.j1 != z) {
            this.j1 = z;
            a8b a8bVar = this.k1;
            if (a8bVar != null) {
                a8bVar.d();
            }
            a8b a8bVar2 = new a8b(new lt4(z ? 0.0f : 1000.0f));
            this.k1 = a8bVar2;
            b8b b8bVar = new b8b();
            b8bVar.i = z ? 1000.0f : 0.0f;
            b8bVar.b(1250.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            byte b = 0;
            if (z) {
                lb8 lb8Var = this.Z0;
                lb8Var.setAlpha(0.0f);
                lb8Var.setVisibility(0);
            }
            this.k1.b(new y30(this, (byte) 5));
            this.k1.a(new wa6(this, z, b));
            this.k1.h();
        }
    }

    public final void x0() {
        df1 df1Var = this.E1;
        if (df1Var != null) {
            df1Var.b.e();
            ef1 ef1Var = df1Var.c;
            if (ef1Var != null) {
                ef1Var.e();
                df1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new wt3((byte) 18));
    }

    public final PointF y0(cb4 cb4Var) {
        x07 x07Var = this.l0;
        float f = x07Var != null ? 200.0f / x07Var.c : 200.0f;
        if (cb4Var != null) {
            PointF position = cb4Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = x07Var != null ? 100.0f / x07Var.c : 100.0f;
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                jb6 jb6Var = this.D0;
                if (i >= jb6Var.getChildCount()) {
                    break;
                }
                View childAt = jb6Var.getChildAt(i);
                if (childAt instanceof cb4) {
                    PointF position2 = ((cb4) childAt).getPosition();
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

    @Override // cb8
    public final void z() {
        v0(new sa6(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        if (this.K0 == i || this.L0 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.K0;
        ViewGroup viewGroup = this.Y0;
        ViewGroup viewGroup2 = this.X0;
        byte b = 2;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.L0 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.u1;
        rm8 e = rm8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = rm8.e(i3).c();
        ezb ezbVar = this.p1;
        ezbVar.a = c;
        this.D1 = i != 2;
        p0(ezbVar, null);
        this.D1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.N0 = duration;
        duration.setInterpolator(c93.f);
        this.N0.addUpdateListener(new gm(this, viewGroup3, viewGroup4, b));
        this.N0.addListener(new xs1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.N0.start();
    }

    @Override // ab4
    public final void C() {
    }

    @Override // ab4
    public final void f() {
    }

    @Override // ab4
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // ab4
    public final void x() {
    }

    @Override // ab4
    public final void B(boolean z) {
    }

    @Override // ab4
    public final void d(boolean z) {
    }

    @Override // ab4
    public final void e(boolean z) {
    }

    @Override // ab4
    public final void j(boolean z) {
    }
}
