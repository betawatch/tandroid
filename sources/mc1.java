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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class mc1 extends dc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public upb A1;
    public vhc B1;
    public vhc C1;
    public kc1 D1;
    public float E1;
    public float F1;
    public final lm G1;
    public final lm H1;
    public final lm I1;
    public final lm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final ic1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final cc1 U0;
    public hx5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final lc1 a1;
    public final gn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final rk0 h1;
    public final rk0 i1;
    public final Drawable j1;
    public float k1;
    public final lm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final lm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public upb x1;
    private Path y1;
    public Paint z1;

    public mc1(Activity activity, FrameLayout frameLayout, wra wraVar, FrameLayout frameLayout2, d73 d73Var, em0 em0Var) {
        super(activity, frameLayout, wraVar, frameLayout2, d73Var, em0Var);
        this.W0 = true;
        byte b = 0;
        this.X0 = 0;
        lgb lgbVar = (lgb) this;
        this.a1 = new lc1(lgbVar, lgbVar);
        gn gnVar = new gn(false, true, true);
        this.b1 = gnVar;
        q53 q53Var = q53.f;
        gnVar.n(0.16f, 50L, q53Var);
        gnVar.w(gl.M(15.0f));
        gnVar.x(gl.o());
        gnVar.t("0:00.0", true, true);
        gnVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        rk0 rk0Var = new rk0(11, 360928);
        this.h1 = rk0Var;
        rk0 rk0Var2 = new rk0(12, 360928);
        this.i1 = rk0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        rk0Var.a = gl.M(47.0f);
        rk0Var.b = gl.M(55.0f);
        rk0Var.b();
        rk0Var2.a = gl.M(47.0f);
        rk0Var2.b = gl.M(55.0f);
        rk0Var2.b();
        this.j1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.l1 = new lm(new ic1(lgbVar, b), 200L, q53Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        ic1 ic1Var = new ic1(lgbVar, b);
        q53 q53Var2 = q53.h;
        this.s1 = new lm(ic1Var, 350L, q53Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new lm(this, 0L, 350L, q53Var2);
        this.H1 = new lm(new ic1(lgbVar, b), 420L, q53Var2, 0);
        this.I1 = new lm(this, 0L, 350L, q53Var2);
        this.J1 = new lm(new ic1(lgbVar, b), 350L, q53Var2, 0);
        this.P1 = new ic1(lgbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(etb.f0(1090519039, 1, gl.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ue6.M0(2131754731, null));
        addView(imageView, vxe.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new f91(lgbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        cc1 cc1Var = new cc1(5);
        this.U0 = cc1Var;
        imageView2.setImageDrawable(cc1Var);
        imageView2.setBackground(etb.f0(1090519039, 1, gl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(ue6.M0(2131744234, null));
        A(86400, false);
        addView(imageView2, vxe.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(lgbVar, frameLayout, d73Var, (byte) 13));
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
            String M0 = ue6.M0(2131744142, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131744143, null);
            alertDialog$Builder.j(ue6.M0(2131746038, null), new ng0(this, (byte) 28));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, this.a);
            }
        }
    }

    @Override // dc1
    public final int b() {
        return 36;
    }

    @Override // dc1
    public final void c(boolean z) {
        int i = (z || !this.W0) ? 8 : 0;
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        this.S0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // dc1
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
    @Override // dc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var;
        Drawable drawable;
        if (this.O1 && (kc1Var = this.D1) != null && kc1Var.a != null && (drawable = this.Y0) != null) {
            RectF rectF = gl.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-gl.M(12.0f), -gl.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!gl.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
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
        RectF rectF2 = gl.P;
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
        lc1 lc1Var = this.a1;
        ic1 ic1Var = this.P1;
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
                        lc1Var.g = true;
                        t69 t69Var = lc1Var.h;
                        t69Var.O(true, 0.0f);
                        if (lc1Var.f) {
                            t69Var.start();
                        }
                        kc1 kc1Var2 = this.D1;
                        if (kc1Var2 != null) {
                            kc1Var2.y = true;
                            gl.r(kc1Var2.h);
                            CameraController.getInstance().stopVideoRecording(kc1Var2.a.getCameraSessionRecording(), false, false);
                            kc1Var2.a(false);
                        }
                        gl.e3(ic1Var, 800L);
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
        lgb lgbVar = (lgb) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        vgb vgbVar = lgbVar.S1;
        if (!isCameraAllowed ? false : vgbVar.Z()) {
            gl.r(ic1Var);
            this.E1 = motionEvent.getX();
            this.F1 = motionEvent.getY();
            this.k1 = 0.0f;
            this.c1 = 0.0f;
            this.G1.e(true, 0.0f);
            this.H1.e(true, 0.0f);
            this.K1 = false;
            this.L1 = false;
            this.M1 = false;
            lc1Var.g = false;
            t69 t69Var2 = lc1Var.h;
            t69Var2.stop();
            t69Var2.O(true, 0.0f);
            this.O1 = true;
            this.e1 = System.currentTimeMillis();
            this.K0 = true;
            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            kc1 kc1Var3 = new kc1(this, getContext());
            this.D1 = kc1Var3;
            kc1 kc1Var4 = vgbVar.r1;
            if (kc1Var4 != null) {
                kc1Var4.a(true);
            }
            kgb kgbVar = vgbVar.Y0;
            if (kgbVar != null) {
                kgbVar.P = true;
                kgbVar.b();
                kgb kgbVar2 = vgbVar.Y0;
                kgbVar2.m(0L);
                pxb pxbVar = kgbVar2.G;
                if (pxbVar != null) {
                    pxbVar.setProgress(0L);
                }
            }
            kc1Var3.n = new bp0(lgbVar, kc1Var3, (byte) 6);
            kc1Var3.r = new ic1(lgbVar, b);
            igb igbVar = vgbVar.i0;
            vgbVar.r1 = kc1Var3;
            igbVar.addView(kc1Var3, vxe.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // dc1
    public int getCaptionDefaultLimit() {
        return fg7.s1(this.V).l4.r1.f();
    }

    @Override // dc1
    public int getCaptionPremiumLimit() {
        return fg7.s1(this.V).l4.s1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // dc1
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
            float M = rectF.left + gl.M(21.0f);
            float M2 = rectF.bottom - gl.M(20.0f);
            lc1 lc1Var = this.a1;
            lc1Var.setBounds((int) (M - gl.M(12.0f)), (int) (M2 - gl.M(12.0f)), (int) (M + gl.M(12.0f)), (int) (M2 + gl.M(12.0f)));
            lc1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + gl.M(33.3f)) - (gl.M(10.0f) * d));
            int M4 = (int) ((rectF.bottom - gl.M(20.0f)) - gl.M(9.0f));
            int M5 = (int) (rectF.left + gl.M(133.3f));
            int M6 = (int) ((rectF.bottom - gl.M(20.0f)) + gl.M(9.0f));
            gn gnVar = this.b1;
            gnVar.setBounds(M3, M4, M5, M6);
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
            gnVar.t(sb.toString(), true, true);
            gnVar.C = (int) ((1.0f - d) * 255.0f);
            gnVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, or7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new upb(ue6.M0(2131745031, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(gl.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, gl.M(5.0f));
                    this.y1.lineTo(gl.M(3.83f), gl.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(gl.M(1.33f));
                this.x1.p = (int) ((rectF.width() - gl.M(116.0f)) - gnVar.c());
                float B = rw6.B(1.0f, this.c1, gl.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + gl.M(11.33f)) / 2.0f)) - (gl.S1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int p1 = etb.p1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - gl.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.x1.c(B + gl.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                upb upbVar = this.A1;
                if (upbVar == null) {
                    upbVar = new upb(ue6.M0(2131752543, str), f4, gl.o());
                    this.A1 = upbVar;
                }
                upbVar.p = (int) ((rectF.width() - gl.M(116.0f)) - gnVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, etb.p1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.u1.set(width - gl.M(f), rectF.top, this.A1.j() + width + gl.M(f), rectF.bottom);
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

    @Override // dc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.K1;
        lm lmVar = this.H1;
        float d = lmVar.d(z);
        boolean z2 = this.M1;
        lm lmVar2 = this.J1;
        float d2 = lmVar2.d(z2);
        float e = this.l1.e(false, this.k1);
        float f5 = 1.0f - d;
        float A = nf4.A(1.0f, this.c1, gl.M(30.0f) * e, gl.M(41.0f)) * f5 * f;
        float S1 = gl.S1(rw6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - gl.M(20.0f)), rectF.left + gl.M(20.0f), d);
        float M = rectF.bottom - gl.M(20.0f);
        boolean e2 = mb6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            float M2 = gl.M(47.0f);
            rk0 rk0Var = this.h1;
            rk0Var.a = M2;
            Paint paint2 = rk0Var.d;
            f2 = 0.0f;
            rk0Var.b = (gl.M(15.0f) * 0.6f) + gl.M(47.0f);
            float M3 = gl.M(50.0f);
            f3 = d2;
            rk0 rk0Var2 = this.i1;
            rk0Var2.a = M3;
            Paint paint3 = rk0Var2.d;
            f4 = f5;
            rk0Var2.b = (gl.M(12.0f) * 0.6f) + gl.M(50.0f);
            rk0Var2.e(e, 1.01f);
            rk0Var.e(e, 1.02f);
            paint3.setColor(etb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = A / rk0Var2.a;
            canvas.scale(f6, f6, S1, M);
            rk0Var2.a(S1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(etb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = A / rk0Var.a;
            canvas.scale(f7, f7, S1, M);
            rk0Var.a(S1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(A, gl.M(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(S1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(S1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        drawable.setBounds((int) (S1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + S1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.L1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (gl.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = gl.P;
            rectF2.set(S1 - O, M - O, S1 + O, M + O);
            canvas.drawRoundRect(rectF2, gl.M(5.33f), gl.M(5.33f), this.f1);
        }
        canvas.restore();
        float f9 = lmVar.c;
        float f10 = lmVar2.c;
        float z3 = nf4.z(1.0f, f9, gl.S1(this.s1.d(this.c1 < 0.4f), f2, f10), f);
        float M4 = rectF.right - gl.M(20.0f);
        float V1 = (gl.V1(f10, gl.M(50.0f), gl.M(36.0f)) * z3) / 2.0f;
        float f11 = 1.0f - f10;
        float S12 = gl.S1(((rectF.bottom - gl.M(80.0f)) - V1) - ((gl.M(120.0f) * this.d1) * f11), rectF.bottom - gl.M(20.0f), 1.0f - z3);
        float M5 = (gl.M(36.0f) * z3) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M4 - M5, S12 - V1, M5 + M4, V1 + S12);
        float V12 = gl.V1(f10, gl.M(18.0f), gl.M(14.0f));
        float M6 = gl.M(1.0f);
        float M7 = gl.M(0.66f);
        int p1 = etb.p1(z3, TLObject.FLAG_29);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(M6, 0.0f, M7, p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, V12, V12, paint4);
        Paint c = this.S.c(z3);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * z3));
            canvas.drawRoundRect(rectF3, V12, V12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, V12, V12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z3));
            canvas.drawRoundRect(rectF3, V12, V12, paint6);
        }
        canvas.save();
        canvas.scale(z3, z3, M4, S12);
        int p12 = etb.p1(z3, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = etb.p1(z3 * f11, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float V13 = gl.V1(f10, gl.M(15.33f), gl.M(13.0f));
        float V14 = gl.V1(f10, gl.M(12.66f), gl.M(13.0f));
        float M8 = (gl.M(4.0f) * f11) + S12;
        canvas.rotate(this.d1 * 12.0f * f11, M4, M8);
        float f12 = V13 / 2.0f;
        float f13 = V14 / 2.0f;
        float f14 = M8 - f13;
        RectF rectF4 = this.v1;
        rectF4.set(M4 - f12, f14, f12 + M4, M8 + f13);
        canvas.drawRoundRect(rectF4, gl.M(3.66f), gl.M(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f11, M4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, M4, f14);
            this.w1.rewind();
            float M9 = gl.M(4.33f);
            float M10 = f14 - gl.M(3.66f);
            float f15 = M4 + M9;
            this.w1.moveTo(f15, gl.M(3.66f) + M10);
            this.w1.lineTo(f15, M10);
            RectF rectF5 = gl.P;
            float f16 = M4 - M9;
            rectF5.set(f16, M10 - M9, f15, M9 + M10);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f16, (gl.S1(gl.S1(0.4f, 0.0f, this.d1), 1.0f, f10) * gl.M(3.66f)) + M10);
            paint8.setStrokeWidth(gl.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            lm lmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || lmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, gl.M(21.0f), gl.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || lmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((gl.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || lmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((gl.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(gl.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - gl.M(48.0f)), (int) (rectF.left + gl.M(40.0f)), (int) ((rectF.top - timelineHeight) - gl.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override // dc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lc1 lc1Var = this.a1;
        t69 t69Var = lc1Var.h;
        lc1Var.f = true;
        if (lc1Var.g) {
            t69Var.start();
        }
        t69Var.M(lc1Var.i);
    }

    @Override // dc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc1 lc1Var = this.a1;
        lc1Var.f = false;
        t69 t69Var = lc1Var.h;
        t69Var.stop();
        t69Var.M(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        imageView.setContentDescription(ue6.M0(z ? 2131754783 : 2131754731, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(vhc vhcVar) {
        this.B1 = vhcVar;
    }

    public void setOnPremiumHint(vhc vhcVar) {
        this.C1 = vhcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.W0 = z;
        this.T0.setVisibility((!z || this.p0) ? 8 : 0);
    }

    @Override // dc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        gl.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        int M = (int) ((getBounds().right - gl.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        this.K0 = false;
        this.L0 = M;
        invalidate();
        kc1 kc1Var = this.D1;
        if (kc1Var != null) {
            if (!z) {
                if (z2) {
                    kc1Var.y = true;
                    gl.r(kc1Var.h);
                    CameraController.getInstance().stopVideoRecording(kc1Var.a.getCameraSessionRecording(), false, false);
                    kc1Var.a(false);
                } else {
                    kc1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
