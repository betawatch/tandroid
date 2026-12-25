// default package

import android.app.Activity;
import android.content.ContentUris;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class s29 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public l83 E0;
    public a1d H;
    public zp2 I;
    public acc J;
    public final so0 K;
    public final g30 L;
    public long M;
    public long N;
    public final q29 O;
    public final q29 P;
    public final q29 Q;
    public dtb R;
    public boolean S;
    public final io T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public crb d;
    public final Matrix d0;
    public a1d e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final io j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xyc n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public xo8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public dtb w;
    public final Matrix w0;
    public r6a x;
    public final Matrix x0;
    public a1d y;
    public float y0;
    public boolean z0;

    public s29(Activity activity, so0 so0Var, g30 g30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new q29(this, (byte) 1);
        this.O = new q29(this, (byte) 2);
        this.P = new q29(this, (byte) 3);
        this.Q = new q29(this, (byte) 4);
        this.T = new io(this, 0L, 350L, k93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new io(this, 0L, 320L, k93.g);
        this.k0 = false;
        this.l0 = new Matrix();
        this.m0 = new Matrix();
        this.n0 = new Matrix();
        this.o0 = true;
        this.p0 = new PointF();
        this.q0 = new PointF();
        this.w0 = new Matrix();
        this.x0 = new Matrix();
        this.D0 = new HashSet();
        this.K = so0Var;
        this.L = g30Var;
        paint.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull c2 = cq7.w1(i).c2(j);
            if (c2 != null) {
                wallPaper = c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = cq7.w1(i).P0(-j);
            if (P0 != null) {
                wallPaper = P0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable e(Drawable drawable, int i, TLRPC.WallPaper wallPaper, boolean z) {
        f64 f64Var;
        int[] iArr;
        b7c i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(mj2.h(wallPaper))) {
                return dc2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                f64Var = mj2.e(i).g(k8c.d(wallPaper.settings.emoticon));
                if (f64Var == null) {
                    return f(i, f64Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string) == null || d7c.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string2) == null || !d7c.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                c7c c7cVar = d7c.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (c7cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    c7c Q0 = !z ? d7c.Q0(str2) : d7c.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? d7c.T0(null, str3, strArr) : d7c.T0(new File(Q0.b), null, strArr);
                    iArr = d7c.Zl;
                    if (iArr != null) {
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            sparseIntArray.put(i3, iArr[i3]);
                        }
                    }
                    i2 = Q0.i(false);
                    if (i2 == null) {
                        i2.d(T0, sparseIntArray);
                    } else {
                        for (int i4 = 0; i4 < T0.size(); i4++) {
                            sparseIntArray.put(T0.keyAt(i4), T0.valueAt(i4));
                        }
                    }
                    pq2 G = d7c.G(Q0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) G.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) G.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = Q0.d;
                if (str32 == null) {
                }
                iArr = d7c.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                pq2 G2 = d7c.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        f64Var = null;
        if (f64Var == null) {
        }
    }

    public static Drawable f(int i, final f64 f64Var, final boolean z) {
        if (f64Var.m()) {
            d7c.G(f64.d(z), f64Var.g(i, z ? 1 : 0), ((e64) f64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f64Var.g(i, z ? 1 : 0);
        int i2 = d7c.ye;
        int i3 = g.get(i2, d7c.v0(null, i2, false));
        int i4 = d7c.ze;
        int i5 = g.get(i4, d7c.v0(null, i4, false));
        int i6 = d7c.Ae;
        int i7 = g.get(i6, d7c.v0(null, i6, false));
        int i8 = d7c.Be;
        int i9 = g.get(i8, d7c.v0(null, i8, false));
        final pu7 pu7Var = new pu7();
        pu7Var.v(f64Var.k(z ? 1 : 0).settings.intensity, pu7Var.t);
        pu7Var.q(true, i3, i5, i7, i9);
        pu7Var.x(0);
        final int f = pu7Var.f();
        f64Var.o(z ? 1 : 0, new ResultCallback() { // from class: p29
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((ohd) pair.second).a;
                    f64 f64Var2 = f64.this;
                    if (longValue != f64Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = f64Var2.k(z ? 1 : 0).settings.intensity;
                    pu7 pu7Var2 = pu7Var;
                    pu7Var2.v(i10, bitmap);
                    pu7Var2.w(f);
                    pu7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return pu7Var;
    }

    private void setupCollage(crb crbVar) {
        acc accVar = this.J;
        if (accVar != null) {
            accVar.setCollage(crbVar != null ? crbVar.T : null);
        }
    }

    private void setupImage(crb crbVar) {
        Utilities.g.b(new vk8(this, crbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        a1d a1dVar = this.e;
        float f3 = 0.0f;
        if (a1dVar != null) {
            if (!this.S) {
                crb crbVar = this.d;
                if (crbVar == null) {
                    f2 = 1.0f;
                } else if (!crbVar.Y) {
                    f2 = crbVar.P;
                }
                a1dVar.B0(f2);
            }
            f2 = 0.0f;
            a1dVar.B0(f2);
        }
        a1d a1dVar2 = this.y;
        if (a1dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                crb crbVar2 = this.d;
                f = crbVar2 != null ? crbVar2.u0 : 1.0f;
            }
            a1dVar2.B0(f);
        }
        a1d a1dVar3 = this.H;
        if (a1dVar3 != null) {
            if (!this.S) {
                crb crbVar3 = this.d;
                f3 = crbVar3 != null ? crbVar3.G : 1.0f;
            }
            a1dVar3.B0(f3);
        }
        zp2 zp2Var = this.I;
        if (zp2Var != null) {
            zp2Var.setMuted(this.S);
        }
    }

    public final void c(Matrix matrix) {
        if (this.d == null) {
            return;
        }
        float[] fArr = this.e0;
        fArr[0] = r0.k0 / 2.0f;
        fArr[1] = r0.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.f0 = fArr[0];
        this.g0 = fArr[1];
        crb crbVar = this.d;
        fArr[0] = crbVar.k0;
        fArr[1] = crbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        crb crbVar2 = this.d;
        fArr[0] = crbVar2.k0 / 2.0f;
        fArr[1] = crbVar2.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.W != null) {
            if (this.k0) {
                Path path = new Path();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            float f = ((drawable instanceof pu7) && ((pu7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                crb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            crb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        l83 l83Var = this.E0;
        if (l83Var != null) {
            l83Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    crb crbVar = this.d;
                    int i = crbVar.k0;
                    int i2 = crbVar.l0;
                    int i3 = crbVar.Q;
                    d17 d17Var = crbVar.m0;
                    if (((i3 + d17Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = d17Var.e;
                    float f3 = d17Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    d17 d17Var2 = this.d.m0;
                    canvas2.translate(d17Var2.a * f4, d17Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    crb crbVar2 = this.d;
                    canvas2.translate((-crbVar2.k0) / 2.0f, (-crbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                crb crbVar3 = this.d;
                int i4 = crbVar3.k0;
                int i5 = crbVar3.l0;
                Rect rect2 = this.c;
                rect2.set(0, 0, i4, i5);
                canvas2.drawBitmap(this.a, rect, rect2, paint);
                canvas2.restore();
            }
        }
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0171, code lost:
    
        if (r1 != false) goto L70;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        boolean v = v(motionEvent);
        uub uubVar = ((jub) this).G0;
        kub kubVar = uubVar.g1;
        boolean z = false;
        if (kubVar == null || !kubVar.R1) {
            vo8 vo8Var = uubVar.G1;
            uo8 uo8Var = vo8Var.M;
            if (vo8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    vo8Var.H = false;
                    vo8Var.I = System.currentTimeMillis();
                    vo8Var.J = motionEvent.getX();
                    vo8Var.K = motionEvent.getY();
                    xo8 xo8Var = vo8Var.x;
                    if (xo8Var != null) {
                        vo8Var.L = xo8Var.getEnhanceValue();
                    }
                    z = true;
                    if (motionEvent.getAction() == 0) {
                        this.B0 = System.currentTimeMillis();
                    } else if (motionEvent.getAction() == 1) {
                        if (System.currentTimeMillis() - this.B0 <= ViewConfiguration.getTapTimeout() && (runnable = this.C0) != null) {
                            runnable.run();
                        }
                        this.B0 = 0L;
                    } else if (motionEvent.getAction() == 3) {
                        this.B0 = 0L;
                    }
                    if (!z) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    if (motionEvent.getPointerCount() <= 1) {
                        super.dispatchTouchEvent(motionEvent);
                    }
                    return true;
                }
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (!vo8Var.H && System.currentTimeMillis() - vo8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(vo8Var.K - y) < Math.abs(vo8Var.J - x) && Math.abs(vo8Var.J - x) > cn.e) {
                        vo8Var.H = true;
                        cn.r(uo8Var);
                        vo8Var.r = true;
                        vo8Var.invalidate();
                    }
                    if (vo8Var.H) {
                        float f = x - vo8Var.J;
                        if (vo8Var.x == null) {
                            vo8Var.y.run();
                        }
                        xo8 xo8Var2 = vo8Var.x;
                        if (xo8Var2 == null) {
                            vo8Var.H = false;
                        } else {
                            float enhanceValue = xo8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (cn.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(vo8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (xwa.o() == 2 ? 5 : 10)) {
                                    cn.b4(vo8Var);
                                    vo8Var.L = i;
                                }
                            } else {
                                try {
                                    vo8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                vo8Var.L = i;
                            }
                            vo8Var.x.setEnhanceValue(i);
                            xo8 xo8Var3 = vo8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((xo8Var3 == null ? 0.0f : xo8Var3.getEnhanceValue()) * 100.0f)), vo8Var.b, vo8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            vo8Var.f = staticLayout;
                            vo8Var.h = staticLayout.getLineCount() > 0 ? vo8Var.f.getLineWidth(0) : 0.0f;
                            vo8Var.n = vo8Var.f.getLineCount() > 0 ? vo8Var.f.getLineLeft(0) : 0.0f;
                            vo8Var.invalidate();
                        }
                    }
                    vo8Var.J = x;
                    vo8Var.K = y;
                } else if (action == 1 || action == 3) {
                    vo8Var.H = false;
                    vo8Var.I = -1L;
                    xo8 xo8Var4 = vo8Var.x;
                    if (xo8Var4 != null) {
                        vo8Var.L = xo8Var4.getEnhanceValue();
                    }
                    cn.h3(uo8Var, 600L);
                }
            } else if (vo8Var.r) {
                vo8Var.r = false;
                vo8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        crb crbVar;
        crb crbVar2;
        xyc xycVar = this.n;
        if (view == xycVar && (crbVar2 = this.d) != null && crbVar2.u) {
            return false;
        }
        if ((view != xycVar && view != this.r) || (crbVar = this.d) == null || crbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            crb crbVar3 = this.d;
            int i = crbVar3.k0;
            int i2 = crbVar3.l0;
            int i3 = crbVar3.Q;
            d17 d17Var = crbVar3.m0;
            if (((i3 + d17Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = d17Var.e;
            float f2 = d17Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            crb crbVar4 = this.d;
            canvas.translate((-crbVar4.k0) / 2.0f, (-crbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(cxc cxcVar, View... viewArr) {
        xyc xycVar;
        int M = (int) (cn.M(26.0f) * cn.p);
        int M2 = (int) (cn.M(30.33f) * cn.p);
        int M3 = (int) (cn.M(4.0f) * cn.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xycVar = this.n) != null) {
                    r5[i] = xycVar.getBitmap();
                } else if (view2 instanceof TextureView) {
                    r5[i] = ((TextureView) view2).getBitmap();
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    r5[i] = Bitmap.createBitmap(M, M2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(r5[i]);
                    canvas.save();
                    float max = Math.max(M / viewArr[i].getWidth(), M2 / viewArr[i].getHeight());
                    canvas.scale(max, max);
                    viewArr[i].draw(canvas);
                    canvas.restore();
                }
            }
        }
        Utilities.e.b(new ey2(M, M2, M3, r5, cxcVar, (byte) 1));
    }

    public int getContentHeight() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 1;
        }
        return crbVar.l0;
    }

    public int getContentWidth() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 1;
        }
        return crbVar.k0;
    }

    public long getCurrentPosition() {
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        a1d a1dVar2 = this.y;
        if (a1dVar2 != null) {
            return a1dVar2.S();
        }
        a1d a1dVar3 = this.H;
        if (a1dVar3 != null) {
            return a1dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        crb crbVar = this.d;
        if (crbVar != null) {
            double d = crbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        a1d a1dVar = this.e;
        if (a1dVar == null || a1dVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        crb crbVar = this.d;
        if (crbVar == null) {
            return 0;
        }
        return crbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public xyc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        crb crbVar;
        return (this.I == null || (crbVar = this.d) == null || !crbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(crb crbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (crbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? cn.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (crbVar.K) {
                Bitmap bitmap = crbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = crbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(crbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(crbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && crbVar.K && crbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = crbVar.Z0;
                        if (file == null) {
                            file = crbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        tq1 tq1Var = new tq1((Object) this, (Object) crbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = crbVar.K;
                        bitmapArr[0] = crb.q(tq1Var, measuredWidth, i, !z ? crbVar.Q : 0, !z);
                        zArr[0] = false;
                    }
                }
            }
            j = -1;
            j2 = j;
            if (j2 >= 0) {
            }
            if (bitmapArr[0] == null) {
            }
        }
        cn.g3(new jb7(this, bitmapArr, crbVar, zArr, (byte) 25));
    }

    public final void l(crb crbVar) {
        this.d = crbVar;
        if (crbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (crbVar.K) {
            setupImage(crbVar);
            if (crbVar.A0 == 0 && crbVar.B0 == 0) {
                crbVar.y(new q29(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(crbVar);
            r();
        }
        a();
        u(crbVar);
        q(crbVar, false);
        s(crbVar, null, false);
    }

    public final void m(long j) {
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            a1d a1dVar2 = this.y;
            if (a1dVar2 != null) {
                a1dVar2.p0(j, false);
            } else {
                a1d a1dVar3 = this.H;
                if (a1dVar3 != null) {
                    a1dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(crb crbVar, epb epbVar, long j) {
        this.d = crbVar;
        byte b = 0;
        if (crbVar == null) {
            t(null, epbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (crbVar.v()) {
            setupImage(null);
            t(null, epbVar, j);
            setupCollage(crbVar);
        } else if (crbVar.K) {
            setupImage(crbVar);
            setupCollage(null);
            t(crbVar, epbVar, j);
            if (crbVar.A0 == 0 && crbVar.B0 == 0) {
                crbVar.y(new q29(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, epbVar, 0L);
            setupImage(crbVar);
            r();
        }
        a();
        u(crbVar);
        q(crbVar, false);
        s(crbVar, null, false);
    }

    public final void o(TextureView textureView, xo8 xo8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = xo8Var;
        this.r = textureView;
        if (xo8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            io4 io4Var = xo8Var.p0;
            if (io4Var != null) {
                io4Var.f(i, i2);
            } else {
                xo8Var.N0 = i;
                xo8Var.O0 = i2;
            }
        }
        TextureView textureView3 = this.r;
        if (textureView3 != null) {
            addView(textureView3);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.o0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        v(motionEvent);
        return true;
    }

    public final void p(qh7 qh7Var) {
        long duration;
        crb crbVar = this.d;
        if (crbVar != null) {
            crbVar.j = true;
            if (qh7Var != null) {
                int i = qh7Var.K1;
                if (qh7Var.k != null) {
                    TLRPC.Document I0 = qh7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(qh7Var.k.attachPath)) {
                        mk4.I(i);
                        File M = mk4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            mk4.I(i);
                            M = mk4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                crb crbVar2 = this.d;
                                crbVar2.y = null;
                                crbVar2.z = null;
                                crbVar2.A = null;
                                crbVar2.B = null;
                                crbVar2.D = 0L;
                                crbVar2.C = 0L;
                                crbVar2.E = 0.0f;
                                crbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = qh7Var.k.attachPath;
                    }
                    crb crbVar3 = this.d;
                    crbVar3.A = null;
                    crbVar3.B = null;
                    if (I0 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = arrayList.get(i3);
                            i3++;
                            TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = documentAttribute2.performer;
                                if (!TextUtils.isEmpty(documentAttribute2.title)) {
                                    this.d.B = documentAttribute2.title;
                                }
                                this.d.C = (long) (documentAttribute2.duration * 1000.0d);
                            } else if (documentAttribute2 instanceof TLRPC.TL_documentAttributeFilename) {
                                this.d.B = documentAttribute2.file_name;
                            }
                        }
                    }
                    crb crbVar4 = this.d;
                    crbVar4.D = 0L;
                    if (crbVar4.K) {
                        crbVar4.D = (long) (crbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            crb crbVar5 = ((yp2) obj).n;
                            if (crbVar5 != null && crbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    crb crbVar6 = this.d;
                    duration = crbVar6.K ? getDuration() : crbVar6.C;
                    acc accVar = this.J;
                    int maxCount = accVar == null ? 1 : accVar.getMaxCount();
                    crb crbVar7 = this.d;
                    crbVar7.F = crbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            crbVar.y = null;
            crbVar.z = null;
            crbVar.A = null;
            crbVar.B = null;
            crbVar.D = 0L;
            crbVar.C = 0L;
            crbVar.E = 0.0f;
            crbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(crb crbVar, boolean z) {
        boolean z2;
        a1d a1dVar = this.H;
        if (a1dVar != null) {
            a1dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (crbVar != null) {
            acc accVar = this.J;
            boolean z3 = false;
            if (accVar != null) {
                String str = crbVar.y;
                String str2 = crbVar.A;
                String str3 = crbVar.B;
                long j = crbVar.C;
                long j2 = crbVar.D;
                float f = crbVar.E;
                float f2 = crbVar.F;
                float f3 = crbVar.G;
                if (!TextUtils.equals(accVar.S, str)) {
                    rbc rbcVar = accVar.e0;
                    if (rbcVar != null) {
                        rbcVar.a();
                        accVar.e0 = null;
                        accVar.b0 = false;
                    }
                    accVar.S = str;
                    accVar.v();
                }
                accVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                accVar.R = !isEmpty;
                if (isEmpty) {
                    accVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (accVar.R) {
                    accVar.V = j;
                    accVar.U = j2 - ((long) (j * f));
                    accVar.W = f;
                    accVar.a0 = f2;
                    accVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, accVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        accVar.Q0 = staticLayout;
                        accVar.R0 = staticLayout.getLineCount() > 0 ? accVar.Q0.getLineWidth(0) : 0.0f;
                        accVar.S0 = accVar.Q0.getLineCount() > 0 ? accVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        accVar.R0 = 0.0f;
                        accVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, accVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        accVar.U0 = staticLayout2;
                        accVar.V0 = staticLayout2.getLineCount() > 0 ? accVar.U0.getLineWidth(0) : 0.0f;
                        accVar.W0 = accVar.U0.getLineCount() > 0 ? accVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        accVar.V0 = 0.0f;
                        accVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    accVar.i0.g(accVar.R, true);
                }
                accVar.invalidate();
            } else {
                z2 = true;
            }
            if (crbVar.y != null) {
                a1d a1dVar2 = new a1d();
                this.H = a1dVar2;
                a1dVar2.H = z2;
                a1dVar2.N = new dv8(this, z2 ? (byte) 1 : (byte) 0);
                a1dVar2.i0(Uri.fromFile(new File(crbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (crbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            uub uubVar = ((jub) this).G0;
            ytb ytbVar = uubVar.z1;
            if (ytbVar != null) {
                crb crbVar2 = uubVar.O1;
                if (crbVar2 != null && crbVar2.y != null) {
                    z3 = z2;
                }
                ytbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : cn.q.y;
        crb crbVar = this.d;
        int i = crbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || crbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new ht0((Object) this, measuredHeight, (byte) 3).a(t6f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            crb crbVar2 = this.d;
            int i2 = crbVar2.A0;
            this.b0 = i2;
            int i3 = crbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xyc xycVar = this.n;
            if (xycVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                io4 io4Var = xycVar.b;
                if (io4Var == null) {
                    xycVar.n = i4;
                    xycVar.r = i5;
                } else {
                    io4Var.f(i4, i5);
                }
            }
            xo8 xo8Var = this.s;
            if (xo8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                io4 io4Var2 = xo8Var.p0;
                if (io4Var2 != null) {
                    io4Var2.f(i6, i7);
                } else {
                    xo8Var.N0 = i6;
                    xo8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(crb crbVar, r6a r6aVar, boolean z) {
        a1d a1dVar;
        if (crbVar == null || crbVar.o0 == null) {
            a1d a1dVar2 = this.y;
            if (a1dVar2 != null) {
                a1dVar2.f0();
                this.y.l0();
                this.y = null;
            }
            acc accVar = this.J;
            if (accVar != null) {
                accVar.setRoundNull(z);
            }
            this.x = null;
            cn.r(this.O);
            return;
        }
        a1d a1dVar3 = this.y;
        if (a1dVar3 != null) {
            a1dVar3.l0();
            this.y = null;
        }
        a1d a1dVar4 = new a1d();
        this.y = a1dVar4;
        a1dVar4.H = true;
        a1dVar4.N = new r29((Object) this, (byte) 0);
        this.y.i0(Uri.fromFile(crbVar.o0), "other");
        b();
        this.x = r6aVar;
        if (r6aVar != null && (a1dVar = this.y) != null) {
            a1dVar.z0(r6aVar.z0);
        }
        this.J.t(crbVar.o0.getAbsolutePath(), crbVar.q0, crbVar.r0, crbVar.s0, crbVar.t0, crbVar.u0, z);
        y(true);
    }

    public void set(crb crbVar) {
        n(crbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(zp2 zp2Var) {
        this.I = zp2Var;
    }

    public void setCropEditorDrawing(l83 l83Var) {
        if (this.E0 != l83Var) {
            this.E0 = l83Var;
            invalidate();
        }
    }

    public void setDraw(boolean z) {
        this.i0 = z;
        invalidate();
    }

    public void setOnTapListener(Runnable runnable) {
        this.C0 = runnable;
    }

    public void setVideoTimelineView(acc accVar) {
        this.J = accVar;
        if (accVar != null) {
            accVar.setDelegate(new jo4((Object) this, (byte) 29));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(crb crbVar, epb epbVar, long j) {
        ArrayList arrayList;
        xo0 xo0Var;
        if (crbVar == null || crbVar.v()) {
            a1d a1dVar = this.e;
            if (a1dVar != null) {
                a1dVar.f0();
                this.e.l0();
                this.e = null;
            }
            g30 g30Var = this.L;
            if (g30Var == null || !g30Var.g) {
                xyc xycVar = this.n;
                if (xycVar != null) {
                    xycVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new q29(this, (byte) 6)).start();
                }
            } else {
                g30Var.a(null);
            }
            acc accVar = this.J;
            if (accVar != null) {
                accVar.u(false, null, 1L, 0.0f);
            }
            cn.r(this.O);
            if (epbVar != null) {
                cn.g3(epbVar);
                return;
            }
            return;
        }
        a1d a1dVar2 = this.e;
        if (a1dVar2 != null) {
            a1dVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        a1d a1dVar3 = new a1d();
        this.e = a1dVar3;
        a1dVar3.H = true;
        a1dVar3.N = new xg8(this, crbVar, new Runnable[]{epbVar}, b);
        xyc xycVar2 = this.n;
        if (xycVar2 != null) {
            xycVar2.clearAnimation();
            xyc xycVar3 = this.n;
            io4 io4Var = xycVar3.b;
            if (io4Var != null) {
                io4Var.postRunnable(new go4(io4Var, b2));
            }
            xycVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new xyc(this.e, getContext());
        this.K.e();
        xyc xycVar4 = this.n;
        so0 so0Var = crbVar.u ? null : this.K;
        xycVar4.s = so0Var;
        io4 io4Var2 = xycVar4.b;
        if (io4Var2 != null && (xo0Var = io4Var2.M) != null) {
            so0 so0Var2 = xo0Var.t;
            if (so0Var2 != null && so0Var2.m != null) {
                so0Var2.m = null;
            }
            xo0Var.t = so0Var;
            if (so0Var != null && so0Var.m != xo0Var) {
                so0Var.m = xo0Var;
                so0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        g30 g30Var2 = this.L;
        if (g30Var2 == null || !g30Var2.g) {
            this.n.setAlpha(epbVar != null ? 1.0f : 0.0f);
            addView(this.n, eff.e(-2, -2, 51));
        } else {
            g30Var2.a(this.n);
        }
        bi7 bi7Var = new bi7(this, (byte) 19);
        brb brbVar = crbVar.d1;
        if (brbVar != null) {
            bi7Var.a(brbVar);
        } else if (!crbVar.K || Build.VERSION.SDK_INT < 24) {
            brb brbVar2 = new brb();
            crbVar.d1 = brbVar2;
            bi7Var.a(brbVar2);
        } else {
            Utilities.e.b(new yqb(crbVar, bi7Var, b));
        }
        File file = crbVar.Z0;
        if (file == null) {
            file = crbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        if (crbVar.h) {
            j = (long) ((crbVar.Z * crbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = crbVar.u && (arrayList = crbVar.v) != null && arrayList.size() == 1 && ((qh7) crbVar.v.get(0)).D == 5;
        acc accVar2 = this.J;
        File file2 = crbVar.Z0;
        if (file2 == null) {
            file2 = crbVar.L;
        }
        accVar2.u(z, file2.getAbsolutePath(), getDuration(), crbVar.P);
        this.J.setVideoLeft(crbVar.Z);
        this.J.setVideoRight(crbVar.a0);
        acc accVar3 = this.J;
        if (accVar3 == null || j <= 0) {
            return;
        }
        accVar3.setProgress(j);
    }

    public final void u(crb crbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (crbVar == null) {
            this.W = null;
            return;
        }
        long j = crbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, crbVar.a, j, crbVar.y0);
        crbVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        so0 so0Var = this.K;
        if (so0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                so0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                so0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
            } else {
                int intrinsicWidth = drawable2.getIntrinsicWidth();
                int intrinsicHeight = this.W.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    intrinsicWidth = 1080;
                    intrinsicHeight = 1920;
                }
                float f = intrinsicWidth;
                float f2 = intrinsicHeight;
                float max = Math.max(100.0f / f, 100.0f / f2);
                if (max > 1.0f) {
                    intrinsicWidth = (int) (f * max);
                    intrinsicHeight = (int) (f2 * max);
                }
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                this.W.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.W.draw(new Canvas(createBitmap));
                so0Var.f(createBitmap, true);
            }
        }
        invalidate();
    }

    public final boolean v(MotionEvent motionEvent) {
        double d;
        float f;
        PointF pointF;
        if (this.o0) {
            boolean z = motionEvent.getPointerCount() > 1;
            PointF pointF2 = this.q0;
            if (z) {
                pointF2.x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pointF2.y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                f = hgf.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                d = Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
            } else {
                pointF2.x = motionEvent.getX(0);
                pointF2.y = motionEvent.getY(0);
                d = 0.0d;
                f = 0.0f;
            }
            boolean z2 = this.t0;
            PointF pointF3 = this.p0;
            if (z2 != z) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y;
                this.r0 = f;
                this.s0 = d;
                this.t0 = z;
            }
            if (this.d != null) {
                float width = r2.i0 / getWidth();
                int actionMasked = motionEvent.getActionMasked();
                Matrix matrix = this.w0;
                if (actionMasked == 0) {
                    this.y0 = 0.0f;
                    this.z0 = false;
                    invalidate();
                    this.A0 = true;
                    matrix.set(this.d.n0);
                }
                if (motionEvent.getActionMasked() == 2 && this.A0 && this.d != null) {
                    float f2 = pointF2.x * width;
                    float f3 = pointF2.y * width;
                    float f4 = pointF3.x * width;
                    float f5 = pointF3.y * width;
                    if (motionEvent.getPointerCount() > 1) {
                        float f6 = this.r0;
                        if (f6 != 0.0f) {
                            float f7 = f / f6;
                            matrix.postScale(f7, f7, f2, f3);
                        }
                        pointF = pointF2;
                        float degrees = (float) Math.toDegrees(d - this.s0);
                        float f8 = this.y0 + degrees;
                        this.y0 = f8;
                        if (!this.v0) {
                            boolean z3 = Math.abs(f8) > 20.0f;
                            this.v0 = z3;
                            if (!z3) {
                                c(matrix);
                                this.v0 = (((float) Math.round(this.h0 / 90.0f)) * 90.0f) - this.h0 > 20.0f;
                            }
                            if (!this.z0) {
                                cn.b4(this);
                                this.z0 = true;
                            }
                        }
                        if (this.v0) {
                            matrix.postRotate(degrees, f2, f3);
                        }
                        this.u0 = true;
                    } else {
                        pointF = pointF2;
                    }
                    if (motionEvent.getPointerCount() > 1 || this.u0) {
                        matrix.postTranslate(f2 - f4, f3 - f5);
                    }
                    Matrix matrix2 = this.x0;
                    matrix2.set(matrix);
                    Matrix matrix3 = this.d0;
                    matrix3.set(matrix);
                    c(matrix3);
                    float round = (Math.round(this.h0 / 90.0f) * 90.0f) - this.h0;
                    if (this.v0) {
                        if (Math.abs(round) < 3.5f) {
                            matrix2.postRotate(round, this.f0, this.g0);
                            if (!this.z0) {
                                cn.b4(this);
                                this.z0 = true;
                            }
                        } else {
                            this.z0 = false;
                        }
                    }
                    this.d.n0.set(matrix2);
                    this.d.j = true;
                    a();
                    invalidate();
                } else {
                    pointF = pointF2;
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getPointerCount() <= 1) {
                        this.u0 = false;
                        uub uubVar = ((jub) this).G0;
                        uubVar.s1.a(true, false, uubVar.m0);
                        uubVar.s1.b(uubVar.g1.getText());
                    }
                    this.A0 = false;
                    this.v0 = false;
                    this.y0 = 0.0f;
                    this.z0 = false;
                    invalidate();
                }
                PointF pointF4 = pointF;
                pointF3.x = pointF4.x;
                pointF3.y = pointF4.y;
                this.r0 = f;
                this.s0 = d;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.W == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        if (r3 <= (r11 + r9)) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(boolean z) {
        long S;
        boolean c0;
        if (this.H == null || this.d == null) {
            return;
        }
        boolean z2 = true;
        if (this.e == null && this.y == null && !i()) {
            this.H.t0(this.D0.isEmpty());
            this.H.r0(true);
            long S2 = this.H.S();
            if (!z || this.H.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.H.U();
            crb crbVar = this.d;
            if ((U < crbVar.E || U > crbVar.F) && System.currentTimeMillis() - this.N > 500) {
                this.N = System.currentTimeMillis();
                this.H.p0(-this.d.D, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.I.getPositionWithOffset();
            c0 = this.I.u0;
        } else {
            a1d a1dVar = this.e;
            if (a1dVar == null) {
                a1dVar = this.y;
            }
            S = a1dVar.S();
            c0 = a1dVar.c0();
        }
        crb crbVar2 = this.d;
        float f = crbVar2.F;
        float f2 = crbVar2.E;
        float f3 = crbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = crbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (crbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? v28.W4 : v28.E1)) {
                this.H.p0(j3, false);
            }
        }
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.D0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        a1d a1dVar = this.e;
        if (a1dVar != null) {
            a1dVar.t0(hashSet.isEmpty());
        }
        zp2 zp2Var = this.I;
        if (zp2Var != null) {
            zp2Var.setPlaying(hashSet.isEmpty());
        }
        w(true);
        y(true);
    }

    public final void y(boolean z) {
        long S;
        boolean c0;
        if (this.y == null || this.d == null) {
            return;
        }
        if (this.e == null && !i()) {
            this.y.t0(this.D0.isEmpty());
            this.y.r0(true);
            r6a r6aVar = this.x;
            if (r6aVar != null && !r6aVar.G0) {
                r6aVar.G0 = true;
                r6aVar.H0.g(true, true);
                r6aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            crb crbVar = this.d;
            if ((U < crbVar.s0 || U > crbVar.t0) && System.currentTimeMillis() - this.N > 500) {
                this.N = System.currentTimeMillis();
                this.y.p0(-this.d.r0, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.I.getPositionWithOffset();
            c0 = this.I.u0;
        } else {
            S = this.e.S();
            c0 = this.e.c0();
        }
        crb crbVar2 = this.d;
        float f = crbVar2.t0;
        float f2 = crbVar2.s0;
        float f3 = crbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = crbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        r6a r6aVar2 = this.x;
        if (r6aVar2 != null && r6aVar2.G0 != z2) {
            r6aVar2.G0 = z2;
            r6aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? v28.W4 : v28.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
