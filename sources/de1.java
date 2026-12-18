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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class de1 extends ud1 {
    public static final int[] T1 = {21600, 43200, 86400, 172800};
    public y2c A1;
    private Path B1;
    public Paint C1;
    public y2c D1;
    public yvc E1;
    public yvc F1;
    public be1 G1;
    public float H1;
    public float I1;
    public final hn J1;
    public final hn K1;
    public final hn L1;
    public final hn M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public final zd1 S1;
    public final ImageView V0;
    public final ImageView W0;
    public final td1 X0;
    public y56 Y0;
    public boolean Z0;
    public int a1;
    public Drawable b1;
    public boolean c1;
    public final ce1 d1;
    public final jo e1;
    public float f1;
    public float g1;
    public long h1;
    public final Paint i1;
    public final Paint j1;
    public final gm0 k1;
    public final gm0 l1;
    public final Drawable m1;
    public float n1;
    public final hn o1;
    private final Path p1;
    private final Path q1;
    public final Paint r1;
    public final Paint s1;
    public final Paint t1;
    public final Paint u1;
    public final hn v1;
    public final RectF w1;
    public final RectF x1;
    public final RectF y1;
    private final Path z1;

    public de1(Activity activity, FrameLayout frameLayout, l4b l4bVar, FrameLayout frameLayout2, y93 y93Var, tn0 tn0Var) {
        super(activity, frameLayout, l4bVar, frameLayout2, y93Var, tn0Var);
        this.Z0 = true;
        byte b = 0;
        this.a1 = 0;
        htb htbVar = (htb) this;
        this.d1 = new ce1(htbVar, htbVar);
        jo joVar = new jo(false, true, true);
        this.e1 = joVar;
        i83 i83Var = i83.f;
        joVar.n(0.16f, 50L, i83Var);
        joVar.w(cm.M(15.0f));
        joVar.x(cm.o());
        joVar.t("0:00.0", true, true);
        joVar.u(-1);
        Paint paint = new Paint(1);
        this.i1 = paint;
        Paint paint2 = new Paint(1);
        this.j1 = paint2;
        gm0 gm0Var = new gm0(11, 360928);
        this.k1 = gm0Var;
        gm0 gm0Var2 = new gm0(12, 360928);
        this.l1 = gm0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        gm0Var.a = cm.M(47.0f);
        gm0Var.b = cm.M(55.0f);
        gm0Var.b();
        gm0Var2.a = cm.M(47.0f);
        gm0Var2.b = cm.M(55.0f);
        gm0Var2.b();
        this.m1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.o1 = new hn(new zd1(htbVar, b), 200L, i83Var, 0);
        this.p1 = new Path();
        this.q1 = new Path();
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.t1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.u1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        zd1 zd1Var = new zd1(htbVar, b);
        i83 i83Var2 = i83.h;
        this.v1 = new hn(zd1Var, 350L, i83Var2);
        this.w1 = new RectF();
        this.x1 = new RectF();
        this.y1 = new RectF();
        this.z1 = new Path();
        this.J1 = new hn(this, 0L, 350L, i83Var2);
        this.K1 = new hn(new zd1(htbVar, b), 420L, i83Var2, 0);
        this.L1 = new hn(this, 0L, 350L, i83Var2);
        this.M1 = new hn(new zd1(htbVar, b), 350L, i83Var2, 0);
        this.S1 = new zd1(htbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(on6.M0(2131754731, null));
        addView(imageView, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new o91(htbVar, (byte) 6));
        ImageView imageView2 = new ImageView(activity);
        this.W0 = imageView2;
        td1 td1Var = new td1(5);
        this.X0 = td1Var;
        imageView2.setImageDrawable(td1Var);
        imageView2.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(on6.M0(2131744111, null));
        A(86400, false);
        addView(imageView2, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new b0(htbVar, frameLayout, y93Var, (byte) 13));
    }

    public final void A(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 2;
                break;
            } else if (T1[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (this.a1 == i2) {
            return;
        }
        this.a1 = i2;
        this.X0.f(i / 3600, false, z);
    }

    public final void B() {
        if (this.c1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = on6.M0(2131744019, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744020, null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new xh0(this, (byte) 28));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, this.a);
            }
        }
    }

    @Override // ud1
    public final int b() {
        return 36;
    }

    @Override // ud1
    public final void c(boolean z) {
        int i = (z || !this.Z0) ? 8 : 0;
        ImageView imageView = this.W0;
        imageView.setVisibility(i);
        this.V0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // ud1
    public final void d(boolean z) {
        if (z) {
            return;
        }
        this.W0.setVisibility(this.Z0 ? 0 : 8);
        this.V0.setVisibility(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.Q1 == false) goto L66;
     */
    @Override // ud1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        be1 be1Var;
        Drawable drawable;
        if (this.R1 && (be1Var = this.G1) != null && be1Var.a != null && (drawable = this.b1) != null) {
            RectF rectF = cm.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-cm.M(12.0f), -cm.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!cm.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
                    i++;
                } else if (motionEvent.getAction() == 0 || motionEvent.getActionMasked() == 5) {
                    this.G1.a.switchCamera();
                    Drawable drawable2 = this.b1;
                    if (drawable2 instanceof AnimatedVectorDrawable) {
                        ((AnimatedVectorDrawable) drawable2).start();
                    }
                }
            }
        }
        RectF rectF2 = cm.P;
        ImageView imageView = this.V0;
        rectF2.set(imageView.getX(), imageView.getY(), imageView.getX() + imageView.getMeasuredWidth(), imageView.getY() + imageView.getMeasuredHeight());
        if (!this.Q1 && (this.c1 || this.s0 || !rectF2.contains(motionEvent.getX(), motionEvent.getY()))) {
            if (this.R1 && this.P1) {
                if (this.x1.contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, true);
                    this.Q1 = false;
                    return true;
                }
            }
            if (this.R1) {
                if (this.w1.contains(motionEvent.getX(), motionEvent.getY()) || getBounds().contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, false);
                    this.Q1 = false;
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        byte b = 2;
        ce1 ce1Var = this.d1;
        zd1 zd1Var = this.S1;
        if (action != 0) {
            if (motionEvent.getAction() == 2) {
                if (!this.N1) {
                    this.f1 = Utilities.i((this.H1 - motionEvent.getX()) / (getWidth() * 0.35f), 1.0f, 0.0f);
                    float i2 = Utilities.i((this.I1 - motionEvent.getY()) / (getWidth() * 0.3f), 1.0f, 0.0f);
                    this.g1 = i2;
                    boolean z = this.P1;
                    if (!z && !this.N1 && this.f1 >= 1.0f) {
                        this.N1 = true;
                        this.R1 = false;
                        imageView.setVisibility(4);
                        this.W0.setVisibility(4);
                        ce1Var.g = true;
                        bi9 bi9Var = ce1Var.h;
                        bi9Var.P(true, 0.0f);
                        if (ce1Var.f) {
                            bi9Var.start();
                        }
                        be1 be1Var2 = this.G1;
                        if (be1Var2 != null) {
                            be1Var2.y = true;
                            cm.r(be1Var2.h);
                            CameraController.getInstance().stopVideoRecording(be1Var2.a.getCameraSessionRecording(), false, false);
                            be1Var2.a(false);
                        }
                        cm.g3(zd1Var, 800L);
                    } else if (!z && !this.N1 && i2 >= 1.0f && this.f1 < 0.4f) {
                        this.P1 = true;
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                    }
                    invalidate();
                    n();
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (!this.N1 && !this.P1) {
                    z(false, false);
                }
                this.Q1 = false;
            }
            return this.Q1;
        }
        if (this.R1) {
            this.Q1 = false;
            z(false, false);
            return true;
        }
        this.Q1 = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        htb htbVar = (htb) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        qtb qtbVar = htbVar.V1;
        if (!isCameraAllowed ? false : qtbVar.Z()) {
            cm.r(zd1Var);
            this.H1 = motionEvent.getX();
            this.I1 = motionEvent.getY();
            this.n1 = 0.0f;
            this.f1 = 0.0f;
            this.J1.e(true, 0.0f);
            this.K1.e(true, 0.0f);
            this.N1 = false;
            this.O1 = false;
            this.P1 = false;
            ce1Var.g = false;
            bi9 bi9Var2 = ce1Var.h;
            bi9Var2.stop();
            bi9Var2.P(true, 0.0f);
            this.R1 = true;
            this.h1 = System.currentTimeMillis();
            this.N0 = true;
            this.O0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            be1 be1Var3 = new be1(this, getContext());
            this.G1 = be1Var3;
            be1 be1Var4 = qtbVar.u1;
            if (be1Var4 != null) {
                be1Var4.a(true);
            }
            gtb gtbVar = qtbVar.b1;
            if (gtbVar != null) {
                gtbVar.S = true;
                gtbVar.b();
                gtb gtbVar2 = qtbVar.b1;
                gtbVar2.m(0L);
                fbc fbcVar = gtbVar2.J;
                if (fbcVar != null) {
                    fbcVar.setProgress(0L);
                }
            }
            be1Var3.n = new pq0(htbVar, be1Var3, (byte) 6);
            be1Var3.r = new zd1(htbVar, b);
            etb etbVar = qtbVar.l0;
            qtbVar.u1 = be1Var3;
            etbVar.addView(be1Var3, zdf.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // ud1
    public int getCaptionDefaultLimit() {
        return ep7.s1(this.b0).q4.s1.f();
    }

    @Override // ud1
    public int getCaptionPremiumLimit() {
        return ep7.s1(this.b0).q4.t1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // ud1
    public final void j(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        float f3;
        Paint paint;
        float f4;
        String str;
        Canvas canvas2;
        Canvas canvas3 = canvas;
        if (this.G1 != null) {
            float d = this.J1.d(this.N1);
            float d2 = this.L1.d(this.P1);
            if (this.h1 <= 0) {
                this.h1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin(((System.currentTimeMillis() - this.h1) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + cm.M(21.0f);
            float M2 = rectF.bottom - cm.M(20.0f);
            ce1 ce1Var = this.d1;
            ce1Var.setBounds((int) (M - cm.M(12.0f)), (int) (M2 - cm.M(12.0f)), (int) (M + cm.M(12.0f)), (int) (M2 + cm.M(12.0f)));
            ce1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + cm.M(33.3f)) - (cm.M(10.0f) * d));
            int M4 = (int) ((rectF.bottom - cm.M(20.0f)) - cm.M(9.0f));
            int M5 = (int) (rectF.left + cm.M(133.3f));
            int M6 = (int) ((rectF.bottom - cm.M(20.0f)) + cm.M(9.0f));
            jo joVar = this.e1;
            joVar.setBounds(M3, M4, M5, M6);
            long b = this.G1.b();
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
            joVar.t(sb.toString(), true, true);
            joVar.C = (int) ((1.0f - d) * 255.0f);
            joVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.f1) * f5;
            Paint c = this.T.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, v18.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.A1 == null) {
                    this.A1 = new y2c(on6.M0(2131744911, null), 15.0f, null);
                }
                if (this.B1 == null) {
                    Path path = new Path();
                    this.B1 = path;
                    path.moveTo(cm.M(3.83f), 0.0f);
                    this.B1.lineTo(0.0f, cm.M(5.0f));
                    this.B1.lineTo(cm.M(3.83f), cm.M(f2));
                    Paint paint2 = new Paint(1);
                    this.C1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.C1.setStrokeCap(Paint.Cap.ROUND);
                    this.C1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.C1.setStrokeWidth(cm.M(1.33f));
                this.A1.p = (int) ((rectF.width() - cm.M(116.0f)) - joVar.c());
                float e = le9.e(1.0f, this.f1, cm.M(6.0f) * sin, (rectF.centerX() - ((this.A1.j() + cm.M(11.33f)) / 2.0f)) - (cm.U1(this.f1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int p1 = j6c.p1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(e, rectF.centerY() - cm.M(5.0f));
                this.C1.setColor(p1);
                canvas3.drawPath(this.B1, this.C1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.A1.c(e + cm.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                y2c y2cVar = this.D1;
                if (y2cVar == null) {
                    y2cVar = new y2c(on6.M0(2131752545, str), f4, cm.o());
                    this.D1 = y2cVar;
                }
                y2cVar.p = (int) ((rectF.width() - cm.M(116.0f)) - joVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.D1.j() / 2.0f));
                canvas2 = canvas;
                this.D1.c(width, rectF.centerY(), 1.0f, j6c.p1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.x1.set(width - cm.M(f), rectF.top, this.D1.j() + width + cm.M(f), rectF.bottom);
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

    @Override // ud1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.N1;
        hn hnVar = this.K1;
        float d = hnVar.d(z);
        boolean z2 = this.P1;
        hn hnVar2 = this.M1;
        float d2 = hnVar2.d(z2);
        float e = this.o1.e(false, this.n1);
        float f5 = 1.0f - d;
        float z3 = nk4.z(1.0f, this.f1, cm.M(30.0f) * e, cm.M(41.0f)) * f5 * f;
        float U1 = cm.U1(le9.e(1.0f, d2, getWidth() * 0.35f * this.f1, rectF.right - cm.M(20.0f)), rectF.left + cm.M(20.0f), d);
        float M = rectF.bottom - cm.M(20.0f);
        boolean e2 = fk6.e(360928);
        Paint paint = this.j1;
        if (e2) {
            float M2 = cm.M(47.0f);
            gm0 gm0Var = this.k1;
            gm0Var.a = M2;
            Paint paint2 = gm0Var.d;
            f2 = 0.0f;
            gm0Var.b = (cm.M(15.0f) * 0.6f) + cm.M(47.0f);
            float M3 = cm.M(50.0f);
            f3 = d2;
            gm0 gm0Var2 = this.l1;
            gm0Var2.a = M3;
            Paint paint3 = gm0Var2.d;
            f4 = f5;
            gm0Var2.b = (cm.M(12.0f) * 0.6f) + cm.M(50.0f);
            gm0Var2.e(e, 1.01f);
            gm0Var.e(e, 1.02f);
            paint3.setColor(j6c.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = z3 / gm0Var2.a;
            canvas.scale(f6, f6, U1, M);
            gm0Var2.a(U1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(j6c.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = z3 / gm0Var.a;
            canvas.scale(f7, f7, U1, M);
            gm0Var.a(U1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(z3, cm.M(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(U1, M, min, paint);
        canvas.save();
        this.p1.rewind();
        Path path = this.p1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(U1, M, min, direction);
        canvas.clipPath(this.p1);
        Drawable drawable = this.m1;
        drawable.setBounds((int) (U1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.O1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.O1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.O1 ? f : 1.0f)) + U1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.O1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.O1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (cm.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = cm.P;
            rectF2.set(U1 - O, M - O, U1 + O, M + O);
            canvas.drawRoundRect(rectF2, cm.M(5.33f), cm.M(5.33f), this.i1);
        }
        canvas.restore();
        float f9 = hnVar.c;
        float f10 = hnVar2.c;
        float h = nk4.h(1.0f, f9, cm.U1(this.v1.d(this.f1 < 0.4f), f2, f10), f);
        float M4 = rectF.right - cm.M(20.0f);
        float X1 = (cm.X1(f10, cm.M(50.0f), cm.M(36.0f)) * h) / 2.0f;
        float f11 = 1.0f - f10;
        float U12 = cm.U1(((rectF.bottom - cm.M(80.0f)) - X1) - ((cm.M(120.0f) * this.g1) * f11), rectF.bottom - cm.M(20.0f), 1.0f - h);
        float M5 = (cm.M(36.0f) * h) / 2.0f;
        RectF rectF3 = this.w1;
        rectF3.set(M4 - M5, U12 - X1, M5 + M4, X1 + U12);
        float X12 = cm.X1(f10, cm.M(18.0f), cm.M(14.0f));
        float M6 = cm.M(1.0f);
        float M7 = cm.M(0.66f);
        int p1 = j6c.p1(h, TLObject.FLAG_29);
        Paint paint4 = this.s1;
        paint4.setShadowLayer(M6, 0.0f, M7, p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, X12, X12, paint4);
        Paint c = this.V.c(h);
        if (c == null) {
            Paint paint5 = this.r1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * h));
            canvas.drawRoundRect(rectF3, X12, X12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, X12, X12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * h));
            canvas.drawRoundRect(rectF3, X12, X12, paint6);
        }
        canvas.save();
        canvas.scale(h, h, M4, U12);
        int p12 = j6c.p1(h, -1);
        Paint paint7 = this.t1;
        paint7.setColor(p12);
        int p13 = j6c.p1(h * f11, -1);
        Paint paint8 = this.u1;
        paint8.setColor(p13);
        float X13 = cm.X1(f10, cm.M(15.33f), cm.M(13.0f));
        float X14 = cm.X1(f10, cm.M(12.66f), cm.M(13.0f));
        float M8 = (cm.M(4.0f) * f11) + U12;
        canvas.rotate(this.g1 * 12.0f * f11, M4, M8);
        float f12 = X13 / 2.0f;
        float f13 = X14 / 2.0f;
        float f14 = M8 - f13;
        RectF rectF4 = this.y1;
        rectF4.set(M4 - f12, f14, f12 + M4, M8 + f13);
        canvas.drawRoundRect(rectF4, cm.M(3.66f), cm.M(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.g1 * 12.0f * f11, M4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, M4, f14);
            this.z1.rewind();
            float M9 = cm.M(4.33f);
            float M10 = f14 - cm.M(3.66f);
            float f15 = M4 + M9;
            this.z1.moveTo(f15, cm.M(3.66f) + M10);
            this.z1.lineTo(f15, M10);
            RectF rectF5 = cm.P;
            float f16 = M4 - M9;
            rectF5.set(f16, M10 - M9, f15, M9 + M10);
            this.z1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.z1.lineTo(f16, (cm.U1(cm.U1(0.4f, 0.0f, this.g1), 1.0f, f10) * cm.M(3.66f)) + M10);
            paint8.setStrokeWidth(cm.M(2.0f));
            canvas.drawPath(this.z1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.N1) {
            ImageView imageView = this.V0;
            int visibility = imageView.getVisibility();
            hn hnVar3 = this.P0;
            ImageView imageView2 = this.W0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || hnVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.r0) * 255.0f), 31);
                this.q1.rewind();
                this.q1.addRoundRect(rectF, cm.M(21.0f), cm.M(21.0f), direction);
                canvas.clipPath(this.q1);
                if (imageView.getVisibility() == 4 || hnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((cm.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || hnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((cm.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.b1;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(R.drawable.avd_flip);
            this.b1 = drawable2;
        }
        drawable2.setAlpha((int) (f8 * f4));
        float timelineHeight = getTimelineHeight();
        this.b1.setBounds(cm.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - cm.M(48.0f)), (int) (rectF.left + cm.M(40.0f)), (int) ((rectF.top - timelineHeight) - cm.M(12.0f)));
        this.b1.draw(canvas);
    }

    @Override // ud1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ce1 ce1Var = this.d1;
        bi9 bi9Var = ce1Var.h;
        ce1Var.f = true;
        if (ce1Var.g) {
            bi9Var.start();
        }
        bi9Var.N(ce1Var.i);
    }

    @Override // ud1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ce1 ce1Var = this.d1;
        ce1Var.f = false;
        bi9 bi9Var = ce1Var.h;
        bi9Var.stop();
        bi9Var.N(null);
    }

    public void setAmplitude(double d) {
        this.n1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.V0;
        imageView.setImageResource(i);
        imageView.setContentDescription(on6.M0(z ? 2131754783 : 2131754731, null));
        this.c1 = z;
    }

    public void setOnPeriodUpdate(yvc yvcVar) {
        this.E1 = yvcVar;
    }

    public void setOnPremiumHint(yvc yvcVar) {
        this.F1 = yvcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.Z0 = z;
        this.W0.setVisibility((!z || this.s0) ? 8 : 0);
    }

    @Override // ud1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.W0.setAlpha(f2);
        this.V0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        cm.r(this.S1);
        this.O1 = true;
        this.R1 = false;
        int M = (int) ((getBounds().right - cm.M(20.0f)) - ((getWidth() * 0.35f) * this.f1));
        this.N0 = false;
        this.O0 = M;
        invalidate();
        be1 be1Var = this.G1;
        if (be1Var != null) {
            if (!z) {
                if (z2) {
                    be1Var.y = true;
                    cm.r(be1Var.h);
                    CameraController.getInstance().stopVideoRecording(be1Var.a.getCameraSessionRecording(), false, false);
                    be1Var.a(false);
                } else {
                    be1Var.c();
                }
            }
            this.G1 = null;
        }
        n();
    }
}
