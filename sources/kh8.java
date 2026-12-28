// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kh8 extends FrameLayout implements ok4, tjb {
    public final boolean A0;
    public final boolean B0;
    public byte C0;
    public final ImageView D0;
    public final ImageView E0;
    public final ImageView F0;
    public final Bitmap G0;
    public final int H;
    public final Bitmap H0;
    public final int I;
    public final Rect I0;
    public final int J;
    public final Matrix J0;
    public float K;
    public final Paint K0;
    public float L;
    public final int L0;
    public float M;
    public final wie M0;
    public float N;
    public int N0;
    public float O;
    public int O0;
    public float P;
    public float Q;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public boolean a;
    public int a0;
    public final boolean b;
    public float b0;
    public final int c;
    public boolean c0;
    public final int d;
    public final sz4 d0;
    public final int e;
    public float e0;
    public final int f;
    public PointF f0;
    public float g0;
    public final int h;
    public float h0;
    public wu6 i0;
    public final FrameLayout j0;
    public final TextView k0;
    public final TextView l0;
    public final TextureView m0;
    public final int n;
    public final boolean n0;
    public final boolean o0;
    public lk4 p0;
    public final jh8 q0;
    public final int r;
    public final FrameLayout r0;
    public final int s;
    public final zg8 s0;
    public final bh8 t0;
    public final TextView u0;
    public final TextView v0;
    public final int w;
    public final TextView w0;
    public final int x;
    public final FrameLayout x0;
    public final int y;
    public final RadioButton[] y0;
    public final l68 z0;

    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v24 */
    public kh8(Context context, z9f z9fVar, Bitmap bitmap, Bitmap bitmap2, int i, wu6 wu6Var, l68 l68Var, int i2, boolean z, boolean z2, tn0 tn0Var, final wie wieVar) {
        super(context);
        ?? r13;
        sz4 sz4Var;
        this.y0 = new RadioButton[4];
        this.I0 = new Rect();
        this.J0 = new Matrix();
        this.K0 = new Paint(2);
        this.o0 = z2;
        this.M0 = wieVar;
        boolean z3 = context instanceof BubbleActivity;
        this.B0 = z3;
        this.z0 = l68Var;
        this.A0 = z;
        this.J = 0;
        final byte b = 1;
        if (i2 == 1) {
            this.J = 1;
            this.n = 0;
            r13 = 1;
        } else {
            if (i2 == 0) {
                this.n = -1;
            }
            r13 = 0;
        }
        this.b = r13;
        this.c = r13 + 1;
        this.d = r13 + 2;
        this.e = r13 + 3;
        this.f = r13 + 4;
        this.h = r13 + 5;
        this.r = r13 + 6;
        this.s = r13 + 7;
        int i3 = r13 + 9;
        this.J = i3;
        this.w = r13 + 8;
        if (i2 == 2) {
            int i4 = r13 + 10;
            this.J = i4;
            this.n = i3;
            i3 = i4;
        }
        if (z9fVar == null) {
            int i5 = i3 + 1;
            this.J = i5;
            this.x = i3;
            i3 = i5;
        } else {
            this.x = -1;
        }
        this.y = i3;
        this.H = i3 + 1;
        this.J = i3 + 3;
        this.I = i3 + 2;
        if (wu6Var != null) {
            this.K = wu6Var.a;
            this.Q = wu6Var.b;
            this.L = wu6Var.c;
            this.M = wu6Var.d;
            this.N = wu6Var.e;
            this.O = wu6Var.f;
            this.P = wu6Var.g;
            this.R = wu6Var.h;
            this.S = wu6Var.i;
            this.T = wu6Var.j;
            this.U = wu6Var.k;
            this.V = wu6Var.l;
            this.W = wu6Var.m;
            this.a0 = wu6Var.n;
            this.b0 = wu6Var.o;
            sz4Var = wu6Var.p;
            this.d0 = sz4Var;
            this.e0 = wu6Var.q;
            this.f0 = wu6Var.r;
            this.g0 = wu6Var.s;
            this.c0 = wu6Var.a();
            this.h0 = wu6Var.t;
            this.i0 = wu6Var;
        } else {
            sz4Var = new sz4();
            this.d0 = sz4Var;
            this.e0 = 0.35f;
            this.f0 = new PointF(0.5f, 0.5f);
            this.g0 = 0.15f;
            this.h0 = 1.5707964f;
            this.c0 = true;
        }
        this.G0 = bitmap;
        this.H0 = bitmap2;
        this.L0 = i;
        if (z9fVar != null) {
            this.m0 = z9fVar;
            z9fVar.setDelegate(new ch8(this));
        } else {
            this.n0 = true;
            rx5 rx5Var = new rx5((byte) 1, context, this);
            this.m0 = rx5Var;
            if (z2) {
                addView(rx5Var, nqh.e(-1, -1, 51));
            }
            rx5Var.setVisibility(4);
            rx5Var.setSurfaceTextureListener(new fh8(this, z2, tn0Var));
        }
        zg8 zg8Var = new zg8(context);
        zg8Var.a = new PointF();
        zg8Var.d = new uua();
        zg8Var.e = new PointF(0.5f, 0.5f);
        zg8Var.f = 0.15f;
        zg8Var.h = 0.35f;
        zg8Var.r = new RectF();
        zg8Var.y = 1.0f;
        zg8Var.J = true;
        Paint paint = new Paint(1);
        zg8Var.M = paint;
        Paint paint2 = new Paint(1);
        zg8Var.N = paint2;
        zg8Var.setWillNotDraw(false);
        paint.setColor(-1);
        paint2.setColor(-1);
        paint2.setStrokeWidth(nm.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        zg8Var.O = z3;
        this.s0 = zg8Var;
        zg8Var.setVisibility(4);
        if (z2) {
            addView(zg8Var, nqh.e(-1, -1, 51));
        }
        zg8Var.setDelegate(new ch8(this));
        bh8 bh8Var = new bh8(context, sz4Var);
        this.t0 = bh8Var;
        bh8Var.setDelegate(new ch8(this));
        bh8Var.setVisibility(4);
        if (z2) {
            addView(bh8Var, nqh.e(-1, -1, 51));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        addView(frameLayout, nqh.e(-1, (!z2 ? 40 : 0) + yv7.P2, 83));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setBackgroundColor(-16777216);
        frameLayout.addView(frameLayout2, nqh.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.l0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(aje.d0(-12763843, 0, -1));
        textView.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        textView.setText(ki6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(nm.o());
        frameLayout2.addView(textView, nqh.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.k0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = aje.ig;
        cke.X(textView2, i6, wieVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(aje.d0(-12763843, 0, -1));
        textView2.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        textView2.setText(ki6.M0(2131751277, null).toUpperCase());
        textView2.setTypeface(nm.o());
        frameLayout2.addView(textView2, nqh.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.addView(linearLayout, nqh.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_photo_settings);
        cke.s(imageView, i6, wieVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        linearLayout.addView(imageView, nqh.o(56, 48));
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: dh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                wie wieVar2 = wieVar;
                kh8 kh8Var = this.b;
                switch (b3) {
                    case 0:
                        kh8Var.C0 = (byte) 0;
                        cke.s(kh8Var.D0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    case 1:
                        kh8Var.C0 = (byte) 1;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.E0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    default:
                        kh8Var.C0 = (byte) 2;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.F0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.c();
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.E0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_photo_blur);
        imageView2.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        linearLayout.addView(imageView2, nqh.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: dh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wie wieVar2 = wieVar;
                kh8 kh8Var = this.b;
                switch (b3) {
                    case 0:
                        kh8Var.C0 = (byte) 0;
                        cke.s(kh8Var.D0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    case 1:
                        kh8Var.C0 = (byte) 1;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.E0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    default:
                        kh8Var.C0 = (byte) 2;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.F0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.c();
                        break;
                }
            }
        });
        if (z9fVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.F0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.msg_photo_curve);
        imageView3.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        linearLayout.addView(imageView3, nqh.o(56, 48));
        final byte b3 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: dh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wie wieVar2 = wieVar;
                kh8 kh8Var = this.b;
                switch (b32) {
                    case 0:
                        kh8Var.C0 = (byte) 0;
                        cke.s(kh8Var.D0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    case 1:
                        kh8Var.C0 = (byte) 1;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.E0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.F0.setColorFilter((ColorFilter) null);
                        kh8Var.c();
                        break;
                    default:
                        kh8Var.C0 = (byte) 2;
                        kh8Var.D0.setColorFilter((ColorFilter) null);
                        kh8Var.E0.setColorFilter((ColorFilter) null);
                        cke.s(kh8Var.F0, aje.ig, wieVar2, PorterDuff.Mode.MULTIPLY);
                        kh8Var.c();
                        break;
                }
            }
        });
        jh8 jh8Var = new jh8(context);
        this.q0 = jh8Var;
        tb6 tb6Var = new tb6();
        tb6Var.i1(1);
        jh8Var.setLayoutManager(tb6Var);
        jh8Var.setClipToPadding(false);
        jh8Var.setOverScrollMode(2);
        jh8Var.setAdapter(new m82(this, context, (byte) 15));
        frameLayout.addView(jh8Var, nqh.e(-1, (!z2 ? 60 : 0) + yv7.E1, 51));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.x0 = frameLayout3;
        frameLayout3.setVisibility(4);
        frameLayout.addView(frameLayout3, nqh.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout3.addView(linearLayout2, nqh.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout4 = new FrameLayout(context);
            frameLayout4.setTag(Integer.valueOf(i7));
            this.y0[i7] = new RadioButton(context);
            this.y0[i7].setSize(nm.M(20.0f));
            frameLayout4.addView(this.y0[i7], nqh.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = ki6.M0(2131751615, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.y0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = ki6.M0(2131751612, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.y0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = ki6.M0(2131751613, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.y0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = ki6.M0(2131751614, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.y0[i7].b(-12734994, -12734994);
            }
            frameLayout4.addView(textView3, nqh.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout4, nqh.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            final byte b4 = 0;
            frameLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: eh8
                public final /* synthetic */ kh8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b4;
                    kh8 kh8Var = this.b;
                    switch (b5) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            kh8Var.d0.a = intValue;
                            int i8 = 0;
                            while (i8 < 4) {
                                kh8Var.y0[i8].a(i8 == intValue, true);
                                i8++;
                            }
                            kh8Var.t0.invalidate();
                            break;
                        case 1:
                            kh8Var.a0 = 0;
                            kh8Var.e();
                            kh8Var.s0.setVisibility(4);
                            lk4 lk4Var = kh8Var.p0;
                            if (lk4Var != null) {
                                lk4Var.b(false, false, false);
                                break;
                            }
                            break;
                        case 2:
                            kh8Var.a0 = 1;
                            kh8Var.e();
                            zg8 zg8Var2 = kh8Var.s0;
                            zg8Var2.setVisibility(0);
                            zg8Var2.setType(1);
                            lk4 lk4Var2 = kh8Var.p0;
                            if (lk4Var2 != null) {
                                lk4Var2.b(false, false, false);
                                break;
                            }
                            break;
                        default:
                            kh8Var.a0 = 2;
                            kh8Var.e();
                            zg8 zg8Var3 = kh8Var.s0;
                            zg8Var3.setVisibility(0);
                            zg8Var3.setType(0);
                            lk4 lk4Var3 = kh8Var.p0;
                            if (lk4Var3 != null) {
                                lk4Var3.b(false, false, false);
                                break;
                            }
                            break;
                    }
                }
            });
            i7++;
        }
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.r0 = frameLayout5;
        frameLayout5.setVisibility(4);
        this.j0.addView(frameLayout5, nqh.d(yv7.C4, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.u0 = textView4;
        textView4.setCompoundDrawablePadding(nm.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(ki6.M0(2131753628, null));
        frameLayout5.addView(textView4, nqh.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: eh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                kh8 kh8Var = this.b;
                switch (b5) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        kh8Var.d0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            kh8Var.y0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        kh8Var.t0.invalidate();
                        break;
                    case 1:
                        kh8Var.a0 = 0;
                        kh8Var.e();
                        kh8Var.s0.setVisibility(4);
                        lk4 lk4Var = kh8Var.p0;
                        if (lk4Var != null) {
                            lk4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        kh8Var.a0 = 1;
                        kh8Var.e();
                        zg8 zg8Var2 = kh8Var.s0;
                        zg8Var2.setVisibility(0);
                        zg8Var2.setType(1);
                        lk4 lk4Var2 = kh8Var.p0;
                        if (lk4Var2 != null) {
                            lk4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        kh8Var.a0 = 2;
                        kh8Var.e();
                        zg8 zg8Var3 = kh8Var.s0;
                        zg8Var3.setVisibility(0);
                        zg8Var3.setType(0);
                        lk4 lk4Var3 = kh8Var.p0;
                        if (lk4Var3 != null) {
                            lk4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.v0 = textView5;
        textView5.setCompoundDrawablePadding(nm.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(ki6.M0(2131753627, null));
        frameLayout5.addView(textView5, nqh.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        final byte b5 = 2;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: eh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                kh8 kh8Var = this.b;
                switch (b52) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        kh8Var.d0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            kh8Var.y0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        kh8Var.t0.invalidate();
                        break;
                    case 1:
                        kh8Var.a0 = 0;
                        kh8Var.e();
                        kh8Var.s0.setVisibility(4);
                        lk4 lk4Var = kh8Var.p0;
                        if (lk4Var != null) {
                            lk4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        kh8Var.a0 = 1;
                        kh8Var.e();
                        zg8 zg8Var2 = kh8Var.s0;
                        zg8Var2.setVisibility(0);
                        zg8Var2.setType(1);
                        lk4 lk4Var2 = kh8Var.p0;
                        if (lk4Var2 != null) {
                            lk4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        kh8Var.a0 = 2;
                        kh8Var.e();
                        zg8 zg8Var3 = kh8Var.s0;
                        zg8Var3.setVisibility(0);
                        zg8Var3.setType(0);
                        lk4 lk4Var3 = kh8Var.p0;
                        if (lk4Var3 != null) {
                            lk4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.w0 = textView6;
        textView6.setCompoundDrawablePadding(nm.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(ki6.M0(2131753629, null));
        frameLayout5.addView(textView6, nqh.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        final byte b6 = 3;
        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: eh8
            public final /* synthetic */ kh8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                kh8 kh8Var = this.b;
                switch (b52) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        kh8Var.d0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            kh8Var.y0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        kh8Var.t0.invalidate();
                        break;
                    case 1:
                        kh8Var.a0 = 0;
                        kh8Var.e();
                        kh8Var.s0.setVisibility(4);
                        lk4 lk4Var = kh8Var.p0;
                        if (lk4Var != null) {
                            lk4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        kh8Var.a0 = 1;
                        kh8Var.e();
                        zg8 zg8Var2 = kh8Var.s0;
                        zg8Var2.setVisibility(0);
                        zg8Var2.setType(1);
                        lk4 lk4Var2 = kh8Var.p0;
                        if (lk4Var2 != null) {
                            lk4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        kh8Var.a0 = 2;
                        kh8Var.e();
                        zg8 zg8Var3 = kh8Var.s0;
                        zg8Var3.setVisibility(0);
                        zg8Var3.setType(0);
                        lk4 lk4Var3 = kh8Var.p0;
                        if (lk4Var3 != null) {
                            lk4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        e();
        if (this.B0 || !z2) {
            return;
        }
        if (this.n0) {
            ((FrameLayout.LayoutParams) this.m0.getLayoutParams()).topMargin = nm.m;
        }
        ((FrameLayout.LayoutParams) this.t0.getLayoutParams()).topMargin = nm.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            lk4 lk4Var = this.p0;
            if (lk4Var != null) {
                lk4Var.b(false, false, false);
            }
        }
    }

    @Override // ok4
    public final ByteBuffer M() {
        sz4 sz4Var = this.d0;
        sz4Var.c();
        return (ByteBuffer) sz4Var.f;
    }

    @Override // ok4
    public final boolean X0() {
        return this.a || this.c0;
    }

    @Override // ok4
    public final boolean Z0() {
        return !this.d0.r();
    }

    public final boolean a() {
        wu6 wu6Var = this.i0;
        float f = this.K;
        sz4 sz4Var = this.d0;
        return wu6Var != null ? (f == wu6Var.a && this.M == wu6Var.d && this.T == wu6Var.j && this.L == wu6Var.c && this.N == wu6Var.e && this.O == wu6Var.f && this.V == wu6Var.l && this.U == wu6Var.k && this.W == wu6Var.m && this.b0 == wu6Var.o && this.P == wu6Var.g && this.Q == wu6Var.b && this.S == wu6Var.i && this.R == wu6Var.h && sz4Var.r()) ? false : true : (f == 0.0f && this.M == 0.0f && this.T == 0.0f && this.L == 0.0f && this.N == 0.0f && this.O == 0.0f && this.V == 0.0f && this.U == 0.0f && this.W == 0.0f && this.b0 == 0.0f && this.P == 0.0f && this.Q == 0.0f && this.S == 0 && this.R == 0 && sz4Var.r()) ? false : true;
    }

    public final void b() {
        boolean z = this.n0;
        TextureView textureView = this.m0;
        if (z) {
            lk4 lk4Var = this.p0;
            if (lk4Var != null) {
                lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
                this.p0 = null;
            }
            textureView.setVisibility(8);
            return;
        }
        if (textureView instanceof z9f) {
            z9f z9fVar = (z9f) textureView;
            wu6 wu6Var = this.i0;
            if (wu6Var == null) {
                z9fVar.setDelegate(null);
                return;
            }
            lk4 lk4Var2 = this.p0;
            if (lk4Var2 != null) {
                lk4Var2.c(new mk4(wu6Var));
            }
        }
    }

    public final void c() {
        byte b = this.C0;
        jh8 jh8Var = this.q0;
        bh8 bh8Var = this.t0;
        FrameLayout frameLayout = this.x0;
        FrameLayout frameLayout2 = this.r0;
        zg8 zg8Var = this.s0;
        if (b == 0) {
            zg8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            bh8Var.setVisibility(4);
            jh8Var.setVisibility(0);
            return;
        }
        if (b == 1) {
            jh8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            bh8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.a0 != 0) {
                zg8Var.setVisibility(0);
            }
            e();
            return;
        }
        if (b == 2) {
            jh8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            zg8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            bh8Var.setVisibility(0);
            this.d0.a = 0;
            int i = 0;
            while (i < 4) {
                this.y0[i].a(i == 0, false);
                i++;
            }
        }
    }

    public final void d() {
        this.c0 = Math.abs(this.K) < 0.1f && Math.abs(this.Q) < 0.1f && Math.abs(this.L) < 0.1f && Math.abs(this.M) < 0.1f && Math.abs(this.N) < 0.1f && Math.abs(this.O) < 0.1f && Math.abs(this.P) < 0.1f && this.R == 0 && this.S == 0 && Math.abs(this.T) < 0.1f && Math.abs(this.U) < 0.1f && Math.abs(this.V) < 0.1f && Math.abs(this.W) < 0.1f && this.a0 == 0 && Math.abs(this.b0) < 0.1f && this.d0.r();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TextureView textureView;
        boolean drawChild = super.drawChild(canvas, view, j);
        l68 l68Var = this.z0;
        if (l68Var != null && view == (textureView = this.m0)) {
            canvas.save();
            canvas.translate(textureView.getLeft(), textureView.getTop());
            Bitmap bitmap = this.H0;
            if (bitmap != null && textureView.getVisibility() == 0) {
                int measuredWidth = textureView.getMeasuredWidth();
                int measuredHeight = textureView.getMeasuredHeight();
                Rect rect = this.I0;
                rect.set(0, 0, measuredWidth, measuredHeight);
                Paint paint = this.K0;
                int i = this.L0;
                if (i != 0) {
                    Matrix matrix = this.J0;
                    matrix.reset();
                    matrix.postRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    float height = (bitmap.getHeight() - bitmap.getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                    matrix.postScale(rect.width() / bitmap.getHeight(), rect.height() / bitmap.getWidth());
                    canvas.drawBitmap(bitmap, matrix, paint);
                } else {
                    canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                }
            }
            float measuredWidth2 = textureView.getMeasuredWidth() / l68Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            l68Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        int i = this.a0;
        TextView textView = this.w0;
        TextView textView2 = this.v0;
        wie wieVar = this.M0;
        TextView textView3 = this.u0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_off).mutate();
            int i2 = aje.ig;
            cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(aje.u0(i2, wieVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_radial, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_linear, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_off, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_radial).mutate();
            int i3 = aje.ig;
            cke.x(this, mutate2, i3, wieVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(aje.u0(i3, wieVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_linear, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_off, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_radial, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_linear).mutate();
            int i4 = aje.ig;
            cke.x(this, mutate3, i4, wieVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(aje.u0(i4, wieVar));
        }
        d();
    }

    public Bitmap getBitmap() {
        lk4 lk4Var = this.p0;
        if (lk4Var == null || !lk4Var.f || !lk4Var.isAlive()) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            if (lk4Var.postRunnable(new rj4((Object) lk4Var, (Object) bitmapArr, (Object) countDownLatch, (byte) 2))) {
                countDownLatch.await();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        return bitmapArr[0];
    }

    @Override // ok4
    public float getBlurAngle() {
        return this.h0;
    }

    public zg8 getBlurControl() {
        return this.s0;
    }

    @Override // ok4
    public float getBlurExcludeBlurSize() {
        return this.g0;
    }

    @Override // ok4
    public PointF getBlurExcludePoint() {
        return this.f0;
    }

    @Override // ok4
    public float getBlurExcludeSize() {
        return this.e0;
    }

    @Override // ok4
    public int getBlurType() {
        return this.a0;
    }

    public TextView getCancelTextView() {
        return this.l0;
    }

    @Override // ok4
    public float getContrastValue() {
        return h50.B(this.M, 100.0f, 0.3f, 1.0f);
    }

    public bh8 getCurveControl() {
        return this.t0;
    }

    public TextView getDoneTextView() {
        return this.k0;
    }

    @Override // ok4
    public float getEnhanceValue() {
        return this.K / 100.0f;
    }

    @Override // ok4
    public float getExposureValue() {
        return this.L / 100.0f;
    }

    @Override // ok4
    public float getFadeValue() {
        return this.P / 100.0f;
    }

    @Override // ok4
    public float getGrainValue() {
        return (this.W / 100.0f) * 0.04f;
    }

    @Override // ok4
    public float getHighlightsValue() {
        return h50.A(this.T, 0.75f, 100.0f, 100.0f);
    }

    public TextureView getMyTextureView() {
        if (!this.n0 || this.o0) {
            return null;
        }
        return this.m0;
    }

    @Override // ok4
    public float getSaturationValue() {
        float f = this.O / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    public wu6 getSavedFilterState() {
        wu6 wu6Var = new wu6();
        wu6Var.a = this.K;
        wu6Var.c = this.L;
        wu6Var.d = this.M;
        wu6Var.e = this.N;
        wu6Var.f = this.O;
        wu6Var.g = this.P;
        wu6Var.b = this.Q;
        wu6Var.h = this.R;
        wu6Var.i = this.S;
        wu6Var.j = this.T;
        wu6Var.k = this.U;
        wu6Var.l = this.V;
        wu6Var.m = this.W;
        wu6Var.n = this.a0;
        wu6Var.o = this.b0;
        wu6Var.p = this.d0;
        wu6Var.q = this.e0;
        wu6Var.r = this.f0;
        wu6Var.s = this.g0;
        wu6Var.t = this.h0;
        this.i0 = wu6Var;
        return wu6Var;
    }

    @Override // ok4
    public float getShadowsValue() {
        return h50.A(this.U, 0.55f, 100.0f, 100.0f);
    }

    @Override // ok4
    public float getSharpenValue() {
        return h50.B(this.b0, 100.0f, 0.6f, 0.11f);
    }

    @Override // ok4
    public float getSoftenSkinValue() {
        return this.Q / 100.0f;
    }

    @Override // ok4
    public int getTintHighlightsColor() {
        return this.S;
    }

    @Override // ok4
    public float getTintHighlightsIntensityValue() {
        return this.S == 0 ? 0.0f : 0.5f;
    }

    @Override // ok4
    public int getTintShadowsColor() {
        return this.R;
    }

    @Override // ok4
    public float getTintShadowsIntensityValue() {
        return this.R == 0 ? 0.0f : 0.5f;
    }

    public FrameLayout getToolsView() {
        return this.j0;
    }

    public Bitmap getUiBlurBitmap() {
        yn0 yn0Var;
        lk4 lk4Var = this.p0;
        if (lk4Var == null || (yn0Var = lk4Var.M) == null) {
            return null;
        }
        synchronized (yn0Var.n) {
            if (yn0Var.q) {
                return yn0Var.p;
            }
            return null;
        }
    }

    @Override // ok4
    public float getVignetteValue() {
        return this.V / 100.0f;
    }

    @Override // ok4
    public float getWarmthValue() {
        return this.N / 100.0f;
    }

    @Override // tjb
    public final boolean h(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            TextureView textureView = this.m0;
            if (textureView instanceof z9f) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ie9 ie9Var = ((z9f) textureView).c;
                float f = ie9Var.a;
                if (x >= f && x <= f + ie9Var.c) {
                    float f2 = ie9Var.b;
                    if (y >= f2 && y <= f2 + ie9Var.d) {
                        setShowOriginal(true);
                    }
                }
            } else if (motionEvent.getX() >= textureView.getX() && motionEvent.getY() >= textureView.getY() && motionEvent.getX() <= textureView.getX() + textureView.getWidth() && motionEvent.getY() <= textureView.getY() + textureView.getHeight()) {
                setShowOriginal(true);
            }
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
            setShowOriginal(false);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float width;
        int height;
        float ceil;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.o0) {
            int M = size - nm.M(28.0f);
            int M2 = nm.M(214.0f);
            boolean z = this.B0;
            int i3 = size2 - (M2 + (!z ? nm.m : 0));
            TextureView textureView = this.m0;
            Bitmap bitmap = this.G0;
            if (bitmap != null) {
                int i4 = this.L0 % 360;
                if (i4 == 90 || i4 == 270) {
                    width = bitmap.getHeight();
                    height = bitmap.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = bitmap.getHeight();
                }
            } else {
                width = textureView.getWidth();
                height = textureView.getHeight();
            }
            float f2 = M;
            float f3 = i3;
            if (f2 / width > f3 / height) {
                f = (int) Math.ceil(width * r11);
                ceil = f3;
            } else {
                ceil = (int) Math.ceil(r6 * r9);
                f = f2;
            }
            int ceil2 = (int) Math.ceil(((f2 - f) / 2.0f) + nm.M(14.0f));
            int ceil3 = (int) Math.ceil(((f3 - ceil) / 2.0f) + nm.M(14.0f) + (!z ? nm.m : 0));
            int i5 = (int) f;
            int i6 = (int) ceil;
            if (this.n0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textureView.getLayoutParams();
                layoutParams.leftMargin = ceil2;
                layoutParams.topMargin = ceil3;
                layoutParams.width = i5;
                layoutParams.height = i6;
            }
            float f4 = ceil2;
            float f5 = ceil3 - (!z ? nm.m : 0);
            float f6 = i5;
            float f7 = i6;
            bh8 bh8Var = this.t0;
            ie9 ie9Var = bh8Var.e;
            ie9Var.a = f4;
            ie9Var.b = f5;
            ie9Var.c = f6;
            ie9Var.d = f7;
            zg8 zg8Var = this.s0;
            uua uuaVar = zg8Var.d;
            uuaVar.a = f6;
            uuaVar.b = f7;
            ((FrameLayout.LayoutParams) zg8Var.getLayoutParams()).height = nm.M(38.0f) + i3;
            ((FrameLayout.LayoutParams) bh8Var.getLayoutParams()).height = nm.M(28.0f) + i3;
            if (nm.S1()) {
                int M3 = nm.M(86.0f) * 10;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.q0.getLayoutParams();
                if (M3 < M) {
                    layoutParams2.width = M3;
                    layoutParams2.leftMargin = (M - M3) / 2;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.leftMargin = 0;
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void setEnhanceValue(float f) {
        this.K = f * 100.0f;
        d();
        int i = 0;
        while (true) {
            jh8 jh8Var = this.q0;
            if (i >= jh8Var.getChildCount()) {
                break;
            }
            View childAt = jh8Var.getChildAt(i);
            if ((childAt instanceof ug8) && RecyclerView.U(childAt) == this.b) {
                ((ug8) childAt).a(ki6.M0(2131751049, null), 0, this.K);
                break;
            }
            i++;
        }
        lk4 lk4Var = this.p0;
        if (lk4Var != null) {
            lk4Var.b(true, false, false);
        }
    }
}
