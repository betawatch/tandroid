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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class uc1 extends kc1 {
    public static final int[] T1 = {21600, 43200, 86400, 172800};
    public tre A1;
    private Path B1;
    public Paint C1;
    public tre D1;
    public xjf E1;
    public xjf F1;
    public sc1 G1;
    public float H1;
    public float I1;
    public final un J1;
    public final un K1;
    public final un L1;
    public final un M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public final pc1 S1;
    public final ImageView V0;
    public final ImageView W0;
    public final jc1 X0;
    public uv5 Y0;
    public boolean Z0;
    public int a1;
    public Drawable b1;
    public boolean c1;
    public final tc1 d1;
    public final wo e1;
    public float f1;
    public float g1;
    public long h1;
    public final Paint i1;
    public final Paint j1;
    public final yl0 k1;
    public final yl0 l1;
    public final Drawable m1;
    public float n1;
    public final un o1;
    private final Path p1;
    private final Path q1;
    public final Paint r1;
    public final Paint s1;
    public final Paint t1;
    public final Paint u1;
    public final un v1;
    public final RectF w1;
    public final RectF x1;
    public final RectF y1;
    private final Path z1;

    public uc1(Activity activity, FrameLayout frameLayout, gla glaVar, FrameLayout frameLayout2, e53 e53Var, kn0 kn0Var) {
        super(activity, frameLayout, glaVar, frameLayout2, e53Var, kn0Var);
        this.Z0 = true;
        byte b = 0;
        this.a1 = 0;
        v8b v8bVar = (v8b) this;
        this.d1 = new tc1(v8bVar, v8bVar);
        wo woVar = new wo(false, true, true);
        this.e1 = woVar;
        q33 q33Var = q33.f;
        woVar.n(0.16f, 50L, q33Var);
        woVar.w(pm.M(15.0f));
        woVar.x(pm.o());
        woVar.t("0:00.0", true, true);
        woVar.u(-1);
        Paint paint = new Paint(1);
        this.i1 = paint;
        Paint paint2 = new Paint(1);
        this.j1 = paint2;
        yl0 yl0Var = new yl0(11, 360928);
        this.k1 = yl0Var;
        yl0 yl0Var2 = new yl0(12, 360928);
        this.l1 = yl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        yl0Var.a = pm.M(47.0f);
        yl0Var.b = pm.M(55.0f);
        yl0Var.b();
        yl0Var2.a = pm.M(47.0f);
        yl0Var2.b = pm.M(55.0f);
        yl0Var2.b();
        this.m1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.o1 = new un(new pc1(v8bVar, b), 200L, q33Var, 0);
        this.p1 = new Path();
        this.q1 = new Path();
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.t1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.u1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        pc1 pc1Var = new pc1(v8bVar, b);
        q33 q33Var2 = q33.h;
        this.v1 = new un(pc1Var, 350L, q33Var2);
        this.w1 = new RectF();
        this.x1 = new RectF();
        this.y1 = new RectF();
        this.z1 = new Path();
        this.J1 = new un(this, 0L, 350L, q33Var2);
        this.K1 = new un(new pc1(v8bVar, b), 420L, q33Var2, 0);
        this.L1 = new un(this, 0L, 350L, q33Var2);
        this.M1 = new un(new pc1(v8bVar, b), 350L, q33Var2, 0);
        this.S1 = new pc1(v8bVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(eve.d0(1090519039, 1, pm.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(md6.M0(2131754731, null));
        addView(imageView, f2i.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new x71(v8bVar, (byte) 7));
        ImageView imageView2 = new ImageView(activity);
        this.W0 = imageView2;
        jc1 jc1Var = new jc1(5);
        this.X0 = jc1Var;
        imageView2.setImageDrawable(jc1Var);
        imageView2.setBackground(eve.d0(1090519039, 1, pm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(md6.M0(2131743951, null));
        A(86400, false);
        addView(imageView2, f2i.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new b0(v8bVar, frameLayout, e53Var, (byte) 13));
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
            String M0 = md6.M0(2131743859, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131743860, null);
            alertDialog$Builder.j(md6.M0(2131745852, null), new rc1((Object) this, (byte) 0));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, this.a);
            }
        }
    }

    @Override // kc1
    public final int b() {
        return 36;
    }

    @Override // kc1
    public final void c(boolean z) {
        int i = (z || !this.Z0) ? 8 : 0;
        ImageView imageView = this.W0;
        imageView.setVisibility(i);
        this.V0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // kc1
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
    @Override // kc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sc1 sc1Var;
        Drawable drawable;
        if (this.R1 && (sc1Var = this.G1) != null && sc1Var.a != null && (drawable = this.b1) != null) {
            RectF rectF = pm.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-pm.M(12.0f), -pm.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!pm.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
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
        RectF rectF2 = pm.P;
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
        tc1 tc1Var = this.d1;
        pc1 pc1Var = this.S1;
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
                        tc1Var.g = true;
                        n39 n39Var = tc1Var.h;
                        n39Var.P(true, 0.0f);
                        if (tc1Var.f) {
                            n39Var.start();
                        }
                        sc1 sc1Var2 = this.G1;
                        if (sc1Var2 != null) {
                            sc1Var2.y = true;
                            pm.r(sc1Var2.h);
                            CameraController.getInstance().stopVideoRecording(sc1Var2.a.getCameraSessionRecording(), false, false);
                            sc1Var2.a(false);
                        }
                        pm.i3(pc1Var, 800L);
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
        v8b v8bVar = (v8b) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        e9b e9bVar = v8bVar.V1;
        if (!isCameraAllowed ? false : e9bVar.Z()) {
            pm.r(pc1Var);
            this.H1 = motionEvent.getX();
            this.I1 = motionEvent.getY();
            this.n1 = 0.0f;
            this.f1 = 0.0f;
            this.J1.f(true, 0.0f);
            this.K1.f(true, 0.0f);
            this.N1 = false;
            this.O1 = false;
            this.P1 = false;
            tc1Var.g = false;
            n39 n39Var2 = tc1Var.h;
            n39Var2.stop();
            n39Var2.P(true, 0.0f);
            this.R1 = true;
            this.h1 = System.currentTimeMillis();
            this.N0 = true;
            this.O0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            sc1 sc1Var3 = new sc1(this, getContext());
            this.G1 = sc1Var3;
            sc1 sc1Var4 = e9bVar.u1;
            if (sc1Var4 != null) {
                sc1Var4.a(true);
            }
            u8b u8bVar = e9bVar.b1;
            if (u8bVar != null) {
                u8bVar.S = true;
                u8bVar.b();
                u8b u8bVar2 = e9bVar.b1;
                u8bVar2.m(0L);
                sze szeVar = u8bVar2.J;
                if (szeVar != null) {
                    szeVar.setProgress(0L);
                }
            }
            sc1Var3.n = new bq0(v8bVar, sc1Var3, (byte) 6);
            sc1Var3.r = new pc1(v8bVar, b);
            s8b s8bVar = e9bVar.l0;
            e9bVar.u1 = sc1Var3;
            s8bVar.addView(sc1Var3, f2i.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // kc1
    public int getCaptionDefaultLimit() {
        return rd7.w1(this.b0).r4.A1.f();
    }

    @Override // kc1
    public int getCaptionPremiumLimit() {
        return rd7.w1(this.b0).r4.B1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // kc1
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
            float e = this.J1.e(this.N1);
            float e2 = this.L1.e(this.P1);
            if (this.h1 <= 0) {
                this.h1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin(((System.currentTimeMillis() - this.h1) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + pm.M(21.0f);
            float M2 = rectF.bottom - pm.M(20.0f);
            tc1 tc1Var = this.d1;
            tc1Var.setBounds((int) (M - pm.M(12.0f)), (int) (M2 - pm.M(12.0f)), (int) (M + pm.M(12.0f)), (int) (M2 + pm.M(12.0f)));
            tc1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + pm.M(33.3f)) - (pm.M(10.0f) * e));
            int M4 = (int) ((rectF.bottom - pm.M(20.0f)) - pm.M(9.0f));
            int M5 = (int) (rectF.left + pm.M(133.3f));
            int M6 = (int) ((rectF.bottom - pm.M(20.0f)) + pm.M(9.0f));
            wo woVar = this.e1;
            woVar.setBounds(M3, M4, M5, M6);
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
            woVar.t(sb.toString(), true, true);
            woVar.C = (int) ((1.0f - e) * 255.0f);
            woVar.draw(canvas3);
            float f5 = 1.0f - e2;
            float f6 = (1.0f - this.f1) * f5;
            Paint c = this.T.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, jq7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.A1 == null) {
                    this.A1 = new tre(md6.M0(2131744805, null), 15.0f, null);
                }
                if (this.B1 == null) {
                    Path path = new Path();
                    this.B1 = path;
                    path.moveTo(pm.M(3.83f), 0.0f);
                    this.B1.lineTo(0.0f, pm.M(5.0f));
                    this.B1.lineTo(pm.M(3.83f), pm.M(f2));
                    Paint paint2 = new Paint(1);
                    this.C1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.C1.setStrokeCap(Paint.Cap.ROUND);
                    this.C1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.C1.setStrokeWidth(pm.M(1.33f));
                this.A1.p = (int) ((rectF.width() - pm.M(116.0f)) - woVar.c());
                float t = s98.t(1.0f, this.f1, pm.M(6.0f) * sin, (rectF.centerX() - ((this.A1.j() + pm.M(11.33f)) / 2.0f)) - (pm.V1(this.f1, 1.0f, e2) * (rectF.width() / 6.0f)));
                int q1 = eve.q1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(t, rectF.centerY() - pm.M(5.0f));
                this.C1.setColor(q1);
                canvas3.drawPath(this.B1, this.C1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.A1.c(t + pm.M(11.33f), rectF.centerY(), 1.0f, q1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (e2 > 0.0f) {
                tre treVar = this.D1;
                if (treVar == null) {
                    treVar = new tre(md6.M0(2131752513, str), f4, pm.o());
                    this.D1 = treVar;
                }
                treVar.p = (int) ((rectF.width() - pm.M(116.0f)) - woVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.D1.j() / 2.0f));
                canvas2 = canvas;
                this.D1.c(width, rectF.centerY(), 1.0f, eve.q1(e2, paint != null ? -1 : -2130706433), canvas2);
                this.x1.set(width - pm.M(f), rectF.top, this.D1.j() + width + pm.M(f), rectF.bottom);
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

    @Override // kc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.N1;
        un unVar = this.K1;
        float e = unVar.e(z);
        boolean z2 = this.P1;
        un unVar2 = this.M1;
        float e2 = unVar2.e(z2);
        float f5 = this.o1.f(false, this.n1);
        float f6 = 1.0f - e;
        float A = vd4.A(1.0f, this.f1, pm.M(30.0f) * f5, pm.M(41.0f)) * f6 * f;
        float V1 = pm.V1(s98.t(1.0f, e2, getWidth() * 0.35f * this.f1, rectF.right - pm.M(20.0f)), rectF.left + pm.M(20.0f), e);
        float M = rectF.bottom - pm.M(20.0f);
        boolean e3 = a3i.e(360928);
        Paint paint = this.j1;
        if (e3) {
            float M2 = pm.M(47.0f);
            yl0 yl0Var = this.k1;
            yl0Var.a = M2;
            Paint paint2 = yl0Var.d;
            f2 = 0.0f;
            yl0Var.b = (pm.M(15.0f) * 0.6f) + pm.M(47.0f);
            float M3 = pm.M(50.0f);
            f3 = e2;
            yl0 yl0Var2 = this.l1;
            yl0Var2.a = M3;
            Paint paint3 = yl0Var2.d;
            f4 = f6;
            yl0Var2.b = (pm.M(12.0f) * 0.6f) + pm.M(50.0f);
            yl0Var2.e(f5, 1.01f);
            yl0Var.e(f5, 1.02f);
            paint3.setColor(eve.q1(0.15f * f, paint.getColor()));
            canvas.save();
            float f7 = A / yl0Var2.a;
            canvas.scale(f7, f7, V1, M);
            yl0Var2.a(V1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(eve.q1(0.3f * f, paint.getColor()));
            canvas.save();
            float f8 = A / yl0Var.a;
            canvas.scale(f8, f8, V1, M);
            yl0Var.a(V1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = e2;
            f4 = f6;
        }
        float min = Math.min(A, pm.M(55.0f));
        float f9 = f * 255.0f;
        paint.setAlpha((int) f9);
        canvas.drawCircle(V1, M, min, paint);
        canvas.save();
        this.p1.rewind();
        Path path = this.p1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(V1, M, min, direction);
        canvas.clipPath(this.p1);
        Drawable drawable = this.m1;
        drawable.setBounds((int) (V1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.O1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.O1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.O1 ? f : 1.0f)) + V1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.O1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.O1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (pm.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = pm.P;
            rectF2.set(V1 - O, M - O, V1 + O, M + O);
            canvas.drawRoundRect(rectF2, pm.M(5.33f), pm.M(5.33f), this.i1);
        }
        canvas.restore();
        float f10 = unVar.c;
        float f11 = unVar2.c;
        float g = vd4.g(1.0f, f10, pm.V1(this.v1.e(this.f1 < 0.4f), f2, f11), f);
        float M4 = rectF.right - pm.M(20.0f);
        float Y1 = (pm.Y1(f11, pm.M(50.0f), pm.M(36.0f)) * g) / 2.0f;
        float f12 = 1.0f - f11;
        float V12 = pm.V1(((rectF.bottom - pm.M(80.0f)) - Y1) - ((pm.M(120.0f) * this.g1) * f12), rectF.bottom - pm.M(20.0f), 1.0f - g);
        float M5 = (pm.M(36.0f) * g) / 2.0f;
        RectF rectF3 = this.w1;
        rectF3.set(M4 - M5, V12 - Y1, M5 + M4, Y1 + V12);
        float Y12 = pm.Y1(f11, pm.M(18.0f), pm.M(14.0f));
        float M6 = pm.M(1.0f);
        float M7 = pm.M(0.66f);
        int q1 = eve.q1(g, TLObject.FLAG_29);
        Paint paint4 = this.s1;
        paint4.setShadowLayer(M6, 0.0f, M7, q1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, Y12, Y12, paint4);
        Paint c = this.V.c(g);
        if (c == null) {
            Paint paint5 = this.r1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * g));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, Y12, Y12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * g));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint6);
        }
        canvas.save();
        canvas.scale(g, g, M4, V12);
        int q12 = eve.q1(g, -1);
        Paint paint7 = this.t1;
        paint7.setColor(q12);
        int q13 = eve.q1(g * f12, -1);
        Paint paint8 = this.u1;
        paint8.setColor(q13);
        float Y13 = pm.Y1(f11, pm.M(15.33f), pm.M(13.0f));
        float Y14 = pm.Y1(f11, pm.M(12.66f), pm.M(13.0f));
        float M8 = (pm.M(4.0f) * f12) + V12;
        canvas.rotate(this.g1 * 12.0f * f12, M4, M8);
        float f13 = Y13 / 2.0f;
        float f14 = Y14 / 2.0f;
        float f15 = M8 - f14;
        RectF rectF4 = this.y1;
        rectF4.set(M4 - f13, f15, f13 + M4, M8 + f14);
        canvas.drawRoundRect(rectF4, pm.M(3.66f), pm.M(3.66f), paint7);
        if (f11 < 1.0f) {
            canvas.save();
            canvas.rotate(this.g1 * 12.0f * f12, M4, f15);
            canvas.translate(0.0f, f14 * f11);
            canvas.scale(f12, f12, M4, f15);
            this.z1.rewind();
            float M9 = pm.M(4.33f);
            float M10 = f15 - pm.M(3.66f);
            float f16 = M4 + M9;
            this.z1.moveTo(f16, pm.M(3.66f) + M10);
            this.z1.lineTo(f16, M10);
            RectF rectF5 = pm.P;
            float f17 = M4 - M9;
            rectF5.set(f17, M10 - M9, f16, M9 + M10);
            this.z1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.z1.lineTo(f17, (pm.V1(pm.V1(0.4f, 0.0f, this.g1), 1.0f, f11) * pm.M(3.66f)) + M10);
            paint8.setStrokeWidth(pm.M(2.0f));
            canvas.drawPath(this.z1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.N1) {
            ImageView imageView = this.V0;
            int visibility = imageView.getVisibility();
            un unVar3 = this.P0;
            ImageView imageView2 = this.W0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || unVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.r0) * 255.0f), 31);
                this.q1.rewind();
                this.q1.addRoundRect(rectF, pm.M(21.0f), pm.M(21.0f), direction);
                canvas.clipPath(this.q1);
                if (imageView.getVisibility() == 4 || unVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((pm.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || unVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((pm.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        drawable2.setAlpha((int) (f9 * f4));
        float timelineHeight = getTimelineHeight();
        this.b1.setBounds(pm.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - pm.M(48.0f)), (int) (rectF.left + pm.M(40.0f)), (int) ((rectF.top - timelineHeight) - pm.M(12.0f)));
        this.b1.draw(canvas);
    }

    @Override // kc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tc1 tc1Var = this.d1;
        n39 n39Var = tc1Var.h;
        tc1Var.f = true;
        if (tc1Var.g) {
            n39Var.start();
        }
        n39Var.N(tc1Var.i);
    }

    @Override // kc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tc1 tc1Var = this.d1;
        tc1Var.f = false;
        n39 n39Var = tc1Var.h;
        n39Var.stop();
        n39Var.N(null);
    }

    public void setAmplitude(double d) {
        this.n1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.V0;
        imageView.setImageResource(i);
        imageView.setContentDescription(md6.M0(z ? 2131754783 : 2131754731, null));
        this.c1 = z;
    }

    public void setOnPeriodUpdate(xjf xjfVar) {
        this.E1 = xjfVar;
    }

    public void setOnPremiumHint(xjf xjfVar) {
        this.F1 = xjfVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.Z0 = z;
        this.W0.setVisibility((!z || this.s0) ? 8 : 0);
    }

    @Override // kc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.W0.setAlpha(f2);
        this.V0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        pm.r(this.S1);
        this.O1 = true;
        this.R1 = false;
        int M = (int) ((getBounds().right - pm.M(20.0f)) - ((getWidth() * 0.35f) * this.f1));
        this.N0 = false;
        this.O0 = M;
        invalidate();
        sc1 sc1Var = this.G1;
        if (sc1Var != null) {
            if (!z) {
                if (z2) {
                    sc1Var.y = true;
                    pm.r(sc1Var.h);
                    CameraController.getInstance().stopVideoRecording(sc1Var.a.getCameraSessionRecording(), false, false);
                    sc1Var.a(false);
                } else {
                    sc1Var.c();
                }
            }
            this.G1 = null;
        }
        n();
    }
}
