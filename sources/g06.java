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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g06 extends hla implements bz7, w34, xy7, fla, fq7 {
    public final zz5 A0;
    public final r98 A1;
    public final wb B0;
    public boolean B1;
    public final c6 C0;
    public float C1;
    public final a06 D0;
    public boolean D1;
    public nue E0;
    public final bd1 E1;
    public final b06 F0;
    public wz5 F1;
    public final c06 G0;
    public final o53 G1;
    public final b06 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final un I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public zm0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public d24 O1;
    public final t08 P0;
    public boolean P1;
    public final se3 Q0;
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
    public final cz7 X0;
    public final zy7 Y0;
    public final kz7 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final qy7 e0;
    public final TextView e1;
    public final uy7 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final yff j0;
    public boolean j1;
    public final lp3 k0;
    public eoa k1;
    public final op6 l0;
    public final uz5 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final ceb p1;
    public float q0;
    public boolean q1;
    public float r0;
    public eoa r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public ala v0;
    public final iz5 v1;
    public y34 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.view.View, p1b, xz5] */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, bz7, fla, g06, gla, xy7] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b06] */
    /* JADX WARN: Type inference failed for: r2v32, types: [wse] */
    /* JADX WARN: Type inference failed for: r4v42, types: [android.view.View, ic8] */
    /* JADX WARN: Type inference failed for: r5v3, types: [iz5] */
    public g06(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, op6 op6Var, lc8 lc8Var, final ave aveVar) {
        super(context, activity);
        float f;
        int i3;
        ue8 ue8Var;
        gd1 gd1Var;
        iw3[] iw3VarArr;
        boolean z = false;
        this.K0 = 0;
        this.L0 = -1;
        ue8 ue8Var2 = (ue8) this;
        this.Q0 = new se3((Object) ue8Var2, (byte) 18);
        byte b = 1;
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        ceb cebVar = new ceb(1.0f, 0.016773745f, -1);
        this.p1 = cebVar;
        this.t1 = new Paint(1);
        o53 o53Var = new o53((Object) ue8Var2, (byte) 23);
        this.G1 = o53Var;
        this.H1 = false;
        this.I1 = new un(350L, (View) this, q33.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        byte b2 = 2;
        this.M1 = new float[2];
        this.N1 = new int[2];
        new zq3(ue8Var2, (byte) 25);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        bd1 bd1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.T(i)) ? new bd1(captionsVideoFile, o53Var) : null;
        this.E1 = bd1Var;
        if (bd1Var != null) {
            bd1Var.d = new rw5(ue8Var2, b2);
        }
        this.v1 = new ave() { // from class: iz5
            @Override // ave
            public final boolean a() {
                return eve.I.o();
            }

            @Override // ave
            public final ColorFilter b() {
                return eve.p3;
            }

            @Override // ave
            public final Paint c(String str) {
                return eve.W0(str);
            }

            @Override // ave
            public final b8a d() {
                return eve.X;
            }

            @Override // ave
            public final boolean e() {
                return yda.B0;
            }

            @Override // ave
            public final int f(int i4) {
                return h(i4);
            }

            @Override // ave
            public final boolean g() {
                return false;
            }

            @Override // ave
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // ave
            public final int h(int i4) {
                if (i4 == eve.A8) {
                    return -14145495;
                }
                if (i4 == eve.y8) {
                    return -1;
                }
                if (i4 == eve.b5) {
                    return -14737633;
                }
                if (i4 == eve.d5) {
                    return -592138;
                }
                if (i4 == eve.l5) {
                    return -8553091;
                }
                if (i4 == eve.tf) {
                    return -16777216;
                }
                if (i4 == eve.wf) {
                    return -1610612736;
                }
                if (i4 == eve.zf || i4 == eve.Df || i4 == eve.yf) {
                    return -9539985;
                }
                if (i4 == eve.A6) {
                    return -1;
                }
                int i5 = eve.vi;
                if (i4 == i5) {
                    return -11754001;
                }
                if (i4 == eve.c6) {
                    return 536870911;
                }
                if (i4 == eve.oi || i4 == eve.ni || i4 == eve.pi) {
                    return -1;
                }
                if (i4 == eve.qi) {
                    return 352321535;
                }
                if (i4 == eve.vf || i4 == i5) {
                    return -7895161;
                }
                if (i4 == eve.uf) {
                    return 780633991;
                }
                if (i4 == eve.U6) {
                    return -15921907;
                }
                if (i4 == eve.g7) {
                    return -12500671;
                }
                if (i4 == eve.f7) {
                    return -13133079;
                }
                if (i4 == eve.h7) {
                    return -1;
                }
                if (i4 == eve.X5) {
                    return -15198183;
                }
                if (i4 == eve.X6) {
                    return -16777216;
                }
                ave aveVar2 = ave.this;
                return aveVar2 != null ? aveVar2.h(i4) : eve.v0(null, i4, false);
            }

            @Override // ave
            public final int j(int i4) {
                return h(i4);
            }

            @Override // ave
            public final void i(int i4, int i5) {
            }
        };
        this.l0 = op6Var;
        this.z0 = context instanceof BubbleActivity;
        r98 e = r98.e(i);
        this.A1 = e;
        e.i(0, true);
        cebVar.a = e.c();
        cebVar.c = e.i;
        lp3 lp3Var = new lp3("Paint", true);
        this.k0 = lp3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        yff yffVar = new yff();
        this.j0 = yffVar;
        byte b3 = 20;
        yffVar.a = new ix4(ue8Var2, b3);
        ue8 ue8Var3 = ue8Var2;
        byte b4 = 2;
        zz5 zz5Var = new zz5(ue8Var3, context, new a18(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = zz5Var;
        zz5Var.setDelegate(new cu3(ue8Var3, lc8Var, (byte) 15));
        zz5Var.setUndoStore(yffVar);
        zz5Var.setQueue(lp3Var);
        zz5Var.setVisibility(4);
        addView(zz5Var, f2i.e(-1, -1, 51));
        wb wbVar = new wb((byte) 21, context, ue8Var3);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, f2i.e(-1, -1, 51));
        a06 a06Var = new a06(ue8Var3, context, new ya3(ue8Var3, b3));
        this.D0 = a06Var;
        addView(a06Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            gd1 gd1Var2 = null;
            while (i4 < size) {
                zlf zlfVar = (zlf) arrayList.get(i4);
                byte b5 = zlfVar.a;
                if (b5 == 0) {
                    f = 2.0f;
                    ?? Y = Y(zlfVar.C, zlfVar.B, z);
                    if ((zlfVar.b & 2) != 0) {
                        Y.r(z);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = zlfVar.q;
                    layoutParams.height = zlfVar.r;
                    ue8Var = ue8Var3;
                    i3 = size;
                    gd1Var = Y;
                } else {
                    f = 2.0f;
                    if (b5 != 11) {
                        ue8 ue8Var4 = ue8Var3;
                        i3 = size;
                        if (b5 == b) {
                            ?? Z = Z(false);
                            Z.setType(zlfVar.b);
                            Z.setTypeface(zlfVar.n);
                            Z.setBaseFontSize(zlfVar.m);
                            SpannableString spannableString = new SpannableString(zlfVar.j);
                            ArrayList arrayList2 = zlfVar.k;
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                ylf ylfVar = (ylf) arrayList2.get(i5);
                                ue8 ue8Var5 = ue8Var4;
                                pn pnVar = new pn(ylfVar.document_id, Z.getFontMetricsInt());
                                int i6 = ylfVar.offset;
                                spannableString.setSpan(pnVar, i6, ylfVar.length + i6, 33);
                                i5++;
                                ue8Var4 = ue8Var5;
                            }
                            ue8Var = ue8Var4;
                            CharSequence m = lw3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (iw3VarArr = (iw3[]) ((Spanned) m).getSpans(0, m.length(), iw3.class)) != null) {
                                for (iw3 iw3Var : iw3VarArr) {
                                    iw3Var.b = 0.85f;
                                }
                            }
                            Z.setText(m);
                            q0(Z, zlfVar.p);
                            ceb swatch = Z.getSwatch();
                            swatch.a = zlfVar.l;
                            Z.setSwatch(swatch);
                            gd1Var = Z;
                        } else {
                            ue8Var = ue8Var4;
                            byte b6 = b4;
                            if (b5 == b6) {
                                ?? X = X(zlfVar.j, false);
                                X.G0 = false;
                                if ((zlfVar.b & b6) != 0) {
                                    X.r(false);
                                }
                                if ((zlfVar.b & 16) != 0) {
                                    X.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                                layoutParams2.width = zlfVar.q;
                                layoutParams2.height = zlfVar.r;
                                gd1Var = X;
                            } else {
                                i4++;
                                size = i3;
                                ue8Var3 = ue8Var;
                                z = false;
                                b = 1;
                                b4 = 2;
                            }
                        }
                    } else if (gd1Var2 != null) {
                        i3 = size;
                        gd1Var2.u(zlfVar.V, zlfVar.W, zlfVar.j, zlfVar.X);
                        ue8Var = ue8Var3;
                        i4++;
                        size = i3;
                        ue8Var3 = ue8Var;
                        z = false;
                        b = 1;
                        b4 = 2;
                    } else {
                        i3 = size;
                        gd1 W = W();
                        W.setType(zlfVar.b);
                        W.setTypeface(zlfVar.n);
                        W.setBaseFontSize(zlfVar.m);
                        q0(W, zlfVar.p);
                        ceb swatch2 = W.getSwatch();
                        swatch2.a = zlfVar.l;
                        W.setSwatch(swatch2);
                        W.u(zlfVar.V, zlfVar.W, zlfVar.j, zlfVar.X);
                        ue8Var = ue8Var3;
                        gd1 gd1Var3 = W;
                        gd1Var2 = gd1Var3;
                        gd1Var = gd1Var3;
                    }
                }
                gd1Var.setX((zlfVar.c * this.v0.a) - (((1.0f - zlfVar.v) * zlfVar.q) / f));
                gd1Var.setY((zlfVar.d * this.v0.b) - (((1.0f - zlfVar.v) * zlfVar.r) / f));
                gd1Var.setPosition(new PointF((zlfVar.q / f) + gd1Var.getX(), (zlfVar.r / f) + gd1Var.getY()));
                gd1Var.setScale(zlfVar.v);
                gd1Var.setRotation((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                size = i3;
                ue8Var3 = ue8Var;
                z = false;
                b = 1;
                b4 = 2;
            }
        }
        final ue8 ue8Var6 = ue8Var3;
        this.D0.setVisibility(4);
        c6 c6Var = new c6(context, (byte) 22);
        this.C0 = c6Var;
        addView(c6Var);
        ?? b06Var = new b06(ue8Var6, context, (byte) 0);
        this.F0 = b06Var;
        b06Var.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        b06Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(b06Var, f2i.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        imageView.setBackground(eve.d0(1090519039, 1, -1));
        final byte b7 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: jz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b8 = b7;
                ue8 ue8Var7 = ue8Var6;
                switch (b8) {
                    case 0:
                        zz5 zz5Var2 = ue8Var7.A0;
                        if (zz5Var2 != null && (zz5Var2.getCurrentBrush() instanceof w11)) {
                            zz5Var2.b();
                            ue8Var7.X0.setSelectedIndex(1);
                            ue8Var7.s((x11) x11.a.get(0));
                            break;
                        } else {
                            ue8Var7.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        zz5 zz5Var3 = ue8Var7.A0;
                        yff yffVar2 = ue8Var7.j0;
                        if (yffVar2.a()) {
                            if (zz5Var3 != null && (zz5Var3.getCurrentBrush() instanceof w11)) {
                                zz5Var3.b();
                                ue8Var7.X0.setSelectedIndex(1);
                                ue8Var7.s((x11) x11.a.get(0));
                            }
                            zz5Var3.a();
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            ue8Var7.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        y34 y34Var = ue8Var7.w0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (ue8Var7.P1) {
                            ue8Var7.c0(false);
                        }
                        ue8Var7.m0(ue8Var7.w0);
                        ue8Var7.n0(null, true);
                        break;
                    default:
                        ue8Var7.n0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        b06Var.addView(imageView, f2i.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eve.d0(822083583, 7, -1));
        linearLayout.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, f2i.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, f2i.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new t20((byte) 8));
        b06Var.addView(linearLayout, f2i.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(eve.d0(822083583, 7, -1));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setText(md6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        final byte b8 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: jz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b8;
                ue8 ue8Var7 = ue8Var6;
                switch (b82) {
                    case 0:
                        zz5 zz5Var2 = ue8Var7.A0;
                        if (zz5Var2 != null && (zz5Var2.getCurrentBrush() instanceof w11)) {
                            zz5Var2.b();
                            ue8Var7.X0.setSelectedIndex(1);
                            ue8Var7.s((x11) x11.a.get(0));
                            break;
                        } else {
                            ue8Var7.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        zz5 zz5Var3 = ue8Var7.A0;
                        yff yffVar2 = ue8Var7.j0;
                        if (yffVar2.a()) {
                            if (zz5Var3 != null && (zz5Var3.getCurrentBrush() instanceof w11)) {
                                zz5Var3.b();
                                ue8Var7.X0.setSelectedIndex(1);
                                ue8Var7.s((x11) x11.a.get(0));
                            }
                            zz5Var3.a();
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            ue8Var7.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        y34 y34Var = ue8Var7.w0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (ue8Var7.P1) {
                            ue8Var7.c0(false);
                        }
                        ue8Var7.m0(ue8Var7.w0);
                        ue8Var7.n0(null, true);
                        break;
                    default:
                        ue8Var7.n0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        b06Var.addView(textView2, f2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(eve.d0(822083583, 7, -1));
        textView3.setText(md6.M0(2131752024, null));
        textView3.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 16.0f);
        final byte b9 = 2;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: jz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b9;
                ue8 ue8Var7 = ue8Var6;
                switch (b82) {
                    case 0:
                        zz5 zz5Var2 = ue8Var7.A0;
                        if (zz5Var2 != null && (zz5Var2.getCurrentBrush() instanceof w11)) {
                            zz5Var2.b();
                            ue8Var7.X0.setSelectedIndex(1);
                            ue8Var7.s((x11) x11.a.get(0));
                            break;
                        } else {
                            ue8Var7.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        zz5 zz5Var3 = ue8Var7.A0;
                        yff yffVar2 = ue8Var7.j0;
                        if (yffVar2.a()) {
                            if (zz5Var3 != null && (zz5Var3.getCurrentBrush() instanceof w11)) {
                                zz5Var3.b();
                                ue8Var7.X0.setSelectedIndex(1);
                                ue8Var7.s((x11) x11.a.get(0));
                            }
                            zz5Var3.a();
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            ue8Var7.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        y34 y34Var = ue8Var7.w0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (ue8Var7.P1) {
                            ue8Var7.c0(false);
                        }
                        ue8Var7.m0(ue8Var7.w0);
                        ue8Var7.n0(null, true);
                        break;
                    default:
                        ue8Var7.n0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        b06Var.addView(textView3, f2i.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(eve.d0(822083583, 7, -1));
        textView4.setText(md6.M0(2131751277, null));
        textView4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 16.0f);
        final byte b10 = 3;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: jz5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b10;
                ue8 ue8Var7 = ue8Var6;
                switch (b82) {
                    case 0:
                        zz5 zz5Var2 = ue8Var7.A0;
                        if (zz5Var2 != null && (zz5Var2.getCurrentBrush() instanceof w11)) {
                            zz5Var2.b();
                            ue8Var7.X0.setSelectedIndex(1);
                            ue8Var7.s((x11) x11.a.get(0));
                            break;
                        } else {
                            ue8Var7.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        zz5 zz5Var3 = ue8Var7.A0;
                        yff yffVar2 = ue8Var7.j0;
                        if (yffVar2.a()) {
                            if (zz5Var3 != null && (zz5Var3.getCurrentBrush() instanceof w11)) {
                                zz5Var3.b();
                                ue8Var7.X0.setSelectedIndex(1);
                                ue8Var7.s((x11) x11.a.get(0));
                            }
                            zz5Var3.a();
                            yffVar2.c.clear();
                            yffVar2.b.clear();
                            pm.h3(new t9f(yffVar2, (byte) 10));
                            ue8Var7.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        y34 y34Var = ue8Var7.w0;
                        if (y34Var instanceof wse) {
                            pm.x1(((wse) y34Var).getFocusedView());
                        }
                        if (ue8Var7.P1) {
                            ue8Var7.c0(false);
                        }
                        ue8Var7.m0(ue8Var7.w0);
                        ue8Var7.n0(null, true);
                        break;
                    default:
                        ue8Var7.n0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        b06Var.addView(textView4, f2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        c06 c06Var = new c06(ue8Var6, context);
        this.G0 = c06Var;
        c06Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), 0);
        c06Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(c06Var, f2i.e(-1, jq7.o1, 80));
        cz7 cz7Var = new cz7(context, bitmap2 != null);
        this.X0 = cz7Var;
        cz7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        cz7Var.setDelegate(this);
        cz7Var.setSelectedIndex(1);
        c06Var.addView(cz7Var, f2i.c(48.0f, -1));
        zy7 zy7Var = new zy7(context);
        this.Y0 = zy7Var;
        zy7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        zy7Var.setVisibility(8);
        zy7Var.setDelegate(this);
        zy7Var.setAlignment(r98.e(i).g);
        c06Var.addView(zy7Var, f2i.c(48.0f, -1));
        b06 b06Var2 = new b06(ue8Var6, context, (byte) 1);
        this.H0 = b06Var2;
        addView(b06Var2, f2i.c(-1.0f, -1));
        kz7 kz7Var = new kz7(context);
        this.Z0 = kz7Var;
        kz7Var.setVisibility(8);
        kz7Var.setOnItemClickListener(new ah4(ue8Var6, (byte) 9));
        zy7Var.setTypefaceListView(kz7Var);
        b06Var2.addView(kz7Var, f2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, pm.M(1.0f)));
        this.h1.setColor(eve.u0(eve.A8, this.v1));
        uz5 uz5Var = new uz5(ue8Var6, context);
        this.l1 = uz5Var;
        uz5Var.setVisibility(8);
        uz5Var.setColorPalette(r98.e(i));
        uz5Var.setColorListener(new kz5(ue8Var6, (byte) 0));
        c06Var.addView(uz5Var, f2i.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qy7 qy7Var = new qy7(context);
        this.e0 = qy7Var;
        qy7Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        qy7Var.setBackground(eve.d0(1090519039, 1, -1));
        c06Var.addView(qy7Var, f2i.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        uy7 uy7Var = new uy7(context);
        this.f0 = uy7Var;
        uy7Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        uy7Var.setBackground(eve.d0(1090519039, 1, -1));
        uy7Var.setOnClickListener(new zy4(ue8Var6, context, bitmap2, (byte) 5));
        c06Var.addView(uy7Var, f2i.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t08 t08Var = new t08(context);
        this.P0 = t08Var;
        t08Var.setColorSwatch(this.p1);
        t08Var.setRenderView(this.A0);
        t08Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        t08Var.setOnUpdate(new wz2((Object) ue8Var6, i, (byte) 18));
        addView(t08Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, f2i.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(pm.M(2.0f));
        o0(this.p1, null);
        s((x11) x11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pm.M(100.0f), (int) (point.y * 0.65d))));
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

    private ala getPaintingSize() {
        ala alaVar = this.v0;
        if (alaVar != null) {
            return alaVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = yda.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        ala alaVar2 = new ala(width, height);
        float f = i;
        alaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        alaVar2.b = floor;
        if (floor > f) {
            alaVar2.b = f;
            alaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = alaVar2;
        return alaVar2;
    }

    public static void q0(wse wseVar, int i) {
        wseVar.setAlign(i);
        int i2 = 2;
        wseVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = md6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        wseVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        ceb cebVar = this.p1;
        int i2 = cebVar.a;
        cebVar.a = i;
        o0(cebVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ro(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        y34 y34Var = this.w0;
        if (y34Var instanceof wse) {
            ((wse) y34Var).setType(i);
        }
        r98 e = r98.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(y34 y34Var) {
        boolean z = y34Var instanceof gd1;
        t08 t08Var = this.P0;
        if (z) {
            t08Var.b(0.3f, 1.1f);
        } else {
            t08Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, f2i.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(md6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = eve.c6;
        iz5 iz5Var = this.v1;
        fwe.R(textView2, eve.d0(eve.u0(i, iz5Var), 7, -1), null, fwe.M(i), iz5Var);
        this.U0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(pm.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new hz5(this, (byte) 0));
        this.J0.addView(this.U0, f2i.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(md6.M0(2131746808, null).toUpperCase());
        fwe.R(this.V0, eve.d0(eve.u0(i, iz5Var), 7, -1), null, fwe.M(i), iz5Var);
        this.V0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.V0.setOnClickListener(new hz5(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(pm.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, f2i.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(md6.M0(2131746807, null).toUpperCase());
        fwe.R(this.W0, eve.d0(eve.u0(i, iz5Var), 7, -1), null, fwe.M(i), iz5Var);
        this.W0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(pm.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new hz5(this, (byte) 4));
        this.J0.addView(this.W0, f2i.p(0, -2, 1.0f, 16));
    }

    @Override // w34
    public final void A(y34 y34Var) {
        int[] b0 = b0(y34Var);
        u0(new sz5(this, y34Var, (byte) 2), this, 51, b0[0], b0[1] - pm.M(32.0f));
    }

    @Override // xy7
    public final void D() {
        v0(true);
    }

    @Override // fla
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > pm.M(50.0f) && this.Q1 && !pm.E && !pm.S1()) {
            if (z) {
                this.U1 = i;
                rd7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                rd7.f1().edit().putInt("kbd_height", this.T1).commit();
            }
        }
        if (this.P1) {
            int i2 = z ? this.U1 : this.T1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = pm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                bz5 bz5Var = ((ue8) this).Y1.O1;
                if (bz5Var != null) {
                    bz5Var.a();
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
        y34 y34Var = this.w0;
        if (y34Var instanceof wse) {
            z2 = ((wse) y34Var).getEditText().isFocused() && i > 0;
            this.Q1 = z2;
        } else {
            this.Q1 = false;
            z2 = false;
        }
        if (z2 && this.P1) {
            t0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            bz5 bz5Var2 = ((ue8) this).Y1.O1;
            if (bz5Var2 != null) {
                bz5Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new sz5(this, (y34) view, (byte) 1)).start();
    }

    public final PointF V() {
        ala paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) qm8.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final gd1 W() {
        ((ue8) this).Y1.k0.isFocusable();
        ala paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        gd1 gd1Var = new gd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new ceb(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        lz5 lz5Var = new lz5(this, (byte) 2);
        gd1Var.B0 = (int) (0.5f * f);
        gd1Var.C0 = (int) (f * 2.0f);
        gd1Var.D0 = lz5Var;
        final byte b = 1;
        gd1Var.E0 = true;
        gd1Var.setStickyX(2);
        gd1Var.setDelegate(this);
        gd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        gd1Var.setTypeface(r98.e(this.u1).j);
        gd1Var.setType(3);
        bd1 bd1Var = this.E1;
        if (bd1Var != null) {
            bd1Var.b(gd1Var);
        } else {
            final o53 o53Var = this.G1;
            Objects.requireNonNull(o53Var);
            gd1Var.setPositionProvider(new ix4((Object) o53Var, (byte) 22));
            final byte b2 = 0;
            gd1Var.setOnEditing(new xjf() { // from class: tz5
                @Override // xjf
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            o53Var.c(((Boolean) obj).booleanValue());
                            break;
                        default:
                            o53Var.O(((Long) obj).longValue());
                            break;
                    }
                }
            });
            gd1Var.setOnSeek(new xjf() { // from class: tz5
                @Override // xjf
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            o53Var.c(((Boolean) obj).booleanValue());
                            break;
                        default:
                            o53Var.O(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.D0.addView(gd1Var, f2i.c(-2.0f, -2));
        q0(gd1Var, 1);
        op6 op6Var = this.l0;
        if (op6Var != null) {
            gd1Var.j(1.0f / op6Var.c);
            gd1Var.f(-(op6Var.k + op6Var.d));
        }
        return gd1Var;
    }

    public final ic8 X(String str, boolean z) {
        float f;
        ala alaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            xc4.g(e, true);
            f = 1.0f;
        }
        a06 a06Var = this.D0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(a06Var.getMeasuredWidth() * 0.5d);
            alaVar = new ala(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(a06Var.getMeasuredHeight() * 0.5d);
            alaVar = new ala(f * floor2, floor2);
        }
        ala alaVar2 = alaVar;
        Pair P0 = pm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = alaVar2.a;
            alaVar2.a = alaVar2.b;
            alaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        ic8 ic8Var = new ic8(context, V, alaVar2, str, intValue);
        ic8Var.setDelegate(this);
        a06Var.addView(ic8Var);
        if (z) {
            l0(ic8Var);
            n0(ic8Var, true);
        }
        return ic8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xz5 Y(Object obj, dsb dsbVar, boolean z) {
        l8c l8cVar;
        float f;
        f06 f06Var;
        double d;
        f06 f06Var2;
        PointF pointF;
        boolean P4;
        ArrayList arrayList;
        cb8 cb8Var;
        f06 f06Var3;
        int i;
        float f2;
        int i2 = 0;
        while (true) {
            if (i2 >= dsbVar.attributes.size()) {
                l8cVar = null;
                break;
            }
            esb esbVar = dsbVar.attributes.get(i2);
            if (esbVar instanceof msb) {
                l8cVar = ((msb) esbVar).mask_coords;
                break;
            }
            i2++;
        }
        float f3 = 0.75f;
        op6 op6Var = this.l0;
        if (op6Var != null) {
            f = -(op6Var.k + op6Var.d);
            f3 = 0.75f / op6Var.c;
        } else {
            f = 0.0f;
        }
        f06 f06Var4 = new f06(V(), f3, f);
        a06 a06Var = this.D0;
        if (l8cVar == null || (arrayList = this.R0) == null || arrayList.size() == 0) {
            f06Var = f06Var4;
            d = 0.5d;
        } else {
            int i3 = l8cVar.n;
            long j = dsbVar.id;
            if (i3 >= 0 && i3 <= 3 && !this.R0.isEmpty()) {
                int size = this.R0.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    cb8 cb8Var2 = (cb8) this.R0.get(nextInt);
                    if (cb8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = cb8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < a06Var.getChildCount()) {
                            View childAt = a06Var.getChildAt(i5);
                            cb8 cb8Var3 = cb8Var2;
                            if (childAt instanceof p1b) {
                                p1b p1bVar = (p1b) childAt;
                                if (p1bVar.getAnchor() == i3) {
                                    PointF position = p1bVar.getPosition();
                                    f06Var3 = f06Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == p1bVar.getSticker().id || this.R0.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    cb8Var2 = cb8Var3;
                                    f06Var4 = f06Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            f06Var3 = f06Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            cb8Var2 = cb8Var3;
                            f06Var4 = f06Var3;
                            size = i;
                            f4 = f2;
                        }
                        f06Var = f06Var4;
                        cb8Var = cb8Var2;
                        break loop1;
                    }
                    f06Var3 = f06Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    f06Var4 = f06Var3;
                    size = i;
                }
            }
            f06Var = f06Var4;
            d = 0.5d;
            cb8Var = null;
            if (cb8Var != null) {
                PointF a = cb8Var.a(i3);
                float f5 = i3 == 1 ? cb8Var.e : cb8Var.a;
                float f6 = cb8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * l8cVar.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * l8cVar.x);
                float cos = (float) (Math.cos(d2) * d3 * l8cVar.x);
                double d4 = radians + 1.5707963267948966d;
                f06Var2 = new f06(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * l8cVar.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * l8cVar.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                ala alaVar = new ala(floor2, floor2);
                pointF = f06Var2.a;
                xz5 xz5Var = new xz5(this, context, pointF, f06Var2.c, f06Var2.b, alaVar, dsbVar, obj);
                P4 = n57.P4(dsbVar);
                ImageReceiver imageReceiver = xz5Var.C0;
                if (P4) {
                    imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.k0(12);
                if (pointF.x == a06Var.getMeasuredWidth() / 2.0f) {
                    xz5Var.setStickyX(2);
                }
                if (pointF.y == a06Var.getMeasuredHeight() / 2.0f) {
                    xz5Var.setStickyY(2);
                }
                xz5Var.setDelegate(this);
                a06Var.addView(xz5Var);
                if (z) {
                    l0(xz5Var);
                    n0(xz5Var, true);
                }
                return xz5Var;
            }
        }
        f06Var2 = f06Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        ala alaVar2 = new ala(floor22, floor22);
        pointF = f06Var2.a;
        xz5 xz5Var2 = new xz5(this, context2, pointF, f06Var2.c, f06Var2.b, alaVar2, dsbVar, obj);
        P4 = n57.P4(dsbVar);
        ImageReceiver imageReceiver2 = xz5Var2.C0;
        if (P4) {
        }
        imageReceiver2.k0(12);
        if (pointF.x == a06Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == a06Var.getMeasuredHeight() / 2.0f) {
        }
        xz5Var2.setDelegate(this);
        a06Var.addView(xz5Var2);
        if (z) {
        }
        return xz5Var2;
    }

    public final wse Z(boolean z) {
        ((ue8) this).Y1.k0.isFocusable();
        ala paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        wse wseVar = new wse(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        lz5 lz5Var = new lz5(this, (byte) 3);
        wseVar.B0 = (int) (0.5f * f);
        wseVar.C0 = (int) (f * 2.0f);
        wseVar.D0 = lz5Var;
        float f2 = x0.x;
        a06 a06Var = this.D0;
        if (f2 == a06Var.getMeasuredWidth() / 2.0f) {
            wseVar.setStickyX(2);
        }
        if (x0.y == a06Var.getMeasuredHeight() / 2.0f) {
            wseVar.setStickyY(2);
        }
        wseVar.setDelegate(this);
        wseVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        wseVar.setTypeface(r98.e(i).j);
        wseVar.setType(r98.e(i).h);
        a06Var.addView(wseVar, f2i.c(-2.0f, -2));
        op6 op6Var = this.l0;
        if (op6Var != null) {
            wseVar.j(1.0f / op6Var.c);
            wseVar.f(-(op6Var.k + op6Var.d));
        }
        if (z) {
            l0(wseVar);
            wseVar.q();
            n0(wseVar, false);
            wseVar.getFocusedView().requestFocus();
            pm.J3(wseVar.getFocusedView());
            this.x0 = true;
            int i2 = r98.e(i).g;
            zy7 zy7Var = this.Y0;
            zy7Var.d(i2, true);
            zy7Var.setOutlineType(r98.e(i).h);
        }
        return wseVar;
    }

    @Override // bz7, xy7
    public final void a() {
        s0(true);
    }

    public final void a0() {
        y34 y34Var = this.w0;
        if (!(y34Var instanceof wse) || this.x0) {
            return;
        }
        wse wseVar = (wse) y34Var;
        if (wseVar instanceof gd1) {
            gd1 gd1Var = (gd1) wseVar;
            gd1Var.z();
            if (gd1Var.H0 == null) {
                return;
            }
        }
        this.x0 = true;
        wseVar.q();
        View focusedView = wseVar.getFocusedView();
        focusedView.requestFocus();
        pm.J3(focusedView);
    }

    @Override // gla, xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A8));
        hashSet.add(Integer.valueOf(eve.b5));
        hashSet.add(Integer.valueOf(eve.d5));
        hashSet.add(Integer.valueOf(eve.l5));
        hashSet.add(Integer.valueOf(eve.tf));
        hashSet.add(Integer.valueOf(eve.wf));
        hashSet.add(Integer.valueOf(eve.zf));
        hashSet.add(Integer.valueOf(eve.Df));
        hashSet.add(Integer.valueOf(eve.yf));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.vi));
        hashSet.add(Integer.valueOf(eve.oi));
        hashSet.add(Integer.valueOf(eve.ni));
        hashSet.add(Integer.valueOf(eve.pi));
        hashSet.add(Integer.valueOf(eve.qi));
        hashSet.add(Integer.valueOf(eve.vf));
        hashSet.add(Integer.valueOf(eve.uf));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.g7));
        hashSet.add(Integer.valueOf(eve.f7));
        hashSet.add(Integer.valueOf(eve.h7));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.X6));
    }

    @Override // xy7
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(y34 y34Var) {
        float[] fArr = this.M1;
        fArr[0] = y34Var.getWidth() / 2.0f;
        fArr[1] = y34Var.getHeight() / 2.0f;
        y34Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + y34Var.getLeft();
        fArr[1] = fArr[1] + y34Var.getTop();
        Object parent = y34Var.getParent();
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
        Point point = pm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) qm8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override // xy7
    public final void c(int i) {
        y34 y34Var = this.w0;
        if (y34Var instanceof wse) {
            q0((wse) y34Var, i);
            r98 e = r98.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        byte b = 0;
        if (this.P1) {
            t0(0);
        }
        if (z) {
            d24 d24Var = this.O1;
            if (d24Var == null || d24Var.getVisibility() != 0) {
                d0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
            ofFloat.addUpdateListener(new mz5(this, b));
            this.R1 = true;
            ofFloat.addListener(new yz5(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void d0() {
        d24 d24Var;
        bz5 bz5Var;
        if (this.S1 > 0 && (bz5Var = ((ue8) this).Y1.O1) != null) {
            bz5Var.a();
        }
        if (!this.P1 && (d24Var = this.O1) != null && d24Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a06 a06Var;
        wse wseVar;
        String str;
        if (i != jq7.L5 || (a06Var = this.D0) == null) {
            return;
        }
        for (int i3 = 0; i3 < a06Var.getChildCount(); i3++) {
            View childAt = a06Var.getChildAt(i3);
            if ((childAt instanceof wse) && (str = (wseVar = (wse) childAt).F0) != null) {
                wseVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        op6 op6Var;
        c6 c6Var;
        a06 a06Var = this.D0;
        if (view == a06Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                float M = pm.M(24.0f * e);
                int q1 = eve.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(M, 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
                canvas.translate(a06Var.getX(), a06Var.getY());
                canvas.scale(a06Var.getScaleX(), a06Var.getScaleY(), a06Var.getWidth() / 2.0f, a06Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, a06Var.getWidth(), a06Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, a06Var.getWidth(), a06Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == a06Var && a06Var.getClipChildren()) || (view == (c6Var = this.C0) && c6Var.getClipChildren()))) && (op6Var = this.l0) != null) {
            canvas.save();
            r10 = this.z0 ? 0 : pm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = op6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * op6Var.e)) / op6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * op6Var.f)) / op6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - pm.M(48.0f))) - scaleY) / 2.0f) + pm.M(8.0f) + r10 + this.q0;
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
        Bitmap bitmap = this.i0;
        i13 i13Var = null;
        try {
            try {
                j84 j84Var = new j84(getContext());
                j84Var.g(1);
                j84Var.f(1);
                j84Var.b = false;
                k84 a = j84Var.a();
                if (a.c.k()) {
                    qg2 qg2Var = new qg2((byte) 16);
                    ke0 ke0Var = (ke0) qg2Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    qg2Var.d = bitmap;
                    ke0Var.a = width;
                    ke0Var.b = height;
                    ke0Var.c = getFrameRotation();
                    if (((ByteBuffer) qg2Var.c) == null && ((Bitmap) qg2Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray q = a.q(qg2Var);
                        ArrayList arrayList = new ArrayList();
                        ala paintingSize = getPaintingSize();
                        for (int i = 0; i < q.size(); i++) {
                            i84 i84Var = (i84) q.get(q.keyAt(i));
                            int i2 = this.S0;
                            cb8 cb8Var = new cb8(i84Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (cb8Var.d != null) {
                                arrayList.add(cb8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                } else if (i21.a) {
                    xc4.d("face detection is not operational");
                }
                a.l();
            } catch (Exception e) {
                xc4.g(e, true);
                if (0 != 0) {
                    i13Var.l();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                i13Var.l();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        r98 r98Var = this.A1;
        r98Var.h(intValue, true);
        r98Var.g();
        setNewColor(num.intValue());
        int d = r98Var.d();
        uz5 uz5Var = this.l1;
        uz5Var.setSelectedColorIndex(d);
        uz5Var.getAdapter().f();
    }

    public final /* synthetic */ void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return pm.M(24.0f);
    }

    public int getAdditionalTop() {
        return pm.M(48.0f);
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
        op6 op6Var = this.l0;
        if (op6Var != null) {
            return op6Var.d + op6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<hzb> getMasks() {
        pn[] pnVarArr;
        a06 a06Var = this.D0;
        int childCount = a06Var.getChildCount();
        ArrayList arrayList = null;
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = a06Var.getChildAt(i);
            if (childAt instanceof p1b) {
                dsb sticker = ((p1b) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                izb izbVar = new izb(b);
                izbVar.id = sticker.id;
                izbVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                izbVar.file_reference = bArr;
                if (bArr == null) {
                    izbVar.file_reference = new byte[0];
                }
                arrayList.add(izbVar);
            } else if (childAt instanceof wse) {
                CharSequence text = ((wse) childAt).getText();
                if ((text instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) != null) {
                    for (pn pnVar : pnVarArr) {
                        if (pnVar != null) {
                            dsb dsbVar = pnVar.document;
                            if (dsbVar == null) {
                                dsbVar = en.e(this.u1, pnVar.getDocumentId());
                            }
                            if (dsbVar != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                izb izbVar2 = new izb(b);
                                izbVar2.id = dsbVar.id;
                                izbVar2.access_hash = dsbVar.access_hash;
                                byte[] bArr2 = dsbVar.file_reference;
                                izbVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    izbVar2.file_reference = new byte[0];
                                }
                                arrayList.add(izbVar2);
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

    public jb9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        y34 y34Var = this.w0;
        a06 a06Var = this.D0;
        if (y34Var == null) {
            return getY() + a06Var.getMeasuredHeight();
        }
        y34Var.getLocationInWindow(new int[2]);
        return (a06Var.getScaleY() * this.w0.getHeight()) + r2[1];
    }

    public nue getThanosEffect() {
        if (!nue.c()) {
            return null;
        }
        if (this.E0 == null) {
            nue nueVar = new nue(getContext(), new lz5(this, (byte) 0));
            this.E0 = nueVar;
            addView(nueVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        zz5 zz5Var = this.A0;
        float translationX = ((x - zz5Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / zz5Var.getScaleX();
        float y = ((((motionEvent.getY() - zz5Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + pm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / zz5Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-zz5Var.getRotation());
        double d2 = y;
        float measuredWidth = (zz5Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (zz5Var.getMeasuredHeight() / 2.0f) + ((float) qm8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        zz5Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        y34 y34Var;
        y34 y34Var2 = this.w0;
        if (y34Var2 != null) {
            PointF x0 = x0(y34Var2);
            y34 y34Var3 = this.w0;
            boolean z = y34Var3 instanceof p1b;
            a06 a06Var = this.D0;
            if (z) {
                p1b p1bVar = new p1b(getContext(), (p1b) this.w0, x0);
                p1bVar.setDelegate(this);
                a06Var.addView(p1bVar);
                y34Var = p1bVar;
            } else if (y34Var3 instanceof wse) {
                wse wseVar = new wse(getContext(), (wse) this.w0, x0);
                wseVar.setDelegate(this);
                wseVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                a06Var.addView(wseVar, f2i.c(-2.0f, -2));
                y34Var = wseVar;
            } else {
                y34Var = null;
            }
            l0(y34Var);
            n0(y34Var, true);
        }
        o8 o8Var = this.w1;
        if (o8Var == null || !o8Var.isShowing()) {
            return;
        }
        this.w1.d(true);
    }

    @Override // w34
    public final boolean i(y34 y34Var) {
        return n0(y34Var, true);
    }

    public final void i0(boolean z) {
        if (this.K0 == 0) {
            this.P0.setLayerType(z ? 2 : 0, null);
            this.G0.setLayerType(z ? 2 : 0, null);
            this.F0.setLayerType(z ? 2 : 0, null);
        }
    }

    public final boolean j0() {
        if (this.q1) {
            s0(false);
            return true;
        }
        if (this.P1) {
            c0(true);
            return true;
        }
        if (!this.x0) {
            return false;
        }
        n0(null, true);
        return true;
    }

    public abstract void k0(boolean z);

    public final void l0(y34 y34Var) {
        if (y34Var == null) {
            return;
        }
        this.j0.b(y34Var.getUUID(), new sz5(this, y34Var, (byte) 0));
    }

    public final void m0(y34 y34Var) {
        y34 y34Var2 = this.w0;
        if (y34Var == y34Var2 && y34Var2 != null) {
            y34Var2.l(y34Var2.r0, false);
            this.w0 = null;
            if (y34Var instanceof wse) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(y34Var);
        if (y34Var != null) {
            UUID uuid = y34Var.getUUID();
            yff yffVar = this.j0;
            yffVar.b.remove(uuid);
            yffVar.c.remove(uuid);
            pm.h3(new t9f(yffVar, (byte) 10));
        }
        t08 t08Var = this.P0;
        se3 se3Var = this.Q0;
        t08Var.setValueOverride(se3Var);
        t08Var.setShowPreview(true);
        float f = se3Var.get();
        ceb cebVar = this.p1;
        cebVar.c = f;
        o0(cebVar, null);
    }

    public final boolean n0(y34 y34Var, boolean z) {
        g06 g06Var;
        boolean z2;
        int i;
        boolean z3 = y34Var instanceof wse;
        byte b = 2;
        byte b2 = 0;
        if (z3 && ((i = this.L0) != -1 ? i != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            wse wseVar = (wse) y34Var;
            int gravity = wseVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            zy7 zy7Var = this.Y0;
            zy7Var.setAlignment(i2);
            zy7Var.setTypeface(wseVar.getTypeface().a);
            zy7Var.e(wseVar.getType(), true);
            this.H0.invalidate();
        }
        y34 y34Var2 = this.w0;
        if (y34Var2 == null) {
            g06Var = this;
            z2 = false;
        } else {
            if (y34Var2 == y34Var) {
                boolean z4 = this.x0;
                if (!z4 && (y34Var2 instanceof gd1) && !y34Var.i0) {
                    a0();
                    return true;
                }
                if (!z4) {
                    int[] b0 = b0(y34Var2);
                    u0(new sz5(this, y34Var2, b), this, 51, b0[0], b0[1] - pm.M(32.0f));
                    return true;
                }
                if (y34Var2 instanceof wse) {
                    pm.J3(((wse) y34Var2).getFocusedView());
                    c0(false);
                }
                return true;
            }
            g06Var = this;
            y34Var2.l(y34Var2.r0, false);
            y34 y34Var3 = g06Var.w0;
            if (y34Var3 instanceof wse) {
                ((wse) y34Var3).r();
                if (!z3) {
                    g06Var.x0 = false;
                    pm.x1(((wse) g06Var.w0).getFocusedView());
                    g06Var.c0(false);
                }
            }
            z2 = true;
        }
        y34 y34Var4 = g06Var.w0;
        g06Var.w0 = y34Var;
        if ((y34Var4 instanceof wse) && TextUtils.isEmpty(((wse) y34Var4).getText()) && !(y34Var4 instanceof gd1)) {
            g06Var.m0(y34Var4);
        }
        y34 y34Var5 = g06Var.w0;
        se3 se3Var = g06Var.Q0;
        ceb cebVar = g06Var.p1;
        t08 t08Var = g06Var.P0;
        if (y34Var5 == null) {
            ValueAnimator valueAnimator2 = g06Var.N0;
            if (valueAnimator2 != null && g06Var.L0 != 0) {
                valueAnimator2.cancel();
            }
            if (g06Var.q1) {
                g06Var.s0(false);
            }
            g06Var.y0(0);
            t08Var.setValueOverride(se3Var);
            t08Var.setShowPreview(true);
            cebVar.c = se3Var.get();
            g06Var.o0(cebVar, null);
            return z2;
        }
        c6 c6Var = g06Var.C0;
        y34Var5.r0 = c6Var;
        y34Var5.l(c6Var, true);
        g06Var.D0.bringChildToFront(g06Var.w0);
        y34 y34Var6 = g06Var.w0;
        if (!(y34Var6 instanceof wse)) {
            t08Var.setValueOverride(se3Var);
            t08Var.setShowPreview(true);
            cebVar.c = se3Var.get();
            g06Var.o0(cebVar, null);
            return true;
        }
        wse wseVar2 = (wse) y34Var6;
        wseVar2.E0 = false;
        wseVar2.getSwatch().c = cebVar.c;
        g06Var.o0(wseVar2.getSwatch(), null);
        float f = (int) (g06Var.v0.a / 9.0f);
        g06Var.setTextWeightRange(wseVar2);
        t08Var.setValueOverride(new vz5(wseVar2, f, b2));
        t08Var.setShowPreview(false);
        return true;
    }

    @Override // w34
    public final boolean o() {
        return true;
    }

    public final void o0(ceb cebVar, Integer num) {
        ceb cebVar2 = this.p1;
        if (cebVar2 != cebVar) {
            cebVar2.a = cebVar.a;
            cebVar2.b = cebVar.b;
            cebVar2.c = cebVar.c;
            int i = this.u1;
            r98.e(i).h(cebVar.a, true);
            r98.e(i).j(cebVar.c);
        }
        int i2 = cebVar.a;
        zz5 zz5Var = this.A0;
        zz5Var.setColor(i2);
        zz5Var.setBrushSize(cebVar.c);
        int i3 = cebVar2.a;
        if (num == null || num.intValue() == i3) {
            c06 c06Var = this.G0;
            if (c06Var != null) {
                c06Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new u24((ViewGroup) this, (Serializable) num, i3, (byte) 2));
            duration.start();
        }
        y34 y34Var = this.w0;
        if (!(y34Var instanceof wse) || this.D1) {
            return;
        }
        ((wse) y34Var).setSwatch(new ceb(cebVar.b, cebVar.c, cebVar.a));
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.L5);
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        bd1 bd1Var = this.E1;
        if (bd1Var != null) {
            bd1Var.f(null);
            cd1 cd1Var = bd1Var.c;
            if (cd1Var != null) {
                cd1Var.b();
                bd1Var.c = null;
            }
            bd1Var.a.c(false);
        }
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.L5);
    }

    @Override // hla, gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.O1 != null) {
            int measuredHeight = pm.S1() ? i6 - this.O1.getMeasuredHeight() : (J() + i6) - this.O1.getMeasuredHeight();
            d24 d24Var = this.O1;
            d24Var.layout(0, measuredHeight, d24Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.z0 ? 0 : pm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        zz5 zz5Var = this.A0;
        int ceil = (int) Math.ceil((i5 - zz5Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + s98.u(8.0f, (((i6 - currentActionBarHeight) - pm.M(48.0f)) - zz5Var.getMeasuredHeight()) / 2, i7);
        zz5Var.layout(ceil, additionalTop, zz5Var.getMeasuredWidth() + ceil, zz5Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = zz5Var.getMeasuredWidth();
        a06 a06Var = this.D0;
        int measuredWidth2 = ((measuredWidth - a06Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((zz5Var.getMeasuredHeight() - a06Var.getMeasuredHeight()) / 2) + additionalTop;
        a06Var.layout(measuredWidth2, measuredHeight2, a06Var.getMeasuredWidth() + measuredWidth2, a06Var.getMeasuredHeight() + measuredHeight2);
        nue nueVar = this.E0;
        if (nueVar != null) {
            nueVar.layout(measuredWidth2, measuredHeight2, a06Var.getMeasuredWidth() + measuredWidth2, a06Var.getMeasuredHeight() + measuredHeight2);
        }
        c6 c6Var = this.C0;
        c6Var.layout(ceil, additionalTop, c6Var.getMeasuredWidth() + ceil, c6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        wc1 wc1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((pm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - pm.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - pm.M(48.0f);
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
        a06 a06Var = this.D0;
        a06Var.setScaleX(f4);
        a06Var.setScaleY(this.u0);
        a06Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
        nue nueVar = this.E0;
        if (nueVar != null) {
            nueVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        bd1 bd1Var = this.E1;
        if (bd1Var != null && (wc1Var = bd1Var.e) != null) {
            wc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), TLObject.FLAG_30));
        b06 b06Var = this.F0;
        b06Var.setPadding(b06Var.getPaddingLeft(), pm.M(12.0f) + pm.m, b06Var.getPaddingRight(), b06Var.getPaddingBottom());
        measureChild(b06Var, i, i2);
        this.t0 = false;
        if (pm.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (pm.M(20.0f) < 0) {
            d0();
        }
        d24 d24Var = this.O1;
        if (d24Var != null) {
            measureChild(d24Var, i, i2);
        }
    }

    @Override // w34
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    public final void r0(float f, float f2, float f3, float f4, float f5) {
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
            op6 op6Var = this.l0;
            if (op6Var != null) {
                float f12 = op6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = op6Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (op6Var.e * r12)), f5 / ((int) (op6Var.f * r13)));
                f7 = f12 * max;
                float B = dja.B(op6Var.a, measuredWidth, f, max);
                float f13 = op6Var.c;
                f8 = (B * f13) + f2;
                f6 = 1.0f;
                f9 = (op6Var.b * measuredHeight * f * max * f13) + f11;
                f10 = op6Var.d + i2;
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
        z0();
        invalidate();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override // bz7
    public final void s(x11 x11Var) {
        boolean z = x11Var instanceof r11;
        t08 t08Var = this.P0;
        if (z || (x11Var instanceof t11)) {
            t08Var.b(0.4f, 1.75f);
        } else {
            t08Var.b(0.05f, 1.0f);
        }
        t08Var.setDrawCenter(!(x11Var instanceof w11));
        zz5 zz5Var = this.A0;
        if (zz5Var.getCurrentBrush() instanceof w11) {
            this.O0 = true;
        }
        zz5Var.setBrush(x11Var);
        ceb cebVar = this.p1;
        int i = cebVar.a;
        cebVar.a = r98.e(this.u1).c();
        cebVar.c = this.Q0.get();
        o0(cebVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        if (this.q1 != z) {
            this.q1 = z;
            eoa eoaVar = this.r1;
            if (eoaVar != null) {
                eoaVar.d();
            }
            eoa eoaVar2 = new eoa(new jl4(z ? 0.0f : 1000.0f));
            this.r1 = eoaVar2;
            foa foaVar = new foa();
            foaVar.i = z ? 1000.0f : 0.0f;
            foaVar.b(1250.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            byte b = 1;
            final boolean[] zArr = {this.Q1 || this.P1};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new gt3() { // from class: rz5
                @Override // gt3
                public final void a(eoa eoaVar3, float f, float f2) {
                    g06 g06Var = g06.this;
                    c06 c06Var = g06Var.G0;
                    float f3 = f / 1000.0f;
                    g06Var.s1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(g06Var.s1, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(g06Var.s1, 0.25f) / 0.25f));
                    uz5 uz5Var = g06Var.l1;
                    float f5 = g06Var.s1;
                    boolean z2 = z;
                    uz5Var.K1(z2, f5);
                    g06Var.f0.setProgress(g06Var.s1);
                    g06Var.e0.setProgress(g06Var.s1);
                    g06Var.J0.setTranslationY(pm.M(32.0f) * g06Var.s1);
                    if (zArr[0]) {
                        float f6 = g06Var.s1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        c06Var.setTranslationY(translationY - ((pm.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    c06Var.invalidate();
                    if (viewGroup == g06Var.Y0) {
                        g06Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new pz5(this, z, b));
            this.r1.h();
            if (z) {
                uz5 uz5Var = this.l1;
                uz5Var.setVisibility(0);
                uz5Var.setSelectedColorIndex(r98.e(this.u1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(zm0 zm0Var) {
        zm0Var.r(pm.M(4.0f));
        this.L1 = zm0Var;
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

    @Override // xy7
    public final void t() {
        bz5 bz5Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (bz5Var = ((ue8) this).Y1.O1) != null) {
            bz5Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            y34 y34Var = this.w0;
            if (y34Var instanceof wse) {
                pm.J3(((wse) y34Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        zy7 zy7Var = this.Y0;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            wy1 emojiButton = zy7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(uy1.e, true);
            }
            d24 d24Var = this.O1;
            if (d24Var != null) {
                this.P1 = false;
                if (pm.D || pm.E) {
                    d24Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.S1 = 0;
            }
            bz5 bz5Var = ((ue8) this).Y1.O1;
            if (bz5Var != null) {
                bz5Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        d24 d24Var2 = this.O1;
        boolean z = d24Var2 != null && d24Var2.getVisibility() == 0;
        d24 d24Var3 = this.O1;
        if (d24Var3 != null && d24Var3.g1 != yhf.w0) {
            removeView(d24Var3);
            d24Var3 = null;
            this.O1 = null;
        }
        if (d24Var3 == null) {
            d24 d24Var4 = new d24(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
            this.O1 = d24Var4;
            d24Var4.Y0 = true;
            d24Var4.setVisibility(8);
            if (pm.S1()) {
                this.O1.setForseMultiwindowLayout(true);
            }
            this.O1.setDelegate(new kg4(this));
            addView(this.O1);
        }
        this.O1.setVisibility(0);
        this.P1 = true;
        d24 d24Var5 = this.O1;
        if (this.T1 <= 0) {
            if (pm.S1()) {
                this.T1 = pm.M(150.0f);
            } else {
                this.T1 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
            }
        }
        int i2 = this.U1;
        if (i2 <= 0) {
            if (pm.S1()) {
                i2 = pm.M(150.0f);
                this.U1 = i2;
            } else {
                i2 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                this.U1 = i2;
            }
        }
        Point point = pm.q;
        if (point.x <= point.y) {
            i2 = this.T1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d24Var5.getLayoutParams();
        layoutParams.height = i2;
        d24Var5.setLayoutParams(layoutParams);
        if (!pm.E && !pm.S1()) {
            y34 y34Var = this.w0;
            if (y34Var instanceof wse) {
                pm.x1(((wse) y34Var).getEditText());
            }
        }
        this.S1 = i2;
        requestLayout();
        bz5 bz5Var2 = ((ue8) this).Y1.O1;
        if (bz5Var2 != null) {
            bz5Var2.a();
        }
        wy1 emojiButton2 = zy7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(uy1.d, true);
        }
        getHeight();
        if (z || this.Q1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
        ofFloat.addUpdateListener(new mz5(this, b2));
        ofFloat.addListener(new yz5(this, b));
        ofFloat.start();
    }

    @Override // w34
    public final void u(float f, float f2, float[] fArr) {
        Point point = pm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) qm8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, g06 g06Var, int i, int i2, int i3) {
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
            this.x1.setOnTouchListener(new d7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new oz5(this));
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
            this.w1.setOnDismissListener(new a7(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(g06Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override // gla, xue
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override // w34
    public final int[] v(y34 y34Var) {
        return b0(y34Var);
    }

    public final void v0(boolean z) {
        if (this.j1 != z) {
            this.j1 = z;
            eoa eoaVar = this.k1;
            if (eoaVar != null) {
                eoaVar.d();
            }
            eoa eoaVar2 = new eoa(new jl4(z ? 0.0f : 1000.0f));
            this.k1 = eoaVar2;
            foa foaVar = new foa();
            foaVar.i = z ? 1000.0f : 0.0f;
            foaVar.b(1250.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            byte b = 0;
            if (z) {
                kz7 kz7Var = this.Z0;
                kz7Var.setAlpha(0.0f);
                kz7Var.setVisibility(0);
            }
            this.k1.b(new d30(this, (byte) 5));
            this.k1.a(new pz5(this, z, b));
            this.k1.h();
        }
    }

    @Override // bz7
    public final r98 w() {
        return r98.e(this.u1);
    }

    public final void w0() {
        bd1 bd1Var = this.E1;
        if (bd1Var != null) {
            bd1Var.b.f();
            cd1 cd1Var = bd1Var.c;
            if (cd1Var != null) {
                cd1Var.b();
                bd1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new yn3((byte) 18));
    }

    public final PointF x0(y34 y34Var) {
        op6 op6Var = this.l0;
        float f = op6Var != null ? 200.0f / op6Var.c : 200.0f;
        if (y34Var != null) {
            PointF position = y34Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = op6Var != null ? 100.0f / op6Var.c : 100.0f;
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                a06 a06Var = this.D0;
                if (i >= a06Var.getChildCount()) {
                    break;
                }
                View childAt = a06Var.getChildAt(i);
                if (childAt instanceof y34) {
                    PointF position2 = ((y34) childAt).getPosition();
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
        r98 e = r98.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = r98.e(i3).c();
        ceb cebVar = this.p1;
        cebVar.a = c;
        this.D1 = i != 2;
        o0(cebVar, null);
        this.D1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.N0 = duration;
        duration.setInterpolator(q33.f);
        this.N0.addUpdateListener(new vl(this, viewGroup3, viewGroup4, b));
        this.N0.addListener(new oq1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.N0.start();
    }

    @Override // bz7
    public final void z() {
        u0(new lz5(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            a06 a06Var = this.D0;
            if (i >= a06Var.getChildCount()) {
                return;
            }
            View childAt = a06Var.getChildAt(i);
            if (childAt != this.w0) {
                if (childAt instanceof y34) {
                    y34 y34Var = (y34) childAt;
                    if (!y34Var.q0 && y34Var.o0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((y34) childAt).m();
            i++;
        }
    }

    @Override // w34
    public final void C() {
    }

    @Override // w34
    public final void f() {
    }

    @Override // w34
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // w34
    public final void x() {
    }

    @Override // w34
    public final void B(boolean z) {
    }

    @Override // w34
    public final void d(boolean z) {
    }

    @Override // w34
    public final void e(boolean z) {
    }

    @Override // w34
    public final void j(boolean z) {
    }
}
