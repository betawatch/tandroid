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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class t26 extends qsa implements n08, h64, j08, osa, as7 {
    public final vq3 A0;
    public final o26 A1;
    public final ds6 B0;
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
    public final u16 K1;
    public gsa L0;
    public m8 L1;
    public j64 M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M1;
    public boolean N0;
    public Rect N1;
    public int O0;
    public Runnable O1;
    public final boolean P0;
    public final ac8 P1;
    public final m26 Q0;
    public boolean Q1;
    public final tb R0;
    public float R1;
    public final b6 S0;
    public boolean S1;
    public final n26 T0;
    public final fd1 T1;
    public ftb U0;
    public h26 U1;
    public final FrameLayout V0;
    public final zo3 V1;
    public final p26 W0;
    public boolean W1;
    public final gd X0;
    public final tm X1;
    public final FrameLayout Y0;
    public final Paint Y1;
    public f7 Z0;
    public final Paint Z1;
    public int a1;
    public gm0 a2;
    public int b1;
    public final float[] b2;
    public float c1;
    public final int[] c2;
    public ValueAnimator d1;
    public r44 d2;
    public boolean e1;
    public boolean e2;
    public final f28 f1;
    public boolean f2;
    public final nz3 g1;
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
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, j26, q9b] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r31v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, j08, n08, osa, psa, t26] */
    /* JADX WARN: Type inference failed for: r5v4, types: [u16] */
    public t26(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ds6 ds6Var, ze8 ze8Var, final stb stbVar) {
        super(context, activity);
        int i3;
        int i4;
        px3[] px3VarArr;
        kd1 kd1Var;
        ArrayList arrayList2 = arrayList;
        boolean z = false;
        this.a1 = 0;
        this.b1 = -1;
        final kh8 kh8Var = (kh8) this;
        this.g1 = new nz3((Object) kh8Var, (byte) 14);
        byte b = 1;
        this.v1 = new Paint(1);
        this.w1 = new Paint(1);
        this.B1 = new Paint(1);
        this.C1 = new Paint(1);
        this.D1 = new Paint(1);
        emb embVar = new emb(1.0f, 0.016773745f, -1);
        this.E1 = embVar;
        this.I1 = new Paint(1);
        zo3 zo3Var = new zo3((Object) kh8Var, (byte) 12);
        this.V1 = zo3Var;
        this.W1 = false;
        this.X1 = new tm(350L, (View) this, j63.h);
        this.Y1 = new Paint(1);
        Paint paint = new Paint(1);
        this.Z1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b2 = new float[2];
        this.c2 = new int[2];
        new fw3(kh8Var, (byte) 20);
        setDelegate(this);
        this.J1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        fd1 fd1Var = (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && qp3.h()) ? new fd1(captionsVideoFile, zo3Var) : null;
        this.T1 = fd1Var;
        if (fd1Var != null) {
            fd1Var.d = new rc5(kh8Var, (byte) 24);
        }
        this.K1 = new stb() { // from class: u16
            @Override // stb
            public final boolean b() {
                return xtb.I.o();
            }

            @Override // stb
            public final void c(float f, float f2, int i5, int i6) {
                xtb.q(f, f2, i5, i6);
            }

            @Override // stb
            public final ColorFilter d() {
                return xtb.v3;
            }

            @Override // stb
            public final Paint e(String str) {
                return xtb.T0(str);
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
                if (i5 == xtb.G8) {
                    return -14145495;
                }
                if (i5 == xtb.E8) {
                    return -1;
                }
                if (i5 == xtb.h5) {
                    return -14737633;
                }
                if (i5 == xtb.j5) {
                    return -592138;
                }
                if (i5 == xtb.r5) {
                    return -8553091;
                }
                if (i5 == xtb.zf) {
                    return -16777216;
                }
                if (i5 == xtb.Cf) {
                    return -1610612736;
                }
                if (i5 == xtb.Ff || i5 == xtb.Jf || i5 == xtb.Ef) {
                    return -9539985;
                }
                if (i5 == xtb.G6) {
                    return -1;
                }
                int i6 = xtb.Di;
                if (i5 == i6) {
                    return -11754001;
                }
                if (i5 == xtb.i6) {
                    return 536870911;
                }
                if (i5 == xtb.wi || i5 == xtb.vi || i5 == xtb.xi) {
                    return -1;
                }
                if (i5 == xtb.yi) {
                    return 352321535;
                }
                if (i5 == xtb.Bf || i5 == i6) {
                    return -7895161;
                }
                if (i5 == xtb.Af) {
                    return 780633991;
                }
                if (i5 == xtb.a7) {
                    return -15921907;
                }
                if (i5 == xtb.m7) {
                    return -12500671;
                }
                if (i5 == xtb.l7) {
                    return -13133079;
                }
                if (i5 == xtb.n7) {
                    return -1;
                }
                if (i5 == xtb.d6) {
                    return -15198183;
                }
                if (i5 == xtb.d7) {
                    return -16777216;
                }
                stb stbVar2 = stb.this;
                return stbVar2 != null ? stbVar2.i(i5) : xtb.w0(null, i5, false);
            }

            @Override // stb
            public final int k(int i5) {
                return i(i5);
            }

            @Override // stb
            public final void j(int i5, int i6) {
            }
        };
        this.B0 = ds6Var;
        this.P0 = context instanceof BubbleActivity;
        ac8 e = ac8.e(i);
        this.P1 = e;
        e.i(0, true);
        embVar.a = e.c();
        embVar.c = e.i;
        vq3 vq3Var = new vq3("Paint", true);
        this.A0 = vq3Var;
        this.x0 = bitmap;
        this.y0 = bitmap2;
        this.i1 = i2;
        bfc bfcVar = new bfc();
        this.z0 = bfcVar;
        byte b2 = 2;
        bfcVar.a = new o35((Object) kh8Var, (byte) 16);
        m26 m26Var = new m26(kh8Var, context, new m28(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.Q0 = m26Var;
        m26Var.setDelegate(new tp4(kh8Var, ze8Var, z, (byte) 6));
        m26Var.setUndoStore(bfcVar);
        m26Var.setQueue(vq3Var);
        m26Var.setVisibility(4);
        addView(m26Var, tye.e(-1, -1, 51));
        tb tbVar = new tb((byte) 19, context, kh8Var);
        this.R0 = tbVar;
        tbVar.setVisibility(4);
        addView(tbVar, tye.e(-1, -1, 51));
        byte b3 = 11;
        n26 n26Var = new n26(kh8Var, context, new co4(kh8Var, b3));
        this.T0 = n26Var;
        addView(n26Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            kd1 kd1Var2 = null;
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
                    kd1Var = g0;
                } else if (b4 == b3) {
                    int i6 = i5;
                    if (kd1Var2 != null) {
                        kd1Var2.u(nkcVar.V, nkcVar.W, nkcVar.j, nkcVar.X);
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
                        kd1 e0 = e0();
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
                        kd1Var2 = e0;
                        kd1Var = e0;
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
                            om omVar = new om(mkcVar.document_id, h0.getFontMetricsInt());
                            int i10 = mkcVar.offset;
                            spannableString.setSpan(omVar, i10, mkcVar.length + i10, 33);
                            size = size;
                            i7 = i9;
                        }
                        i3 = i7;
                        i4 = size;
                        CharSequence m = sx3.m(spannableString, h0.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (px3VarArr = (px3[]) ((Spanned) m).getSpans(0, m.length(), px3.class)) != null) {
                            for (px3 px3Var : px3VarArr) {
                                px3Var.b = 0.85f;
                            }
                        }
                        h0.setText(m);
                        y0(h0, nkcVar.p);
                        emb swatch2 = h0.getSwatch();
                        swatch2.a = nkcVar.l;
                        h0.setSwatch(swatch2);
                        kd1Var = h0;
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
                            kd1Var = f0;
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
                kd1Var.setX((nkcVar.c * this.L0.a) - (((1.0f - nkcVar.v) * nkcVar.q) / 2.0f));
                kd1Var.setY((nkcVar.d * this.L0.b) - (((1.0f - nkcVar.v) * nkcVar.r) / 2.0f));
                kd1Var.setPosition(new PointF((nkcVar.q / 2.0f) + kd1Var.getX(), (nkcVar.r / 2.0f) + kd1Var.getY()));
                kd1Var.setScale(nkcVar.v);
                kd1Var.setRotation((float) (((-nkcVar.e) / 3.141592653589793d) * 180.0d));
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
        frameLayout.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, tye.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.q1 = imageView;
        imageView.setImageResource(R.drawable.photo_undo2);
        imageView.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
        imageView.setBackground(xtb.f0(1090519039, 1, -1));
        final byte b6 = 0;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: v16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b7 = b6;
                kh8 kh8Var2 = kh8Var;
                switch (b7) {
                    case 0:
                        m26 m26Var2 = kh8Var2.Q0;
                        if (m26Var2 != null && (m26Var2.getCurrentBrush() instanceof s11)) {
                            m26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((t11) t11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        m26 m26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (m26Var3 != null && (m26Var3.getCurrentBrush() instanceof s11)) {
                                m26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((t11) t11.a.get(0));
                            }
                            m26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            ol.d3(new dyb(bfcVar2, (byte) 12));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        j64 j64Var = kh8Var2.M0;
                        if (j64Var instanceof qrb) {
                            ol.u1(((qrb) j64Var).getFocusedView());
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
        frameLayout.addView(imageView, tye.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r1 = linearLayout;
        linearLayout.setOrientation(0);
        byte b7 = 7;
        linearLayout.setBackground(xtb.f0(822083583, 7, -1));
        linearLayout.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(pf6.M0(2131746981, null));
        linearLayout.addView(jg4.k(context, R.drawable.photo_zoomout), tye.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, tye.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new v10((byte) 8));
        frameLayout.addView(linearLayout, tye.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.s1 = textView2;
        textView2.setBackground(xtb.f0(822083583, 7, -1));
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        textView2.setText(pf6.M0(2131746993, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        final byte b8 = 1;
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: v16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b8;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        m26 m26Var2 = kh8Var2.Q0;
                        if (m26Var2 != null && (m26Var2.getCurrentBrush() instanceof s11)) {
                            m26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((t11) t11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        m26 m26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (m26Var3 != null && (m26Var3.getCurrentBrush() instanceof s11)) {
                                m26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((t11) t11.a.get(0));
                            }
                            m26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            ol.d3(new dyb(bfcVar2, (byte) 12));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        j64 j64Var = kh8Var2.M0;
                        if (j64Var instanceof qrb) {
                            ol.u1(((qrb) j64Var).getFocusedView());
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
        TextView l = op8.l(frameLayout, textView2, tye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.t1 = l;
        l.setBackground(xtb.f0(822083583, 7, -1));
        l.setText(pf6.M0(2131752058, null));
        l.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setTextSize(1, 16.0f);
        final byte b9 = 2;
        l.setOnClickListener(new View.OnClickListener() { // from class: v16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b9;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        m26 m26Var2 = kh8Var2.Q0;
                        if (m26Var2 != null && (m26Var2.getCurrentBrush() instanceof s11)) {
                            m26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((t11) t11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        m26 m26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (m26Var3 != null && (m26Var3.getCurrentBrush() instanceof s11)) {
                                m26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((t11) t11.a.get(0));
                            }
                            m26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            ol.d3(new dyb(bfcVar2, (byte) 12));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        j64 j64Var = kh8Var2.M0;
                        if (j64Var instanceof qrb) {
                            ol.u1(((qrb) j64Var).getFocusedView());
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
        TextView l2 = op8.l(frameLayout, l, tye.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.u1 = l2;
        l2.setBackground(xtb.f0(822083583, 7, -1));
        l2.setText(pf6.M0(2131751311, null));
        l2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(ol.o());
        l2.setTextSize(1, 16.0f);
        final byte b10 = 3;
        l2.setOnClickListener(new View.OnClickListener() { // from class: v16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b72 = b10;
                kh8 kh8Var2 = kh8Var;
                switch (b72) {
                    case 0:
                        m26 m26Var2 = kh8Var2.Q0;
                        if (m26Var2 != null && (m26Var2.getCurrentBrush() instanceof s11)) {
                            m26Var2.b();
                            kh8Var2.n1.setSelectedIndex(1);
                            kh8Var2.s((t11) t11.a.get(0));
                            break;
                        } else {
                            kh8Var2.z0.c();
                            break;
                        }
                        break;
                    case 1:
                        m26 m26Var3 = kh8Var2.Q0;
                        bfc bfcVar2 = kh8Var2.z0;
                        if (bfcVar2.a()) {
                            if (m26Var3 != null && (m26Var3.getCurrentBrush() instanceof s11)) {
                                m26Var3.b();
                                kh8Var2.n1.setSelectedIndex(1);
                                kh8Var2.s((t11) t11.a.get(0));
                            }
                            m26Var3.a();
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            ol.d3(new dyb(bfcVar2, (byte) 12));
                            kh8Var2.T0.removeAllViews();
                            break;
                        }
                        break;
                    case 2:
                        j64 j64Var = kh8Var2.M0;
                        if (j64Var instanceof qrb) {
                            ol.u1(((qrb) j64Var).getFocusedView());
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
        frameLayout.addView(l2, tye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        p26 p26Var = new p26(kh8Var, context);
        this.W0 = p26Var;
        p26Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), 0);
        p26Var.setBackground(new GradientDrawable(orientation, new int[]{0, TLObject.FLAG_31}));
        addView(p26Var, tye.e(-1, es7.o1, 80));
        o08 o08Var = new o08(context, bitmap2 != null);
        this.n1 = o08Var;
        o08Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        o08Var.setDelegate(this);
        o08Var.setSelectedIndex(1);
        p26Var.addView(o08Var, tye.c(48.0f, -1));
        l08 l08Var = new l08(context);
        this.o1 = l08Var;
        l08Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        l08Var.setVisibility(8);
        l08Var.setDelegate(this);
        l08Var.setAlignment(ac8.e(i).g);
        p26Var.addView(l08Var, tye.c(48.0f, -1));
        gd gdVar = new gd(kh8Var, context);
        this.X0 = gdVar;
        addView(gdVar, tye.c(-1.0f, -1));
        w08 w08Var = new w08(context);
        this.p1 = w08Var;
        w08Var.setVisibility(8);
        w08Var.setOnItemClickListener(new vj4(kh8Var, b7));
        l08Var.setTypefaceListView(w08Var);
        gdVar.addView(w08Var, tye.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.v1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.v1.setColor(1728053247);
        this.v1.setStrokeWidth(Math.max(2, ol.M(1.0f)));
        this.w1.setColor(xtb.v0(xtb.G8, this.K1));
        o26 o26Var = new o26(kh8Var, context);
        this.A1 = o26Var;
        o26Var.setVisibility(8);
        o26Var.setColorPalette(ac8.e(i));
        o26Var.setColorListener(new w16(kh8Var, (byte) 0));
        p26Var.addView(o26Var, tye.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        b08 b08Var = new b08(context);
        this.u0 = b08Var;
        b08Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        b08Var.setBackground(xtb.f0(1090519039, 1, -1));
        p26Var.addView(b08Var, tye.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        g08 g08Var = new g08(context);
        this.v0 = g08Var;
        g08Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        g08Var.setBackground(xtb.f0(1090519039, 1, -1));
        g08Var.setOnClickListener(new uz4(kh8Var, context, bitmap2, (byte) 5));
        p26Var.addView(g08Var, tye.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        f28 f28Var = new f28(context);
        this.f1 = f28Var;
        f28Var.setColorSwatch(this.E1);
        f28Var.setRenderView(this.Q0);
        f28Var.setValueOverride(this.g1);
        this.E1.c = this.g1.get();
        f28Var.setOnUpdate(new en3((Object) kh8Var, i, (byte) 18));
        addView(f28Var, tye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Y0 = frameLayout2;
        addView(frameLayout2, tye.c(-1.0f, -1));
        this.D1.setStyle(style);
        this.D1.setStrokeWidth(ol.M(2.0f));
        w0(this.E1, null);
        s((t11) t11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = ol.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), ol.M(100.0f), (int) (point.y * 0.65d))));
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
        duration.addUpdateListener(new on(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.O0 = i;
        j64 j64Var = this.M0;
        if (j64Var instanceof qrb) {
            ((qrb) j64Var).setType(i);
        }
        ac8 e = ac8.e(this.J1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.o1.setOutlineType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextWeightRange(j64 j64Var) {
        boolean z = j64Var instanceof kd1;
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
        this.W0.addView(this.Z0, tye.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.k1 = textView;
        textView.setText(pf6.M0(2131746991, null).toUpperCase());
        TextView textView2 = this.k1;
        int i = xtb.i6;
        u16 u16Var = this.K1;
        vub.R(textView2, xtb.f0(xtb.v0(i, u16Var), 7, -1), null, vub.M(i), u16Var);
        this.k1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.k1.setTextColor(-1);
        this.k1.setTextSize(1, 14.0f);
        this.k1.setGravity(1);
        this.k1.setTypeface(ol.o());
        this.k1.setSingleLine();
        this.k1.setOnClickListener(new t16(this, (byte) 0));
        this.Z0.addView(this.k1, tye.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(pf6.M0(2131746990, null).toUpperCase());
        vub.R(this.l1, xtb.f0(xtb.v0(i, u16Var), 7, -1), null, vub.M(i), u16Var);
        this.l1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.l1.setOnClickListener(new t16(this, (byte) 1));
        this.l1.setTextColor(-1);
        this.l1.setTextSize(1, 14.0f);
        this.l1.setGravity(1);
        this.l1.setTypeface(ol.o());
        this.l1.setAlpha(0.6f);
        this.l1.setSingleLine();
        this.Z0.addView(this.l1, tye.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.m1 = textView4;
        textView4.setText(pf6.M0(2131746989, null).toUpperCase());
        vub.R(this.m1, xtb.f0(xtb.v0(i, u16Var), 7, -1), null, vub.M(i), u16Var);
        this.m1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.m1.setTextColor(-1);
        this.m1.setTextSize(1, 14.0f);
        this.m1.setGravity(1);
        this.m1.setTypeface(ol.o());
        this.m1.setAlpha(0.6f);
        this.m1.setSingleLine();
        this.m1.setOnClickListener(new t16(this, (byte) 4));
        this.Z0.addView(this.m1, tye.l(1.0f, 0, -2));
    }

    public static void y0(qrb qrbVar, int i) {
        qrbVar.setAlign(i);
        int i2 = 2;
        qrbVar.getEditText().setGravity(i != 1 ? i != 2 ? 19 : 21 : 17);
        if (i != 1) {
            boolean z = pf6.a0;
            if (i == 2 ? !z : z) {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        qrbVar.getEditText().setTextAlignment(i2);
    }

    @Override // h64
    public final void A(j64 j64Var) {
        int[] j0 = j0(j64Var);
        C0(new e26(this, j64Var, (byte) 2), this, 51, j0[0], j0[1] - ol.M(32.0f));
    }

    public final void A0(final boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            nva nvaVar = this.G1;
            if (nvaVar != null) {
                nvaVar.d();
            }
            nva nvaVar2 = new nva(new pn4(z ? 0.0f : 1000.0f));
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
            this.G1.b(new su3() { // from class: d26
                @Override // su3
                public final void a(nva nvaVar3, float f, float f2) {
                    t26 t26Var = t26.this;
                    p26 p26Var = t26Var.W0;
                    float f3 = f / 1000.0f;
                    t26Var.H1 = f3;
                    float f4 = ((1.0f - f3) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(t26Var.H1, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(t26Var.H1, 0.25f) / 0.25f));
                    o26 o26Var = t26Var.A1;
                    float f5 = t26Var.H1;
                    boolean z2 = z;
                    o26Var.I1(z2, f5);
                    t26Var.v0.setProgress(t26Var.H1);
                    t26Var.u0.setProgress(t26Var.H1);
                    t26Var.Z0.setTranslationY(ol.M(32.0f) * t26Var.H1);
                    if (zArr[0]) {
                        float f6 = t26Var.H1;
                        if (!z2) {
                            f6 = 1.0f - f6;
                        }
                        p26Var.setTranslationY(translationY - ((ol.M(40.0f) * f6) * (z2 ? 1 : -1)));
                    }
                    p26Var.invalidate();
                    if (viewGroup == t26Var.o1) {
                        t26Var.X0.invalidate();
                    }
                }
            });
            this.G1.a(new b26(this, z, b));
            this.G1.h();
            if (z) {
                o26 o26Var = this.A1;
                o26Var.setVisibility(0);
                o26Var.setSelectedColorIndex(ac8.e(this.J1).d());
            }
        }
    }

    public final void B0(int i) {
        l08 l08Var = this.o1;
        byte b = 0;
        byte b2 = 1;
        if (i != 1) {
            j02 emojiButton = l08Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(h02.e, true);
            }
            r44 r44Var = this.d2;
            if (r44Var != null) {
                this.e2 = false;
                if (ol.D || ol.E) {
                    r44Var.setVisibility(8);
                }
            }
            if (i == 0) {
                this.h2 = 0;
            }
            n16 n16Var = ((kh8) this).n2.L1;
            if (n16Var != null) {
                n16Var.a();
            }
            requestLayout();
            getHeight();
            return;
        }
        r44 r44Var2 = this.d2;
        boolean z = r44Var2 != null && r44Var2.getVisibility() == 0;
        r44 r44Var3 = this.d2;
        if (r44Var3 != null && r44Var3.d1 != ygc.t0) {
            removeView(r44Var3);
            r44Var3 = null;
            this.d2 = null;
        }
        if (r44Var3 == null) {
            r44 r44Var4 = new r44(null, true, false, false, getContext(), false, null, null, true, this.K1, false, false);
            this.d2 = r44Var4;
            r44Var4.V0 = true;
            r44Var4.setVisibility(8);
            if (ol.P1()) {
                this.d2.setForseMultiwindowLayout(true);
            }
            this.d2.setDelegate(new l26(this));
            addView(this.d2);
        }
        this.d2.setVisibility(0);
        this.e2 = true;
        r44 r44Var5 = this.d2;
        if (this.i2 <= 0) {
            if (ol.P1()) {
                this.i2 = ol.M(150.0f);
            } else {
                this.i2 = zg7.d1().getInt("kbd_height", ol.M(200.0f));
            }
        }
        int i2 = this.j2;
        if (i2 <= 0) {
            if (ol.P1()) {
                i2 = ol.M(150.0f);
                this.j2 = i2;
            } else {
                i2 = zg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                this.j2 = i2;
            }
        }
        Point point = ol.q;
        if (point.x <= point.y) {
            i2 = this.i2;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r44Var5.getLayoutParams();
        layoutParams.height = i2;
        r44Var5.setLayoutParams(layoutParams);
        if (!ol.E && !ol.P1()) {
            j64 j64Var = this.M0;
            if (j64Var instanceof qrb) {
                ol.u1(((qrb) j64Var).getEditText());
            }
        }
        this.h2 = i2;
        requestLayout();
        n16 n16Var2 = ((kh8) this).n2.L1;
        if (n16Var2 != null) {
            n16Var2.a();
        }
        j02 emojiButton2 = l08Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(h02.d, true);
        }
        getHeight();
        if (z || this.f2) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, 0.0f);
        ofFloat.addUpdateListener(new y16(this, b2));
        ofFloat.addListener(new k26(this, b));
        ofFloat.start();
    }

    public final void C0(Runnable runnable, t26 t26Var, int i, int i2, int i3) {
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
            this.M1.setDispatchKeyEventListener(new a26(this));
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
        this.M1.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
        this.L1.setFocusable(true);
        this.L1.showAtLocation(t26Var, i, i2 - (this.M1.getMeasuredWidth() / 2), i3 - this.M1.getMeasuredHeight());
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
            nva nvaVar2 = new nva(new pn4(z ? 0.0f : 1000.0f));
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
            this.z1.b(new f20(this, (byte) 5));
            this.z1.a(new b26(this, z, b));
            this.z1.h();
        }
    }

    public final void E0() {
        fd1 fd1Var = this.T1;
        if (fd1Var != null) {
            fd1Var.b.c();
            gd1 gd1Var = fd1Var.c;
            if (gd1Var != null) {
                gd1Var.e();
                fd1Var.c = null;
            }
        }
        this.Q0.h();
        this.T0.setVisibility(8);
        this.S0.setVisibility(8);
        this.A0.postRunnable(new go3((byte) 20));
    }

    public final PointF F0(j64 j64Var) {
        ds6 ds6Var = this.B0;
        float f = ds6Var != null ? 200.0f / ds6Var.c : 200.0f;
        if (j64Var != null) {
            PointF position = j64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = ds6Var != null ? 100.0f / ds6Var.c : 100.0f;
        PointF d0 = d0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                n26 n26Var = this.T0;
                if (i >= n26Var.getChildCount()) {
                    break;
                }
                View childAt = n26Var.getChildAt(i);
                if (childAt instanceof j64) {
                    PointF position2 = ((j64) childAt).getPosition();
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
        duration.setInterpolator(j63.f);
        this.d1.addUpdateListener(new uk(this, viewGroup3, viewGroup4, b));
        this.d1.addListener(new fr1(this, viewGroup3, viewGroup4, i, (byte) 3));
        this.d1.start();
    }

    public final void H0() {
        int i = 0;
        while (true) {
            n26 n26Var = this.T0;
            if (i >= n26Var.getChildCount()) {
                return;
            }
            View childAt = n26Var.getChildAt(i);
            if (childAt != this.M0) {
                if (childAt instanceof j64) {
                    j64 j64Var = (j64) childAt;
                    if (!j64Var.n0 && j64Var.l0 <= 0.0f) {
                    }
                }
                i++;
            }
            ((j64) childAt).m();
            i++;
        }
    }

    @Override // osa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i > ol.M(50.0f) && this.f2 && !ol.E && !ol.P1()) {
            if (z) {
                this.j2 = i;
                zg7.d1().edit().putInt("kbd_height_land3", this.j2).commit();
            } else {
                this.i2 = i;
                zg7.d1().edit().putInt("kbd_height", this.i2).commit();
            }
        }
        if (this.e2) {
            int i2 = z ? this.j2 : this.i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = ol.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d2.setLayoutParams(layoutParams);
                this.h2 = layoutParams.height;
                requestLayout();
                n16 n16Var = ((kh8) this).n2.L1;
                if (n16Var != null) {
                    n16Var.a();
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
        j64 j64Var = this.M0;
        if (j64Var instanceof qrb) {
            z2 = ((qrb) j64Var).getEditText().isFocused() && i > 0;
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
            n16 n16Var2 = ((kh8) this).n2.L1;
            if (n16Var2 != null) {
                n16Var2.a();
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
        hashSet.add(Integer.valueOf(xtb.G8));
        hashSet.add(Integer.valueOf(xtb.h5));
        hashSet.add(Integer.valueOf(xtb.j5));
        hashSet.add(Integer.valueOf(xtb.r5));
        hashSet.add(Integer.valueOf(xtb.zf));
        hashSet.add(Integer.valueOf(xtb.Cf));
        hashSet.add(Integer.valueOf(xtb.Ff));
        hashSet.add(Integer.valueOf(xtb.Jf));
        hashSet.add(Integer.valueOf(xtb.Ef));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.Di));
        hashSet.add(Integer.valueOf(xtb.wi));
        hashSet.add(Integer.valueOf(xtb.vi));
        hashSet.add(Integer.valueOf(xtb.xi));
        hashSet.add(Integer.valueOf(xtb.yi));
        hashSet.add(Integer.valueOf(xtb.Bf));
        hashSet.add(Integer.valueOf(xtb.Af));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.m7));
        hashSet.add(Integer.valueOf(xtb.l7));
        hashSet.add(Integer.valueOf(xtb.n7));
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.d7));
    }

    @Override // j08
    public final void b() {
        setTextType((this.O0 + 1) % 4);
    }

    @Override // j08
    public final void c(int i) {
        j64 j64Var = this.M0;
        if (j64Var instanceof qrb) {
            y0((qrb) j64Var, i);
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new e26(this, (j64) view, (byte) 1)).start();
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
        n26 n26Var;
        qrb qrbVar;
        String str;
        if (i != es7.F5 || (n26Var = this.T0) == null) {
            return;
        }
        for (int i3 = 0; i3 < n26Var.getChildCount(); i3++) {
            View childAt = n26Var.getChildAt(i3);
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
        ds6 ds6Var;
        b6 b6Var;
        n26 n26Var = this.T0;
        if (view == n26Var) {
            float d = this.X1.d(this.Q1);
            if (d > 0.0f) {
                float M = ol.M(24.0f * d);
                int p1 = xtb.p1(d, 1090519039);
                Paint paint = this.Y1;
                paint.setShadowLayer(M, 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
                canvas.translate(n26Var.getX(), n26Var.getY());
                canvas.scale(n26Var.getScaleX(), n26Var.getScaleY(), n26Var.getWidth() / 2.0f, n26Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, n26Var.getWidth(), n26Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, n26Var.getWidth(), n26Var.getHeight(), this.Z1);
                canvas.restore();
            }
        }
        if ((view == this.Q0 || view == this.R0 || ((view == n26Var && n26Var.getClipChildren()) || (view == (b6Var = this.S0) && b6Var.getClipChildren()))) && (ds6Var = this.B0) != null) {
            canvas.save();
            r10 = this.P0 ? 0 : ol.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r10;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = ds6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ds6Var.e)) / ds6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ds6Var.f)) / ds6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.h2) - currentActionBarHeight) - ol.M(48.0f))) - scaleY) / 2.0f) + ol.M(8.0f) + r10 + this.G0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r10 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r10 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final kd1 e0() {
        ((kh8) this).n2.h0.isFocusable();
        gsa paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        kd1 kd1Var = new kd1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new emb(1.0f, this.E1.c, -1));
        float f = paintingSize.a / 9.0f;
        x16 x16Var = new x16(this, (byte) 2);
        kd1Var.y0 = (int) (0.5f * f);
        kd1Var.z0 = (int) (f * 2.0f);
        kd1Var.A0 = x16Var;
        final byte b = 1;
        kd1Var.B0 = true;
        kd1Var.setStickyX(2);
        kd1Var.setDelegate(this);
        kd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        kd1Var.setTypeface(ac8.e(this.J1).j);
        kd1Var.setType(3);
        fd1 fd1Var = this.T1;
        if (fd1Var != null) {
            fd1Var.b(kd1Var);
        } else {
            final zo3 zo3Var = this.V1;
            Objects.requireNonNull(zo3Var);
            kd1Var.setPositionProvider(new o35((Object) zo3Var, (byte) 18));
            final byte b2 = 0;
            kd1Var.setOnEditing(new qic() { // from class: f26
                @Override // qic
                public final void a(Object obj) {
                    switch (b2) {
                        case 0:
                            zo3Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            zo3Var.M(((Long) obj).longValue());
                            break;
                    }
                }
            });
            kd1Var.setOnSeek(new qic() { // from class: f26
                @Override // qic
                public final void a(Object obj) {
                    switch (b) {
                        case 0:
                            zo3Var.f(((Boolean) obj).booleanValue());
                            break;
                        default:
                            zo3Var.M(((Long) obj).longValue());
                            break;
                    }
                }
            });
        }
        this.T0.addView(kd1Var, tye.c(-2.0f, -2));
        y0(kd1Var, 1);
        ds6 ds6Var = this.B0;
        if (ds6Var != null) {
            kd1Var.j(1.0f / ds6Var.c);
            kd1Var.f(-(ds6Var.k + ds6Var.d));
        }
        return kd1Var;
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
        n26 n26Var = this.T0;
        if (f > 1.0f) {
            float floor = (float) Math.floor(n26Var.getMeasuredWidth() * 0.5d);
            gsaVar = new gsa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(n26Var.getMeasuredHeight() * 0.5d);
            gsaVar = new gsa(f * floor2, floor2);
        }
        gsa gsaVar2 = gsaVar;
        Pair O0 = ol.O0(str);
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
        n26Var.addView(we8Var);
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
    public final j26 g0(Object obj, TLRPC.Document document, boolean z) {
        TLRPC.TL_maskCoords tL_maskCoords;
        float f;
        s26 s26Var;
        double d;
        s26 s26Var2;
        PointF pointF;
        boolean B4;
        ArrayList arrayList;
        qd8 qd8Var;
        s26 s26Var3;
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
        ds6 ds6Var = this.B0;
        if (ds6Var != null) {
            f = -(ds6Var.k + ds6Var.d);
            f3 = 0.75f / ds6Var.c;
        } else {
            f = 0.0f;
        }
        s26 s26Var4 = new s26(d0(), f3, f);
        n26 n26Var = this.T0;
        if (tL_maskCoords == null || (arrayList = this.h1) == null || arrayList.size() == 0) {
            s26Var = s26Var4;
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
                        while (i5 < n26Var.getChildCount()) {
                            View childAt = n26Var.getChildAt(i5);
                            qd8 qd8Var3 = qd8Var2;
                            if (childAt instanceof q9b) {
                                q9b q9bVar = (q9b) childAt;
                                if (q9bVar.getAnchor() == i3) {
                                    PointF position = q9bVar.getPosition();
                                    s26Var3 = s26Var4;
                                    i = size;
                                    f2 = f4;
                                    float hypot = (float) Math.hypot(position.x - r4.x, position.y - r4.y);
                                    if ((j == q9bVar.getSticker().id || this.h1.size() > 1) && hypot < f2) {
                                        break;
                                    }
                                    i5++;
                                    qd8Var2 = qd8Var3;
                                    s26Var4 = s26Var3;
                                    size = i;
                                    f4 = f2;
                                }
                            }
                            s26Var3 = s26Var4;
                            i = size;
                            f2 = f4;
                            i5++;
                            qd8Var2 = qd8Var3;
                            s26Var4 = s26Var3;
                            size = i;
                            f4 = f2;
                        }
                        s26Var = s26Var4;
                        qd8Var = qd8Var2;
                        break loop1;
                    }
                    s26Var3 = s26Var4;
                    i = size;
                    nextInt = (nextInt + 1) % i;
                    i4--;
                    s26Var4 = s26Var3;
                    size = i;
                }
            }
            s26Var = s26Var4;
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
                s26Var2 = new s26(new PointF(a.x + sin + ((float) (Math.cos(d4) * d3 * tL_maskCoords.y)), a.y + cos + ((float) (Math.sin(d4) * d3 * tL_maskCoords.y))), floor, f6);
                Context context = getContext();
                float floor2 = (float) Math.floor(getPaintingSize().a * d);
                gsa gsaVar = new gsa(floor2, floor2);
                pointF = s26Var2.a;
                j26 j26Var = new j26(this, context, pointF, s26Var2.c, s26Var2.b, gsaVar, document, obj);
                B4 = t87.B4(document);
                ImageReceiver imageReceiver = j26Var.z0;
                if (B4) {
                    imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
                imageReceiver.m0(12);
                if (pointF.x == n26Var.getMeasuredWidth() / 2.0f) {
                    j26Var.setStickyX(2);
                }
                if (pointF.y == n26Var.getMeasuredHeight() / 2.0f) {
                    j26Var.setStickyY(2);
                }
                j26Var.setDelegate(this);
                n26Var.addView(j26Var);
                if (z) {
                    t0(j26Var);
                    v0(j26Var, true);
                }
                return j26Var;
            }
        }
        s26Var2 = s26Var;
        Context context2 = getContext();
        float floor22 = (float) Math.floor(getPaintingSize().a * d);
        gsa gsaVar2 = new gsa(floor22, floor22);
        pointF = s26Var2.a;
        j26 j26Var2 = new j26(this, context2, pointF, s26Var2.c, s26Var2.b, gsaVar2, document, obj);
        B4 = t87.B4(document);
        ImageReceiver imageReceiver2 = j26Var2.z0;
        if (B4) {
        }
        imageReceiver2.m0(12);
        if (pointF.x == n26Var.getMeasuredWidth() / 2.0f) {
        }
        if (pointF.y == n26Var.getMeasuredHeight() / 2.0f) {
        }
        j26Var2.setDelegate(this);
        n26Var.addView(j26Var2);
        if (z) {
        }
        return j26Var2;
    }

    public int getAdditionalBottom() {
        return ol.M(24.0f);
    }

    public int getAdditionalTop() {
        return ol.M(48.0f);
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
        ds6 ds6Var = this.B0;
        if (ds6Var != null) {
            return ds6Var.d + ds6Var.k;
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
        om[] omVarArr;
        n26 n26Var = this.T0;
        int childCount = n26Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = n26Var.getChildAt(i);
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
                if ((text instanceof Spanned) && (omVarArr = (om[]) ((Spanned) text).getSpans(0, text.length(), om.class)) != null) {
                    for (om omVar : omVarArr) {
                        if (omVar != null) {
                            TLRPC.Document document = omVar.document;
                            if (document == null) {
                                document = dm.e(this.J1, omVar.getDocumentId());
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
        j64 j64Var = this.M0;
        n26 n26Var = this.T0;
        if (j64Var == null) {
            return getY() + n26Var.getMeasuredHeight();
        }
        j64Var.getLocationInWindow(new int[2]);
        return (n26Var.getScaleY() * this.M0.getHeight()) + r2[1];
    }

    public ftb getThanosEffect() {
        if (!ftb.c()) {
            return null;
        }
        if (this.U0 == null) {
            ftb ftbVar = new ftb(getContext(), new x16(this, (byte) 0));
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
        m26 m26Var = this.Q0;
        float translationX = ((x - m26Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / m26Var.getScaleX();
        float y = ((((motionEvent.getY() - m26Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + ol.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / m26Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-m26Var.getRotation());
        double d2 = y;
        float measuredWidth = (m26Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (m26Var.getMeasuredHeight() / 2.0f) + ((float) op8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        m26Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final qrb h0(boolean z) {
        ((kh8) this).n2.h0.isFocusable();
        gsa paintingSize = getPaintingSize();
        PointF F0 = F0(null);
        qrb qrbVar = new qrb(getContext(), F0, (int) (paintingSize.a / 9.0f), "", this.E1, this.O0);
        float f = paintingSize.a / 9.0f;
        x16 x16Var = new x16(this, (byte) 3);
        qrbVar.y0 = (int) (0.5f * f);
        qrbVar.z0 = (int) (f * 2.0f);
        qrbVar.A0 = x16Var;
        float f2 = F0.x;
        n26 n26Var = this.T0;
        if (f2 == n26Var.getMeasuredWidth() / 2.0f) {
            qrbVar.setStickyX(2);
        }
        if (F0.y == n26Var.getMeasuredHeight() / 2.0f) {
            qrbVar.setStickyY(2);
        }
        qrbVar.setDelegate(this);
        qrbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.J1;
        qrbVar.setTypeface(ac8.e(i).j);
        qrbVar.setType(ac8.e(i).h);
        n26Var.addView(qrbVar, tye.c(-2.0f, -2));
        ds6 ds6Var = this.B0;
        if (ds6Var != null) {
            qrbVar.j(1.0f / ds6Var.c);
            qrbVar.f(-(ds6Var.k + ds6Var.d));
        }
        if (z) {
            t0(qrbVar);
            qrbVar.q();
            v0(qrbVar, false);
            qrbVar.getFocusedView().requestFocus();
            ol.F3(qrbVar.getFocusedView());
            this.N0 = true;
            int i2 = ac8.e(i).g;
            l08 l08Var = this.o1;
            l08Var.d(i2, true);
            l08Var.setOutlineType(ac8.e(i).h);
        }
        return qrbVar;
    }

    @Override // h64
    public final boolean i(j64 j64Var) {
        return v0(j64Var, true);
    }

    public final void i0() {
        j64 j64Var = this.M0;
        if (!(j64Var instanceof qrb) || this.N0) {
            return;
        }
        qrb qrbVar = (qrb) j64Var;
        if (qrbVar instanceof kd1) {
            kd1 kd1Var = (kd1) qrbVar;
            kd1Var.z();
            if (kd1Var.E0 == null) {
                return;
            }
        }
        this.N0 = true;
        qrbVar.q();
        View focusedView = qrbVar.getFocusedView();
        focusedView.requestFocus();
        ol.F3(focusedView);
    }

    public final int[] j0(j64 j64Var) {
        float[] fArr = this.b2;
        fArr[0] = j64Var.getWidth() / 2.0f;
        fArr[1] = j64Var.getHeight() / 2.0f;
        j64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + j64Var.getLeft();
        fArr[1] = fArr[1] + j64Var.getTop();
        Object parent = j64Var.getParent();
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
        Point point = ol.q;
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
            r44 r44Var = this.d2;
            if (r44Var == null || r44Var.getVisibility() != 0) {
                l0();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.d2.getMeasuredHeight());
            ofFloat.addUpdateListener(new y16(this, b));
            this.g2 = true;
            ofFloat.addListener(new k26(this, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    public final void l0() {
        r44 r44Var;
        n16 n16Var;
        if (this.h2 > 0 && (n16Var = ((kh8) this).n2.L1) != null) {
            n16Var.a();
        }
        if (!this.e2 && (r44Var = this.d2) != null && r44Var.getVisibility() != 8) {
            this.d2.setVisibility(8);
        }
        this.h2 = 0;
    }

    public final void m0() {
        Bitmap bitmap = this.y0;
        b43 b43Var = null;
        try {
            try {
                ka4 ka4Var = new ka4(getContext());
                ka4Var.g(1);
                ka4Var.f(1);
                ka4Var.b = false;
                la4 a = ka4Var.a();
                if (a.c.k()) {
                    no3 no3Var = new no3((byte) 4);
                    od0 od0Var = (od0) no3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    no3Var.d = bitmap;
                    od0Var.a = width;
                    od0Var.b = height;
                    od0Var.c = getFrameRotation();
                    if (((ByteBuffer) no3Var.c) == null && ((Bitmap) no3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(no3Var);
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
                } else if (d21.a) {
                    ve4.d("face detection is not operational");
                }
                a.d();
            } catch (Exception e) {
                ve4.g(e, true);
                if (0 != 0) {
                    b43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                b43Var.d();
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
        o26 o26Var = this.A1;
        o26Var.setSelectedColorIndex(d);
        o26Var.getAdapter().f();
    }

    @Override // h64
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
        fd1 fd1Var = this.T1;
        if (fd1Var != null) {
            fd1Var.f(null);
            gd1 gd1Var = fd1Var.c;
            if (gd1Var != null) {
                gd1Var.e();
                fd1Var.c = null;
            }
            fd1Var.a.f(false);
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
            int measuredHeight = ol.P1() ? i6 - this.d2.getMeasuredHeight() : (R() + i6) - this.d2.getMeasuredHeight();
            r44 r44Var = this.d2;
            r44Var.layout(0, measuredHeight, r44Var.getMeasuredWidth(), this.d2.getMeasuredHeight() + measuredHeight);
        }
        int i7 = this.P0 ? 0 : ol.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + i7;
        m26 m26Var = this.Q0;
        int ceil = (int) Math.ceil((i5 - m26Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + dn9.w(8.0f, (((i6 - currentActionBarHeight) - ol.M(48.0f)) - m26Var.getMeasuredHeight()) / 2, i7);
        m26Var.layout(ceil, additionalTop, m26Var.getMeasuredWidth() + ceil, m26Var.getMeasuredHeight() + additionalTop);
        tb tbVar = this.R0;
        tbVar.layout(ceil, additionalTop, tbVar.getMeasuredWidth() + ceil, tbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = m26Var.getMeasuredWidth();
        n26 n26Var = this.T0;
        int measuredWidth2 = ((measuredWidth - n26Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight2 = ((m26Var.getMeasuredHeight() - n26Var.getMeasuredHeight()) / 2) + additionalTop;
        n26Var.layout(measuredWidth2, measuredHeight2, n26Var.getMeasuredWidth() + measuredWidth2, n26Var.getMeasuredHeight() + measuredHeight2);
        ftb ftbVar = this.U0;
        if (ftbVar != null) {
            ftbVar.layout(measuredWidth2, measuredHeight2, n26Var.getMeasuredWidth() + measuredWidth2, n26Var.getMeasuredHeight() + measuredHeight2);
        }
        b6 b6Var = this.S0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ad1 ad1Var;
        this.J0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((ol.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - ol.M(48.0f);
        Bitmap bitmap = this.x0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - ol.M(48.0f);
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
        n26 n26Var = this.T0;
        n26Var.setScaleX(f4);
        n26Var.setScaleY(this.K0);
        n26Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.L0.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) this.L0.b, TLObject.FLAG_30));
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
        fd1 fd1Var = this.T1;
        if (fd1Var != null && (ad1Var = fd1Var.e) != null) {
            ad1Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        measureChild(this.Y0, i, i2);
        measureChild(this.X0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.h2), TLObject.FLAG_30));
        FrameLayout frameLayout = this.V0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), ol.M(12.0f) + ol.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.J0 = false;
        if (ol.M(20.0f) >= 0 && !this.e2 && !this.g2) {
            this.J0 = true;
            l0();
            this.J0 = false;
        }
        if (ol.M(20.0f) < 0) {
            l0();
        }
        r44 r44Var = this.d2;
        if (r44Var != null) {
            measureChild(r44Var, i, i2);
        }
    }

    @Override // h64
    public final boolean p() {
        return !this.N0;
    }

    public final void p0() {
        j64 j64Var;
        j64 j64Var2 = this.M0;
        if (j64Var2 != null) {
            PointF F0 = F0(j64Var2);
            j64 j64Var3 = this.M0;
            boolean z = j64Var3 instanceof q9b;
            n26 n26Var = this.T0;
            if (z) {
                q9b q9bVar = new q9b(getContext(), (q9b) this.M0, F0);
                q9bVar.setDelegate(this);
                n26Var.addView(q9bVar);
                j64Var = q9bVar;
            } else if (j64Var3 instanceof qrb) {
                qrb qrbVar = new qrb(getContext(), (qrb) this.M0, F0);
                qrbVar.setDelegate(this);
                qrbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                n26Var.addView(qrbVar, tye.c(-2.0f, -2));
                j64Var = qrbVar;
            } else {
                j64Var = null;
            }
            t0(j64Var);
            v0(j64Var, true);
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
    public final void s(t11 t11Var) {
        boolean z = t11Var instanceof n11;
        f28 f28Var = this.f1;
        if (z || (t11Var instanceof p11)) {
            f28Var.b(0.4f, 1.75f);
        } else {
            f28Var.b(0.05f, 1.0f);
        }
        f28Var.setDrawCenter(!(t11Var instanceof s11));
        m26 m26Var = this.Q0;
        if (m26Var.getCurrentBrush() instanceof s11) {
            this.e1 = true;
        }
        m26Var.setBrush(t11Var);
        emb embVar = this.E1;
        int i = embVar.a;
        embVar.a = ac8.e(this.J1).c();
        embVar.c = this.g1.get();
        w0(embVar, Integer.valueOf(i));
        this.R0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurredBackgroundDrawableForTools(gm0 gm0Var) {
        gm0Var.r(ol.M(4.0f));
        this.a2 = gm0Var;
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
        n16 n16Var;
        if (!this.f2 && !this.e2) {
            h0(true);
            return;
        }
        boolean z = this.e2;
        if (z && (n16Var = ((kh8) this).n2.L1) != null) {
            n16Var.e = true;
        }
        B0(!z ? 1 : 0);
        if (z) {
            j64 j64Var = this.M0;
            if (j64Var instanceof qrb) {
                ol.F3(((qrb) j64Var).getEditText());
            }
        }
    }

    public final void t0(j64 j64Var) {
        if (j64Var == null) {
            return;
        }
        this.z0.b(j64Var.getUUID(), new e26(this, j64Var, (byte) 0));
    }

    @Override // h64
    public final void u(float f, float f2, float[] fArr) {
        Point point = ol.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.T0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) op8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(j64 j64Var) {
        j64 j64Var2 = this.M0;
        if (j64Var == j64Var2 && j64Var2 != null) {
            j64Var2.l(j64Var2.o0, false);
            this.M0 = null;
            if (j64Var instanceof qrb) {
                ValueAnimator valueAnimator = this.d1;
                if (valueAnimator != null && this.b1 != 0) {
                    valueAnimator.cancel();
                }
                G0(0);
            }
        }
        this.T0.removeView(j64Var);
        if (j64Var != null) {
            UUID uuid = j64Var.getUUID();
            bfc bfcVar = this.z0;
            bfcVar.b.remove(uuid);
            bfcVar.c.remove(uuid);
            ol.d3(new dyb(bfcVar, (byte) 12));
        }
        f28 f28Var = this.f1;
        nz3 nz3Var = this.g1;
        f28Var.setValueOverride(nz3Var);
        f28Var.setShowPreview(true);
        float f = nz3Var.get();
        emb embVar = this.E1;
        embVar.c = f;
        w0(embVar, null);
    }

    @Override // psa, ptb
    public final void updateColors() {
        this.I1.setColor(-15132391);
    }

    @Override // h64
    public final int[] v(j64 j64Var) {
        return j0(j64Var);
    }

    public final boolean v0(j64 j64Var, boolean z) {
        t26 t26Var;
        boolean z2;
        int i;
        boolean z3 = j64Var instanceof qrb;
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
            qrb qrbVar = (qrb) j64Var;
            int gravity = qrbVar.getEditText().getGravity();
            int i2 = gravity != 17 ? gravity != 21 ? 0 : 2 : 1;
            l08 l08Var = this.o1;
            l08Var.setAlignment(i2);
            l08Var.setTypeface(qrbVar.getTypeface().a);
            l08Var.e(qrbVar.getType(), true);
            this.X0.invalidate();
        }
        j64 j64Var2 = this.M0;
        if (j64Var2 == null) {
            t26Var = this;
            z2 = false;
        } else {
            if (j64Var2 == j64Var) {
                boolean z4 = this.N0;
                if (!z4 && (j64Var2 instanceof kd1) && !j64Var.f0) {
                    i0();
                    return true;
                }
                if (!z4) {
                    int[] j0 = j0(j64Var2);
                    C0(new e26(this, j64Var2, b), this, 51, j0[0], j0[1] - ol.M(32.0f));
                    return true;
                }
                if (j64Var2 instanceof qrb) {
                    ol.F3(((qrb) j64Var2).getFocusedView());
                    k0(false);
                }
                return true;
            }
            t26Var = this;
            j64Var2.l(j64Var2.o0, false);
            j64 j64Var3 = t26Var.M0;
            if (j64Var3 instanceof qrb) {
                ((qrb) j64Var3).r();
                if (!z3) {
                    t26Var.N0 = false;
                    ol.u1(((qrb) t26Var.M0).getFocusedView());
                    t26Var.k0(false);
                }
            }
            z2 = true;
        }
        j64 j64Var4 = t26Var.M0;
        t26Var.M0 = j64Var;
        if ((j64Var4 instanceof qrb) && TextUtils.isEmpty(((qrb) j64Var4).getText()) && !(j64Var4 instanceof kd1)) {
            t26Var.u0(j64Var4);
        }
        j64 j64Var5 = t26Var.M0;
        nz3 nz3Var = t26Var.g1;
        emb embVar = t26Var.E1;
        f28 f28Var = t26Var.f1;
        if (j64Var5 == null) {
            ValueAnimator valueAnimator2 = t26Var.d1;
            if (valueAnimator2 != null && t26Var.b1 != 0) {
                valueAnimator2.cancel();
            }
            if (t26Var.F1) {
                t26Var.A0(false);
            }
            t26Var.G0(0);
            f28Var.setValueOverride(nz3Var);
            f28Var.setShowPreview(true);
            embVar.c = nz3Var.get();
            t26Var.w0(embVar, null);
            return z2;
        }
        b6 b6Var = t26Var.S0;
        j64Var5.o0 = b6Var;
        j64Var5.l(b6Var, true);
        t26Var.T0.bringChildToFront(t26Var.M0);
        j64 j64Var6 = t26Var.M0;
        if (!(j64Var6 instanceof qrb)) {
            f28Var.setValueOverride(nz3Var);
            f28Var.setShowPreview(true);
            embVar.c = nz3Var.get();
            t26Var.w0(embVar, null);
            return true;
        }
        qrb qrbVar2 = (qrb) j64Var6;
        qrbVar2.B0 = false;
        qrbVar2.getSwatch().c = embVar.c;
        t26Var.w0(qrbVar2.getSwatch(), null);
        float f = (int) (t26Var.L0.a / 9.0f);
        t26Var.setTextWeightRange(qrbVar2);
        f28Var.setValueOverride(new g26(qrbVar2, f, b2));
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
        m26 m26Var = this.Q0;
        m26Var.setColor(i2);
        m26Var.setBrushSize(embVar.c);
        int i3 = embVar2.a;
        if (num == null || num.intValue() == i3) {
            p26 p26Var = this.W0;
            if (p26Var != null) {
                p26Var.invalidate();
            }
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new h54(this, num, i3, b));
            duration.start();
        }
        j64 j64Var = this.M0;
        if (!(j64Var instanceof qrb) || this.S1) {
            return;
        }
        ((qrb) j64Var).setSwatch(new emb(embVar.b, embVar.c, embVar.a));
    }

    public final void x0(float f) {
        this.w0 = f;
        this.V0.setTranslationY(-f);
        this.W0.setTranslationY(f);
    }

    @Override // n08
    public final void z() {
        C0(new x16(this, (byte) 5), this, 53, 0, getHeight());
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
            ds6 ds6Var = this.B0;
            if (ds6Var != null) {
                float f12 = ds6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth == 0 || measuredHeight == 0) {
                    return;
                }
                int i2 = ds6Var.k;
                if (i2 == 90 || i2 == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f4 / ((int) (ds6Var.e * r12)), f5 / ((int) (ds6Var.f * r13)));
                f7 = f12 * max;
                float C = utb.C(ds6Var.a, measuredWidth, f, max);
                float f13 = ds6Var.c;
                f8 = (C * f13) + f2;
                f6 = 1.0f;
                f9 = (ds6Var.b * measuredHeight * f * max * f13) + f11;
                f10 = ds6Var.d + i2;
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

    @Override // h64
    public final void B(boolean z) {
    }

    @Override // h64
    public final void C() {
    }

    @Override // h64
    public final void d(boolean z) {
    }

    @Override // h64
    public final void e(boolean z) {
    }

    @Override // h64
    public final void f() {
    }

    @Override // h64
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // h64
    public final void j(boolean z) {
    }

    @Override // h64
    public final void x() {
    }
}
