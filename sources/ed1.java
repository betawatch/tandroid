// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class ed1 extends vc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public hsb A1;
    public mkc B1;
    public mkc C1;
    public cd1 D1;
    public float E1;
    public float F1;
    public final zm G1;
    public final zm H1;
    public final zm I1;
    public final zm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final ad1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final uc1 U0;
    public sy5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final dd1 a1;
    public final zn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final kl0 h1;
    public final kl0 i1;
    public final Drawable j1;
    public float k1;
    public final zm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final zm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public hsb x1;
    private Path y1;
    public Paint z1;

    public ed1(Activity activity, FrameLayout frameLayout, kua kuaVar, FrameLayout frameLayout2, b83 b83Var, wm0 wm0Var) {
        super(activity, frameLayout, kuaVar, frameLayout2, b83Var, wm0Var);
        this.W0 = true;
        byte b = 0;
        this.X0 = 0;
        ajb ajbVar = (ajb) this;
        this.a1 = new dd1(ajbVar, ajbVar);
        zn znVar = new zn(false, true, true);
        this.b1 = znVar;
        n63 n63Var = n63.f;
        znVar.n(0.16f, 50L, n63Var);
        znVar.w(ul.M(15.0f));
        znVar.x(ul.o());
        znVar.t("0:00.0", true, true);
        znVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        kl0 kl0Var = new kl0(11, 360928);
        this.h1 = kl0Var;
        kl0 kl0Var2 = new kl0(12, 360928);
        this.i1 = kl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        kl0Var.a = ul.M(47.0f);
        kl0Var.b = ul.M(55.0f);
        kl0Var.b();
        kl0Var2.a = ul.M(47.0f);
        kl0Var2.b = ul.M(55.0f);
        kl0Var2.b();
        this.j1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.l1 = new zm(new ad1(ajbVar, b), 200L, n63Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        ad1 ad1Var = new ad1(ajbVar, b);
        n63 n63Var2 = n63.h;
        this.s1 = new zm(ad1Var, 350L, n63Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new zm(this, 0L, 350L, n63Var2);
        this.H1 = new zm(new ad1(ajbVar, b), 420L, n63Var2, 0);
        this.I1 = new zm(this, 0L, 350L, n63Var2);
        this.J1 = new zm(new ad1(ajbVar, b), 350L, n63Var2, 0);
        this.P1 = new ad1(ajbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(svb.f0(1090519039, 1, ul.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(fg6.M0(2131754731, null));
        addView(imageView, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new x91(ajbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        uc1 uc1Var = new uc1(5);
        this.U0 = uc1Var;
        imageView2.setImageDrawable(uc1Var);
        imageView2.setBackground(svb.f0(1090519039, 1, ul.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(fg6.M0(2131744186, null));
        A(86400, false);
        addView(imageView2, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(ajbVar, frameLayout, b83Var, (byte) 13));
    }

    public final void A(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 2;
                break;
            } else if (Q1[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (this.X0 == i2) {
            return;
        }
        this.X0 = i2;
        this.U0.f(i / 3600, false, z);
    }

    public final void B() {
        if (this.Z0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = fg6.M0(2131744094, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744095, null);
            alertDialog$Builder.j(fg6.M0(2131745996, null), new wh0(this, (byte) 27));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, this.a);
            }
        }
    }

    @Override // vc1
    public final int b() {
        return 36;
    }

    @Override // vc1
    public final void c(boolean z) {
        int i = (z || !this.W0) ? 8 : 0;
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        this.S0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // vc1
    public final void d(boolean z) {
        if (z) {
            return;
        }
        this.T0.setVisibility(this.W0 ? 0 : 8);
        this.S0.setVisibility(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.N1 == false) goto L66;
     */
    @Override // vc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cd1 cd1Var;
        Drawable drawable;
        if (this.O1 && (cd1Var = this.D1) != null && cd1Var.a != null && (drawable = this.Y0) != null) {
            RectF rectF = ul.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-ul.M(12.0f), -ul.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!ul.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
                    i++;
                } else if (motionEvent.getAction() == 0 || motionEvent.getActionMasked() == 5) {
                    this.D1.a.switchCamera();
                    Drawable drawable2 = this.Y0;
                    if (drawable2 instanceof AnimatedVectorDrawable) {
                        ((AnimatedVectorDrawable) drawable2).start();
                    }
                }
            }
        }
        RectF rectF2 = ul.P;
        ImageView imageView = this.S0;
        rectF2.set(imageView.getX(), imageView.getY(), imageView.getX() + imageView.getMeasuredWidth(), imageView.getY() + imageView.getMeasuredHeight());
        if (!this.N1 && (this.Z0 || this.p0 || !rectF2.contains(motionEvent.getX(), motionEvent.getY()))) {
            if (this.O1 && this.M1) {
                if (this.u1.contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, true);
                    this.N1 = false;
                    return true;
                }
            }
            if (this.O1) {
                if (this.t1.contains(motionEvent.getX(), motionEvent.getY()) || getBounds().contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, false);
                    this.N1 = false;
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        byte b = 2;
        dd1 dd1Var = this.a1;
        ad1 ad1Var = this.P1;
        if (action != 0) {
            if (motionEvent.getAction() == 2) {
                if (!this.K1) {
                    this.c1 = Utilities.i((this.E1 - motionEvent.getX()) / (getWidth() * 0.35f), 1.0f, 0.0f);
                    float i2 = Utilities.i((this.F1 - motionEvent.getY()) / (getWidth() * 0.3f), 1.0f, 0.0f);
                    this.d1 = i2;
                    boolean z = this.M1;
                    if (!z && !this.K1 && this.c1 >= 1.0f) {
                        this.K1 = true;
                        this.O1 = false;
                        imageView.setVisibility(4);
                        this.T0.setVisibility(4);
                        dd1Var.g = true;
                        d99 d99Var = dd1Var.h;
                        d99Var.P(true, 0.0f);
                        if (dd1Var.f) {
                            d99Var.start();
                        }
                        cd1 cd1Var2 = this.D1;
                        if (cd1Var2 != null) {
                            cd1Var2.y = true;
                            ul.r(cd1Var2.h);
                            CameraController.getInstance().stopVideoRecording(cd1Var2.a.getCameraSessionRecording(), false, false);
                            cd1Var2.a(false);
                        }
                        ul.f3(ad1Var, 800L);
                    } else if (!z && !this.K1 && i2 >= 1.0f && this.c1 < 0.4f) {
                        this.M1 = true;
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                    }
                    invalidate();
                    n();
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (!this.K1 && !this.M1) {
                    z(false, false);
                }
                this.N1 = false;
            }
            return this.N1;
        }
        if (this.O1) {
            this.N1 = false;
            z(false, false);
            return true;
        }
        this.N1 = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        ajb ajbVar = (ajb) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        kjb kjbVar = ajbVar.S1;
        if (!isCameraAllowed ? false : kjbVar.Z()) {
            ul.r(ad1Var);
            this.E1 = motionEvent.getX();
            this.F1 = motionEvent.getY();
            this.k1 = 0.0f;
            this.c1 = 0.0f;
            this.G1.e(true, 0.0f);
            this.H1.e(true, 0.0f);
            this.K1 = false;
            this.L1 = false;
            this.M1 = false;
            dd1Var.g = false;
            d99 d99Var2 = dd1Var.h;
            d99Var2.stop();
            d99Var2.P(true, 0.0f);
            this.O1 = true;
            this.e1 = System.currentTimeMillis();
            this.K0 = true;
            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            cd1 cd1Var3 = new cd1(this, getContext());
            this.D1 = cd1Var3;
            cd1 cd1Var4 = kjbVar.r1;
            if (cd1Var4 != null) {
                cd1Var4.a(true);
            }
            zib zibVar = kjbVar.Y0;
            if (zibVar != null) {
                zibVar.P = true;
                zibVar.b();
                zib zibVar2 = kjbVar.Y0;
                zibVar2.m(0L);
                e0c e0cVar = zibVar2.G;
                if (e0cVar != null) {
                    e0cVar.setProgress(0L);
                }
            }
            cd1Var3.n = new tp0(ajbVar, cd1Var3, (byte) 6);
            cd1Var3.r = new ad1(ajbVar, b);
            xib xibVar = kjbVar.i0;
            kjbVar.r1 = cd1Var3;
            xibVar.addView(cd1Var3, n0f.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // vc1
    public int getCaptionDefaultLimit() {
        return qh7.s1(this.V).n4.t1.f();
    }

    @Override // vc1
    public int getCaptionPremiumLimit() {
        return qh7.s1(this.V).n4.u1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // vc1
    public final void j(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        float f3;
        Paint paint;
        float f4;
        String str;
        Canvas canvas2;
        Canvas canvas3 = canvas;
        if (this.D1 != null) {
            float d = this.G1.d(this.K1);
            float d2 = this.I1.d(this.M1);
            if (this.e1 <= 0) {
                this.e1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin(((System.currentTimeMillis() - this.e1) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + ul.M(21.0f);
            float M2 = rectF.bottom - ul.M(20.0f);
            dd1 dd1Var = this.a1;
            dd1Var.setBounds((int) (M - ul.M(12.0f)), (int) (M2 - ul.M(12.0f)), (int) (M + ul.M(12.0f)), (int) (M2 + ul.M(12.0f)));
            dd1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + ul.M(33.3f)) - (ul.M(10.0f) * d));
            int M4 = (int) ((rectF.bottom - ul.M(20.0f)) - ul.M(9.0f));
            int M5 = (int) (rectF.left + ul.M(133.3f));
            int M6 = (int) ((rectF.bottom - ul.M(20.0f)) + ul.M(9.0f));
            zn znVar = this.b1;
            znVar.setBounds(M3, M4, M5, M6);
            long b = this.D1.b();
            int i = (int) (b / 1000);
            int i2 = (int) ((b - (i * 1000)) / 100);
            int i3 = i / 60;
            int i4 = i % 60;
            StringBuilder sb = new StringBuilder();
            sb.append(i3);
            sb.append(":");
            sb.append(i4 < 10 ? "0" : "");
            sb.append(i4);
            sb.append(".");
            sb.append(i2);
            znVar.t(sb.toString(), true, true);
            znVar.C = (int) ((1.0f - d) * 255.0f);
            znVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, yt7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new hsb(fg6.M0(2131744986, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(ul.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, ul.M(5.0f));
                    this.y1.lineTo(ul.M(3.83f), ul.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(ul.M(1.33f));
                this.x1.p = (int) ((rectF.width() - ul.M(116.0f)) - znVar.c());
                float B = ez6.B(1.0f, this.c1, ul.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + ul.M(11.33f)) / 2.0f)) - (ul.T1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int r1 = svb.r1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - ul.M(5.0f));
                this.z1.setColor(r1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.x1.c(B + ul.M(11.33f), rectF.centerY(), 1.0f, r1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                hsb hsbVar = this.A1;
                if (hsbVar == null) {
                    hsbVar = new hsb(fg6.M0(2131752544, str), f4, ul.o());
                    this.A1 = hsbVar;
                }
                hsbVar.p = (int) ((rectF.width() - ul.M(116.0f)) - znVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, svb.r1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.u1.set(width - ul.M(f), rectF.top, this.A1.j() + width + ul.M(f), rectF.bottom);
            } else {
                canvas2 = canvas;
            }
            if (paint != null) {
                canvas2.drawRect(rectF, paint);
                canvas2.restore();
            }
            invalidate();
        }
    }

    @Override // vc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.K1;
        zm zmVar = this.H1;
        float d = zmVar.d(z);
        boolean z2 = this.M1;
        zm zmVar2 = this.J1;
        float d2 = zmVar2.d(z2);
        float e = this.l1.e(false, this.k1);
        float f5 = 1.0f - d;
        float A = xg4.A(1.0f, this.c1, ul.M(30.0f) * e, ul.M(41.0f)) * f5 * f;
        float T1 = ul.T1(ez6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - ul.M(20.0f)), rectF.left + ul.M(20.0f), d);
        float M = rectF.bottom - ul.M(20.0f);
        boolean e2 = wc6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            float M2 = ul.M(47.0f);
            kl0 kl0Var = this.h1;
            kl0Var.a = M2;
            Paint paint2 = kl0Var.d;
            f2 = 0.0f;
            kl0Var.b = (ul.M(15.0f) * 0.6f) + ul.M(47.0f);
            float M3 = ul.M(50.0f);
            f3 = d2;
            kl0 kl0Var2 = this.i1;
            kl0Var2.a = M3;
            Paint paint3 = kl0Var2.d;
            f4 = f5;
            kl0Var2.b = (ul.M(12.0f) * 0.6f) + ul.M(50.0f);
            kl0Var2.e(e, 1.01f);
            kl0Var.e(e, 1.02f);
            paint3.setColor(svb.r1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = A / kl0Var2.a;
            canvas.scale(f6, f6, T1, M);
            kl0Var2.a(T1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(svb.r1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = A / kl0Var.a;
            canvas.scale(f7, f7, T1, M);
            kl0Var.a(T1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(A, ul.M(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(T1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(T1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        drawable.setBounds((int) (T1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + T1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.L1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (ul.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = ul.P;
            rectF2.set(T1 - O, M - O, T1 + O, M + O);
            canvas.drawRoundRect(rectF2, ul.M(5.33f), ul.M(5.33f), this.f1);
        }
        canvas.restore();
        float f9 = zmVar.c;
        float f10 = zmVar2.c;
        float z3 = xg4.z(1.0f, f9, ul.T1(this.s1.d(this.c1 < 0.4f), f2, f10), f);
        float M4 = rectF.right - ul.M(20.0f);
        float W1 = (ul.W1(f10, ul.M(50.0f), ul.M(36.0f)) * z3) / 2.0f;
        float f11 = 1.0f - f10;
        float T12 = ul.T1(((rectF.bottom - ul.M(80.0f)) - W1) - ((ul.M(120.0f) * this.d1) * f11), rectF.bottom - ul.M(20.0f), 1.0f - z3);
        float M5 = (ul.M(36.0f) * z3) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M4 - M5, T12 - W1, M5 + M4, W1 + T12);
        float W12 = ul.W1(f10, ul.M(18.0f), ul.M(14.0f));
        float M6 = ul.M(1.0f);
        float M7 = ul.M(0.66f);
        int r1 = svb.r1(z3, TLObject.FLAG_29);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(M6, 0.0f, M7, r1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, W12, W12, paint4);
        Paint c = this.S.c(z3);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * z3));
            canvas.drawRoundRect(rectF3, W12, W12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, W12, W12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z3));
            canvas.drawRoundRect(rectF3, W12, W12, paint6);
        }
        canvas.save();
        canvas.scale(z3, z3, M4, T12);
        int r12 = svb.r1(z3, -1);
        Paint paint7 = this.q1;
        paint7.setColor(r12);
        int r13 = svb.r1(z3 * f11, -1);
        Paint paint8 = this.r1;
        paint8.setColor(r13);
        float W13 = ul.W1(f10, ul.M(15.33f), ul.M(13.0f));
        float W14 = ul.W1(f10, ul.M(12.66f), ul.M(13.0f));
        float M8 = (ul.M(4.0f) * f11) + T12;
        canvas.rotate(this.d1 * 12.0f * f11, M4, M8);
        float f12 = W13 / 2.0f;
        float f13 = W14 / 2.0f;
        float f14 = M8 - f13;
        RectF rectF4 = this.v1;
        rectF4.set(M4 - f12, f14, f12 + M4, M8 + f13);
        canvas.drawRoundRect(rectF4, ul.M(3.66f), ul.M(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f11, M4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, M4, f14);
            this.w1.rewind();
            float M9 = ul.M(4.33f);
            float M10 = f14 - ul.M(3.66f);
            float f15 = M4 + M9;
            this.w1.moveTo(f15, ul.M(3.66f) + M10);
            this.w1.lineTo(f15, M10);
            RectF rectF5 = ul.P;
            float f16 = M4 - M9;
            rectF5.set(f16, M10 - M9, f15, M9 + M10);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f16, (ul.T1(ul.T1(0.4f, 0.0f, this.d1), 1.0f, f10) * ul.M(3.66f)) + M10);
            paint8.setStrokeWidth(ul.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            zm zmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || zmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, ul.M(21.0f), ul.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || zmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ul.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || zmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ul.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.Y0;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(R.drawable.avd_flip);
            this.Y0 = drawable2;
        }
        drawable2.setAlpha((int) (f8 * f4));
        float timelineHeight = getTimelineHeight();
        this.Y0.setBounds(ul.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - ul.M(48.0f)), (int) (rectF.left + ul.M(40.0f)), (int) ((rectF.top - timelineHeight) - ul.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override // vc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dd1 dd1Var = this.a1;
        d99 d99Var = dd1Var.h;
        dd1Var.f = true;
        if (dd1Var.g) {
            d99Var.start();
        }
        d99Var.N(dd1Var.i);
    }

    @Override // vc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dd1 dd1Var = this.a1;
        dd1Var.f = false;
        d99 d99Var = dd1Var.h;
        d99Var.stop();
        d99Var.N(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        imageView.setContentDescription(fg6.M0(z ? 2131754783 : 2131754731, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(mkc mkcVar) {
        this.B1 = mkcVar;
    }

    public void setOnPremiumHint(mkc mkcVar) {
        this.C1 = mkcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.W0 = z;
        this.T0.setVisibility((!z || this.p0) ? 8 : 0);
    }

    @Override // vc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        ul.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        int M = (int) ((getBounds().right - ul.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        this.K0 = false;
        this.L0 = M;
        invalidate();
        cd1 cd1Var = this.D1;
        if (cd1Var != null) {
            if (!z) {
                if (z2) {
                    cd1Var.y = true;
                    ul.r(cd1Var.h);
                    CameraController.getInstance().stopVideoRecording(cd1Var.a.getCameraSessionRecording(), false, false);
                    cd1Var.a(false);
                } else {
                    cd1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
