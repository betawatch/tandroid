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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ce8 extends FrameLayout implements oi4, khb {
    public final ImageView A0;
    public final ImageView B0;
    public final ImageView C0;
    public final Bitmap D0;
    public final int E;
    public final Bitmap E0;
    public final int F;
    public final Rect F0;
    public final int G;
    public final Matrix G0;
    public float H;
    public final Paint H0;
    public float I;
    public final int I0;
    public float J;
    public final stb J0;
    public float K;
    public int K0;
    public float L;
    public int L0;
    public float M;
    public float N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public int U;
    public float V;
    public boolean W;
    public boolean a;
    public final kx4 a0;
    public final boolean b;
    public float b0;
    public final int c;
    public PointF c0;
    public final int d;
    public float d0;
    public final int e;
    public float e0;
    public final int f;
    public os6 f0;
    public final FrameLayout g0;
    public final int h;
    public final TextView h0;
    public final TextView i0;
    public final TextureView j0;
    public final boolean k0;
    public final boolean l0;
    public mi4 m0;
    public final int n;
    public final be8 n0;
    public final FrameLayout o0;
    public final sd8 p0;
    public final ud8 q0;
    public final int r;
    public final TextView r0;
    public final int s;
    public final TextView s0;
    public final TextView t0;
    public final FrameLayout u0;
    public final RadioButton[] v0;
    public final int w;
    public final p28 w0;
    public final int x;
    public final boolean x0;
    public final int y;
    public final boolean y0;
    public byte z0;

    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v24 */
    public ce8(Context context, lkc lkcVar, Bitmap bitmap, Bitmap bitmap2, int i, os6 os6Var, p28 p28Var, int i2, boolean z, boolean z2, rm0 rm0Var, final stb stbVar) {
        super(context);
        ?? r13;
        kx4 kx4Var;
        this.v0 = new RadioButton[4];
        this.F0 = new Rect();
        this.G0 = new Matrix();
        this.H0 = new Paint(2);
        this.l0 = z2;
        this.J0 = stbVar;
        boolean z3 = context instanceof BubbleActivity;
        this.y0 = z3;
        this.w0 = p28Var;
        this.x0 = z;
        this.G = 0;
        final byte b = 1;
        if (i2 == 1) {
            this.G = 1;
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
        this.G = i3;
        this.w = r13 + 8;
        if (i2 == 2) {
            int i4 = r13 + 10;
            this.G = i4;
            this.n = i3;
            i3 = i4;
        }
        if (lkcVar == null) {
            int i5 = i3 + 1;
            this.G = i5;
            this.x = i3;
            i3 = i5;
        } else {
            this.x = -1;
        }
        this.y = i3;
        this.E = i3 + 1;
        this.G = i3 + 3;
        this.F = i3 + 2;
        if (os6Var != null) {
            this.H = os6Var.a;
            this.N = os6Var.b;
            this.I = os6Var.c;
            this.J = os6Var.d;
            this.K = os6Var.e;
            this.L = os6Var.f;
            this.M = os6Var.g;
            this.O = os6Var.h;
            this.P = os6Var.i;
            this.Q = os6Var.j;
            this.R = os6Var.k;
            this.S = os6Var.l;
            this.T = os6Var.m;
            this.U = os6Var.n;
            this.V = os6Var.o;
            kx4Var = os6Var.p;
            this.a0 = kx4Var;
            this.b0 = os6Var.q;
            this.c0 = os6Var.r;
            this.d0 = os6Var.s;
            this.W = os6Var.a();
            this.e0 = os6Var.t;
            this.f0 = os6Var;
        } else {
            kx4Var = new kx4();
            this.a0 = kx4Var;
            this.b0 = 0.35f;
            this.c0 = new PointF(0.5f, 0.5f);
            this.d0 = 0.15f;
            this.e0 = 1.5707964f;
            this.W = true;
        }
        this.D0 = bitmap;
        this.E0 = bitmap2;
        this.I0 = i;
        if (lkcVar != null) {
            this.j0 = lkcVar;
            lkcVar.setDelegate(new vd8(this));
        } else {
            this.k0 = true;
            qu5 qu5Var = new qu5((byte) 1, context, this);
            this.j0 = qu5Var;
            if (z2) {
                addView(qu5Var, sye.e(-1, -1, 51));
            }
            qu5Var.setVisibility(4);
            qu5Var.setSurfaceTextureListener(new yd8(this, z2, rm0Var));
        }
        sd8 sd8Var = new sd8(context);
        sd8Var.a = new PointF();
        sd8Var.d = new gsa();
        sd8Var.e = new PointF(0.5f, 0.5f);
        sd8Var.f = 0.15f;
        sd8Var.h = 0.35f;
        sd8Var.r = new RectF();
        sd8Var.y = 1.0f;
        sd8Var.G = true;
        Paint paint = new Paint(1);
        sd8Var.J = paint;
        Paint paint2 = new Paint(1);
        sd8Var.K = paint2;
        sd8Var.setWillNotDraw(false);
        paint.setColor(-1);
        paint2.setColor(-1);
        paint2.setStrokeWidth(pl.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        sd8Var.L = z3;
        this.p0 = sd8Var;
        sd8Var.setVisibility(4);
        if (z2) {
            addView(sd8Var, sye.e(-1, -1, 51));
        }
        sd8Var.setDelegate(new vd8(this));
        ud8 ud8Var = new ud8(context, kx4Var);
        this.q0 = ud8Var;
        ud8Var.setDelegate(new vd8(this));
        ud8Var.setVisibility(4);
        if (z2) {
            addView(ud8Var, sye.e(-1, -1, 51));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.g0 = frameLayout;
        addView(frameLayout, sye.e(-1, (!z2 ? 40 : 0) + es7.P2, 83));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setBackgroundColor(-16777216);
        frameLayout.addView(frameLayout2, sye.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(wtb.f0(-12763843, 0, -1));
        textView.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
        textView.setText(qf6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(pl.o());
        frameLayout2.addView(textView, sye.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.h0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = wtb.qg;
        uub.X(textView2, i6, stbVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(wtb.f0(-12763843, 0, -1));
        textView2.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
        textView2.setText(qf6.M0(2131751311, null).toUpperCase());
        textView2.setTypeface(pl.o());
        frameLayout2.addView(textView2, sye.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.addView(linearLayout, sye.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.A0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_photo_settings);
        uub.s(imageView, i6, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(wtb.f0(1090519039, 1, -1));
        linearLayout.addView(imageView, sye.o(56, 48));
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: wd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                stb stbVar2 = stbVar;
                ce8 ce8Var = this.b;
                switch (b3) {
                    case 0:
                        ce8Var.z0 = (byte) 0;
                        uub.s(ce8Var.A0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    case 1:
                        ce8Var.z0 = (byte) 1;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.B0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    default:
                        ce8Var.z0 = (byte) 2;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.C0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.c();
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.B0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_photo_blur);
        imageView2.setBackgroundDrawable(wtb.f0(1090519039, 1, -1));
        linearLayout.addView(imageView2, sye.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: wd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                stb stbVar2 = stbVar;
                ce8 ce8Var = this.b;
                switch (b3) {
                    case 0:
                        ce8Var.z0 = (byte) 0;
                        uub.s(ce8Var.A0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    case 1:
                        ce8Var.z0 = (byte) 1;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.B0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    default:
                        ce8Var.z0 = (byte) 2;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.C0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.c();
                        break;
                }
            }
        });
        if (lkcVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.C0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.msg_photo_curve);
        imageView3.setBackgroundDrawable(wtb.f0(1090519039, 1, -1));
        linearLayout.addView(imageView3, sye.o(56, 48));
        final byte b3 = 2;
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: wd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                stb stbVar2 = stbVar;
                ce8 ce8Var = this.b;
                switch (b32) {
                    case 0:
                        ce8Var.z0 = (byte) 0;
                        uub.s(ce8Var.A0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    case 1:
                        ce8Var.z0 = (byte) 1;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.B0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.C0.setColorFilter((ColorFilter) null);
                        ce8Var.c();
                        break;
                    default:
                        ce8Var.z0 = (byte) 2;
                        ce8Var.A0.setColorFilter((ColorFilter) null);
                        ce8Var.B0.setColorFilter((ColorFilter) null);
                        uub.s(ce8Var.C0, wtb.qg, stbVar2, PorterDuff.Mode.MULTIPLY);
                        ce8Var.c();
                        break;
                }
            }
        });
        be8 be8Var = new be8(context);
        this.n0 = be8Var;
        w86 w86Var = new w86();
        w86Var.i1(1);
        be8Var.setLayoutManager(w86Var);
        be8Var.setClipToPadding(false);
        be8Var.setOverScrollMode(2);
        be8Var.setAdapter(new q30(this, context, (byte) 11));
        frameLayout.addView(be8Var, sye.e(-1, (!z2 ? 60 : 0) + es7.E1, 51));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.u0 = frameLayout3;
        frameLayout3.setVisibility(4);
        frameLayout.addView(frameLayout3, sye.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout3.addView(linearLayout2, sye.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout4 = new FrameLayout(context);
            frameLayout4.setTag(Integer.valueOf(i7));
            this.v0[i7] = new RadioButton(context);
            this.v0[i7].setSize(pl.M(20.0f));
            frameLayout4.addView(this.v0[i7], sye.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = qf6.M0(2131751649, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.v0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = qf6.M0(2131751646, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.v0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = qf6.M0(2131751647, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.v0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = qf6.M0(2131751648, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.v0[i7].b(-12734994, -12734994);
            }
            frameLayout4.addView(textView3, sye.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout4, sye.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            final byte b4 = 0;
            frameLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: xd8
                public final /* synthetic */ ce8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b4;
                    ce8 ce8Var = this.b;
                    switch (b5) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            ce8Var.a0.a = intValue;
                            int i8 = 0;
                            while (i8 < 4) {
                                ce8Var.v0[i8].a(i8 == intValue, true);
                                i8++;
                            }
                            ce8Var.q0.invalidate();
                            break;
                        case 1:
                            ce8Var.U = 0;
                            ce8Var.e();
                            ce8Var.p0.setVisibility(4);
                            mi4 mi4Var = ce8Var.m0;
                            if (mi4Var != null) {
                                mi4Var.b(false, false, false);
                                break;
                            }
                            break;
                        case 2:
                            ce8Var.U = 1;
                            ce8Var.e();
                            sd8 sd8Var2 = ce8Var.p0;
                            sd8Var2.setVisibility(0);
                            sd8Var2.setType(1);
                            mi4 mi4Var2 = ce8Var.m0;
                            if (mi4Var2 != null) {
                                mi4Var2.b(false, false, false);
                                break;
                            }
                            break;
                        default:
                            ce8Var.U = 2;
                            ce8Var.e();
                            sd8 sd8Var3 = ce8Var.p0;
                            sd8Var3.setVisibility(0);
                            sd8Var3.setType(0);
                            mi4 mi4Var3 = ce8Var.m0;
                            if (mi4Var3 != null) {
                                mi4Var3.b(false, false, false);
                                break;
                            }
                            break;
                    }
                }
            });
            i7++;
        }
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.o0 = frameLayout5;
        frameLayout5.setVisibility(4);
        this.g0.addView(frameLayout5, sye.d(es7.C4, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.r0 = textView4;
        textView4.setCompoundDrawablePadding(pl.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(qf6.M0(2131753658, null));
        frameLayout5.addView(textView4, sye.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: xd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                ce8 ce8Var = this.b;
                switch (b5) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ce8Var.a0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            ce8Var.v0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        ce8Var.q0.invalidate();
                        break;
                    case 1:
                        ce8Var.U = 0;
                        ce8Var.e();
                        ce8Var.p0.setVisibility(4);
                        mi4 mi4Var = ce8Var.m0;
                        if (mi4Var != null) {
                            mi4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        ce8Var.U = 1;
                        ce8Var.e();
                        sd8 sd8Var2 = ce8Var.p0;
                        sd8Var2.setVisibility(0);
                        sd8Var2.setType(1);
                        mi4 mi4Var2 = ce8Var.m0;
                        if (mi4Var2 != null) {
                            mi4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        ce8Var.U = 2;
                        ce8Var.e();
                        sd8 sd8Var3 = ce8Var.p0;
                        sd8Var3.setVisibility(0);
                        sd8Var3.setType(0);
                        mi4 mi4Var3 = ce8Var.m0;
                        if (mi4Var3 != null) {
                            mi4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.s0 = textView5;
        textView5.setCompoundDrawablePadding(pl.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(qf6.M0(2131753657, null));
        frameLayout5.addView(textView5, sye.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        final byte b5 = 2;
        textView5.setOnClickListener(new View.OnClickListener(this) { // from class: xd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                ce8 ce8Var = this.b;
                switch (b52) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ce8Var.a0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            ce8Var.v0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        ce8Var.q0.invalidate();
                        break;
                    case 1:
                        ce8Var.U = 0;
                        ce8Var.e();
                        ce8Var.p0.setVisibility(4);
                        mi4 mi4Var = ce8Var.m0;
                        if (mi4Var != null) {
                            mi4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        ce8Var.U = 1;
                        ce8Var.e();
                        sd8 sd8Var2 = ce8Var.p0;
                        sd8Var2.setVisibility(0);
                        sd8Var2.setType(1);
                        mi4 mi4Var2 = ce8Var.m0;
                        if (mi4Var2 != null) {
                            mi4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        ce8Var.U = 2;
                        ce8Var.e();
                        sd8 sd8Var3 = ce8Var.p0;
                        sd8Var3.setVisibility(0);
                        sd8Var3.setType(0);
                        mi4 mi4Var3 = ce8Var.m0;
                        if (mi4Var3 != null) {
                            mi4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.t0 = textView6;
        textView6.setCompoundDrawablePadding(pl.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(qf6.M0(2131753659, null));
        frameLayout5.addView(textView6, sye.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        final byte b6 = 3;
        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: xd8
            public final /* synthetic */ ce8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                ce8 ce8Var = this.b;
                switch (b52) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ce8Var.a0.a = intValue;
                        int i8 = 0;
                        while (i8 < 4) {
                            ce8Var.v0[i8].a(i8 == intValue, true);
                            i8++;
                        }
                        ce8Var.q0.invalidate();
                        break;
                    case 1:
                        ce8Var.U = 0;
                        ce8Var.e();
                        ce8Var.p0.setVisibility(4);
                        mi4 mi4Var = ce8Var.m0;
                        if (mi4Var != null) {
                            mi4Var.b(false, false, false);
                            break;
                        }
                        break;
                    case 2:
                        ce8Var.U = 1;
                        ce8Var.e();
                        sd8 sd8Var2 = ce8Var.p0;
                        sd8Var2.setVisibility(0);
                        sd8Var2.setType(1);
                        mi4 mi4Var2 = ce8Var.m0;
                        if (mi4Var2 != null) {
                            mi4Var2.b(false, false, false);
                            break;
                        }
                        break;
                    default:
                        ce8Var.U = 2;
                        ce8Var.e();
                        sd8 sd8Var3 = ce8Var.p0;
                        sd8Var3.setVisibility(0);
                        sd8Var3.setType(0);
                        mi4 mi4Var3 = ce8Var.m0;
                        if (mi4Var3 != null) {
                            mi4Var3.b(false, false, false);
                            break;
                        }
                        break;
                }
            }
        });
        e();
        if (this.y0 || !z2) {
            return;
        }
        if (this.k0) {
            ((FrameLayout.LayoutParams) this.j0.getLayoutParams()).topMargin = pl.m;
        }
        ((FrameLayout.LayoutParams) this.q0.getLayoutParams()).topMargin = pl.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            mi4 mi4Var = this.m0;
            if (mi4Var != null) {
                mi4Var.b(false, false, false);
            }
        }
    }

    public final boolean a() {
        os6 os6Var = this.f0;
        float f = this.H;
        kx4 kx4Var = this.a0;
        return os6Var != null ? (f == os6Var.a && this.J == os6Var.d && this.Q == os6Var.j && this.I == os6Var.c && this.K == os6Var.e && this.L == os6Var.f && this.S == os6Var.l && this.R == os6Var.k && this.T == os6Var.m && this.V == os6Var.o && this.M == os6Var.g && this.N == os6Var.b && this.P == os6Var.i && this.O == os6Var.h && kx4Var.r()) ? false : true : (f == 0.0f && this.J == 0.0f && this.Q == 0.0f && this.I == 0.0f && this.K == 0.0f && this.L == 0.0f && this.S == 0.0f && this.R == 0.0f && this.T == 0.0f && this.V == 0.0f && this.M == 0.0f && this.N == 0.0f && this.P == 0 && this.O == 0 && kx4Var.r()) ? false : true;
    }

    public final void b() {
        boolean z = this.k0;
        TextureView textureView = this.j0;
        if (z) {
            mi4 mi4Var = this.m0;
            if (mi4Var != null) {
                mi4Var.postRunnable(new ki4(mi4Var, (byte) 0));
                this.m0 = null;
            }
            textureView.setVisibility(8);
            return;
        }
        if (textureView instanceof lkc) {
            lkc lkcVar = (lkc) textureView;
            os6 os6Var = this.f0;
            if (os6Var == null) {
                lkcVar.setDelegate(null);
                return;
            }
            mi4 mi4Var2 = this.m0;
            if (mi4Var2 != null) {
                mi4Var2.c(new oz3((Object) os6Var, (byte) 2));
            }
        }
    }

    public final void c() {
        byte b = this.z0;
        be8 be8Var = this.n0;
        ud8 ud8Var = this.q0;
        FrameLayout frameLayout = this.u0;
        FrameLayout frameLayout2 = this.o0;
        sd8 sd8Var = this.p0;
        if (b == 0) {
            sd8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            ud8Var.setVisibility(4);
            be8Var.setVisibility(0);
            return;
        }
        if (b == 1) {
            be8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            ud8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.U != 0) {
                sd8Var.setVisibility(0);
            }
            e();
            return;
        }
        if (b == 2) {
            be8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            sd8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            ud8Var.setVisibility(0);
            this.a0.a = 0;
            int i = 0;
            while (i < 4) {
                this.v0[i].a(i == 0, false);
                i++;
            }
        }
    }

    public final void d() {
        this.W = Math.abs(this.H) < 0.1f && Math.abs(this.N) < 0.1f && Math.abs(this.I) < 0.1f && Math.abs(this.J) < 0.1f && Math.abs(this.K) < 0.1f && Math.abs(this.L) < 0.1f && Math.abs(this.M) < 0.1f && this.O == 0 && this.P == 0 && Math.abs(this.Q) < 0.1f && Math.abs(this.R) < 0.1f && Math.abs(this.S) < 0.1f && Math.abs(this.T) < 0.1f && this.U == 0 && Math.abs(this.V) < 0.1f && this.a0.r();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TextureView textureView;
        boolean drawChild = super.drawChild(canvas, view, j);
        p28 p28Var = this.w0;
        if (p28Var != null && view == (textureView = this.j0)) {
            canvas.save();
            canvas.translate(textureView.getLeft(), textureView.getTop());
            Bitmap bitmap = this.E0;
            if (bitmap != null && textureView.getVisibility() == 0) {
                int measuredWidth = textureView.getMeasuredWidth();
                int measuredHeight = textureView.getMeasuredHeight();
                Rect rect = this.F0;
                rect.set(0, 0, measuredWidth, measuredHeight);
                Paint paint = this.H0;
                int i = this.I0;
                if (i != 0) {
                    Matrix matrix = this.G0;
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
            float measuredWidth2 = textureView.getMeasuredWidth() / p28Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            p28Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        int i = this.U;
        TextView textView = this.t0;
        TextView textView2 = this.s0;
        stb stbVar = this.J0;
        TextView textView3 = this.r0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_off).mutate();
            int i2 = wtb.qg;
            uub.x(this, mutate, i2, stbVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(wtb.v0(i2, stbVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_radial, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_linear, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_off, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_radial).mutate();
            int i3 = wtb.qg;
            uub.x(this, mutate2, i3, stbVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(wtb.v0(i3, stbVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_linear, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_off, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.msg_blur_radial, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(R.drawable.msg_blur_linear).mutate();
            int i4 = wtb.qg;
            uub.x(this, mutate3, i4, stbVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(wtb.v0(i4, stbVar));
        }
        d();
    }

    @Override // oi4
    public final ByteBuffer g() {
        kx4 kx4Var = this.a0;
        kx4Var.c();
        return (ByteBuffer) kx4Var.f;
    }

    public Bitmap getBitmap() {
        mi4 mi4Var = this.m0;
        if (mi4Var == null || !mi4Var.f || !mi4Var.isAlive()) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            if (mi4Var.postRunnable(new ph4((Object) mi4Var, (Object) bitmapArr, (Object) countDownLatch, (byte) 2))) {
                countDownLatch.await();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        return bitmapArr[0];
    }

    @Override // oi4
    public float getBlurAngle() {
        return this.e0;
    }

    public sd8 getBlurControl() {
        return this.p0;
    }

    @Override // oi4
    public float getBlurExcludeBlurSize() {
        return this.d0;
    }

    @Override // oi4
    public PointF getBlurExcludePoint() {
        return this.c0;
    }

    @Override // oi4
    public float getBlurExcludeSize() {
        return this.b0;
    }

    @Override // oi4
    public int getBlurType() {
        return this.U;
    }

    public TextView getCancelTextView() {
        return this.i0;
    }

    @Override // oi4
    public float getContrastValue() {
        return a10.B(this.J, 100.0f, 0.3f, 1.0f);
    }

    public ud8 getCurveControl() {
        return this.q0;
    }

    public TextView getDoneTextView() {
        return this.h0;
    }

    @Override // oi4
    public float getEnhanceValue() {
        return this.H / 100.0f;
    }

    @Override // oi4
    public float getExposureValue() {
        return this.I / 100.0f;
    }

    @Override // oi4
    public float getFadeValue() {
        return this.M / 100.0f;
    }

    @Override // oi4
    public float getGrainValue() {
        return (this.T / 100.0f) * 0.04f;
    }

    @Override // oi4
    public float getHighlightsValue() {
        return a10.z(this.Q, 0.75f, 100.0f, 100.0f);
    }

    public TextureView getMyTextureView() {
        if (!this.k0 || this.l0) {
            return null;
        }
        return this.j0;
    }

    @Override // oi4
    public float getSaturationValue() {
        float f = this.L / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    public os6 getSavedFilterState() {
        os6 os6Var = new os6();
        os6Var.a = this.H;
        os6Var.c = this.I;
        os6Var.d = this.J;
        os6Var.e = this.K;
        os6Var.f = this.L;
        os6Var.g = this.M;
        os6Var.b = this.N;
        os6Var.h = this.O;
        os6Var.i = this.P;
        os6Var.j = this.Q;
        os6Var.k = this.R;
        os6Var.l = this.S;
        os6Var.m = this.T;
        os6Var.n = this.U;
        os6Var.o = this.V;
        os6Var.p = this.a0;
        os6Var.q = this.b0;
        os6Var.r = this.c0;
        os6Var.s = this.d0;
        os6Var.t = this.e0;
        this.f0 = os6Var;
        return os6Var;
    }

    @Override // oi4
    public float getShadowsValue() {
        return a10.z(this.R, 0.55f, 100.0f, 100.0f);
    }

    @Override // oi4
    public float getSharpenValue() {
        return a10.B(this.V, 100.0f, 0.6f, 0.11f);
    }

    @Override // oi4
    public float getSoftenSkinValue() {
        return this.N / 100.0f;
    }

    @Override // oi4
    public int getTintHighlightsColor() {
        return this.P;
    }

    @Override // oi4
    public float getTintHighlightsIntensityValue() {
        return this.P == 0 ? 0.0f : 0.5f;
    }

    @Override // oi4
    public int getTintShadowsColor() {
        return this.O;
    }

    @Override // oi4
    public float getTintShadowsIntensityValue() {
        return this.O == 0 ? 0.0f : 0.5f;
    }

    public FrameLayout getToolsView() {
        return this.g0;
    }

    public Bitmap getUiBlurBitmap() {
        wm0 wm0Var;
        mi4 mi4Var = this.m0;
        if (mi4Var == null || (wm0Var = mi4Var.J) == null) {
            return null;
        }
        synchronized (wm0Var.n) {
            if (wm0Var.q) {
                return wm0Var.p;
            }
            return null;
        }
    }

    @Override // oi4
    public float getVignetteValue() {
        return this.S / 100.0f;
    }

    @Override // oi4
    public float getWarmthValue() {
        return this.K / 100.0f;
    }

    @Override // khb
    public final boolean h(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            TextureView textureView = this.j0;
            if (textureView instanceof lkc) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                jb9 jb9Var = ((lkc) textureView).c;
                float f = jb9Var.a;
                if (x >= f && x <= f + jb9Var.c) {
                    float f2 = jb9Var.b;
                    if (y >= f2 && y <= f2 + jb9Var.d) {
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

    @Override // oi4
    public final boolean l() {
        return this.a || this.W;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float width;
        int height;
        float ceil;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.l0) {
            int M = size - pl.M(28.0f);
            int M2 = pl.M(214.0f);
            boolean z = this.y0;
            int i3 = size2 - (M2 + (!z ? pl.m : 0));
            TextureView textureView = this.j0;
            Bitmap bitmap = this.D0;
            if (bitmap != null) {
                int i4 = this.I0 % 360;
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
            int ceil2 = (int) Math.ceil(((f2 - f) / 2.0f) + pl.M(14.0f));
            int ceil3 = (int) Math.ceil(((f3 - ceil) / 2.0f) + pl.M(14.0f) + (!z ? pl.m : 0));
            int i5 = (int) f;
            int i6 = (int) ceil;
            if (this.k0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textureView.getLayoutParams();
                layoutParams.leftMargin = ceil2;
                layoutParams.topMargin = ceil3;
                layoutParams.width = i5;
                layoutParams.height = i6;
            }
            float f4 = ceil2;
            float f5 = ceil3 - (!z ? pl.m : 0);
            float f6 = i5;
            float f7 = i6;
            ud8 ud8Var = this.q0;
            jb9 jb9Var = ud8Var.e;
            jb9Var.a = f4;
            jb9Var.b = f5;
            jb9Var.c = f6;
            jb9Var.d = f7;
            sd8 sd8Var = this.p0;
            gsa gsaVar = sd8Var.d;
            gsaVar.a = f6;
            gsaVar.b = f7;
            ((FrameLayout.LayoutParams) sd8Var.getLayoutParams()).height = pl.M(38.0f) + i3;
            ((FrameLayout.LayoutParams) ud8Var.getLayoutParams()).height = pl.M(28.0f) + i3;
            if (pl.Q1()) {
                int M3 = pl.M(86.0f) * 10;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.n0.getLayoutParams();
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

    @Override // oi4
    public final boolean r() {
        return !this.a0.r();
    }

    public void setEnhanceValue(float f) {
        this.H = f * 100.0f;
        d();
        int i = 0;
        while (true) {
            be8 be8Var = this.n0;
            if (i >= be8Var.getChildCount()) {
                break;
            }
            View childAt = be8Var.getChildAt(i);
            if ((childAt instanceof nd8) && RecyclerView.S(childAt) == this.b) {
                ((nd8) childAt).a(qf6.M0(2131751083, null), 0, this.H);
                break;
            }
            i++;
        }
        mi4 mi4Var = this.m0;
        if (mi4Var != null) {
            mi4Var.b(true, false, false);
        }
    }
}
