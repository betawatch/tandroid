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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class s39 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public n83 E0;
    public m2d H;
    public bq2 I;
    public kdc J;
    public final to0 K;
    public final g30 L;
    public long M;
    public long N;
    public final q39 O;
    public final q39 P;
    public final q39 Q;
    public bub R;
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
    public bsb d;
    public final Matrix d0;
    public m2d e;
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
    public j0d n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public wp8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public bub w;
    public final Matrix w0;
    public r7a x;
    public final Matrix x0;
    public m2d y;
    public float y0;
    public boolean z0;

    public s39(Activity activity, to0 to0Var, g30 g30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new q39(this, (byte) 1);
        this.O = new q39(this, (byte) 2);
        this.P = new q39(this, (byte) 3);
        this.Q = new q39(this, (byte) 4);
        this.T = new io(this, 0L, 350L, m93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new io(this, 0L, 320L, m93.g);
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
        this.K = to0Var;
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
            TLRPC.UserFull b2 = pq7.v1(i).b2(j);
            if (b2 != null) {
                wallPaper = b2.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = pq7.v1(i).O0(-j);
            if (O0 != null) {
                wallPaper = O0.wallpaper;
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
        h64 h64Var;
        int[] iArr;
        j8c i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(oj2.h(wallPaper))) {
                return fc2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                h64Var = oj2.e(i).g(s9c.d(wallPaper.settings.emoticon));
                if (h64Var == null) {
                    return f(i, h64Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                k8c k8cVar = l8c.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    k8c Q0 = !z ? l8c.Q0(str2) : l8c.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? l8c.T0(null, str3, strArr) : l8c.T0(new File(Q0.b), null, strArr);
                    iArr = l8c.Zl;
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
                    rq2 G = l8c.G(Q0, sparseIntArray, strArr[0], 0, true);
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
                iArr = l8c.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                rq2 G2 = l8c.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        h64Var = null;
        if (h64Var == null) {
        }
    }

    public static Drawable f(int i, final h64 h64Var, final boolean z) {
        if (h64Var.m()) {
            l8c.G(h64.d(z), h64Var.g(i, z ? 1 : 0), ((g64) h64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = h64Var.g(i, z ? 1 : 0);
        int i2 = l8c.ye;
        int i3 = g.get(i2, l8c.v0(null, i2, false));
        int i4 = l8c.ze;
        int i5 = g.get(i4, l8c.v0(null, i4, false));
        int i6 = l8c.Ae;
        int i7 = g.get(i6, l8c.v0(null, i6, false));
        int i8 = l8c.Be;
        int i9 = g.get(i8, l8c.v0(null, i8, false));
        final dv7 dv7Var = new dv7();
        dv7Var.v(h64Var.k(z ? 1 : 0).settings.intensity, dv7Var.t);
        dv7Var.q(true, i3, i5, i7, i9);
        dv7Var.x(0);
        final int f = dv7Var.f();
        h64Var.o(z ? 1 : 0, new ResultCallback() { // from class: p39
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((xid) pair.second).a;
                    h64 h64Var2 = h64.this;
                    if (longValue != h64Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = h64Var2.k(z ? 1 : 0).settings.intensity;
                    dv7 dv7Var2 = dv7Var;
                    dv7Var2.v(i10, bitmap);
                    dv7Var2.w(f);
                    dv7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return dv7Var;
    }

    private void setupCollage(bsb bsbVar) {
        kdc kdcVar = this.J;
        if (kdcVar != null) {
            kdcVar.setCollage(bsbVar != null ? bsbVar.T : null);
        }
    }

    private void setupImage(bsb bsbVar) {
        Utilities.g.b(new bj8(this, bsbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        m2d m2dVar = this.e;
        float f3 = 0.0f;
        if (m2dVar != null) {
            if (!this.S) {
                bsb bsbVar = this.d;
                if (bsbVar == null) {
                    f2 = 1.0f;
                } else if (!bsbVar.Y) {
                    f2 = bsbVar.P;
                }
                m2dVar.B0(f2);
            }
            f2 = 0.0f;
            m2dVar.B0(f2);
        }
        m2d m2dVar2 = this.y;
        if (m2dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                bsb bsbVar2 = this.d;
                f = bsbVar2 != null ? bsbVar2.u0 : 1.0f;
            }
            m2dVar2.B0(f);
        }
        m2d m2dVar3 = this.H;
        if (m2dVar3 != null) {
            if (!this.S) {
                bsb bsbVar3 = this.d;
                f3 = bsbVar3 != null ? bsbVar3.G : 1.0f;
            }
            m2dVar3.B0(f3);
        }
        bq2 bq2Var = this.I;
        if (bq2Var != null) {
            bq2Var.setMuted(this.S);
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
        bsb bsbVar = this.d;
        fArr[0] = bsbVar.k0;
        fArr[1] = bsbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        bsb bsbVar2 = this.d;
        fArr[0] = bsbVar2.k0 / 2.0f;
        fArr[1] = bsbVar2.l0;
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
            float f = ((drawable instanceof dv7) && ((dv7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                bsb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            bsb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        n83 n83Var = this.E0;
        if (n83Var != null) {
            n83Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    bsb bsbVar = this.d;
                    int i = bsbVar.k0;
                    int i2 = bsbVar.l0;
                    int i3 = bsbVar.Q;
                    s17 s17Var = bsbVar.m0;
                    if (((i3 + s17Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = s17Var.e;
                    float f3 = s17Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    s17 s17Var2 = this.d.m0;
                    canvas2.translate(s17Var2.a * f4, s17Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    bsb bsbVar2 = this.d;
                    canvas2.translate((-bsbVar2.k0) / 2.0f, (-bsbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                bsb bsbVar3 = this.d;
                int i4 = bsbVar3.k0;
                int i5 = bsbVar3.l0;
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
        svb svbVar = ((ivb) this).G0;
        jvb jvbVar = svbVar.g1;
        boolean z = false;
        if (jvbVar == null || !jvbVar.R1) {
            up8 up8Var = svbVar.G1;
            x28 x28Var = up8Var.M;
            if (up8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    up8Var.H = false;
                    up8Var.I = System.currentTimeMillis();
                    up8Var.J = motionEvent.getX();
                    up8Var.K = motionEvent.getY();
                    wp8 wp8Var = up8Var.x;
                    if (wp8Var != null) {
                        up8Var.L = wp8Var.getEnhanceValue();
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
                    if (!up8Var.H && System.currentTimeMillis() - up8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(up8Var.K - y) < Math.abs(up8Var.J - x) && Math.abs(up8Var.J - x) > cn.e) {
                        up8Var.H = true;
                        cn.r(x28Var);
                        up8Var.r = true;
                        up8Var.invalidate();
                    }
                    if (up8Var.H) {
                        float f = x - up8Var.J;
                        if (up8Var.x == null) {
                            up8Var.y.run();
                        }
                        wp8 wp8Var2 = up8Var.x;
                        if (wp8Var2 == null) {
                            up8Var.H = false;
                        } else {
                            float enhanceValue = wp8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (cn.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(up8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (yxa.o() == 2 ? 5 : 10)) {
                                    cn.b4(up8Var);
                                    up8Var.L = i;
                                }
                            } else {
                                try {
                                    up8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                up8Var.L = i;
                            }
                            up8Var.x.setEnhanceValue(i);
                            wp8 wp8Var3 = up8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((wp8Var3 == null ? 0.0f : wp8Var3.getEnhanceValue()) * 100.0f)), up8Var.b, up8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            up8Var.f = staticLayout;
                            up8Var.h = staticLayout.getLineCount() > 0 ? up8Var.f.getLineWidth(0) : 0.0f;
                            up8Var.n = up8Var.f.getLineCount() > 0 ? up8Var.f.getLineLeft(0) : 0.0f;
                            up8Var.invalidate();
                        }
                    }
                    up8Var.J = x;
                    up8Var.K = y;
                } else if (action == 1 || action == 3) {
                    up8Var.H = false;
                    up8Var.I = -1L;
                    wp8 wp8Var4 = up8Var.x;
                    if (wp8Var4 != null) {
                        up8Var.L = wp8Var4.getEnhanceValue();
                    }
                    cn.h3(x28Var, 600L);
                }
            } else if (up8Var.r) {
                up8Var.r = false;
                up8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bsb bsbVar;
        bsb bsbVar2;
        j0d j0dVar = this.n;
        if (view == j0dVar && (bsbVar2 = this.d) != null && bsbVar2.u) {
            return false;
        }
        if ((view != j0dVar && view != this.r) || (bsbVar = this.d) == null || bsbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            bsb bsbVar3 = this.d;
            int i = bsbVar3.k0;
            int i2 = bsbVar3.l0;
            int i3 = bsbVar3.Q;
            s17 s17Var = bsbVar3.m0;
            if (((i3 + s17Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = s17Var.e;
            float f2 = s17Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            bsb bsbVar4 = this.d;
            canvas.translate((-bsbVar4.k0) / 2.0f, (-bsbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(kyc kycVar, View... viewArr) {
        j0d j0dVar;
        int M = (int) (cn.M(26.0f) * cn.p);
        int M2 = (int) (cn.M(30.33f) * cn.p);
        int M3 = (int) (cn.M(4.0f) * cn.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (j0dVar = this.n) != null) {
                    r5[i] = j0dVar.getBitmap();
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
        Utilities.e.b(new gy2(M, M2, M3, r5, kycVar, (byte) 1));
    }

    public int getContentHeight() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 1;
        }
        return bsbVar.l0;
    }

    public int getContentWidth() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 1;
        }
        return bsbVar.k0;
    }

    public long getCurrentPosition() {
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            return m2dVar.S();
        }
        m2d m2dVar2 = this.y;
        if (m2dVar2 != null) {
            return m2dVar2.S();
        }
        m2d m2dVar3 = this.H;
        if (m2dVar3 != null) {
            return m2dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        bsb bsbVar = this.d;
        if (bsbVar != null) {
            double d = bsbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        m2d m2dVar = this.e;
        if (m2dVar == null || m2dVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        bsb bsbVar = this.d;
        if (bsbVar == null) {
            return 0;
        }
        return bsbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public j0d getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        bsb bsbVar;
        return (this.I == null || (bsbVar = this.d) == null || !bsbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(bsb bsbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (bsbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? cn.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (bsbVar.K) {
                Bitmap bitmap = bsbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = bsbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(bsbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(bsbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && bsbVar.K && bsbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = bsbVar.Z0;
                        if (file == null) {
                            file = bsbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        vq1 vq1Var = new vq1((Object) this, (Object) bsbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = bsbVar.K;
                        bitmapArr[0] = bsb.q(vq1Var, measuredWidth, i, !z ? bsbVar.Q : 0, !z);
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
        cn.g3(new yb7(this, bitmapArr, bsbVar, zArr, (byte) 25));
    }

    public final void l(bsb bsbVar) {
        this.d = bsbVar;
        if (bsbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bsbVar.K) {
            setupImage(bsbVar);
            if (bsbVar.A0 == 0 && bsbVar.B0 == 0) {
                bsbVar.y(new q39(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(bsbVar);
            r();
        }
        a();
        u(bsbVar);
        q(bsbVar, false);
        s(bsbVar, null, false);
    }

    public final void m(long j) {
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            m2d m2dVar2 = this.y;
            if (m2dVar2 != null) {
                m2dVar2.p0(j, false);
            } else {
                m2d m2dVar3 = this.H;
                if (m2dVar3 != null) {
                    m2dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(bsb bsbVar, rpb rpbVar, long j) {
        this.d = bsbVar;
        byte b = 0;
        if (bsbVar == null) {
            t(null, rpbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bsbVar.v()) {
            setupImage(null);
            t(null, rpbVar, j);
            setupCollage(bsbVar);
        } else if (bsbVar.K) {
            setupImage(bsbVar);
            setupCollage(null);
            t(bsbVar, rpbVar, j);
            if (bsbVar.A0 == 0 && bsbVar.B0 == 0) {
                bsbVar.y(new q39(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, rpbVar, 0L);
            setupImage(bsbVar);
            r();
        }
        a();
        u(bsbVar);
        q(bsbVar, false);
        s(bsbVar, null, false);
    }

    public final void o(TextureView textureView, wp8 wp8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = wp8Var;
        this.r = textureView;
        if (wp8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            ko4 ko4Var = wp8Var.p0;
            if (ko4Var != null) {
                ko4Var.f(i, i2);
            } else {
                wp8Var.N0 = i;
                wp8Var.O0 = i2;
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

    public final void p(fi7 fi7Var) {
        long duration;
        bsb bsbVar = this.d;
        if (bsbVar != null) {
            bsbVar.j = true;
            if (fi7Var != null) {
                int i = fi7Var.K1;
                if (fi7Var.k != null) {
                    TLRPC.Document I0 = fi7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(fi7Var.k.attachPath)) {
                        ok4.I(i);
                        File M = ok4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            ok4.I(i);
                            M = ok4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                bsb bsbVar2 = this.d;
                                bsbVar2.y = null;
                                bsbVar2.z = null;
                                bsbVar2.A = null;
                                bsbVar2.B = null;
                                bsbVar2.D = 0L;
                                bsbVar2.C = 0L;
                                bsbVar2.E = 0.0f;
                                bsbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = fi7Var.k.attachPath;
                    }
                    bsb bsbVar3 = this.d;
                    bsbVar3.A = null;
                    bsbVar3.B = null;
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
                    bsb bsbVar4 = this.d;
                    bsbVar4.D = 0L;
                    if (bsbVar4.K) {
                        bsbVar4.D = (long) (bsbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bsb bsbVar5 = ((aq2) obj).n;
                            if (bsbVar5 != null && bsbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    bsb bsbVar6 = this.d;
                    duration = bsbVar6.K ? getDuration() : bsbVar6.C;
                    kdc kdcVar = this.J;
                    int maxCount = kdcVar == null ? 1 : kdcVar.getMaxCount();
                    bsb bsbVar7 = this.d;
                    bsbVar7.F = bsbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            bsbVar.y = null;
            bsbVar.z = null;
            bsbVar.A = null;
            bsbVar.B = null;
            bsbVar.D = 0L;
            bsbVar.C = 0L;
            bsbVar.E = 0.0f;
            bsbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(bsb bsbVar, boolean z) {
        boolean z2;
        m2d m2dVar = this.H;
        if (m2dVar != null) {
            m2dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (bsbVar != null) {
            kdc kdcVar = this.J;
            boolean z3 = false;
            if (kdcVar != null) {
                String str = bsbVar.y;
                String str2 = bsbVar.A;
                String str3 = bsbVar.B;
                long j = bsbVar.C;
                long j2 = bsbVar.D;
                float f = bsbVar.E;
                float f2 = bsbVar.F;
                float f3 = bsbVar.G;
                if (!TextUtils.equals(kdcVar.S, str)) {
                    cdc cdcVar = kdcVar.e0;
                    if (cdcVar != null) {
                        cdcVar.a();
                        kdcVar.e0 = null;
                        kdcVar.b0 = false;
                    }
                    kdcVar.S = str;
                    kdcVar.v();
                }
                kdcVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                kdcVar.R = !isEmpty;
                if (isEmpty) {
                    kdcVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (kdcVar.R) {
                    kdcVar.V = j;
                    kdcVar.U = j2 - ((long) (j * f));
                    kdcVar.W = f;
                    kdcVar.a0 = f2;
                    kdcVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, kdcVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kdcVar.Q0 = staticLayout;
                        kdcVar.R0 = staticLayout.getLineCount() > 0 ? kdcVar.Q0.getLineWidth(0) : 0.0f;
                        kdcVar.S0 = kdcVar.Q0.getLineCount() > 0 ? kdcVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        kdcVar.R0 = 0.0f;
                        kdcVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, kdcVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        kdcVar.U0 = staticLayout2;
                        kdcVar.V0 = staticLayout2.getLineCount() > 0 ? kdcVar.U0.getLineWidth(0) : 0.0f;
                        kdcVar.W0 = kdcVar.U0.getLineCount() > 0 ? kdcVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        kdcVar.V0 = 0.0f;
                        kdcVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    kdcVar.i0.g(kdcVar.R, true);
                }
                kdcVar.invalidate();
            } else {
                z2 = true;
            }
            if (bsbVar.y != null) {
                m2d m2dVar2 = new m2d();
                this.H = m2dVar2;
                m2dVar2.H = z2;
                m2dVar2.N = new dw8(this, z2 ? (byte) 1 : (byte) 0);
                m2dVar2.i0(Uri.fromFile(new File(bsbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (bsbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            svb svbVar = ((ivb) this).G0;
            xub xubVar = svbVar.z1;
            if (xubVar != null) {
                bsb bsbVar2 = svbVar.O1;
                if (bsbVar2 != null && bsbVar2.y != null) {
                    z3 = z2;
                }
                xubVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : cn.q.y;
        bsb bsbVar = this.d;
        int i = bsbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || bsbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new it0((Object) this, measuredHeight, (byte) 3).a(y7f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            bsb bsbVar2 = this.d;
            int i2 = bsbVar2.A0;
            this.b0 = i2;
            int i3 = bsbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            j0d j0dVar = this.n;
            if (j0dVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                ko4 ko4Var = j0dVar.b;
                if (ko4Var == null) {
                    j0dVar.n = i4;
                    j0dVar.r = i5;
                } else {
                    ko4Var.f(i4, i5);
                }
            }
            wp8 wp8Var = this.s;
            if (wp8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                ko4 ko4Var2 = wp8Var.p0;
                if (ko4Var2 != null) {
                    ko4Var2.f(i6, i7);
                } else {
                    wp8Var.N0 = i6;
                    wp8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(bsb bsbVar, r7a r7aVar, boolean z) {
        m2d m2dVar;
        if (bsbVar == null || bsbVar.o0 == null) {
            m2d m2dVar2 = this.y;
            if (m2dVar2 != null) {
                m2dVar2.f0();
                this.y.l0();
                this.y = null;
            }
            kdc kdcVar = this.J;
            if (kdcVar != null) {
                kdcVar.setRoundNull(z);
            }
            this.x = null;
            cn.r(this.O);
            return;
        }
        m2d m2dVar3 = this.y;
        if (m2dVar3 != null) {
            m2dVar3.l0();
            this.y = null;
        }
        m2d m2dVar4 = new m2d();
        this.y = m2dVar4;
        m2dVar4.H = true;
        m2dVar4.N = new r39((Object) this, (byte) 0);
        this.y.i0(Uri.fromFile(bsbVar.o0), "other");
        b();
        this.x = r7aVar;
        if (r7aVar != null && (m2dVar = this.y) != null) {
            m2dVar.z0(r7aVar.z0);
        }
        this.J.t(bsbVar.o0.getAbsolutePath(), bsbVar.q0, bsbVar.r0, bsbVar.s0, bsbVar.t0, bsbVar.u0, z);
        y(true);
    }

    public void set(bsb bsbVar) {
        n(bsbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(bq2 bq2Var) {
        this.I = bq2Var;
    }

    public void setCropEditorDrawing(n83 n83Var) {
        if (this.E0 != n83Var) {
            this.E0 = n83Var;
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

    public void setVideoTimelineView(kdc kdcVar) {
        this.J = kdcVar;
        if (kdcVar != null) {
            kdcVar.setDelegate(new lo4((Object) this, (byte) 29));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(bsb bsbVar, rpb rpbVar, long j) {
        ArrayList arrayList;
        yo0 yo0Var;
        if (bsbVar == null || bsbVar.v()) {
            m2d m2dVar = this.e;
            if (m2dVar != null) {
                m2dVar.f0();
                this.e.l0();
                this.e = null;
            }
            g30 g30Var = this.L;
            if (g30Var == null || !g30Var.g) {
                j0d j0dVar = this.n;
                if (j0dVar != null) {
                    j0dVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new q39(this, (byte) 6)).start();
                }
            } else {
                g30Var.a(null);
            }
            kdc kdcVar = this.J;
            if (kdcVar != null) {
                kdcVar.u(false, null, 1L, 0.0f);
            }
            cn.r(this.O);
            if (rpbVar != null) {
                cn.g3(rpbVar);
                return;
            }
            return;
        }
        m2d m2dVar2 = this.e;
        if (m2dVar2 != null) {
            m2dVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        m2d m2dVar3 = new m2d();
        this.e = m2dVar3;
        m2dVar3.H = true;
        m2dVar3.N = new xh8(this, bsbVar, new Runnable[]{rpbVar}, b);
        j0d j0dVar2 = this.n;
        if (j0dVar2 != null) {
            j0dVar2.clearAnimation();
            j0d j0dVar3 = this.n;
            ko4 ko4Var = j0dVar3.b;
            if (ko4Var != null) {
                ko4Var.postRunnable(new io4(ko4Var, b2));
            }
            j0dVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new j0d(this.e, getContext());
        this.K.e();
        j0d j0dVar4 = this.n;
        to0 to0Var = bsbVar.u ? null : this.K;
        j0dVar4.s = to0Var;
        ko4 ko4Var2 = j0dVar4.b;
        if (ko4Var2 != null && (yo0Var = ko4Var2.M) != null) {
            to0 to0Var2 = yo0Var.t;
            if (to0Var2 != null && to0Var2.m != null) {
                to0Var2.m = null;
            }
            yo0Var.t = to0Var;
            if (to0Var != null && to0Var.m != yo0Var) {
                to0Var.m = yo0Var;
                to0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        g30 g30Var2 = this.L;
        if (g30Var2 == null || !g30Var2.g) {
            this.n.setAlpha(rpbVar != null ? 1.0f : 0.0f);
            addView(this.n, mgf.e(-2, -2, 51));
        } else {
            g30Var2.a(this.n);
        }
        sj7 sj7Var = new sj7(this, (byte) 18);
        asb asbVar = bsbVar.d1;
        if (asbVar != null) {
            sj7Var.a(asbVar);
        } else if (!bsbVar.K || Build.VERSION.SDK_INT < 24) {
            asb asbVar2 = new asb();
            bsbVar.d1 = asbVar2;
            sj7Var.a(asbVar2);
        } else {
            Utilities.e.b(new xrb(bsbVar, sj7Var, b));
        }
        File file = bsbVar.Z0;
        if (file == null) {
            file = bsbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        if (bsbVar.h) {
            j = (long) ((bsbVar.Z * bsbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = bsbVar.u && (arrayList = bsbVar.v) != null && arrayList.size() == 1 && ((fi7) bsbVar.v.get(0)).D == 5;
        kdc kdcVar2 = this.J;
        File file2 = bsbVar.Z0;
        if (file2 == null) {
            file2 = bsbVar.L;
        }
        kdcVar2.u(z, file2.getAbsolutePath(), getDuration(), bsbVar.P);
        this.J.setVideoLeft(bsbVar.Z);
        this.J.setVideoRight(bsbVar.a0);
        kdc kdcVar3 = this.J;
        if (kdcVar3 == null || j <= 0) {
            return;
        }
        kdcVar3.setProgress(j);
    }

    public final void u(bsb bsbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (bsbVar == null) {
            this.W = null;
            return;
        }
        long j = bsbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, bsbVar.a, j, bsbVar.y0);
        bsbVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        to0 to0Var = this.K;
        if (to0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                to0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                to0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                to0Var.f(createBitmap, true);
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
                f = phf.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        svb svbVar = ((ivb) this).G0;
                        svbVar.s1.a(true, false, svbVar.m0);
                        svbVar.s1.b(svbVar.g1.getText());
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
            bsb bsbVar = this.d;
            if ((U < bsbVar.E || U > bsbVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            m2d m2dVar = this.e;
            if (m2dVar == null) {
                m2dVar = this.y;
            }
            S = m2dVar.S();
            c0 = m2dVar.c0();
        }
        bsb bsbVar2 = this.d;
        float f = bsbVar2.F;
        float f2 = bsbVar2.E;
        float f3 = bsbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = bsbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (bsbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? j38.W4 : j38.E1)) {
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
        m2d m2dVar = this.e;
        if (m2dVar != null) {
            m2dVar.t0(hashSet.isEmpty());
        }
        bq2 bq2Var = this.I;
        if (bq2Var != null) {
            bq2Var.setPlaying(hashSet.isEmpty());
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
            r7a r7aVar = this.x;
            if (r7aVar != null && !r7aVar.G0) {
                r7aVar.G0 = true;
                r7aVar.H0.g(true, true);
                r7aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            bsb bsbVar = this.d;
            if ((U < bsbVar.s0 || U > bsbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        bsb bsbVar2 = this.d;
        float f = bsbVar2.t0;
        float f2 = bsbVar2.s0;
        float f3 = bsbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = bsbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        r7a r7aVar2 = this.x;
        if (r7aVar2 != null && r7aVar2.G0 != z2) {
            r7aVar2.G0 = z2;
            r7aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? j38.W4 : j38.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
