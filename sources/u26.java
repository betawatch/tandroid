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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class u26 extends qsa implements n08, i64, j08, osa, as7 {
    public final wq3 A0;
    public final p26 A1;
    public final es6 B0;
    public final Paint B1;
    public float C0;
    public final Paint C1;
    public float D0;
    public final Paint D1;
    public float E0;
    public final emb E1;
    public float F0;
    public boolean F1;
    public float G0;
    public nva G1;
    public float H0;
    public float H1;
    public float I0;
    public final Paint I1;
    public boolean J0;
    public final int J1;
    public float K0;
    public final v16 K1;
    public gsa L0;
    public m8 L1;
    public k64 M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M1;
    public boolean N0;
    public Rect N1;
    public int O0;
    public Runnable O1;
    public final boolean P0;
    public final ac8 P1;
    public final n26 Q0;
    public boolean Q1;
    public final tb R0;
    public float R1;
    public final b6 S0;
    public boolean S1;
    public final o26 T0;
    public final gd1 T1;
    public ftb U0;
    public i26 U1;
    public final FrameLayout V0;
    public final ap3 V1;
    public final q26 W0;
    public boolean W1;
    public final hd X0;
    public final um X1;
    public final FrameLayout Y0;
    public final Paint Y1;
    public f7 Z0;
    public final Paint Z1;
    public int a1;
    public hm0 a2;
    public int b1;
    public final float[] b2;
    public float c1;
    public final int[] c2;
    public ValueAnimator d1;
    public s44 d2;
    public boolean e1;
    public boolean e2;
    public final f28 f1;
    public boolean f2;
    public final oz3 g1;
    public boolean g2;
    public ArrayList h1;
    public int h2;
    public final int i1;
    public int i2;
    public BigInteger j1;
    public int j2;
    public TextView k1;
    public int k2;
    public TextView l1;
    public boolean l2;
    public TextView m1;
    public final o08 n1;
    public final l08 o1;
    public final w08 p1;
    public final ImageView q1;
    public final LinearLayout r1;
    public final TextView s1;
    public final TextView t1;
    public final b08 u0;
    public final TextView u1;
    public final g08 v0;
    public final Paint v1;
    public float w0;
    public final Paint w1;
    public final Bitmap x0;
    public float x1;
    public final Bitmap y0;
    public boolean y1;
    public final bfc z0;
    public nva z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, we8] */
    /* JADX WARN: Type inference failed for: r1v22, types: [qrb] */
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, k26, q9b] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r31v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, j08, n08, osa, psa, u26] */
    /* JADX WARN: Type inference failed for: r5v4, types: [v16] */
    public u26(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, es6 es6Var, ze8 ze8Var, final stb stbVar) {
        super(context, activity);
        int i3;
        int i4;
        qx3[] qx3VarArr;
        ld1 ld1Var;
        ArrayList arrayList2 = arrayList;
        boolean z = false;
        this.a1 = 0;
        this.b1 = -1;
        final kh8 kh8Var = (kh8) this;
        this.g1 = new oz3((Object) kh8Var, (byte) 14);
        byte b = 1;
        this.v1 = new Paint(1);
        this.w1 = new Paint(1);
        this.B1 = new Paint(1);
        this.C1 = new Paint(1);
        this.D1 = new Paint(1);
        emb embVar = new emb(1.0f, 0.016773745f, -1);
        this.E1 = embVar;
        this.I1 = new Paint(1);
        ap3 ap3Var = new ap3((Object) kh8Var, (byte) 12);
        this.V1 = ap3Var;
        this.W1 = false;
        this.X1 = new um(350L, (View) this, k63.h);
        this.Y1 = new Paint(1);
        Paint paint = new Paint(1);
        this.Z1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b2 = new float[2];
        this.c2 = new int[2];
        new gw3(kh8Var, (byte) 20);
        setDelegate(this);
        this.J1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        gd1 gd1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.F(i)) ? new gd1(captionsVideoFile, ap3Var) : null;
        this.T1 = gd1Var;
        if (gd1Var != null) {
            gd1Var.d = new sc5(kh8Var, (byte) 24);
        }
        this.K1 = new stb() { // from class: v16
            @Override // stb
            public final boolean b() {
                return wtb.I.o();
            }

            @Override // stb
            public final void c(float f, float f2, int i5, int i6) {
                wtb.q(f, f2, i5, i6);
            }

            @Override // stb
            public final ColorFilter d() {
                return wtb.v3;
            }

            @Override // stb
            public final Paint e(String str) {
                return wtb.T0(str);
            }

            @Override // stb
            public final boolean f() {
                return mka.C0;
            }

            @Override // stb
            public final int g(int i5) {
                return i(i5);
            }

            @Override // stb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // stb
            public final boolean h() {
                return false;
            }

            @Override // stb
            public final int i(int i5) {
                if (i5 == wtb.G8) {
                    return -14145495;
                }
                if (i5 == wtb.E8) {
                    return -1;
                }
                if (i5 == wtb.h5) {
                    return -14737633;
                }
                if (i5 == wtb.j5) {
                    return -592138;
                }
                if (i5 == wtb.r5) {
                    return -8553091;
                }
                if (i5 == wtb.zf) {
                    return -16777216;
                }
                if (i5 == wtb.Cf) {
                    return -1610612736;
                }
                if (i5 == wtb.Ff || i5 == wtb.Jf || i5 == wtb.Ef) {
                    return -9539985;
                }
                if (i5 == wtb.G6) {
                    return -1;
                }
                int i6 = wtb.Di;
                if (i5 == i6) {
                    return -11754001;
                }
                if (i5 == wtb.i6) {
                    return 536870911;
                }
                if (i5 == wtb.wi || i5 == wtb.vi || i5 == wtb.xi) {
                    return -1;
                }
                if (i5 == wtb.yi) {
                    return 352321535;
                }
                if (i5 == wtb.Bf || i5 == i6) {
                    return -7895161;
                }
                if (i5 == wtb.Af) {
                    return 780633991;
                }
                if (i5 == wtb.a7) {
                    return -15921907;
                }
                if (i5 == wtb.m7) {
                    return -12500671;
                }
                if (i5 == wtb.l7) {
                    return -13133079;
                }
                if (i5 == wtb.n7) {
                    return -1;
                }
                if (i5 == wtb.d6) {
                    return -15198183;
                }
                if (i5 == wtb.d7) {
                    return -16777216;
                }
                stb stbVar2 = stb.this;
                return stbVar2 != null ? stbVar2.i(i5) : wtb.w0(null, i5, false);
            }

            @Override // stb
            public final int k(int i5) {
                return i(i5);
            }

            @Override // stb
            public final void j(int i5, int i6) {
            }
        };
        this.B0 = es6Var;
        this.P0 = context instanceof BubbleActivity;
        ac8 e = ac8.e(i);
        this.P1 = e;
        e.i(0, true);
        embVar.a = e.c();
        embVar.c = e.i;
        wq3 wq3Var = new wq3("Paint", true);
        this.A0 = wq3Var;
        this.x0 = bitmap;
        this.y0 = bitmap2;
        this.i1 = i2;
        bfc bfcVar = new bfc();
        this.z0 = bfcVar;
        byte b2 = 2;
        bfcVar.a = new p35((Object) kh8Var, (byte) 16);
        n26 n26Var = new n26(kh8Var, context, new m28(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.Q0 = n26Var;
        n26Var.setDelegate(new up4(kh8Var, ze8Var, z, (byte) 6));
        n26Var.setUndoStore(bfcVar);
        n26Var.setQueue(wq3Var);
        n26Var.setVisibility(4);
        addView(n26Var, sye.e(-1, -1, 51));
        tb tbVar = new tb((byte) 19, context, kh8Var);
        this.R0 = tbVar;
        tbVar.setVisibility(4);
        addView(tbVar, sye.e(-1, -1, 51));
        byte b3 = 11;
        o26 o26Var = new o26(kh8Var, context, new do4(kh8Var, b3));
        this.T0 = o26Var;
        addView(o26Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            ld1 ld1Var2 = null;
            while (i5 < size) {
                nkc nkcVar = (nkc) arrayList2.get(i5);
                byte b4 = nkcVar.a;
                if (b4 == 0) {
                    ?? g0 = g0(nkcVar.C, nkcVar.B, z);
                    if ((nkcVar.b & 2) != 0) {
                        g0.r(z);
                    }
                    ViewGroup.LayoutParams layoutParams = g0.getLayoutParams();
                    layoutParams.width = nkcVar.q;
                    layoutParams.height = nkcVar.r;
                    i4 = size;
                    i3 = i5;
                    ld1Var = g0;
                } else if (b4 == b3) {
                    int i6 = i5;
                    if (ld1Var2 != null) {
                        ld1Var2.u(nkcVar.V, nkcVar.W, nkcVar.j, nkcVar.X);
                        i3 = i6;
                        i4 = size;
                        i5 = i3 + 1;
                        arrayList2 = arrayList;
                        size = i4;
                        z = false;
                        b = 1;
                        b3 = 11;
                        b2 = 2;
                    } else {
                        ld1 e0 = e0();
                        e0.setType(nkcVar.b);
                        e0.setTypeface(nkcVar.n);
                        e0.setBaseFontSize(nkcVar.m);
                        y0(e0, nkcVar.p);
                        emb swatch = e0.getSwatch();
                        swatch.a = nkcVar.l;
                        e0.setSwatch(swatch);
                        e0.u(nkcVar.V, nkcVar.W, nkcVar.j, nkcVar.X);
                        i3 = i6;
                        i4 = size;
                        ld1Var2 = e0;
                        ld1Var = e0;
                    }
                } else {
                    int i7 = i5;
                    if (b4 == b) {
                        ?? h0 = h0(false);
                        h0.setType(nkcVar.b);
                        h0.setTypeface(nkcVar.n);
                        h0.setBaseFontSize(nkcVar.m);
                        SpannableString spannableString = new SpannableString(nkcVar.j);
                        ArrayList arrayList3 = nkcVar.k;
                        int size2 = arrayList3.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj = arrayList3.get(i8);
                            i8++;
                            mkc mkcVar = (mkc) obj;
                            int i9 = i7;
                            pm pmVar = new pm(mkcVar.document_id, h0.getFontMetricsInt());
                            int i10 = mkcVar.offset;
                            spannableString.setSpan(pmVar, i10, mkcVar.length + i10, 33);
                            size = size;
                            i7 = i9;
                        }
                        i3 = i7;
                        i4 = size;
                        CharSequence m = tx3.m(spannableString, h0.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (qx3VarArr = (qx3[]) ((Spanned) m).getSpans(0, m.length(), qx3.class)) != null) {
                            for (qx3 qx3Var : qx3VarArr) {
                                qx3Var.b = 0.85f;
                            }
                        }
                        h0.setText(m);
                        y0(h0, nkcVar.p);
                        emb swatch2 = h0.getSwatch();
                        swatch2.a = nkcVar.l;
                        h0.setSwatch(swatch2);
                        ld1Var = h0;
                    } else {
                        i3 = i7;
                        i4 = size;
                        byte b5 = b2;
                        if (b4 == b5) {
                            ?? f0 = f0(nkcVar.j, false);
                            f0.D0 = false;
                            if ((nkcVar.b & b5) != 0) {
                                f0.r(false);
                            }
                            if ((nkcVar.b & 16) != 0) {
                                f0.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = f0.getLayoutParams();
                            layoutParams2.width = nkcVar.q;
                            layoutParams2.height = nkcVar.r;
                            ld1Var = f0;
                        } else {
                            i5 = i3 + 1;
                            arrayList2 = arrayList;
                            size = i4;
                            z = false;
                            b = 1;
                            b3 = 11;
                            b2 = 2;
                        }
                    }
                }
                ld1Var.setX((nkcVar.c * this.L0.a) - (((1.0f - nkcVar.v) * nkcVar.q) / 2.0f));
                ld1Var.setY((nkcVar.d * this.L0.b) - (((1.0f - nkcVar.v) * nkcVar.r) / 2.0f));
                ld1Var.setPosition(new PointF((nkcVar.q / 2.0f) + ld1Var.getX(), (nkcVar.r / 2.0f) + ld1Var.getY()));
                ld1Var.setScale(nkcVar.v);
                ld1Var.setRotation((float) (((-nkcVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i3 + 1;
                arrayList2 = arrayList;
                size = i4;
                z = false;
                b = 1;
                b3 = 11;
                b2 = 2;
            }
        }
        this.T0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.S0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.V0 = frameLayout;
        frameLayout.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, sye.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.q1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        final byte b6 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: w16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b7 = b6;
                kh8 kh8Var2 = kh8Var;
                switch (b7) {
                    case 0:
                        n26 n26Var2 = kh8Var2.Q0;
                        if (n26Var2 != null && (n26Var2.getCurrentBrush() instanceof t11)) {
                            n26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((u11) u11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        n26 n26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (n26Var3 != null && (n26Var3.getCurrentBrush() instanceof t11)) {
                                n26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((u11) u11.a.get(0));
                            }
                            n26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        k64 k64Var = kh8Var2.M0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (kh8Var2.e2) {
                            kh8Var2.k0(false);
                        }
                        kh8Var2.u0(kh8Var2.M0);
                        kh8Var2.v0(null, true);
                        break;
                    default:
                        kh8Var2.v0(null, true);
                        break;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, sye.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r1 = linearLayout;
        linearLayout.setOrientation(0);
        byte b7 = 7;
        linearLayout.setBackground(wtb.f0(822083583, 7, -1));
        linearLayout.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131746981, null));
        linearLayout.addView(en4.k(context, R.drawable.photo_zoomout), sye.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, sye.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new w10((byte) 8));
        frameLayout.addView(linearLayout, sye.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.s1 = textView2;
        textView2.setBackground(wtb.f0(822083583, 7, -1));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setText(qf6.M0(2131746993, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        final byte b8 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: w16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b8;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        n26 n26Var2 = kh8Var2.Q0;
                        if (n26Var2 != null && (n26Var2.getCurrentBrush() instanceof t11)) {
                            n26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((u11) u11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        n26 n26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (n26Var3 != null && (n26Var3.getCurrentBrush() instanceof t11)) {
                                n26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((u11) u11.a.get(0));
                            }
                            n26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        k64 k64Var = kh8Var2.M0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (kh8Var2.e2) {
                            kh8Var2.k0(false);
                        }
                        kh8Var2.u0(kh8Var2.M0);
                        kh8Var2.v0(null, true);
                        break;
                    default:
                        kh8Var2.v0(null, true);
                        break;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = op8.l(frameLayout, textView2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.t1 = l;
        l.setBackground(wtb.f0(822083583, 7, -1));
        l.setText(qf6.M0(2131752058, null));
        l.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(pl.o());
        l.setTextSize(1, 16.0f);
        final byte b9 = 2;
        l.setOnClickListener(new View.OnClickListener() { // from class: w16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b9;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        n26 n26Var2 = kh8Var2.Q0;
                        if (n26Var2 != null && (n26Var2.getCurrentBrush() instanceof t11)) {
                            n26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((u11) u11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        n26 n26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (n26Var3 != null && (n26Var3.getCurrentBrush() instanceof t11)) {
                                n26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((u11) u11.a.get(0));
                            }
                            n26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        k64 k64Var = kh8Var2.M0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (kh8Var2.e2) {
                            kh8Var2.k0(false);
                        }
                        kh8Var2.u0(kh8Var2.M0);
                        kh8Var2.v0(null, true);
                        break;
                    default:
                        kh8Var2.v0(null, true);
                        break;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = op8.l(frameLayout, l, sye.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.u1 = l2;
        l2.setBackground(wtb.f0(822083583, 7, -1));
        l2.setText(qf6.M0(2131751311, null));
        l2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(pl.o());
        l2.setTextSize(1, 16.0f);
        final byte b10 = 3;
        l2.setOnClickListener(new View.OnClickListener() { // from class: w16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b10;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        n26 n26Var2 = kh8Var2.Q0;
                        if (n26Var2 != null && (n26Var2.getCurrentBrush() instanceof t11)) {
                            n26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((u11) u11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        n26 n26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (n26Var3 != null && (n26Var3.getCurrentBrush() instanceof t11)) {
                                n26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((u11) u11.a.get(0));
                            }
                            n26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        k64 k64Var = kh8Var2.M0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (kh8Var2.e2) {
                            kh8Var2.k0(false);
                        }
                        kh8Var2.u0(kh8Var2.M0);
                        kh8Var2.v0(null, true);
                        break;
                    default:
                        kh8Var2.v0(null, true);
                        break;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        q26 q26Var = new q26(kh8Var, context);
        this.W0 = q26Var;
        q26Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), 0);
        q26Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(q26Var, sye.e(-1, es7.o1, 80));
        o08 o08Var = new o08(context, bitmap2 != null);
        this.n1 = o08Var;
        o08Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        o08Var.setDelegate(this);
        o08Var.setSelectedIndex(1);
        q26Var.addView(o08Var, sye.c(48.0f, -1));
        l08 l08Var = new l08(context);
        this.o1 = l08Var;
        l08Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        l08Var.setVisibility(8);
        l08Var.setDelegate(this);
        l08Var.setAlignment(ac8.e(i).g);
        q26Var.addView(l08Var, sye.c(48.0f, -1));
        hd hdVar = new hd(kh8Var, context);
        this.X0 = hdVar;
        addView(hdVar, sye.c(-1.0f, -1));
        w08 w08Var = new w08(context);
        this.p1 = w08Var;
        w08Var.setVisibility(8);
        w08Var.setOnItemClickListener(new vj4(kh8Var, b7));
        l08Var.setTypefaceListView(w08Var);
        hdVar.addView(w08Var, sye.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.v1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.v1.setColor(1728053247);
        this.v1.setStrokeWidth(Math.max(2, pl.M(1.0f)));
        this.w1.setColor(wtb.v0(wtb.G8, this.K1));
        p26 p26Var = new p26(kh8Var, context);
        this.A1 = p26Var;
        p26Var.setVisibility(8);
        p26Var.setColorPalette(ac8.e(i));
        p26Var.setColorListener(new x16(kh8Var, (byte) 0));
        q26Var.addView(p26Var, sye.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        b08 b08Var = new b08(context);
        this.u0 = b08Var;
        b08Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        b08Var.setBackground(wtb.f0(1090519039, 1, -1));
        q26Var.addView(b08Var, sye.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        g08 g08Var = new g08(context);
        this.v0 = g08Var;
        g08Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        g08Var.setBackground(wtb.f0(1090519039, 1, -1));
        g08Var.setOnClickListener(new vz4(kh8Var, context, bitmap2, (byte) 5));
        q26Var.addView(g08Var, sye.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        f28 f28Var = new f28(context);
        this.f1 = f28Var;
        f28Var.setColorSwatch(this.E1);
        f28Var.setRenderView(this.Q0);
        f28Var.setValueOverride(this.g1);
        this.E1.c = this.g1.get();
        f28Var.setOnUpdate(new fn3((Object) kh8Var, i, (byte) 18));
        addView(f28Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Y0 = frameLayout2;
        addView(frameLayout2, sye.c(-1.0f, -1));
        this.D1.setStyle(style);
        this.D1.setStrokeWidth(pl.M(2.0f));
        w0(this.E1, null);
        s((u11) u11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pl.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pl.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getBarView() {
        return this.a1 == 2 ? this.o1 : this.n1;
    }

    private int getFrameRotation() {
        int i = this.i1;
        if (i == 90) {
            return 1;
        }
        if (i != 180) {
            return i != 270 ? 0 : 3;
        }
        return 2;
    }

    private gsa getPaintingSize() {
        gsa gsaVar = this.L0;
        if (gsaVar != null) {
            return gsaVar;
        }
        Bitmap bitmap = this.x0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = mka.o();
        int i = o != 0 ? o != 2 ? 2560 : 3840 : 1280;
        gsa gsaVar2 = new gsa(width, height);
        float f = i;
        gsaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        gsaVar2.b = floor;
        if (floor > f) {
            gsaVar2.b = f;
            gsaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.L0 = gsaVar2;
        return gsaVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewColor(int i) {
        emb embVar = this.E1;
        int i2 = embVar.a;
        embVar.a = i;
        w0(embVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new pn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.O0 = i;
        k64 k64Var = this.M0;
        if (k64Var instanceof qrb) {
            ((qrb) k64Var).setType(i);
        }
        ac8 e = ac8.e(this.J1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.o1.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(k64 k64Var) {
        boolean z = k64Var instanceof ld1;
        f28 f28Var = this.f1;
        if (z) {
            f28Var.b(0.3f, 1.1f);
        } else {
            f28Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.Z0 = f7Var;
        f7Var.setClipToPadding(false);
        this.Z0.setOrientation(0);
        this.W0.addView(this.Z0, sye.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.k1 = textView;
        textView.setText(qf6.M0(2131746991, null).toUpperCase());
        TextView textView2 = this.k1;
        int i = wtb.i6;
        v16 v16Var = this.K1;
        uub.R(textView2, wtb.f0(wtb.v0(i, v16Var), 7, -1), null, uub.M(i), v16Var);
        this.k1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.k1.setTextColor(-1);
        this.k1.setTextSize(1, 14.0f);
        this.k1.setGravity(1);
        this.k1.setTypeface(pl.o());
        this.k1.setSingleLine();
        this.k1.setOnClickListener(new u16(this, (byte) 0));
        this.Z0.addView(this.k1, sye.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(qf6.M0(2131746990, null).toUpperCase());
        uub.R(this.l1, wtb.f0(wtb.v0(i, v16Var), 7, -1), null, uub.M(i), v16Var);
        this.l1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.l1.setOnClickListener(new u16(this, (byte) 1));
        this.l1.setTextColor(-1);
        this.l1.setTextSize(1, 14.0f);
        this.l1.setGravity(1);
        this.l1.setTypeface(pl.o());
        this.l1.setAlpha(0.6f);
        this.l1.setSingleLine();
        this.Z0.addView(this.l1, sye.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.m1 = textView4;
        textView4.setText(qf6.M0(2131746989, null).toUpperCase());
        uub.R(this.m1, wtb.f0(wtb.v0(i, v16Var), 7, -1), null, uub.M(i), v16Var);
        this.m1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.m1.setTextColor(-1);
        this.m1.setTextSize(1, 14.0f);
        this.m1.setGravity(1);
        this.m1.setTypeface(pl.o());
        this.m1.setAlpha(0.6f);
        this.m1.setSingleLine();
        this.m1.setOnClickListener(new u16(this, (byte) 4));
        this.Z0.addView(this.m1, sye.l(1.0f, 0, -2));
    }

    public static void y0(qrb qrbVar, int i) {
        qrbVar.setAlign(i);
        int i2 = 2;
        qrbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = qf6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        qrbVar.getEditText().setTextAlignment(i2);
    }

    @Override // i64
    public final void A(k64 k64Var) {
        int[] j0 = j0(k64Var);
        C0(new f26(this, k64Var, (byte) 2), this, 51, j0[0], j0[1] - pl.M(32.0f));
    }

    public final void A0(final boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            nva nvaVar = this.G1;
            if (nvaVar != null) {
                nvaVar.d();
            }
            nva nvaVar2 = new nva(new qn4(z ? 0.0f : 1000.0f));
            this.G1 = nvaVar2;
            ova ovaVar = new ova();
            ovaVar.i = z ? 1000.0f : 0.0f;
            ovaVar.b(1250.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            byte b = 1;
            final boolean[] zArr = {this.f2 || this.e2};
            final float translationY = this.W0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.G1.b(new tu3() { // from class: e26
                @Override // tu3
                public final void a(nva nvaVar3, float f, float f2) {
                    u26 u26Var = u26.this;
                    q26 q26Var = u26Var.W0;
                    float f3 = f / 1000.0f;
                    u26Var.H1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(u26Var.H1, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(u26Var.H1, 0.25f) / 0.25f));
                    p26 p26Var = u26Var.A1;
                    float f5 = u26Var.H1;
                    boolean z2 = z;
                    p26Var.I1(z2, f5);
                    u26Var.v0.setProgress(u26Var.H1);
                    u26Var.u0.setProgress(u26Var.H1);
                    u26Var.Z0.setTranslationY(pl.M(32.0f) * u26Var.H1);
                    if (zArr[0]) {
                        float f6 = u26Var.H1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        q26Var.setTranslationY(translationY - ((pl.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    q26Var.invalidate();
                    if (viewGroup == u26Var.o1) {
                        u26Var.X0.invalidate();
                    }
                }
            });
            this.G1.a(new c26(this, z, b));
            this.G1.h();
            if (z) {
                p26 p26Var = this.A1;
                p26Var.setVisibility(0);
                p26Var.setSelectedColorIndex(ac8.e(this.J1).d());
            }
        }
    }

    public final void B0(int i) {
        l08 l08Var = this.o1;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            k02 emojiButton = l08Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(i02.e, true);
            }
            s44 s44Var = this.d2;
            if (s44Var != null) {
                this.e2 = false;
                if (pl.D || pl.E) {
                    s44Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.h2 = 0;
            }
            o16 o16Var = ((kh8) this).n2.L1;
            if (o16Var != null) {
                o16Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        s44 s44Var2 = this.d2;
        boolean z = s44Var2 != null && s44Var2.getVisibility() == 0;
        s44 s44Var3 = this.d2;
        if (s44Var3 != null && s44Var3.d1 != ygc.t0) {
            removeView(s44Var3);
            s44Var3 = null;
            this.d2 = null;
        }
        if (s44Var3 == null) {
            s44 s44Var4 = new s44(null, true, false, false, getContext(), false, null, null, true, this.K1, false, false);
            this.d2 = s44Var4;
            s44Var4.V0 = true;
            s44Var4.setVisibility(8);
            if (pl.Q1()) {
                this.d2.setForseMultiwindowLayout(true);
            }
            this.d2.setDelegate(new m26(this));
            addView(this.d2);
        }
        this.d2.setVisibility(0);
        this.e2 = true;
        s44 s44Var5 = this.d2;
        if (this.i2 <= 0) {
            if (pl.Q1()) {
                this.i2 = pl.M(150.0f);
            } else {
                this.i2 = ah7.d1().getInt("kbd_height", pl.M(200.0f));
            }
        }
        int i2 = this.j2;
        if (i2 <= 0) {
            if (pl.Q1()) {
                i2 = pl.M(150.0f);
                this.j2 = i2;
            } else {
                i2 = ah7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                this.j2 = i2;
            }
        }
        Point point = pl.q;
        if (point.x <= point.y) {
            i2 = this.i2;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s44Var5.getLayoutParams();
        layoutParams.height = i2;
        s44Var5.setLayoutParams(layoutParams);
        if (!pl.E && !pl.Q1()) {
            k64 k64Var = this.M0;
            if (k64Var instanceof qrb) {
                pl.v1(((qrb) k64Var).getEditText());
            }
        }
        this.h2 = i2;
        requestLayout();
        o16 o16Var2 = ((kh8) this).n2.L1;
        if (o16Var2 != null) {
            o16Var2.a();
        }
        k02 emojiButton2 = l08Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(i02.d, true);
        }
        getHeight();
        if (z || this.f2) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, 0.0f);
        ofFloat.addUpdateListener(new z16(this, b2));
        ofFloat.addListener(new l26(this, b));
        ofFloat.start();
    }

    public final void C0(Runnable runnable, u26 u26Var, int i, int i2, int i3) {
        m8 m8Var = this.L1;
        if (m8Var != null && m8Var.isShowing()) {
            this.L1.d(true);
            return;
        }
        if (this.M1 == null) {
            this.N1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.K1);
            this.M1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.M1.setBackgroundColor(-14145495);
            this.M1.setOnTouchListener(new a7(this, (byte) 8));
            this.M1.setDispatchKeyEventListener(new b26(this));
            this.M1.setShownFromBottom(true);
        }
        this.M1.d();
        runnable.run();
        if (this.L1 == null) {
            m8 m8Var2 = new m8(this.M1, -2, -2);
            this.L1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(R.style.PopupAnimation);
            this.L1.setOutsideTouchable(true);
            this.L1.setClippingEnabled(true);
            this.L1.setInputMethodMode(2);
            this.L1.setSoftInputMode(0);
            this.L1.getContentView().setFocusableInTouchMode(true);
            this.L1.setOnDismissListener(new x6(this, (byte) 5));
        }
        this.M1.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
        this.L1.setFocusable(true);
        this.L1.showAtLocation(u26Var, i, i2 - (this.M1.getMeasuredWidth() / 2), i3 - this.M1.getMeasuredHeight());
        m8.i(this.M1);
    }

    @Override // j08
    public final void D() {
        D0(true);
    }

    public final void D0(boolean z) {
        if (this.y1 != z) {
            this.y1 = z;
            nva nvaVar = this.z1;
            if (nvaVar != null) {
                nvaVar.d();
            }
            nva nvaVar2 = new nva(new qn4(z ? 0.0f : 1000.0f));
            this.z1 = nvaVar2;
            ova ovaVar = new ova();
            ovaVar.i = z ? 1000.0f : 0.0f;
            ovaVar.b(1250.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            byte b = 0;
            if (z) {
                w08 w08Var = this.p1;
                w08Var.setAlpha(0.0f);
                w08Var.setVisibility(0);
            }
            this.z1.b(new g20(this, (byte) 5));
            this.z1.a(new c26(this, z, b));
            this.z1.h();
        }
    }

    public final void E0() {
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.b.c();
            hd1 hd1Var = gd1Var.c;
            if (hd1Var != null) {
                hd1Var.e();
                gd1Var.c = null;
            }
        }
        this.Q0.h();
        this.T0.setVisibility(8);
        this.S0.setVisibility(8);
        this.A0.postRunnable(new ho3((byte) 20));
    }

    public final PointF F0(k64 k64Var) {
        es6 es6Var = this.B0;
        float f = es6Var != null ? 200.0f / es6Var.c : 200.0f;
        if (k64Var != null) {
            PointF position = k64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = es6Var != null ? 100.0f / es6Var.c : 100.0f;
        PointF d0 = d0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                o26 o26Var = this.T0;
                if (i >= o26Var.getChildCount()) {
                    break;
                }
                View childAt = o26Var.getChildAt(i);
                if (childAt instanceof k64) {
                    PointF position2 = ((k64) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - d0.y, 2.0d) + Math.pow(position2.x - d0.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return d0;
            }
            d0 = new PointF(d0.x + f, d0.y + f);
        }
    }

    public final void G0(int i) {
        if (this.a1 == i || this.b1 == i) {
            return;
        }
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.a1;
        ViewGroup viewGroup = this.o1;
        ViewGroup viewGroup2 = this.n1;
        byte b = 2;
        ViewGroup viewGroup3 = i2 == 0 ? viewGroup2 : i2 == 2 ? viewGroup : null;
        this.b1 = i;
        ViewGroup viewGroup4 = i == 0 ? viewGroup2 : i == 2 ? viewGroup : null;
        int i3 = this.J1;
        ac8 e = ac8.e(i3);
        boolean z = i == 2;
        if (e.l != z) {
            e.l = z;
            if (z) {
                e.i(-1, false);
            } else {
                e.i(e.a.getInt("brush", 0), false);
            }
        }
        int c = ac8.e(i3).c();
        emb embVar = this.E1;
        embVar.a = c;
        this.S1 = i != 2;
        w0(embVar, null);
        this.S1 = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.d1 = duration;
        duration.setInterpolator(k63.f);
        this.d1.addUpdateListener(new vk(this, viewGroup3, viewGroup4, b));
        this.d1.addListener(new gr1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.d1.start();
    }

    public final void H0() {
        int i = 0;
        while (true) {
            o26 o26Var = this.T0;
            if (i >= o26Var.getChildCount()) {
                return;
            }
            View childAt = o26Var.getChildAt(i);
            if (childAt != this.M0) {
                if (childAt instanceof k64) {
                    k64 k64Var = (k64) childAt;
                    if (!k64Var.n0 && k64Var.l0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((k64) childAt).m();
            i++;
        }
    }

    @Override // osa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > pl.M(50.0f) && this.f2 && !pl.E && !pl.Q1()) {
            if (z) {
                this.j2 = i;
                ah7.d1().edit().putInt("kbd_height_land3", this.j2).commit();
            } else {
                this.i2 = i;
                ah7.d1().edit().putInt("kbd_height", this.i2).commit();
            }
        }
        if (this.e2) {
            int i2 = z ? this.j2 : this.i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = pl.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d2.setLayoutParams(layoutParams);
                this.h2 = layoutParams.height;
                requestLayout();
                o16 o16Var = ((kh8) this).n2.L1;
                if (o16Var != null) {
                    o16Var.a();
                }
                getHeight();
            }
        }
        if (this.k2 == i && this.l2 == z) {
            getHeight();
            return;
        }
        this.k2 = i;
        this.l2 = z;
        boolean z4 = this.f2;
        k64 k64Var = this.M0;
        if (k64Var instanceof qrb) {
            z2 = ((qrb) k64Var).getEditText().isFocused() && i > 0;
            this.f2 = z2;
        } else {
            this.f2 = false;
            z2 = false;
        }
        if (z2 && this.e2) {
            B0(0);
        }
        if (this.h2 != 0 && !(z3 = this.f2) && z3 != z4 && !this.e2) {
            this.h2 = 0;
            requestLayout();
            o16 o16Var2 = ((kh8) this).n2.L1;
            if (o16Var2 != null) {
                o16Var2.a();
            }
        }
        getHeight();
    }

    @Override // n08, j08
    public final void a() {
        A0(true);
    }

    @Override // psa, ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G8));
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.j5));
        hashSet.add(Integer.valueOf(wtb.r5));
        hashSet.add(Integer.valueOf(wtb.zf));
        hashSet.add(Integer.valueOf(wtb.Cf));
        hashSet.add(Integer.valueOf(wtb.Ff));
        hashSet.add(Integer.valueOf(wtb.Jf));
        hashSet.add(Integer.valueOf(wtb.Ef));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Di));
        hashSet.add(Integer.valueOf(wtb.wi));
        hashSet.add(Integer.valueOf(wtb.vi));
        hashSet.add(Integer.valueOf(wtb.xi));
        hashSet.add(Integer.valueOf(wtb.yi));
        hashSet.add(Integer.valueOf(wtb.Bf));
        hashSet.add(Integer.valueOf(wtb.Af));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.m7));
        hashSet.add(Integer.valueOf(wtb.l7));
        hashSet.add(Integer.valueOf(wtb.n7));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.d7));
    }

    @Override // j08
    public final void b() {
        setTextType((this.O0 + 1) % 4);
    }

    @Override // j08
    public final void c(int i) {
        k64 k64Var = this.M0;
        if (k64Var instanceof qrb) {
            y0((qrb) k64Var, i);
            ac8 e = ac8.e(this.J1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new f26(this, (k64) view, (byte) 1)).start();
    }

    public final PointF d0() {
        gsa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.B0 != null) {
            double radians = (float) Math.toRadians(-(r12.k + r12.d));
            float cos = (float) ((Math.cos(radians) * r12.a) - (Math.sin(radians) * r12.b));
            float d = (float) op8.d(radians, r12.b, Math.sin(radians) * r12.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o26 o26Var;
        qrb qrbVar;
        String str;
        if (i != es7.F5 || (o26Var = this.T0) == null) {
            return;
        }
        for (int i3 = 0; i3 < o26Var.getChildCount(); i3++) {
            View childAt = o26Var.getChildAt(i3);
            if ((childAt instanceof qrb) && (str = (qrbVar = (qrb) childAt).C0) != null) {
                qrbVar.setTypeface(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        es6 es6Var;
        b6 b6Var;
        o26 o26Var = this.T0;
        if (view == o26Var) {
            float d = this.X1.d(this.Q1);
            if (d > 0.0f) {
                float M = pl.M(24.0f * d);
                int p1 = wtb.p1(d, 1090519039);
                Paint paint = this.Y1;
                paint.setShadowLayer(M, 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
                canvas.translate(o26Var.getX(), o26Var.getY());
                canvas.scale(o26Var.getScaleX(), o26Var.getScaleY(), o26Var.getWidth() / 2.0f, o26Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, o26Var.getWidth(), o26Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, o26Var.getWidth(), o26Var.getHeight(), this.Z1);
                canvas.restore();
            }
        }
        if ((view == this.Q0 || view == this.R0 || ((view == o26Var && o26Var.getClipChildren()) || (view == (b6Var = this.S0) && b6Var.getClipChildren()))) && (es6Var = this.B0) != null) {
            canvas.save();
            r10 = this.P0 ? 0 : pl.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = es6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * es6Var.e)) / es6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * es6Var.f)) / es6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.h2) - currentActionBarHeight) - pl.M(48.0f))) - scaleY) / 2.0f) + pl.M(8.0f) + r10 + this.G0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r10 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r10 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final ld1 e0() {
        ((kh8) this).n2.h0.isFocusable();
        gsa paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        ld1 ld1Var = new ld1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new emb(1.0f, this.E1.c, -1));
        float f = paintingSize.a / 9.0f;
        y16 y16Var = new y16(this, (byte) 2);
        ld1Var.y0 = (int) (0.5f * f);
        ld1Var.z0 = (int) (f * 2.0f);
        ld1Var.A0 = y16Var;
        final byte b = 1;
        ld1Var.B0 = true;
        ld1Var.setStickyX(2);
        ld1Var.setDelegate(this);
        ld1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        ld1Var.setTypeface(ac8.e(this.J1).j);
        ld1Var.setType(3);
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.b(ld1Var);
        } else {
            final ap3 ap3Var = this.V1;
            Objects.requireNonNull(ap3Var);
            ld1Var.setPositionProvider(new p35((Object) ap3Var, (byte) 18));
            final byte b2 = 0;
            ld1Var.setOnEditing(new qic() { // from class: g26
                @Override // qic
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            ap3Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ap3Var.M(((Long) obj).longValue());
                            break;
                    }
                }
            });
            ld1Var.setOnSeek(new qic() { // from class: g26
                @Override // qic
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            ap3Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            ap3Var.M(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.T0.addView(ld1Var, sye.c(-2.0f, -2));
        y0(ld1Var, 1);
        es6 es6Var = this.B0;
        if (es6Var != null) {
            ld1Var.j(1.0f / es6Var.c);
            ld1Var.f(-(es6Var.k + es6Var.d));
        }
        return ld1Var;
    }

    public final we8 f0(String str, boolean z) {
        float f;
        gsa gsaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ve4.g(e, true);
            f = 1.0f;
        }
        o26 o26Var = this.T0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(o26Var.getMeasuredWidth() * 0.5d);
            gsaVar = new gsa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(o26Var.getMeasuredHeight() * 0.5d);
            gsaVar = new gsa(f * floor2, floor2);
        }
        gsa gsaVar2 = gsaVar;
        Pair O0 = pl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = gsaVar2.a;
            gsaVar2.a = gsaVar2.b;
            gsaVar2.b = f2;
        }
        Context context = getContext();
        PointF d0 = d0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        we8 we8Var = new we8(context, d0, gsaVar2, str, intValue);
        we8Var.setDelegate(this);
        o26Var.addView(we8Var);
        if (z) {
            t0(we8Var);
            v0(we8Var, true);
        }
        return we8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k26 g0(Object obj, TLRPC.Document document, boolean z) {
        TLRPC.TL_maskCoords tL_maskCoords;
        float f;
        t26 t26Var;
        double d;
        t26 t26Var2;
        PointF pointF;
        boolean C4;
        ArrayList arrayList;
        qd8 qd8Var;
        t26 t26Var3;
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
        es6 es6Var = this.B0;
        if (es6Var != null) {
            f = -(es6Var.k + es6Var.d);
            f3 = 0.75f / es6Var.c;
        } else {
            f = 0.0f;
        }
        t26 t26Var4 = new t26(d0(), f3, f);
        o26 o26Var = this.T0;
        if (tL_maskCoords == null || (arrayList = this.h1) == null || arrayList.size() == 0) {
            t26Var = t26Var4;
            d = 0.5d;
        } else {
            int i3 = tL_maskCoords.n;
            long j = document.id;
            if (i3 >= 0 && i3 <= 3 && !this.h1.isEmpty()) {
                int size = this.h1.size();
                int nextInt = Utilities.b.nextInt(size);
                int i4 = size;
                loop1: while (i4 > 0) {
                    qd8 qd8Var2 = (qd8) this.h1.get(nextInt);
                    if (qd8Var2.a(i3) != null) {
                        d = 0.5d;
                        float f4 = qd8Var2.a * 1.1f;
                        int i5 = 0;
                        while (i5 < o26Var.getChildCount()) {
                            View childAt = o26Var.getChildAt(i5);
                            qd8 qd8Var3 = qd8Var2;
                            if (childAt instanceof q9b) {
                                q9b q9bVar = (q9b) childAt;
                                if (q9bVar.getAnchor() == i3) {
                                    PointF position = q9bVar.getPosition();
                                    t26Var3 = t26Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == q9bVar.getSticker().id || this.h1.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    qd8Var2 = qd8Var3;
                                    t26Var4 = t26Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            t26Var3 = t26Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            qd8Var2 = qd8Var3;
                            t26Var4 = t26Var3;
                            size = i;
                            f4 = f2;
                        }
                        t26Var = t26Var4;
                        qd8Var = qd8Var2;
                        break loop1;
                    }
                    t26Var3 = t26Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    t26Var4 = t26Var3;
                    size = i;
                }
            }
            t26Var = t26Var4;
            d = 0.5d;
            qd8Var = null;
            if (qd8Var != null) {
                PointF a = qd8Var.a(i3);
                float f5 = i3 == 1 ? qd8Var.e : qd8Var.a;
                float f6 = qd8Var.b;
                float floor = (float) ((f5 / ((float) Math.floor(getPaintingSize().a * d))) * tL_maskCoords.zoom);
                double radians = (float) Math.toRadians(f6);
                double d2 = 1.5707963267948966d - radians;
                double d3 = f5;
                float sin = (float) (Math.sin(d2) * d3 * tL_maskCoords.x);
                float cos = (float) (Math.cos(d2) * d3 * tL_maskCoords.x);
                double d4 = radians + 1.5707963267948966d;
                t26Var2 = new t26(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * tL_maskCoords.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * tL_maskCoords.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                gsa gsaVar = new gsa(floor2, floor2);
                pointF = t26Var2.a;
                k26 k26Var = new k26(this, context, pointF, t26Var2.c, t26Var2.b, gsaVar, document, obj);
                C4 = u87.C4(document);
                ImageReceiver imageReceiver = k26Var.z0;
                if (C4) {
                    imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.m0(12);
                if (pointF.x == o26Var.getMeasuredWidth() / 2.0f) {
                    k26Var.setStickyX(2);
                }
                if (pointF.y == o26Var.getMeasuredHeight() / 2.0f) {
                    k26Var.setStickyY(2);
                }
                k26Var.setDelegate(this);
                o26Var.addView(k26Var);
                if (z) {
                    t0(k26Var);
                    v0(k26Var, true);
                }
                return k26Var;
            }
        }
        t26Var2 = t26Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        gsa gsaVar2 = new gsa(floor22, floor22);
        pointF = t26Var2.a;
        k26 k26Var2 = new k26(this, context2, pointF, t26Var2.c, t26Var2.b, gsaVar2, document, obj);
        C4 = u87.C4(document);
        ImageReceiver imageReceiver2 = k26Var2.z0;
        if (C4) {
        }
        imageReceiver2.m0(12);
        if (pointF.x == o26Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == o26Var.getMeasuredHeight() / 2.0f) {
        }
        k26Var2.setDelegate(this);
        o26Var.addView(k26Var2);
        if (z) {
        }
        return k26Var2;
    }

    public int getAdditionalBottom() {
        return pl.M(24.0f);
    }

    public int getAdditionalTop() {
        return pl.M(48.0f);
    }

    public View getCancelView() {
        return this.u0;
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
        es6 es6Var = this.B0;
        if (es6Var != null) {
            return es6Var.d + es6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.v0;
    }

    public long getLcm() {
        return this.j1.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        pm[] pmVarArr;
        o26 o26Var = this.T0;
        int childCount = o26Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = o26Var.getChildAt(i);
            if (childAt instanceof q9b) {
                TLRPC.Document sticker = ((q9b) childAt).getSticker();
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
            } else if (childAt instanceof qrb) {
                CharSequence text = ((qrb) childAt).getText();
                if ((text instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) text).getSpans(0, text.length(), pm.class)) != null) {
                    for (pm pmVar : pmVarArr) {
                        if (pmVar != null) {
                            TLRPC.Document document = pmVar.document;
                            if (document == null) {
                                document = em.e(this.J1, pmVar.getDocumentId());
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
        return this.w0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public zf9 getRenderView() {
        return this.Q0;
    }

    public float getSelectedEntityBottom() {
        k64 k64Var = this.M0;
        o26 o26Var = this.T0;
        if (k64Var == null) {
            return getY() + o26Var.getMeasuredHeight();
        }
        k64Var.getLocationInWindow(new int[2]);
        return (o26Var.getScaleY() * this.M0.getHeight()) + r2[1];
    }

    public ftb getThanosEffect() {
        if (!ftb.c()) {
            return null;
        }
        if (this.U0 == null) {
            ftb ftbVar = new ftb(getContext(), new y16(this, (byte) 0));
            this.U0 = ftbVar;
            addView(ftbVar);
        }
        return this.U0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.M0 != null) {
            v0(null, true);
        }
        float x = motionEvent.getX();
        n26 n26Var = this.Q0;
        float translationX = ((x - n26Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / n26Var.getScaleX();
        float y = ((((motionEvent.getY() - n26Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + pl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / n26Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-n26Var.getRotation());
        double d2 = y;
        float measuredWidth = (n26Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (n26Var.getMeasuredHeight() / 2.0f) + ((float) op8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        n26Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final qrb h0(boolean z) {
        ((kh8) this).n2.h0.isFocusable();
        gsa paintingSize = getPaintingSize();
        PointF F0 = F0(null);
        qrb qrbVar = new qrb(getContext(), F0, (int) (paintingSize.a / 9.0f), "", this.E1, this.O0);
        float f = paintingSize.a / 9.0f;
        y16 y16Var = new y16(this, (byte) 3);
        qrbVar.y0 = (int) (0.5f * f);
        qrbVar.z0 = (int) (f * 2.0f);
        qrbVar.A0 = y16Var;
        float f2 = F0.x;
        o26 o26Var = this.T0;
        if (f2 == o26Var.getMeasuredWidth() / 2.0f) {
            qrbVar.setStickyX(2);
        }
        if (F0.y == o26Var.getMeasuredHeight() / 2.0f) {
            qrbVar.setStickyY(2);
        }
        qrbVar.setDelegate(this);
        qrbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.J1;
        qrbVar.setTypeface(ac8.e(i).j);
        qrbVar.setType(ac8.e(i).h);
        o26Var.addView(qrbVar, sye.c(-2.0f, -2));
        es6 es6Var = this.B0;
        if (es6Var != null) {
            qrbVar.j(1.0f / es6Var.c);
            qrbVar.f(-(es6Var.k + es6Var.d));
        }
        if (z) {
            t0(qrbVar);
            qrbVar.q();
            v0(qrbVar, false);
            qrbVar.getFocusedView().requestFocus();
            pl.G3(qrbVar.getFocusedView());
            this.N0 = true;
            int i2 = ac8.e(i).g;
            l08 l08Var = this.o1;
            l08Var.d(i2, true);
            l08Var.setOutlineType(ac8.e(i).h);
        }
        return qrbVar;
    }

    @Override // i64
    public final boolean i(k64 k64Var) {
        return v0(k64Var, true);
    }

    public final void i0() {
        k64 k64Var = this.M0;
        if (!(k64Var instanceof qrb) || this.N0) {
            return;
        }
        qrb qrbVar = (qrb) k64Var;
        if (qrbVar instanceof ld1) {
            ld1 ld1Var = (ld1) qrbVar;
            ld1Var.z();
            if (ld1Var.E0 == null) {
                return;
            }
        }
        this.N0 = true;
        qrbVar.q();
        View focusedView = qrbVar.getFocusedView();
        focusedView.requestFocus();
        pl.G3(focusedView);
    }

    public final int[] j0(k64 k64Var) {
        float[] fArr = this.b2;
        fArr[0] = k64Var.getWidth() / 2.0f;
        fArr[1] = k64Var.getHeight() / 2.0f;
        k64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + k64Var.getLeft();
        fArr[1] = fArr[1] + k64Var.getTop();
        Object parent = k64Var.getParent();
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
        int[] iArr = this.c2;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        float f = iArr[0];
        Point point = pl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.T0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) op8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    public final void k0(boolean z) {
        byte b = 0;
        if (this.e2) {
            B0(0);
        }
        if (z) {
            s44 s44Var = this.d2;
            if (s44Var == null || s44Var.getVisibility() != 0) {
                l0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.d2.getMeasuredHeight());
            ofFloat.addUpdateListener(new z16(this, b));
            this.g2 = true;
            ofFloat.addListener(new l26(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    public final void l0() {
        s44 s44Var;
        o16 o16Var;
        if (this.h2 > 0 && (o16Var = ((kh8) this).n2.L1) != null) {
            o16Var.a();
        }
        if (!this.e2 && (s44Var = this.d2) != null && s44Var.getVisibility() != 8) {
            this.d2.setVisibility(8);
        }
        this.h2 = 0;
    }

    public final void m0() {
        Bitmap bitmap = this.y0;
        c43 c43Var = null;
        try {
            try {
                ka4 ka4Var = new ka4(getContext());
                ka4Var.g(1);
                ka4Var.f(1);
                ka4Var.b = false;
                la4 a = ka4Var.a();
                if (a.c.k()) {
                    oo3 oo3Var = new oo3((byte) 4);
                    pd0 pd0Var = (pd0) oo3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oo3Var.d = bitmap;
                    pd0Var.a = width;
                    pd0Var.b = height;
                    pd0Var.c = getFrameRotation();
                    if (((ByteBuffer) oo3Var.c) == null && ((Bitmap) oo3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(oo3Var);
                        ArrayList arrayList = new ArrayList();
                        gsa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            ja4 ja4Var = (ja4) h.get(h.keyAt(i));
                            int i2 = this.i1;
                            qd8 qd8Var = new qd8(ja4Var, bitmap, paintingSize, i2 % 360 == 90 || i2 % 360 == 270);
                            if (qd8Var.d != null) {
                                arrayList.add(qd8Var);
                            }
                        }
                        this.h1 = arrayList;
                    } catch (Throwable th) {
                        ve4.g(th, true);
                    }
                } else if (e21.a) {
                    ve4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                ve4.g(e, true);
                if (0 != 0) {
                    c43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                c43Var.d();
            }
            throw th2;
        }
    }

    public final void n0(Integer num) {
        int intValue = num.intValue();
        ac8 ac8Var = this.P1;
        ac8Var.h(intValue, true);
        ac8Var.g();
        setNewColor(num.intValue());
        int d = ac8Var.d();
        p26 p26Var = this.A1;
        p26Var.setSelectedColorIndex(d);
        p26Var.getAdapter().f();
    }

    @Override // i64
    public final boolean o() {
        return true;
    }

    public final /* synthetic */ void o0(Integer num) {
        setNewColor(num.intValue());
        A0(false);
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.F5);
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.f(null);
            hd1 hd1Var = gd1Var.c;
            if (hd1Var != null) {
                hd1Var.e();
                gd1Var.c = null;
            }
            gd1Var.a.f(false);
        }
        super.onDetachedFromWindow();
        es7.e().n(this, es7.F5);
    }

    @Override // qsa, psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.d2 != null) {
            int measuredHeight = pl.Q1() ? i6 - this.d2.getMeasuredHeight() : (R() + i6) - this.d2.getMeasuredHeight();
            s44 s44Var = this.d2;
            s44Var.layout(0, measuredHeight, s44Var.getMeasuredWidth(), this.d2.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.P0 ? 0 : pl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        n26 n26Var = this.Q0;
        int ceil = (int) Math.ceil((i5 - n26Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + ep9.v(8.0f, (((i6 - currentActionBarHeight) - pl.M(48.0f)) - n26Var.getMeasuredHeight()) / 2, i7);
        n26Var.layout(ceil, additionalTop, n26Var.getMeasuredWidth() + ceil, n26Var.getMeasuredHeight() + additionalTop);
        tb tbVar = this.R0;
        tbVar.layout(ceil, additionalTop, tbVar.getMeasuredWidth() + ceil, tbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = n26Var.getMeasuredWidth();
        o26 o26Var = this.T0;
        int measuredWidth2 = ((measuredWidth - o26Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((n26Var.getMeasuredHeight() - o26Var.getMeasuredHeight()) / 2) + additionalTop;
        o26Var.layout(measuredWidth2, measuredHeight2, o26Var.getMeasuredWidth() + measuredWidth2, o26Var.getMeasuredHeight() + measuredHeight2);
        ftb ftbVar = this.U0;
        if (ftbVar != null) {
            ftbVar.layout(measuredWidth2, measuredHeight2, o26Var.getMeasuredWidth() + measuredWidth2, o26Var.getMeasuredHeight() + measuredHeight2);
        }
        b6 b6Var = this.S0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        bd1 bd1Var;
        this.J0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((pl.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - pl.M(48.0f);
        Bitmap bitmap = this.x0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - pl.M(48.0f);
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
        this.Q0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        this.R0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        float f4 = f2 / this.L0.a;
        this.K0 = f4;
        o26 o26Var = this.T0;
        o26Var.setScaleX(f4);
        o26Var.setScaleY(this.K0);
        o26Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.L0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.L0.b, TLObject.FLAG_30));
        ftb ftbVar = this.U0;
        if (ftbVar != null) {
            ftbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.L0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.L0.b, TLObject.FLAG_30));
            this.U0.setScaleX(this.K0);
            this.U0.setScaleY(this.K0);
        }
        H0();
        this.S0.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30));
        measureChild(this.W0, i, i2);
        measureChild(this.f1, i, i2);
        gd1 gd1Var = this.T1;
        if (gd1Var != null && (bd1Var = gd1Var.e) != null) {
            bd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.Y0, i, i2);
        measureChild(this.X0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.h2), TLObject.FLAG_30));
        FrameLayout frameLayout = this.V0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), pl.M(12.0f) + pl.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.J0 = false;
        if (pl.M(20.0f) >= 0 && !this.e2 && !this.g2) {
            this.J0 = true;
            l0();
            this.J0 = false;
        }
        if (pl.M(20.0f) < 0) {
            l0();
        }
        s44 s44Var = this.d2;
        if (s44Var != null) {
            measureChild(s44Var, i, i2);
        }
    }

    @Override // i64
    public final boolean p() {
        return !this.N0;
    }

    public final void p0() {
        k64 k64Var;
        k64 k64Var2 = this.M0;
        if (k64Var2 != null) {
            PointF F0 = F0(k64Var2);
            k64 k64Var3 = this.M0;
            boolean z = k64Var3 instanceof q9b;
            o26 o26Var = this.T0;
            if (z) {
                q9b q9bVar = new q9b(getContext(), (q9b) this.M0, F0);
                q9bVar.setDelegate(this);
                o26Var.addView(q9bVar);
                k64Var = q9bVar;
            } else if (k64Var3 instanceof qrb) {
                qrb qrbVar = new qrb(getContext(), (qrb) this.M0, F0);
                qrbVar.setDelegate(this);
                qrbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                o26Var.addView(qrbVar, sye.c(-2.0f, -2));
                k64Var = qrbVar;
            } else {
                k64Var = null;
            }
            t0(k64Var);
            v0(k64Var, true);
        }
        m8 m8Var = this.L1;
        if (m8Var == null || !m8Var.isShowing()) {
            return;
        }
        this.L1.d(true);
    }

    public final void q0(boolean z) {
        if (this.a1 == 0) {
            this.f1.setLayerType(z ? 2 : 0, null);
            this.W0.setLayerType(z ? 2 : 0, null);
            this.V0.setLayerType(z ? 2 : 0, null);
        }
    }

    public final boolean r0() {
        if (this.F1) {
            A0(false);
            return true;
        }
        if (this.e2) {
            k0(true);
            return true;
        }
        if (!this.N0) {
            return false;
        }
        v0(null, true);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.J0) {
            return;
        }
        super.requestLayout();
    }

    @Override // n08
    public final void s(u11 u11Var) {
        boolean z = u11Var instanceof o11;
        f28 f28Var = this.f1;
        if (z || (u11Var instanceof q11)) {
            f28Var.b(0.4f, 1.75f);
        } else {
            f28Var.b(0.05f, 1.0f);
        }
        f28Var.setDrawCenter(!(u11Var instanceof t11));
        n26 n26Var = this.Q0;
        if (n26Var.getCurrentBrush() instanceof t11) {
            this.e1 = true;
        }
        n26Var.setBrush(u11Var);
        emb embVar = this.E1;
        int i = embVar.a;
        embVar.a = ac8.e(this.J1).c();
        embVar.c = this.g1.get();
        w0(embVar, Integer.valueOf(i));
        this.R0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurredBackgroundDrawableForTools(hm0 hm0Var) {
        hm0Var.r(pl.M(4.0f));
        this.a2 = hm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.Q1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.a1 == 0) {
            this.f1.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.O1 = runnable;
    }

    @Override // j08
    public final void t() {
        o16 o16Var;
        if (!this.f2 && !this.e2) {
            h0(true);
            return;
        }
        boolean z = this.e2;
        if (z && (o16Var = ((kh8) this).n2.L1) != null) {
            o16Var.e = true;
        }
        B0(!z ? 1 : 0);
        if (z) {
            k64 k64Var = this.M0;
            if (k64Var instanceof qrb) {
                pl.G3(((qrb) k64Var).getEditText());
            }
        }
    }

    public final void t0(k64 k64Var) {
        if (k64Var == null) {
            return;
        }
        this.z0.b(k64Var.getUUID(), new f26(this, k64Var, (byte) 0));
    }

    @Override // i64
    public final void u(float f, float f2, float[] fArr) {
        Point point = pl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.T0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) op8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(k64 k64Var) {
        k64 k64Var2 = this.M0;
        if (k64Var == k64Var2 && k64Var2 != null) {
            k64Var2.l(k64Var2.o0, false);
            this.M0 = null;
            if (k64Var instanceof qrb) {
                ValueAnimator valueAnimator = this.d1;
                if (valueAnimator != null && this.b1 != 0) {
                    valueAnimator.cancel();
                }
                G0(0);
            }
        }
        this.T0.removeView(k64Var);
        if (k64Var != null) {
            UUID uuid = k64Var.getUUID();
            bfc bfcVar = this.z0;
            bfcVar.b.remove(uuid);
            bfcVar.c.remove(uuid);
            pl.e3(new byb(bfcVar, (byte) 13));
        }
        f28 f28Var = this.f1;
        oz3 oz3Var = this.g1;
        f28Var.setValueOverride(oz3Var);
        f28Var.setShowPreview(true);
        float f = oz3Var.get();
        emb embVar = this.E1;
        embVar.c = f;
        w0(embVar, null);
    }

    @Override // psa, ptb
    public final void updateColors() {
        this.I1.setColor(-15132391);
    }

    @Override // i64
    public final int[] v(k64 k64Var) {
        return j0(k64Var);
    }

    public final boolean v0(k64 k64Var, boolean z) {
        u26 u26Var;
        boolean z2;
        int i;
        boolean z3 = k64Var instanceof qrb;
        byte b = 2;
        byte b2 = 0;
        if (z3 && ((i = this.b1) != -1 ? i != 2 : this.a1 != 2)) {
            ValueAnimator valueAnimator = this.d1;
            if (valueAnimator != null && i != 2) {
                valueAnimator.cancel();
            }
            if (this.F1) {
                A0(false);
            }
            G0(2);
        }
        if (z3 && z) {
            qrb qrbVar = (qrb) k64Var;
            int gravity = qrbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            l08 l08Var = this.o1;
            l08Var.setAlignment(i2);
            l08Var.setTypeface(qrbVar.getTypeface().a);
            l08Var.e(qrbVar.getType(), true);
            this.X0.invalidate();
        }
        k64 k64Var2 = this.M0;
        if (k64Var2 == null) {
            u26Var = this;
            z2 = false;
        } else {
            if (k64Var2 == k64Var) {
                boolean z4 = this.N0;
                if (!z4 && (k64Var2 instanceof ld1) && !k64Var.f0) {
                    i0();
                    return true;
                }
                if (!z4) {
                    int[] j0 = j0(k64Var2);
                    C0(new f26(this, k64Var2, b), this, 51, j0[0], j0[1] - pl.M(32.0f));
                    return true;
                }
                if (k64Var2 instanceof qrb) {
                    pl.G3(((qrb) k64Var2).getFocusedView());
                    k0(false);
                }
                return true;
            }
            u26Var = this;
            k64Var2.l(k64Var2.o0, false);
            k64 k64Var3 = u26Var.M0;
            if (k64Var3 instanceof qrb) {
                ((qrb) k64Var3).r();
                if (!z3) {
                    u26Var.N0 = false;
                    pl.v1(((qrb) u26Var.M0).getFocusedView());
                    u26Var.k0(false);
                }
            }
            z2 = true;
        }
        k64 k64Var4 = u26Var.M0;
        u26Var.M0 = k64Var;
        if ((k64Var4 instanceof qrb) && TextUtils.isEmpty(((qrb) k64Var4).getText()) && !(k64Var4 instanceof ld1)) {
            u26Var.u0(k64Var4);
        }
        k64 k64Var5 = u26Var.M0;
        oz3 oz3Var = u26Var.g1;
        emb embVar = u26Var.E1;
        f28 f28Var = u26Var.f1;
        if (k64Var5 == null) {
            ValueAnimator valueAnimator2 = u26Var.d1;
            if (valueAnimator2 != null && u26Var.b1 != 0) {
                valueAnimator2.cancel();
            }
            if (u26Var.F1) {
                u26Var.A0(false);
            }
            u26Var.G0(0);
            f28Var.setValueOverride(oz3Var);
            f28Var.setShowPreview(true);
            embVar.c = oz3Var.get();
            u26Var.w0(embVar, null);
            return z2;
        }
        b6 b6Var = u26Var.S0;
        k64Var5.o0 = b6Var;
        k64Var5.l(b6Var, true);
        u26Var.T0.bringChildToFront(u26Var.M0);
        k64 k64Var6 = u26Var.M0;
        if (!(k64Var6 instanceof qrb)) {
            f28Var.setValueOverride(oz3Var);
            f28Var.setShowPreview(true);
            embVar.c = oz3Var.get();
            u26Var.w0(embVar, null);
            return true;
        }
        qrb qrbVar2 = (qrb) k64Var6;
        qrbVar2.B0 = false;
        qrbVar2.getSwatch().c = embVar.c;
        u26Var.w0(qrbVar2.getSwatch(), null);
        float f = (int) (u26Var.L0.a / 9.0f);
        u26Var.setTextWeightRange(qrbVar2);
        f28Var.setValueOverride(new h26(qrbVar2, f, b2));
        f28Var.setShowPreview(false);
        return true;
    }

    @Override // n08
    public final ac8 w() {
        return ac8.e(this.J1);
    }

    public final void w0(emb embVar, Integer num) {
        byte b = 1;
        emb embVar2 = this.E1;
        if (embVar2 != embVar) {
            embVar2.a = embVar.a;
            embVar2.b = embVar.b;
            embVar2.c = embVar.c;
            int i = this.J1;
            ac8.e(i).h(embVar.a, true);
            ac8.e(i).j(embVar.c);
        }
        int i2 = embVar.a;
        n26 n26Var = this.Q0;
        n26Var.setColor(i2);
        n26Var.setBrushSize(embVar.c);
        int i3 = embVar2.a;
        if (num == null || num.intValue() == i3) {
            q26 q26Var = this.W0;
            if (q26Var != null) {
                q26Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new i54(this, num, i3, b));
            duration.start();
        }
        k64 k64Var = this.M0;
        if (!(k64Var instanceof qrb) || this.S1) {
            return;
        }
        ((qrb) k64Var).setSwatch(new emb(embVar.b, embVar.c, embVar.a));
    }

    public final void x0(float f) {
        this.w0 = f;
        this.V0.setTranslationY(-f);
        this.W0.setTranslationY(f);
    }

    @Override // n08
    public final void z() {
        C0(new y16(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(float f, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        this.C0 = f;
        this.H0 = f4;
        this.I0 = f5;
        this.D0 = f2;
        this.E0 = f3;
        this.F0 = f2;
        float f11 = f3 + 0.0f;
        this.G0 = f11;
        int i = 0;
        while (i < 4) {
            View view = i == 0 ? this.T0 : i == 1 ? this.S0 : i == 2 ? this.Q0 : this.R0;
            es6 es6Var = this.B0;
            if (es6Var != null) {
                float f12 = es6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = es6Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (es6Var.e * r12)), f5 / ((int) (es6Var.f * r13)));
                f7 = f12 * max;
                float B = zzb.B(es6Var.a, measuredWidth, f, max);
                float f13 = es6Var.c;
                f8 = (B * f13) + f2;
                f6 = 1.0f;
                f9 = (es6Var.b * measuredHeight * f * max * f13) + f11;
                f10 = es6Var.d + i2;
            } else {
                f6 = 1.0f;
                f7 = i == 0 ? this.K0 * 1.0f : 1.0f;
                f8 = f2;
                f9 = f11;
                f10 = 0.0f;
            }
            float f14 = ((-this.h2) / 2.0f) + f9;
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
        H0();
        invalidate();
    }

    @Override // i64
    public final void B(boolean z) {
    }

    @Override // i64
    public final void C() {
    }

    @Override // i64
    public final void d(boolean z) {
    }

    @Override // i64
    public final void e(boolean z) {
    }

    @Override // i64
    public final void f() {
    }

    @Override // i64
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // i64
    public final void j(boolean z) {
    }

    @Override // i64
    public final void x() {
    }
}
