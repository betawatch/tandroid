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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class j26 extends dqa implements r18, n54, n18, bqa, ss7 {
    public final c26 A0;
    public final jc8 A1;
    public final wb B0;
    public boolean B1;
    public final c6 C0;
    public float C1;
    public final d26 D0;
    public boolean D1;
    public jue E0;
    public final hd1 E1;
    public final e26 F0;
    public y16 F1;
    public final f26 G0;
    public final b93 G1;
    public final e26 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final un I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public cn0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public w34 O1;
    public final j38 P0;
    public boolean P1;
    public final ej4 Q0;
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
    public final s18 X0;
    public final p18 Y0;
    public final a28 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final g18 e0;
    public final TextView e1;
    public final k18 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final zff j0;
    public boolean j1;
    public final uq3 k0;
    public ata k1;
    public final wr6 l0;
    public final w16 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final kjb p1;
    public float q0;
    public boolean q1;
    public float r0;
    public ata r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public xpa v0;
    public final k16 v1;
    public p54 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [rse] */
    /* JADX WARN: Type inference failed for: r1v30, types: [android.view.View, p6b, z16] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, e26] */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, bqa, cqa, j26, n18, r18] */
    /* JADX WARN: Type inference failed for: r4v42, types: [android.view.View, bf8] */
    /* JADX WARN: Type inference failed for: r5v3, types: [k16] */
    public j26(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, wr6 wr6Var, ef8 ef8Var, final wue wueVar) {
        super(context, activity);
        float f;
        oh8 oh8Var;
        int i3;
        md1 md1Var;
        tx3[] tx3VarArr;
        boolean z = false;
        this.K0 = 0;
        this.L0 = -1;
        oh8 oh8Var2 = (oh8) this;
        this.Q0 = new ej4(oh8Var2, (byte) 11);
        byte b = 1;
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        kjb kjbVar = new kjb(1.0f, 0.016773745f, -1);
        this.p1 = kjbVar;
        this.t1 = new Paint(1);
        b93 b93Var = new b93(oh8Var2);
        this.G1 = b93Var;
        this.H1 = false;
        this.I1 = new un(350L, (View) this, t43.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new bt3(oh8Var2, (byte) 23);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        hd1 hd1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) ? new hd1(captionsVideoFile, b93Var) : null;
        this.E1 = hd1Var;
        byte b2 = 3;
        if (hd1Var != null) {
            hd1Var.d = new zv5(oh8Var2, b2);
        }
        this.v1 = new wue() { // from class: k16
            @Override // wue
            public final boolean a() {
                return ave.I.o();
            }

            @Override // wue
            public final ColorFilter b() {
                return ave.p3;
            }

            @Override // wue
            public final Paint c(String str) {
                return ave.W0(str);
            }

            @Override // wue
            public final oca d() {
                return ave.X;
            }

            @Override // wue
            public final boolean e() {
                return oia.B0;
            }

            @Override // wue
            public final int f(int i4) {
                return h(i4);
            }

            @Override // wue
            public final boolean g() {
                return false;
            }

            @Override // wue
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // wue
            public final int h(int i4) {
                if (i4 == ave.A8) {
                    return -14145495;
                }
                if (i4 == ave.y8) {
                    return -1;
                }
                if (i4 == ave.b5) {
                    return -14737633;
                }
                if (i4 == ave.d5) {
                    return -592138;
                }
                if (i4 == ave.l5) {
                    return -8553091;
                }
                if (i4 == ave.tf) {
                    return -16777216;
                }
                if (i4 == ave.wf) {
                    return -1610612736;
                }
                if (i4 == ave.zf || i4 == ave.Df || i4 == ave.yf) {
                    return -9539985;
                }
                if (i4 == ave.A6) {
                    return -1;
                }
                int i5 = ave.vi;
                if (i4 == i5) {
                    return -11754001;
                }
                if (i4 == ave.c6) {
                    return 536870911;
                }
                if (i4 == ave.oi || i4 == ave.ni || i4 == ave.pi) {
                    return -1;
                }
                if (i4 == ave.qi) {
                    return 352321535;
                }
                if (i4 == ave.vf || i4 == i5) {
                    return -7895161;
                }
                if (i4 == ave.uf) {
                    return 780633991;
                }
                if (i4 == ave.U6) {
                    return -15921907;
                }
                if (i4 == ave.g7) {
                    return -12500671;
                }
                if (i4 == ave.f7) {
                    return -13133079;
                }
                if (i4 == ave.h7) {
                    return -1;
                }
                if (i4 == ave.X5) {
                    return -15198183;
                }
                if (i4 == ave.X6) {
                    return -16777216;
                }
                wue wueVar2 = wue.this;
                return wueVar2 != null ? wueVar2.h(i4) : ave.v0(null, i4, false);
            }

            @Override // wue
            public final int j(int i4) {
                return h(i4);
            }

            @Override // wue
            public final void i(int i4, int i5) {
            }
        };
        this.l0 = wr6Var;
        this.z0 = context instanceof BubbleActivity;
        jc8 e = jc8.e(i);
        this.A1 = e;
        e.i(0, true);
        kjbVar.a = e.c();
        kjbVar.c = e.i;
        uq3 uq3Var = new uq3("Paint", true);
        this.k0 = uq3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        zff zffVar = new zff();
        this.j0 = zffVar;
        zffVar.a = new dz4((Object) oh8Var2, (byte) 20);
        oh8 oh8Var3 = oh8Var2;
        byte b3 = 2;
        c26 c26Var = new c26(oh8Var3, context, new q38(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = c26Var;
        byte b4 = 15;
        c26Var.setDelegate(new oj3(oh8Var3, ef8Var, b4));
        c26Var.setUndoStore(zffVar);
        c26Var.setQueue(uq3Var);
        c26Var.setVisibility(4);
        addView(c26Var, g2i.e(-1, -1, 51));
        wb wbVar = new wb((byte) 21, context, oh8Var3);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, g2i.e(-1, -1, 51));
        d26 d26Var = new d26(oh8Var3, context, new bn3(oh8Var3, b4));
        this.D0 = d26Var;
        addView(d26Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            md1 md1Var2 = null;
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
                    oh8Var = oh8Var3;
                    i3 = size;
                    md1Var = Y;
                } else {
                    f = 2.0f;
                    if (b5 != 11) {
                        oh8Var = oh8Var3;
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
                                Object obj = arrayList2.get(i5);
                                i5++;
                                ylf ylfVar = (ylf) obj;
                                ArrayList arrayList3 = arrayList2;
                                pn pnVar = new pn(ylfVar.document_id, Z.getFontMetricsInt());
                                int i6 = ylfVar.offset;
                                spannableString.setSpan(pnVar, i6, ylfVar.length + i6, 33);
                                arrayList2 = arrayList3;
                            }
                            CharSequence m = wx3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (tx3VarArr = (tx3[]) ((Spanned) m).getSpans(0, m.length(), tx3.class)) != null) {
                                for (tx3 tx3Var : tx3VarArr) {
                                    tx3Var.b = 0.85f;
                                }
                            }
                            Z.setText(m);
                            q0(Z, zlfVar.p);
                            kjb swatch = Z.getSwatch();
                            swatch.a = zlfVar.l;
                            Z.setSwatch(swatch);
                            md1Var = Z;
                        } else {
                            byte b6 = b3;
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
                                md1Var = X;
                            } else {
                                i4++;
                                oh8Var3 = oh8Var;
                                size = i3;
                                z = false;
                                b = 1;
                                b3 = 2;
                            }
                        }
                    } else if (md1Var2 != null) {
                        oh8Var = oh8Var3;
                        md1Var2.u(zlfVar.V, zlfVar.W, zlfVar.j, zlfVar.X);
                        i3 = size;
                        i4++;
                        oh8Var3 = oh8Var;
                        size = i3;
                        z = false;
                        b = 1;
                        b3 = 2;
                    } else {
                        oh8Var = oh8Var3;
                        md1 W = W();
                        W.setType(zlfVar.b);
                        W.setTypeface(zlfVar.n);
                        W.setBaseFontSize(zlfVar.m);
                        q0(W, zlfVar.p);
                        kjb swatch2 = W.getSwatch();
                        swatch2.a = zlfVar.l;
                        W.setSwatch(swatch2);
                        i3 = size;
                        W.u(zlfVar.V, zlfVar.W, zlfVar.j, zlfVar.X);
                        md1Var2 = W;
                        md1Var = W;
                    }
                }
                md1Var.setX((zlfVar.c * this.v0.a) - (((1.0f - zlfVar.v) * zlfVar.q) / f));
                md1Var.setY((zlfVar.d * this.v0.b) - (((1.0f - zlfVar.v) * zlfVar.r) / f));
                md1Var.setPosition(new PointF((zlfVar.q / f) + md1Var.getX(), (zlfVar.r / f) + md1Var.getY()));
                md1Var.setScale(zlfVar.v);
                md1Var.setRotation((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                oh8Var3 = oh8Var;
                size = i3;
                z = false;
                b = 1;
                b3 = 2;
            }
        }
        final oh8 oh8Var4 = oh8Var3;
        this.D0.setVisibility(4);
        c6 c6Var = new c6(context, (byte) 22);
        this.C0 = c6Var;
        addView(c6Var);
        ?? e26Var = new e26(oh8Var4, context, (byte) 0);
        this.F0 = e26Var;
        e26Var.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        e26Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(e26Var, g2i.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        imageView.setBackground(ave.d0(1090519039, 1, -1));
        final byte b7 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: l16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b8 = b7;
                oh8 oh8Var5 = oh8Var4;
                switch (b8) {
                    case 0:
                        c26 c26Var2 = oh8Var5.A0;
                        if (c26Var2 != null && (c26Var2.getCurrentBrush() instanceof b21)) {
                            c26Var2.b();
                            oh8Var5.X0.setSelectedIndex(1);
                            oh8Var5.s((c21) c21.a.get(0));
                            break;
                        } else {
                            oh8Var5.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        c26 c26Var3 = oh8Var5.A0;
                        zff zffVar2 = oh8Var5.j0;
                        if (zffVar2.a()) {
                            if (c26Var3 != null && (c26Var3.getCurrentBrush() instanceof b21)) {
                                c26Var3.b();
                                oh8Var5.X0.setSelectedIndex(1);
                                oh8Var5.s((c21) c21.a.get(0));
                            }
                            c26Var3.a();
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            oh8Var5.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        p54 p54Var = oh8Var5.w0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (oh8Var5.P1) {
                            oh8Var5.c0(false);
                        }
                        oh8Var5.m0(oh8Var5.w0);
                        oh8Var5.n0(null, true);
                        break;
                    default:
                        oh8Var5.n0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        e26Var.addView(imageView, g2i.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ave.d0(822083583, 7, -1));
        linearLayout.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.photo_zoomout);
        linearLayout.addView(imageView2, g2i.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, g2i.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new u20((byte) 8));
        e26Var.addView(linearLayout, g2i.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(ave.d0(822083583, 7, -1));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setText(rf6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        final byte b8 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: l16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b8;
                oh8 oh8Var5 = oh8Var4;
                switch (b82) {
                    case 0:
                        c26 c26Var2 = oh8Var5.A0;
                        if (c26Var2 != null && (c26Var2.getCurrentBrush() instanceof b21)) {
                            c26Var2.b();
                            oh8Var5.X0.setSelectedIndex(1);
                            oh8Var5.s((c21) c21.a.get(0));
                            break;
                        } else {
                            oh8Var5.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        c26 c26Var3 = oh8Var5.A0;
                        zff zffVar2 = oh8Var5.j0;
                        if (zffVar2.a()) {
                            if (c26Var3 != null && (c26Var3.getCurrentBrush() instanceof b21)) {
                                c26Var3.b();
                                oh8Var5.X0.setSelectedIndex(1);
                                oh8Var5.s((c21) c21.a.get(0));
                            }
                            c26Var3.a();
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            oh8Var5.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        p54 p54Var = oh8Var5.w0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (oh8Var5.P1) {
                            oh8Var5.c0(false);
                        }
                        oh8Var5.m0(oh8Var5.w0);
                        oh8Var5.n0(null, true);
                        break;
                    default:
                        oh8Var5.n0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        e26Var.addView(textView2, g2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(ave.d0(822083583, 7, -1));
        textView3.setText(rf6.M0(2131752024, null));
        textView3.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 16.0f);
        final byte b9 = 2;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: l16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b9;
                oh8 oh8Var5 = oh8Var4;
                switch (b82) {
                    case 0:
                        c26 c26Var2 = oh8Var5.A0;
                        if (c26Var2 != null && (c26Var2.getCurrentBrush() instanceof b21)) {
                            c26Var2.b();
                            oh8Var5.X0.setSelectedIndex(1);
                            oh8Var5.s((c21) c21.a.get(0));
                            break;
                        } else {
                            oh8Var5.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        c26 c26Var3 = oh8Var5.A0;
                        zff zffVar2 = oh8Var5.j0;
                        if (zffVar2.a()) {
                            if (c26Var3 != null && (c26Var3.getCurrentBrush() instanceof b21)) {
                                c26Var3.b();
                                oh8Var5.X0.setSelectedIndex(1);
                                oh8Var5.s((c21) c21.a.get(0));
                            }
                            c26Var3.a();
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            oh8Var5.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        p54 p54Var = oh8Var5.w0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (oh8Var5.P1) {
                            oh8Var5.c0(false);
                        }
                        oh8Var5.m0(oh8Var5.w0);
                        oh8Var5.n0(null, true);
                        break;
                    default:
                        oh8Var5.n0(null, true);
                        break;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        e26Var.addView(textView3, g2i.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(ave.d0(822083583, 7, -1));
        textView4.setText(rf6.M0(2131751277, null));
        textView4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 16.0f);
        final byte b10 = 3;
        textView4.setOnClickListener(new View.OnClickListener() { // from class: l16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b82 = b10;
                oh8 oh8Var5 = oh8Var4;
                switch (b82) {
                    case 0:
                        c26 c26Var2 = oh8Var5.A0;
                        if (c26Var2 != null && (c26Var2.getCurrentBrush() instanceof b21)) {
                            c26Var2.b();
                            oh8Var5.X0.setSelectedIndex(1);
                            oh8Var5.s((c21) c21.a.get(0));
                            break;
                        } else {
                            oh8Var5.j0.c();
                            break;
                        }
                        break;
                    case 1:
                        c26 c26Var3 = oh8Var5.A0;
                        zff zffVar2 = oh8Var5.j0;
                        if (zffVar2.a()) {
                            if (c26Var3 != null && (c26Var3.getCurrentBrush() instanceof b21)) {
                                c26Var3.b();
                                oh8Var5.X0.setSelectedIndex(1);
                                oh8Var5.s((c21) c21.a.get(0));
                            }
                            c26Var3.a();
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            oh8Var5.D0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        p54 p54Var = oh8Var5.w0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (oh8Var5.P1) {
                            oh8Var5.c0(false);
                        }
                        oh8Var5.m0(oh8Var5.w0);
                        oh8Var5.n0(null, true);
                        break;
                    default:
                        oh8Var5.n0(null, true);
                        break;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        e26Var.addView(textView4, g2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        f26 f26Var = new f26(oh8Var4, context);
        this.G0 = f26Var;
        f26Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), 0);
        f26Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(f26Var, g2i.e(-1, ws7.o1, 80));
        s18 s18Var = new s18(context, bitmap2 != null);
        this.X0 = s18Var;
        s18Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        s18Var.setDelegate(this);
        s18Var.setSelectedIndex(1);
        f26Var.addView(s18Var, g2i.c(48.0f, -1));
        p18 p18Var = new p18(context);
        this.Y0 = p18Var;
        p18Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        p18Var.setVisibility(8);
        p18Var.setDelegate(this);
        p18Var.setAlignment(jc8.e(i).g);
        f26Var.addView(p18Var, g2i.c(48.0f, -1));
        e26 e26Var2 = new e26(oh8Var4, context, (byte) 1);
        this.H0 = e26Var2;
        addView(e26Var2, g2i.c(-1.0f, -1));
        a28 a28Var = new a28(context);
        this.Z0 = a28Var;
        a28Var.setVisibility(8);
        a28Var.setOnItemClickListener(new si4(oh8Var4, (byte) 9));
        p18Var.setTypefaceListView(a28Var);
        e26Var2.addView(a28Var, g2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, pm.M(1.0f)));
        this.h1.setColor(ave.u0(ave.A8, this.v1));
        w16 w16Var = new w16(oh8Var4, context);
        this.l1 = w16Var;
        w16Var.setVisibility(8);
        w16Var.setColorPalette(jc8.e(i));
        w16Var.setColorListener(new m16(oh8Var4, (byte) 0));
        f26Var.addView(w16Var, g2i.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        g18 g18Var = new g18(context);
        this.e0 = g18Var;
        g18Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        g18Var.setBackground(ave.d0(1090519039, 1, -1));
        f26Var.addView(g18Var, g2i.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        k18 k18Var = new k18(context);
        this.f0 = k18Var;
        k18Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        k18Var.setBackground(ave.d0(1090519039, 1, -1));
        k18Var.setOnClickListener(new v05(oh8Var4, context, bitmap2, (byte) 5));
        f26Var.addView(k18Var, g2i.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        j38 j38Var = new j38(context);
        this.P0 = j38Var;
        j38Var.setColorSwatch(this.p1);
        j38Var.setRenderView(this.A0);
        j38Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        j38Var.setOnUpdate(new w03((Object) oh8Var4, i, (byte) 18));
        addView(j38Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, g2i.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(pm.M(2.0f));
        o0(this.p1, null);
        s((c21) c21.a.get(0));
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

    private xpa getPaintingSize() {
        xpa xpaVar = this.v0;
        if (xpaVar != null) {
            return xpaVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = oia.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        xpa xpaVar2 = new xpa(width, height);
        float f = i;
        xpaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        xpaVar2.b = floor;
        if (floor > f) {
            xpaVar2.b = f;
            xpaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = xpaVar2;
        return xpaVar2;
    }

    public static void q0(rse rseVar, int i) {
        rseVar.setAlign(i);
        int i2 = 2;
        rseVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = rf6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        rseVar.getEditText().setTextAlignment(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        kjb kjbVar = this.p1;
        int i2 = kjbVar.a;
        kjbVar.a = i;
        o0(kjbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ro(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        p54 p54Var = this.w0;
        if (p54Var instanceof rse) {
            ((rse) p54Var).setType(i);
        }
        jc8 e = jc8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(p54 p54Var) {
        boolean z = p54Var instanceof md1;
        j38 j38Var = this.P0;
        if (z) {
            j38Var.b(0.3f, 1.1f);
        } else {
            j38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, g2i.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(rf6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = ave.c6;
        k16 k16Var = this.v1;
        bwe.R(textView2, ave.d0(ave.u0(i, k16Var), 7, -1), null, bwe.M(i), k16Var);
        this.U0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(pm.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new j16(this, (byte) 0));
        this.J0.addView(this.U0, g2i.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(rf6.M0(2131746808, null).toUpperCase());
        bwe.R(this.V0, ave.d0(ave.u0(i, k16Var), 7, -1), null, bwe.M(i), k16Var);
        this.V0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.V0.setOnClickListener(new j16(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(pm.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, g2i.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(rf6.M0(2131746807, null).toUpperCase());
        bwe.R(this.W0, ave.d0(ave.u0(i, k16Var), 7, -1), null, bwe.M(i), k16Var);
        this.W0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(pm.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new j16(this, (byte) 4));
        this.J0.addView(this.W0, g2i.p(0, -2, 1.0f, 16));
    }

    @Override // n54
    public final void A(p54 p54Var) {
        int[] b0 = b0(p54Var);
        u0(new u16(this, p54Var, (byte) 2), this, 51, b0[0], b0[1] - pm.M(32.0f));
    }

    @Override // n18
    public final void D() {
        v0(true);
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > pm.M(50.0f) && this.Q1 && !pm.E && !pm.S1()) {
            if (z) {
                this.U1 = i;
                gg7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                gg7.f1().edit().putInt("kbd_height", this.T1).commit();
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
                d16 d16Var = ((oh8) this).Y1.O1;
                if (d16Var != null) {
                    d16Var.a();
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
        p54 p54Var = this.w0;
        if (p54Var instanceof rse) {
            z2 = ((rse) p54Var).getEditText().isFocused() && i > 0;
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
            d16 d16Var2 = ((oh8) this).Y1.O1;
            if (d16Var2 != null) {
                d16Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new u16(this, (p54) view, (byte) 1)).start();
    }

    public final PointF V() {
        xpa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) qp8.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final md1 W() {
        ((oh8) this).Y1.k0.isFocusable();
        xpa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        md1 md1Var = new md1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new kjb(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        n16 n16Var = new n16(this, (byte) 2);
        md1Var.B0 = (int) (0.5f * f);
        md1Var.C0 = (int) (f * 2.0f);
        md1Var.D0 = n16Var;
        final byte b = 1;
        md1Var.E0 = true;
        md1Var.setStickyX(2);
        md1Var.setDelegate(this);
        md1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        md1Var.setTypeface(jc8.e(this.u1).j);
        md1Var.setType(3);
        hd1 hd1Var = this.E1;
        if (hd1Var != null) {
            hd1Var.b(md1Var);
        } else {
            final b93 b93Var = this.G1;
            Objects.requireNonNull(b93Var);
            md1Var.setPositionProvider(new dz4((Object) b93Var, (byte) 22));
            final byte b2 = 0;
            md1Var.setOnEditing(new yjf() { // from class: v16
                @Override // yjf
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            b93Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            b93Var.s0(((Long) obj).longValue());
                            break;
                    }
                }
            });
            md1Var.setOnSeek(new yjf() { // from class: v16
                @Override // yjf
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            b93Var.o(((Boolean) obj).booleanValue());
                            break;
                        default:
                            b93Var.s0(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.D0.addView(md1Var, g2i.c(-2.0f, -2));
        q0(md1Var, 1);
        wr6 wr6Var = this.l0;
        if (wr6Var != null) {
            md1Var.j(1.0f / wr6Var.c);
            md1Var.f(-(wr6Var.k + wr6Var.d));
        }
        return md1Var;
    }

    public final bf8 X(String str, boolean z) {
        float f;
        xpa xpaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            qe4.g(e, true);
            f = 1.0f;
        }
        d26 d26Var = this.D0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(d26Var.getMeasuredWidth() * 0.5d);
            xpaVar = new xpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(d26Var.getMeasuredHeight() * 0.5d);
            xpaVar = new xpa(f * floor2, floor2);
        }
        xpa xpaVar2 = xpaVar;
        Pair P0 = pm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = xpaVar2.a;
            xpaVar2.a = xpaVar2.b;
            xpaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        bf8 bf8Var = new bf8(context, V, xpaVar2, str, intValue);
        bf8Var.setDelegate(this);
        d26Var.addView(bf8Var);
        if (z) {
            l0(bf8Var);
            n0(bf8Var, true);
        }
        return bf8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z16 Y(Object obj, TLRPC.Document document, boolean z) {
        q9c q9cVar;
        float f;
        i26 i26Var;
        double d;
        i26 i26Var2;
        PointF pointF;
        boolean P4;
        ArrayList arrayList;
        ud8 ud8Var;
        i26 i26Var3;
        int i;
        float f2;
        int i2 = 0;
        while (true) {
            if (i2 >= document.attributes.size()) {
                q9cVar = null;
                break;
            }
            jvb jvbVar = document.attributes.get(i2);
            if (jvbVar instanceof pvb) {
                q9cVar = jvbVar.mask_coords;
                break;
            }
            i2++;
        }
        float f3 = 0.75f;
        wr6 wr6Var = this.l0;
        if (wr6Var != null) {
            f = -(wr6Var.k + wr6Var.d);
            f3 = 0.75f / wr6Var.c;
        } else {
            f = 0.0f;
        }
        i26 i26Var4 = new i26(V(), f3, f);
        d26 d26Var = this.D0;
        if (q9cVar == null || (arrayList = this.R0) == null || arrayList.size() == 0) {
            i26Var = i26Var4;
            d = 0.5d;
        } else {
            int i3 = q9cVar.n;
            long j = document.id;
            if (i3 >= 0 && i3 <= 3 && !this.R0.isEmpty()) {
                int size = this.R0.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    ud8 ud8Var2 = (ud8) this.R0.get(nextInt);
                    if (ud8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = ud8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < d26Var.getChildCount()) {
                            View childAt = d26Var.getChildAt(i5);
                            ud8 ud8Var3 = ud8Var2;
                            if (childAt instanceof p6b) {
                                p6b p6bVar = (p6b) childAt;
                                if (p6bVar.getAnchor() == i3) {
                                    PointF position = p6bVar.getPosition();
                                    i26Var3 = i26Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == p6bVar.getSticker().id || this.R0.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    ud8Var2 = ud8Var3;
                                    i26Var4 = i26Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            i26Var3 = i26Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            ud8Var2 = ud8Var3;
                            i26Var4 = i26Var3;
                            size = i;
                            f4 = f2;
                        }
                        i26Var = i26Var4;
                        ud8Var = ud8Var2;
                        break loop1;
                    }
                    i26Var3 = i26Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    i26Var4 = i26Var3;
                    size = i;
                }
            }
            i26Var = i26Var4;
            d = 0.5d;
            ud8Var = null;
            if (ud8Var != null) {
                PointF a = ud8Var.a(i3);
                float f5 = i3 == 1 ? ud8Var.e : ud8Var.a;
                float f6 = ud8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * q9cVar.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * q9cVar.x);
                float cos = (float) (Math.cos(d2) * d3 * q9cVar.x);
                double d4 = radians + 1.5707963267948966d;
                i26Var2 = new i26(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * q9cVar.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * q9cVar.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                xpa xpaVar = new xpa(floor2, floor2);
                pointF = i26Var2.a;
                z16 z16Var = new z16(this, context, pointF, i26Var2.c, i26Var2.b, xpaVar, document, obj);
                P4 = z77.P4(document);
                ImageReceiver imageReceiver = z16Var.C0;
                if (P4) {
                    imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.k0(12);
                if (pointF.x == d26Var.getMeasuredWidth() / 2.0f) {
                    z16Var.setStickyX(2);
                }
                if (pointF.y == d26Var.getMeasuredHeight() / 2.0f) {
                    z16Var.setStickyY(2);
                }
                z16Var.setDelegate(this);
                d26Var.addView(z16Var);
                if (z) {
                    l0(z16Var);
                    n0(z16Var, true);
                }
                return z16Var;
            }
        }
        i26Var2 = i26Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        xpa xpaVar2 = new xpa(floor22, floor22);
        pointF = i26Var2.a;
        z16 z16Var2 = new z16(this, context2, pointF, i26Var2.c, i26Var2.b, xpaVar2, document, obj);
        P4 = z77.P4(document);
        ImageReceiver imageReceiver2 = z16Var2.C0;
        if (P4) {
        }
        imageReceiver2.k0(12);
        if (pointF.x == d26Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == d26Var.getMeasuredHeight() / 2.0f) {
        }
        z16Var2.setDelegate(this);
        d26Var.addView(z16Var2);
        if (z) {
        }
        return z16Var2;
    }

    public final rse Z(boolean z) {
        ((oh8) this).Y1.k0.isFocusable();
        xpa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        rse rseVar = new rse(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        n16 n16Var = new n16(this, (byte) 3);
        rseVar.B0 = (int) (0.5f * f);
        rseVar.C0 = (int) (f * 2.0f);
        rseVar.D0 = n16Var;
        float f2 = x0.x;
        d26 d26Var = this.D0;
        if (f2 == d26Var.getMeasuredWidth() / 2.0f) {
            rseVar.setStickyX(2);
        }
        if (x0.y == d26Var.getMeasuredHeight() / 2.0f) {
            rseVar.setStickyY(2);
        }
        rseVar.setDelegate(this);
        rseVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        rseVar.setTypeface(jc8.e(i).j);
        rseVar.setType(jc8.e(i).h);
        d26Var.addView(rseVar, g2i.c(-2.0f, -2));
        wr6 wr6Var = this.l0;
        if (wr6Var != null) {
            rseVar.j(1.0f / wr6Var.c);
            rseVar.f(-(wr6Var.k + wr6Var.d));
        }
        if (z) {
            l0(rseVar);
            rseVar.q();
            n0(rseVar, false);
            rseVar.getFocusedView().requestFocus();
            pm.J3(rseVar.getFocusedView());
            this.x0 = true;
            int i2 = jc8.e(i).g;
            p18 p18Var = this.Y0;
            p18Var.d(i2, true);
            p18Var.setOutlineType(jc8.e(i).h);
        }
        return rseVar;
    }

    @Override // r18, n18
    public final void a() {
        s0(true);
    }

    public final void a0() {
        p54 p54Var = this.w0;
        if (!(p54Var instanceof rse) || this.x0) {
            return;
        }
        rse rseVar = (rse) p54Var;
        if (rseVar instanceof md1) {
            md1 md1Var = (md1) rseVar;
            md1Var.z();
            if (md1Var.H0 == null) {
                return;
            }
        }
        this.x0 = true;
        rseVar.q();
        View focusedView = rseVar.getFocusedView();
        focusedView.requestFocus();
        pm.J3(focusedView);
    }

    @Override // cqa, tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.d5));
        hashSet.add(Integer.valueOf(ave.l5));
        hashSet.add(Integer.valueOf(ave.tf));
        hashSet.add(Integer.valueOf(ave.wf));
        hashSet.add(Integer.valueOf(ave.zf));
        hashSet.add(Integer.valueOf(ave.Df));
        hashSet.add(Integer.valueOf(ave.yf));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.oi));
        hashSet.add(Integer.valueOf(ave.ni));
        hashSet.add(Integer.valueOf(ave.pi));
        hashSet.add(Integer.valueOf(ave.qi));
        hashSet.add(Integer.valueOf(ave.vf));
        hashSet.add(Integer.valueOf(ave.uf));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.g7));
        hashSet.add(Integer.valueOf(ave.f7));
        hashSet.add(Integer.valueOf(ave.h7));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.X6));
    }

    @Override // n18
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(p54 p54Var) {
        float[] fArr = this.M1;
        fArr[0] = p54Var.getWidth() / 2.0f;
        fArr[1] = p54Var.getHeight() / 2.0f;
        p54Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + p54Var.getLeft();
        fArr[1] = fArr[1] + p54Var.getTop();
        Object parent = p54Var.getParent();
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
        iArr[1] = (point.y / 2) + ((int) qp8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override // n18
    public final void c(int i) {
        p54 p54Var = this.w0;
        if (p54Var instanceof rse) {
            q0((rse) p54Var, i);
            jc8 e = jc8.e(this.u1);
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
            w34 w34Var = this.O1;
            if (w34Var == null || w34Var.getVisibility() != 0) {
                d0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
            ofFloat.addUpdateListener(new o16(this, b));
            this.R1 = true;
            ofFloat.addListener(new a26(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void d0() {
        w34 w34Var;
        d16 d16Var;
        if (this.S1 > 0 && (d16Var = ((oh8) this).Y1.O1) != null) {
            d16Var.a();
        }
        if (!this.P1 && (w34Var = this.O1) != null && w34Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d26 d26Var;
        rse rseVar;
        String str;
        if (i != ws7.L5 || (d26Var = this.D0) == null) {
            return;
        }
        for (int i3 = 0; i3 < d26Var.getChildCount(); i3++) {
            View childAt = d26Var.getChildAt(i3);
            if ((childAt instanceof rse) && (str = (rseVar = (rse) childAt).F0) != null) {
                rseVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wr6 wr6Var;
        c6 c6Var;
        d26 d26Var = this.D0;
        if (view == d26Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                float M = pm.M(24.0f * e);
                int q1 = ave.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(M, 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ws7.d4, 31);
                canvas.translate(d26Var.getX(), d26Var.getY());
                canvas.scale(d26Var.getScaleX(), d26Var.getScaleY(), d26Var.getWidth() / 2.0f, d26Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, d26Var.getWidth(), d26Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, d26Var.getWidth(), d26Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == d26Var && d26Var.getClipChildren()) || (view == (c6Var = this.C0) && c6Var.getClipChildren()))) && (wr6Var = this.l0) != null) {
            canvas.save();
            r10 = this.z0 ? 0 : pm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = wr6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * wr6Var.e)) / wr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * wr6Var.f)) / wr6Var.c);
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
        m23 m23Var = null;
        try {
            try {
                ba4 ba4Var = new ba4(getContext());
                ba4Var.g(1);
                ba4Var.f(1);
                ba4Var.b = false;
                ca4 a = ba4Var.a();
                if (a.c.k()) {
                    oh2 oh2Var = new oh2((byte) 15);
                    le0 le0Var = (le0) oh2Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oh2Var.d = bitmap;
                    le0Var.a = width;
                    le0Var.b = height;
                    le0Var.c = getFrameRotation();
                    if (((ByteBuffer) oh2Var.c) == null && ((Bitmap) oh2Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(oh2Var);
                        ArrayList arrayList = new ArrayList();
                        xpa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            aa4 aa4Var = (aa4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            ud8 ud8Var = new ud8(aa4Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (ud8Var.d != null) {
                                arrayList.add(ud8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                } else if (n21.a) {
                    qe4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                qe4.g(e, true);
                if (0 != 0) {
                    m23Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                m23Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        jc8 jc8Var = this.A1;
        jc8Var.h(intValue, true);
        jc8Var.g();
        setNewColor(num.intValue());
        int d = jc8Var.d();
        w16 w16Var = this.l1;
        w16Var.setSelectedColorIndex(d);
        w16Var.getAdapter().f();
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
        wr6 wr6Var = this.l0;
        if (wr6Var != null) {
            return wr6Var.d + wr6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<c1c> getMasks() {
        pn[] pnVarArr;
        d26 d26Var = this.D0;
        int childCount = d26Var.getChildCount();
        ArrayList arrayList = null;
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = d26Var.getChildAt(i);
            if (childAt instanceof p6b) {
                TLRPC.Document sticker = ((p6b) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                d1c d1cVar = new d1c(b);
                d1cVar.id = sticker.id;
                d1cVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                d1cVar.file_reference = bArr;
                if (bArr == null) {
                    d1cVar.file_reference = new byte[0];
                }
                arrayList.add(d1cVar);
            } else if (childAt instanceof rse) {
                CharSequence text = ((rse) childAt).getText();
                if ((text instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) != null) {
                    for (pn pnVar : pnVarArr) {
                        if (pnVar != null) {
                            TLRPC.Document document = pnVar.document;
                            if (document == null) {
                                document = en.e(this.u1, pnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                d1c d1cVar2 = new d1c(b);
                                d1cVar2.id = document.id;
                                d1cVar2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                d1cVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    d1cVar2.file_reference = new byte[0];
                                }
                                arrayList.add(d1cVar2);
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

    public cf9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        p54 p54Var = this.w0;
        d26 d26Var = this.D0;
        if (p54Var == null) {
            return getY() + d26Var.getMeasuredHeight();
        }
        p54Var.getLocationInWindow(new int[2]);
        return (d26Var.getScaleY() * this.w0.getHeight()) + r2[1];
    }

    public jue getThanosEffect() {
        if (!jue.c()) {
            return null;
        }
        if (this.E0 == null) {
            jue jueVar = new jue(getContext(), new n16(this, (byte) 0));
            this.E0 = jueVar;
            addView(jueVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        c26 c26Var = this.A0;
        float translationX = ((x - c26Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / c26Var.getScaleX();
        float y = ((((motionEvent.getY() - c26Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + pm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / c26Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-c26Var.getRotation());
        double d2 = y;
        float measuredWidth = (c26Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (c26Var.getMeasuredHeight() / 2.0f) + ((float) qp8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        c26Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        p54 p54Var;
        p54 p54Var2 = this.w0;
        if (p54Var2 != null) {
            PointF x0 = x0(p54Var2);
            p54 p54Var3 = this.w0;
            boolean z = p54Var3 instanceof p6b;
            d26 d26Var = this.D0;
            if (z) {
                p6b p6bVar = new p6b(getContext(), (p6b) this.w0, x0);
                p6bVar.setDelegate(this);
                d26Var.addView(p6bVar);
                p54Var = p6bVar;
            } else if (p54Var3 instanceof rse) {
                rse rseVar = new rse(getContext(), (rse) this.w0, x0);
                rseVar.setDelegate(this);
                rseVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                d26Var.addView(rseVar, g2i.c(-2.0f, -2));
                p54Var = rseVar;
            } else {
                p54Var = null;
            }
            l0(p54Var);
            n0(p54Var, true);
        }
        o8 o8Var = this.w1;
        if (o8Var == null || !o8Var.isShowing()) {
            return;
        }
        this.w1.d(true);
    }

    @Override // n54
    public final boolean i(p54 p54Var) {
        return n0(p54Var, true);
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

    public final void l0(p54 p54Var) {
        if (p54Var == null) {
            return;
        }
        this.j0.b(p54Var.getUUID(), new u16(this, p54Var, (byte) 0));
    }

    public final void m0(p54 p54Var) {
        p54 p54Var2 = this.w0;
        if (p54Var == p54Var2 && p54Var2 != null) {
            p54Var2.l(p54Var2.r0, false);
            this.w0 = null;
            if (p54Var instanceof rse) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(p54Var);
        if (p54Var != null) {
            UUID uuid = p54Var.getUUID();
            zff zffVar = this.j0;
            zffVar.b.remove(uuid);
            zffVar.c.remove(uuid);
            pm.h3(new u8f(zffVar, (byte) 11));
        }
        j38 j38Var = this.P0;
        ej4 ej4Var = this.Q0;
        j38Var.setValueOverride(ej4Var);
        j38Var.setShowPreview(true);
        float f = ej4Var.get();
        kjb kjbVar = this.p1;
        kjbVar.c = f;
        o0(kjbVar, null);
    }

    public final boolean n0(p54 p54Var, boolean z) {
        j26 j26Var;
        boolean z2;
        int i;
        boolean z3 = p54Var instanceof rse;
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
            rse rseVar = (rse) p54Var;
            int gravity = rseVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            p18 p18Var = this.Y0;
            p18Var.setAlignment(i2);
            p18Var.setTypeface(rseVar.getTypeface().a);
            p18Var.e(rseVar.getType(), true);
            this.H0.invalidate();
        }
        p54 p54Var2 = this.w0;
        if (p54Var2 == null) {
            j26Var = this;
            z2 = false;
        } else {
            if (p54Var2 == p54Var) {
                boolean z4 = this.x0;
                if (!z4 && (p54Var2 instanceof md1) && !p54Var.i0) {
                    a0();
                    return true;
                }
                if (!z4) {
                    int[] b0 = b0(p54Var2);
                    u0(new u16(this, p54Var2, b), this, 51, b0[0], b0[1] - pm.M(32.0f));
                    return true;
                }
                if (p54Var2 instanceof rse) {
                    pm.J3(((rse) p54Var2).getFocusedView());
                    c0(false);
                }
                return true;
            }
            j26Var = this;
            p54Var2.l(p54Var2.r0, false);
            p54 p54Var3 = j26Var.w0;
            if (p54Var3 instanceof rse) {
                ((rse) p54Var3).r();
                if (!z3) {
                    j26Var.x0 = false;
                    pm.x1(((rse) j26Var.w0).getFocusedView());
                    j26Var.c0(false);
                }
            }
            z2 = true;
        }
        p54 p54Var4 = j26Var.w0;
        j26Var.w0 = p54Var;
        if ((p54Var4 instanceof rse) && TextUtils.isEmpty(((rse) p54Var4).getText()) && !(p54Var4 instanceof md1)) {
            j26Var.m0(p54Var4);
        }
        p54 p54Var5 = j26Var.w0;
        ej4 ej4Var = j26Var.Q0;
        kjb kjbVar = j26Var.p1;
        j38 j38Var = j26Var.P0;
        if (p54Var5 == null) {
            ValueAnimator valueAnimator2 = j26Var.N0;
            if (valueAnimator2 != null && j26Var.L0 != 0) {
                valueAnimator2.cancel();
            }
            if (j26Var.q1) {
                j26Var.s0(false);
            }
            j26Var.y0(0);
            j38Var.setValueOverride(ej4Var);
            j38Var.setShowPreview(true);
            kjbVar.c = ej4Var.get();
            j26Var.o0(kjbVar, null);
            return z2;
        }
        c6 c6Var = j26Var.C0;
        p54Var5.r0 = c6Var;
        p54Var5.l(c6Var, true);
        j26Var.D0.bringChildToFront(j26Var.w0);
        p54 p54Var6 = j26Var.w0;
        if (!(p54Var6 instanceof rse)) {
            j38Var.setValueOverride(ej4Var);
            j38Var.setShowPreview(true);
            kjbVar.c = ej4Var.get();
            j26Var.o0(kjbVar, null);
            return true;
        }
        rse rseVar2 = (rse) p54Var6;
        rseVar2.E0 = false;
        rseVar2.getSwatch().c = kjbVar.c;
        j26Var.o0(rseVar2.getSwatch(), null);
        float f = (int) (j26Var.v0.a / 9.0f);
        j26Var.setTextWeightRange(rseVar2);
        j38Var.setValueOverride(new x16(rseVar2, f, b2));
        j38Var.setShowPreview(false);
        return true;
    }

    @Override // n54
    public final boolean o() {
        return true;
    }

    public final void o0(kjb kjbVar, Integer num) {
        kjb kjbVar2 = this.p1;
        if (kjbVar2 != kjbVar) {
            kjbVar2.a = kjbVar.a;
            kjbVar2.b = kjbVar.b;
            kjbVar2.c = kjbVar.c;
            int i = this.u1;
            jc8.e(i).h(kjbVar.a, true);
            jc8.e(i).j(kjbVar.c);
        }
        int i2 = kjbVar.a;
        c26 c26Var = this.A0;
        c26Var.setColor(i2);
        c26Var.setBrushSize(kjbVar.c);
        int i3 = kjbVar2.a;
        if (num == null || num.intValue() == i3) {
            f26 f26Var = this.G0;
            if (f26Var != null) {
                f26Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m44((ViewGroup) this, (Serializable) num, i3, (byte) 2));
            duration.start();
        }
        p54 p54Var = this.w0;
        if (!(p54Var instanceof rse) || this.D1) {
            return;
        }
        ((rse) p54Var).setSwatch(new kjb(kjbVar.b, kjbVar.c, kjbVar.a));
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.L5);
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        hd1 hd1Var = this.E1;
        if (hd1Var != null) {
            hd1Var.f(null);
            id1 id1Var = hd1Var.c;
            if (id1Var != null) {
                id1Var.b();
                hd1Var.c = null;
            }
            hd1Var.a.o(false);
        }
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.L5);
    }

    @Override // dqa, cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.O1 != null) {
            int measuredHeight = pm.S1() ? i6 - this.O1.getMeasuredHeight() : (J() + i6) - this.O1.getMeasuredHeight();
            w34 w34Var = this.O1;
            w34Var.layout(0, measuredHeight, w34Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.z0 ? 0 : pm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        c26 c26Var = this.A0;
        int ceil = (int) Math.ceil((i5 - c26Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + dd8.v(8.0f, (((i6 - currentActionBarHeight) - pm.M(48.0f)) - c26Var.getMeasuredHeight()) / 2, i7);
        c26Var.layout(ceil, additionalTop, c26Var.getMeasuredWidth() + ceil, c26Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = c26Var.getMeasuredWidth();
        d26 d26Var = this.D0;
        int measuredWidth2 = ((measuredWidth - d26Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((c26Var.getMeasuredHeight() - d26Var.getMeasuredHeight()) / 2) + additionalTop;
        d26Var.layout(measuredWidth2, measuredHeight2, d26Var.getMeasuredWidth() + measuredWidth2, d26Var.getMeasuredHeight() + measuredHeight2);
        jue jueVar = this.E0;
        if (jueVar != null) {
            jueVar.layout(measuredWidth2, measuredHeight2, d26Var.getMeasuredWidth() + measuredWidth2, d26Var.getMeasuredHeight() + measuredHeight2);
        }
        c6 c6Var = this.C0;
        c6Var.layout(ceil, additionalTop, c6Var.getMeasuredWidth() + ceil, c6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        cd1 cd1Var;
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
        d26 d26Var = this.D0;
        d26Var.setScaleX(f4);
        d26Var.setScaleY(this.u0);
        d26Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
        jue jueVar = this.E0;
        if (jueVar != null) {
            jueVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, TLObject.FLAG_30));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        hd1 hd1Var = this.E1;
        if (hd1Var != null && (cd1Var = hd1Var.e) != null) {
            cd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), TLObject.FLAG_30));
        e26 e26Var = this.F0;
        e26Var.setPadding(e26Var.getPaddingLeft(), pm.M(12.0f) + pm.m, e26Var.getPaddingRight(), e26Var.getPaddingBottom());
        measureChild(e26Var, i, i2);
        this.t0 = false;
        if (pm.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (pm.M(20.0f) < 0) {
            d0();
        }
        w34 w34Var = this.O1;
        if (w34Var != null) {
            measureChild(w34Var, i, i2);
        }
    }

    @Override // n54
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
            wr6 wr6Var = this.l0;
            if (wr6Var != null) {
                float f12 = wr6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = wr6Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (wr6Var.e * r12)), f5 / ((int) (wr6Var.f * r13)));
                f7 = f12 * max;
                float C = loa.C(wr6Var.a, measuredWidth, f, max);
                float f13 = wr6Var.c;
                f8 = (C * f13) + f2;
                f6 = 1.0f;
                f9 = (wr6Var.b * measuredHeight * f * max * f13) + f11;
                f10 = wr6Var.d + i2;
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

    @Override // r18
    public final void s(c21 c21Var) {
        boolean z = c21Var instanceof w11;
        j38 j38Var = this.P0;
        if (z || (c21Var instanceof y11)) {
            j38Var.b(0.4f, 1.75f);
        } else {
            j38Var.b(0.05f, 1.0f);
        }
        j38Var.setDrawCenter(!(c21Var instanceof b21));
        c26 c26Var = this.A0;
        if (c26Var.getCurrentBrush() instanceof b21) {
            this.O0 = true;
        }
        c26Var.setBrush(c21Var);
        kjb kjbVar = this.p1;
        int i = kjbVar.a;
        kjbVar.a = jc8.e(this.u1).c();
        kjbVar.c = this.Q0.get();
        o0(kjbVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        if (this.q1 != z) {
            this.q1 = z;
            ata ataVar = this.r1;
            if (ataVar != null) {
                ataVar.d();
            }
            ata ataVar2 = new ata(new dn4(z ? 0.0f : 1000.0f));
            this.r1 = ataVar2;
            bta btaVar = new bta();
            btaVar.i = z ? 1000.0f : 0.0f;
            btaVar.b(1250.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            byte b = 1;
            final boolean[] zArr = {this.Q1 || this.P1};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new qu3() { // from class: t16
                @Override // qu3
                public final void a(ata ataVar3, float f, float f2) {
                    j26 j26Var = j26.this;
                    f26 f26Var = j26Var.G0;
                    float f3 = f / 1000.0f;
                    j26Var.s1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(j26Var.s1, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(j26Var.s1, 0.25f) / 0.25f));
                    w16 w16Var = j26Var.l1;
                    float f5 = j26Var.s1;
                    boolean z2 = z;
                    w16Var.K1(z2, f5);
                    j26Var.f0.setProgress(j26Var.s1);
                    j26Var.e0.setProgress(j26Var.s1);
                    j26Var.J0.setTranslationY(pm.M(32.0f) * j26Var.s1);
                    if (zArr[0]) {
                        float f6 = j26Var.s1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        f26Var.setTranslationY(translationY - ((pm.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    f26Var.invalidate();
                    if (viewGroup == j26Var.Y0) {
                        j26Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new r16(this, z, b));
            this.r1.h();
            if (z) {
                w16 w16Var = this.l1;
                w16Var.setVisibility(0);
                w16Var.setSelectedColorIndex(jc8.e(this.u1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(cn0 cn0Var) {
        cn0Var.r(pm.M(4.0f));
        this.L1 = cn0Var;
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

    @Override // n18
    public final void t() {
        d16 d16Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (d16Var = ((oh8) this).Y1.O1) != null) {
            d16Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            p54 p54Var = this.w0;
            if (p54Var instanceof rse) {
                pm.J3(((rse) p54Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        p18 p18Var = this.Y0;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            jz1 emojiButton = p18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(hz1.e, true);
            }
            w34 w34Var = this.O1;
            if (w34Var != null) {
                this.P1 = false;
                if (pm.D || pm.E) {
                    w34Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.S1 = 0;
            }
            d16 d16Var = ((oh8) this).Y1.O1;
            if (d16Var != null) {
                d16Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        w34 w34Var2 = this.O1;
        boolean z = w34Var2 != null && w34Var2.getVisibility() == 0;
        w34 w34Var3 = this.O1;
        if (w34Var3 != null && w34Var3.g1 != zhf.w0) {
            removeView(w34Var3);
            w34Var3 = null;
            this.O1 = null;
        }
        if (w34Var3 == null) {
            w34 w34Var4 = new w34(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
            this.O1 = w34Var4;
            w34Var4.Y0 = true;
            w34Var4.setVisibility(8);
            if (pm.S1()) {
                this.O1.setForseMultiwindowLayout(true);
            }
            this.O1.setDelegate(new b26(this));
            addView(this.O1);
        }
        this.O1.setVisibility(0);
        this.P1 = true;
        w34 w34Var5 = this.O1;
        if (this.T1 <= 0) {
            if (pm.S1()) {
                this.T1 = pm.M(150.0f);
            } else {
                this.T1 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
            }
        }
        int i2 = this.U1;
        if (i2 <= 0) {
            if (pm.S1()) {
                i2 = pm.M(150.0f);
                this.U1 = i2;
            } else {
                i2 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                this.U1 = i2;
            }
        }
        Point point = pm.q;
        if (point.x <= point.y) {
            i2 = this.T1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var5.getLayoutParams();
        layoutParams.height = i2;
        w34Var5.setLayoutParams(layoutParams);
        if (!pm.E && !pm.S1()) {
            p54 p54Var = this.w0;
            if (p54Var instanceof rse) {
                pm.x1(((rse) p54Var).getEditText());
            }
        }
        this.S1 = i2;
        requestLayout();
        d16 d16Var2 = ((oh8) this).Y1.O1;
        if (d16Var2 != null) {
            d16Var2.a();
        }
        jz1 emojiButton2 = p18Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(hz1.d, true);
        }
        getHeight();
        if (z || this.Q1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
        ofFloat.addUpdateListener(new o16(this, b2));
        ofFloat.addListener(new a26(this, b));
        ofFloat.start();
    }

    @Override // n54
    public final void u(float f, float f2, float[] fArr) {
        Point point = pm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) qp8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, j26 j26Var, int i, int i2, int i3) {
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
            this.x1.setDispatchKeyEventListener(new q16(this));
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
        this.w1.showAtLocation(j26Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override // cqa, tue
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override // n54
    public final int[] v(p54 p54Var) {
        return b0(p54Var);
    }

    public final void v0(boolean z) {
        if (this.j1 != z) {
            this.j1 = z;
            ata ataVar = this.k1;
            if (ataVar != null) {
                ataVar.d();
            }
            ata ataVar2 = new ata(new dn4(z ? 0.0f : 1000.0f));
            this.k1 = ataVar2;
            bta btaVar = new bta();
            btaVar.i = z ? 1000.0f : 0.0f;
            btaVar.b(1250.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            byte b = 0;
            if (z) {
                a28 a28Var = this.Z0;
                a28Var.setAlpha(0.0f);
                a28Var.setVisibility(0);
            }
            this.k1.b(new e30(this, (byte) 5));
            this.k1.a(new r16(this, z, b));
            this.k1.h();
        }
    }

    @Override // r18
    public final jc8 w() {
        return jc8.e(this.u1);
    }

    public final void w0() {
        hd1 hd1Var = this.E1;
        if (hd1Var != null) {
            hd1Var.b.f();
            id1 id1Var = hd1Var.c;
            if (id1Var != null) {
                id1Var.b();
                hd1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new hp3((byte) 18));
    }

    public final PointF x0(p54 p54Var) {
        wr6 wr6Var = this.l0;
        float f = wr6Var != null ? 200.0f / wr6Var.c : 200.0f;
        if (p54Var != null) {
            PointF position = p54Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = wr6Var != null ? 100.0f / wr6Var.c : 100.0f;
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                d26 d26Var = this.D0;
                if (i >= d26Var.getChildCount()) {
                    break;
                }
                View childAt = d26Var.getChildAt(i);
                if (childAt instanceof p54) {
                    PointF position2 = ((p54) childAt).getPosition();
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
        jc8 e = jc8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = jc8.e(i3).c();
        kjb kjbVar = this.p1;
        kjbVar.a = c;
        this.D1 = i != 2;
        o0(kjbVar, null);
        this.D1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.N0 = duration;
        duration.setInterpolator(t43.f);
        this.N0.addUpdateListener(new vl(this, viewGroup3, viewGroup4, b));
        this.N0.addListener(new vq1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.N0.start();
    }

    @Override // r18
    public final void z() {
        u0(new n16(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            d26 d26Var = this.D0;
            if (i >= d26Var.getChildCount()) {
                return;
            }
            View childAt = d26Var.getChildAt(i);
            if (childAt != this.w0) {
                if (childAt instanceof p54) {
                    p54 p54Var = (p54) childAt;
                    if (!p54Var.q0 && p54Var.o0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((p54) childAt).m();
            i++;
        }
    }

    @Override // n54
    public final void C() {
    }

    @Override // n54
    public final void f() {
    }

    @Override // n54
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // n54
    public final void x() {
    }

    @Override // n54
    public final void B(boolean z) {
    }

    @Override // n54
    public final void d(boolean z) {
    }

    @Override // n54
    public final void e(boolean z) {
    }

    @Override // n54
    public final void j(boolean z) {
    }
}
