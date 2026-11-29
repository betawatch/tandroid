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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class bd1 extends rc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public qnb A1;
    public rfc B1;
    public rfc C1;
    public zc1 D1;
    public float E1;
    public float F1;
    public final mn G1;
    public final mn H1;
    public final mn I1;
    public final mn J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final wc1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final qc1 U0;
    public bw5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final ad1 a1;
    public final io b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final gl0 h1;
    public final gl0 i1;
    public final Drawable j1;
    public float k1;
    public final mn l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final mn s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public qnb x1;
    private Path y1;
    public Paint z1;

    public bd1(Activity activity, FrameLayout frameLayout, rpa rpaVar, FrameLayout frameLayout2, f73 f73Var, tm0 tm0Var) {
        super(activity, frameLayout, rpaVar, frameLayout2, f73Var, tm0Var);
        this.W0 = true;
        byte b = 0;
        this.X0 = 0;
        ieb iebVar = (ieb) this;
        this.a1 = new ad1(iebVar, iebVar);
        io ioVar = new io(false, true, true);
        this.b1 = ioVar;
        r53 r53Var = r53.f;
        ioVar.n(0.16f, 50L, r53Var);
        ioVar.w(hm.L(15.0f));
        ioVar.x(hm.o());
        ioVar.t("0:00.0", true, true);
        ioVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        gl0 gl0Var = new gl0(11, 360928);
        this.h1 = gl0Var;
        gl0 gl0Var2 = new gl0(12, 360928);
        this.i1 = gl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        gl0Var.a = hm.L(47.0f);
        gl0Var.b = hm.L(55.0f);
        gl0Var.b();
        gl0Var2.a = hm.L(47.0f);
        gl0Var2.b = hm.L(55.0f);
        gl0Var2.b();
        this.j1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.l1 = new mn(new wc1(iebVar, b), 200L, r53Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        wc1 wc1Var = new wc1(iebVar, b);
        r53 r53Var2 = r53.h;
        this.s1 = new mn(wc1Var, 350L, r53Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new mn(this, 0L, 350L, r53Var2);
        this.H1 = new mn(new wc1(iebVar, b), 420L, r53Var2, 0);
        this.I1 = new mn(this, 0L, 350L, r53Var2);
        this.J1 = new mn(new wc1(iebVar, b), 350L, r53Var2, 0);
        this.P1 = new wc1(iebVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(brb.f0(1090519039, 1, hm.L(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(nd6.M0(2131754731, null));
        addView(imageView, dve.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new l81(iebVar, (byte) 6));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        qc1 qc1Var = new qc1(5);
        this.U0 = qc1Var;
        imageView2.setImageDrawable(qc1Var);
        imageView2.setBackground(brb.f0(1090519039, 1, hm.L(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(nd6.M0(2131744212, null));
        A(86400, false);
        addView(imageView2, dve.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(iebVar, frameLayout, f73Var, (byte) 13));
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
            String M0 = nd6.M0(2131744120, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131744121, null);
            alertDialog$Builder.j(nd6.M0(2131746016, null), new yc1((Object) this, (byte) 0));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, this.a);
            }
        }
    }

    @Override // rc1
    public final int b() {
        return 36;
    }

    @Override // rc1
    public final void c(boolean z) {
        int i = (z || !this.W0) ? 8 : 0;
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        this.S0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // rc1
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
    @Override // rc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zc1 zc1Var;
        Drawable drawable;
        if (this.O1 && (zc1Var = this.D1) != null && zc1Var.a != null && (drawable = this.Y0) != null) {
            RectF rectF = hm.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-hm.L(12.0f), -hm.L(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!hm.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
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
        RectF rectF2 = hm.P;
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
        ad1 ad1Var = this.a1;
        wc1 wc1Var = this.P1;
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
                        ad1Var.g = true;
                        q49 q49Var = ad1Var.h;
                        q49Var.O(true, 0.0f);
                        if (ad1Var.f) {
                            q49Var.start();
                        }
                        zc1 zc1Var2 = this.D1;
                        if (zc1Var2 != null) {
                            zc1Var2.y = true;
                            hm.r(zc1Var2.h);
                            CameraController.getInstance().stopVideoRecording(zc1Var2.a.getCameraSessionRecording(), false, false);
                            zc1Var2.a(false);
                        }
                        hm.d3(wc1Var, 800L);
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
        ieb iebVar = (ieb) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        seb sebVar = iebVar.S1;
        if (!isCameraAllowed ? false : sebVar.Z()) {
            hm.r(wc1Var);
            this.E1 = motionEvent.getX();
            this.F1 = motionEvent.getY();
            this.k1 = 0.0f;
            this.c1 = 0.0f;
            this.G1.e(true, 0.0f);
            this.H1.e(true, 0.0f);
            this.K1 = false;
            this.L1 = false;
            this.M1 = false;
            ad1Var.g = false;
            q49 q49Var2 = ad1Var.h;
            q49Var2.stop();
            q49Var2.O(true, 0.0f);
            this.O1 = true;
            this.e1 = System.currentTimeMillis();
            this.K0 = true;
            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            zc1 zc1Var3 = new zc1(this, getContext());
            this.D1 = zc1Var3;
            zc1 zc1Var4 = sebVar.r1;
            if (zc1Var4 != null) {
                zc1Var4.a(true);
            }
            heb hebVar = sebVar.Y0;
            if (hebVar != null) {
                hebVar.P = true;
                hebVar.b();
                heb hebVar2 = sebVar.Y0;
                hebVar2.m(0L);
                mvb mvbVar = hebVar2.G;
                if (mvbVar != null) {
                    mvbVar.setProgress(0L);
                }
            }
            zc1Var3.n = new qp0(iebVar, zc1Var3, (byte) 6);
            zc1Var3.r = new wc1(iebVar, b);
            feb febVar = sebVar.i0;
            sebVar.r1 = zc1Var3;
            febVar.addView(zc1Var3, dve.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // rc1
    public int getCaptionDefaultLimit() {
        return ye7.t1(this.V).m4.q1.f();
    }

    @Override // rc1
    public int getCaptionPremiumLimit() {
        return ye7.t1(this.V).m4.r1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // rc1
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
            float L = rectF.left + hm.L(21.0f);
            float L2 = rectF.bottom - hm.L(20.0f);
            ad1 ad1Var = this.a1;
            ad1Var.setBounds((int) (L - hm.L(12.0f)), (int) (L2 - hm.L(12.0f)), (int) (L + hm.L(12.0f)), (int) (L2 + hm.L(12.0f)));
            ad1Var.draw(canvas3);
            int L3 = (int) ((rectF.left + hm.L(33.3f)) - (hm.L(10.0f) * d));
            int L4 = (int) ((rectF.bottom - hm.L(20.0f)) - hm.L(9.0f));
            int L5 = (int) (rectF.left + hm.L(133.3f));
            int L6 = (int) ((rectF.bottom - hm.L(20.0f)) + hm.L(9.0f));
            io ioVar = this.b1;
            ioVar.setBounds(L3, L4, L5, L6);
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
            ioVar.t(sb.toString(), true, true);
            ioVar.C = (int) ((1.0f - d) * 255.0f);
            ioVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, op7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new qnb(nd6.M0(2131745009, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(hm.L(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, hm.L(5.0f));
                    this.y1.lineTo(hm.L(3.83f), hm.L(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(hm.L(1.33f));
                this.x1.p = (int) ((rectF.width() - hm.L(116.0f)) - ioVar.c());
                float B = ow6.B(1.0f, this.c1, hm.L(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + hm.L(11.33f)) / 2.0f)) - (hm.R1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int p1 = brb.p1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - hm.L(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.x1.c(B + hm.L(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                qnb qnbVar = this.A1;
                if (qnbVar == null) {
                    qnbVar = new qnb(nd6.M0(2131752519, str), f4, hm.o());
                    this.A1 = qnbVar;
                }
                qnbVar.p = (int) ((rectF.width() - hm.L(116.0f)) - ioVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, brb.p1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.u1.set(width - hm.L(f), rectF.top, this.A1.j() + width + hm.L(f), rectF.bottom);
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

    @Override // rc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.K1;
        mn mnVar = this.H1;
        float d = mnVar.d(z);
        boolean z2 = this.M1;
        mn mnVar2 = this.J1;
        float d2 = mnVar2.d(z2);
        float e = this.l1.e(false, this.k1);
        float f5 = 1.0f - d;
        float A = te4.A(1.0f, this.c1, hm.L(30.0f) * e, hm.L(41.0f)) * f5 * f;
        float R1 = hm.R1(ow6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - hm.L(20.0f)), rectF.left + hm.L(20.0f), d);
        float L = rectF.bottom - hm.L(20.0f);
        boolean e2 = ga6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            float L2 = hm.L(47.0f);
            gl0 gl0Var = this.h1;
            gl0Var.a = L2;
            Paint paint2 = gl0Var.d;
            f2 = 0.0f;
            gl0Var.b = (hm.L(15.0f) * 0.6f) + hm.L(47.0f);
            float L3 = hm.L(50.0f);
            f3 = d2;
            gl0 gl0Var2 = this.i1;
            gl0Var2.a = L3;
            Paint paint3 = gl0Var2.d;
            f4 = f5;
            gl0Var2.b = (hm.L(12.0f) * 0.6f) + hm.L(50.0f);
            gl0Var2.e(e, 1.01f);
            gl0Var.e(e, 1.02f);
            paint3.setColor(brb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = A / gl0Var2.a;
            canvas.scale(f6, f6, R1, L);
            gl0Var2.a(R1, L, canvas, paint3);
            canvas.restore();
            paint2.setColor(brb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = A / gl0Var.a;
            canvas.scale(f7, f7, R1, L);
            gl0Var.a(R1, L, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(A, hm.L(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(R1, L, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(R1, L, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        drawable.setBounds((int) (R1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (L - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + R1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + L));
        drawable.setAlpha((int) (f4 * 255.0f * (this.L1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float N = (hm.N(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = hm.P;
            rectF2.set(R1 - N, L - N, R1 + N, L + N);
            canvas.drawRoundRect(rectF2, hm.L(5.33f), hm.L(5.33f), this.f1);
        }
        canvas.restore();
        float f9 = mnVar.c;
        float f10 = mnVar2.c;
        float z3 = te4.z(1.0f, f9, hm.R1(this.s1.d(this.c1 < 0.4f), f2, f10), f);
        float L4 = rectF.right - hm.L(20.0f);
        float U1 = (hm.U1(f10, hm.L(50.0f), hm.L(36.0f)) * z3) / 2.0f;
        float f11 = 1.0f - f10;
        float R12 = hm.R1(((rectF.bottom - hm.L(80.0f)) - U1) - ((hm.L(120.0f) * this.d1) * f11), rectF.bottom - hm.L(20.0f), 1.0f - z3);
        float L5 = (hm.L(36.0f) * z3) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(L4 - L5, R12 - U1, L5 + L4, U1 + R12);
        float U12 = hm.U1(f10, hm.L(18.0f), hm.L(14.0f));
        float L6 = hm.L(1.0f);
        float L7 = hm.L(0.66f);
        int p1 = brb.p1(z3, TLObject.FLAG_29);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(L6, 0.0f, L7, p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, U12, U12, paint4);
        Paint c = this.S.c(z3);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * z3));
            canvas.drawRoundRect(rectF3, U12, U12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, U12, U12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z3));
            canvas.drawRoundRect(rectF3, U12, U12, paint6);
        }
        canvas.save();
        canvas.scale(z3, z3, L4, R12);
        int p12 = brb.p1(z3, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = brb.p1(z3 * f11, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float U13 = hm.U1(f10, hm.L(15.33f), hm.L(13.0f));
        float U14 = hm.U1(f10, hm.L(12.66f), hm.L(13.0f));
        float L8 = (hm.L(4.0f) * f11) + R12;
        canvas.rotate(this.d1 * 12.0f * f11, L4, L8);
        float f12 = U13 / 2.0f;
        float f13 = U14 / 2.0f;
        float f14 = L8 - f13;
        RectF rectF4 = this.v1;
        rectF4.set(L4 - f12, f14, f12 + L4, L8 + f13);
        canvas.drawRoundRect(rectF4, hm.L(3.66f), hm.L(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f11, L4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, L4, f14);
            this.w1.rewind();
            float L9 = hm.L(4.33f);
            float L10 = f14 - hm.L(3.66f);
            float f15 = L4 + L9;
            this.w1.moveTo(f15, hm.L(3.66f) + L10);
            this.w1.lineTo(f15, L10);
            RectF rectF5 = hm.P;
            float f16 = L4 - L9;
            rectF5.set(f16, L10 - L9, f15, L9 + L10);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f16, (hm.R1(hm.R1(0.4f, 0.0f, this.d1), 1.0f, f10) * hm.L(3.66f)) + L10);
            paint8.setStrokeWidth(hm.L(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            mn mnVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || mnVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, hm.L(21.0f), hm.L(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || mnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((hm.L(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || mnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((hm.L(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(hm.L(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - hm.L(48.0f)), (int) (rectF.left + hm.L(40.0f)), (int) ((rectF.top - timelineHeight) - hm.L(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override // rc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ad1 ad1Var = this.a1;
        q49 q49Var = ad1Var.h;
        ad1Var.f = true;
        if (ad1Var.g) {
            q49Var.start();
        }
        q49Var.M(ad1Var.i);
    }

    @Override // rc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ad1 ad1Var = this.a1;
        ad1Var.f = false;
        q49 q49Var = ad1Var.h;
        q49Var.stop();
        q49Var.M(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        imageView.setContentDescription(nd6.M0(z ? 2131754783 : 2131754731, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(rfc rfcVar) {
        this.B1 = rfcVar;
    }

    public void setOnPremiumHint(rfc rfcVar) {
        this.C1 = rfcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.W0 = z;
        this.T0.setVisibility((!z || this.p0) ? 8 : 0);
    }

    @Override // rc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        hm.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        int L = (int) ((getBounds().right - hm.L(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        this.K0 = false;
        this.L0 = L;
        invalidate();
        zc1 zc1Var = this.D1;
        if (zc1Var != null) {
            if (!z) {
                if (z2) {
                    zc1Var.y = true;
                    hm.r(zc1Var.h);
                    CameraController.getInstance().stopVideoRecording(zc1Var.a.getCameraSessionRecording(), false, false);
                    zc1Var.a(false);
                } else {
                    zc1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
