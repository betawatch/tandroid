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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public abstract class er8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public r43 B0;
    public rkc E;
    public nm2 F;
    public pxb G;
    public final em0 H;
    public final y00 I;
    public long J;
    public long K;
    public final dr8 L;
    public final dr8 M;
    public final dr8 N;
    public efb O;
    public boolean P;
    public final lm Q;
    public final Paint R;
    public Drawable S;
    public Drawable T;
    public final Paint U;
    public int V;
    public int W;
    public Bitmap a;
    public final Matrix a0;
    public final Rect b;
    public final float[] b0;
    public final Rect c;
    public float c0;
    public ddb d;
    public float d0;
    public rkc e;
    public float e0;
    public int f;
    public boolean f0;
    public final lm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public rjc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public md8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public efb w;
    public boolean w0;
    public ju9 x;
    public boolean x0;
    public rkc y;
    public long y0;
    public Runnable z0;

    public er8(Activity activity, em0 em0Var, y00 y00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new dr8(this, (byte) 1);
        this.L = new dr8(this, (byte) 2);
        this.M = new dr8(this, (byte) 3);
        this.N = new dr8(this, (byte) 4);
        this.Q = new lm(this, 0L, 350L, q53.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new lm(this, 0L, 320L, q53.g);
        this.h0 = false;
        this.i0 = new Matrix();
        this.j0 = new Matrix();
        this.k0 = new Matrix();
        this.l0 = true;
        this.m0 = new PointF();
        this.n0 = new PointF();
        this.t0 = new Matrix();
        this.u0 = new Matrix();
        this.A0 = new HashSet();
        this.H = em0Var;
        this.I = y00Var;
        paint.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = fg7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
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
        m04 m04Var;
        int[] iArr;
        ctb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(dg2.h(wallPaper))) {
                return h92.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                m04Var = dg2.e(i).g(hub.d(wallPaper.settings.emoticon));
                if (m04Var == null) {
                    return f(i, m04Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (etb.O0(string) == null || etb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (etb.O0(string2) == null || !etb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dtb dtbVar = etb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (dtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    dtb O0 = !z ? etb.O0(str2) : etb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? etb.R0(null, str3, strArr) : etb.R0(new File(O0.b), null, strArr);
                    iArr = etb.hm;
                    if (iArr != null) {
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            sparseIntArray.put(i3, iArr[i3]);
                        }
                    }
                    i2 = O0.i(false);
                    if (i2 == null) {
                        i2.d(R0, sparseIntArray);
                    } else {
                        for (int i4 = 0; i4 < R0.size(); i4++) {
                            sparseIntArray.put(R0.keyAt(i4), R0.valueAt(i4));
                        }
                    }
                    dn2 I = etb.I(O0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) I.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) I.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = etb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                dn2 I2 = etb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        m04Var = null;
        if (m04Var == null) {
        }
    }

    public static Drawable f(int i, final m04 m04Var, final boolean z) {
        if (m04Var.l()) {
            etb.I(m04.d(z), m04Var.g(i, z ? 1 : 0), ((l04) m04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = m04Var.g(i, z ? 1 : 0);
        int i2 = etb.Ee;
        int i3 = g.get(i2, etb.w0(null, i2, false));
        int i4 = etb.Fe;
        int i5 = g.get(i4, etb.w0(null, i4, false));
        int i6 = etb.Ge;
        int i7 = g.get(i6, etb.w0(null, i6, false));
        int i8 = etb.He;
        int i9 = g.get(i8, etb.w0(null, i8, false));
        final tk7 tk7Var = new tk7();
        tk7Var.g = false;
        tk7Var.r(m04Var.j(z ? 1 : 0).settings.intensity, tk7Var.u);
        tk7Var.n(true, i3, i5, i7, i9);
        tk7Var.t(0);
        final int f = tk7Var.f();
        m04Var.n(z ? 1 : 0, new ResultCallback() { // from class: cr8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((r0d) pair.second).a;
                    m04 m04Var2 = m04.this;
                    if (longValue != m04Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = m04Var2.j(z ? 1 : 0).settings.intensity;
                    tk7 tk7Var2 = tk7Var;
                    tk7Var2.r(i10, bitmap);
                    tk7Var2.s(f);
                    tk7Var2.q(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return tk7Var;
    }

    private void setupCollage(ddb ddbVar) {
        pxb pxbVar = this.G;
        if (pxbVar != null) {
            pxbVar.setCollage(ddbVar != null ? ddbVar.T : null);
        }
    }

    private void setupImage(ddb ddbVar) {
        Utilities.g.c(new n68(this, ddbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        rkc rkcVar = this.e;
        float f3 = 0.0f;
        if (rkcVar != null) {
            if (!this.P) {
                ddb ddbVar = this.d;
                if (ddbVar == null) {
                    f2 = 1.0f;
                } else if (!ddbVar.Y) {
                    f2 = ddbVar.P;
                }
                rkcVar.A0(f2);
            }
            f2 = 0.0f;
            rkcVar.A0(f2);
        }
        rkc rkcVar2 = this.y;
        if (rkcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                ddb ddbVar2 = this.d;
                f = ddbVar2 != null ? ddbVar2.u0 : 1.0f;
            }
            rkcVar2.A0(f);
        }
        rkc rkcVar3 = this.E;
        if (rkcVar3 != null) {
            if (!this.P) {
                ddb ddbVar3 = this.d;
                f3 = ddbVar3 != null ? ddbVar3.G : 1.0f;
            }
            rkcVar3.A0(f3);
        }
        nm2 nm2Var = this.F;
        if (nm2Var != null) {
            nm2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        if (this.d == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = r0.k0 / 2.0f;
        fArr[1] = r0.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        ddb ddbVar = this.d;
        fArr[0] = ddbVar.k0;
        fArr[1] = ddbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        ddb ddbVar2 = this.d;
        fArr[0] = ddbVar2.k0 / 2.0f;
        fArr[1] = ddbVar2.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.T != null) {
            if (this.h0) {
                Path path = new Path();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof tk7) && ((tk7) drawable).u == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                ddb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            ddb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        r43 r43Var = this.B0;
        if (r43Var != null) {
            r43Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    ddb ddbVar = this.d;
                    int i = ddbVar.k0;
                    int i2 = ddbVar.l0;
                    int i3 = ddbVar.Q;
                    jr6 jr6Var = ddbVar.m0;
                    if (((i3 + jr6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = jr6Var.e;
                    float f2 = jr6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    jr6 jr6Var2 = this.d.m0;
                    canvas2.translate(jr6Var2.a * f3, jr6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    ddb ddbVar2 = this.d;
                    canvas2.translate((-ddbVar2.k0) / 2.0f, (-ddbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                ddb ddbVar3 = this.d;
                int i4 = ddbVar3.k0;
                int i5 = ddbVar3.l0;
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
        vgb vgbVar = ((kgb) this).D0;
        lgb lgbVar = vgbVar.d1;
        boolean z = false;
        if (lgbVar == null || !lgbVar.O1) {
            kd8 kd8Var = vgbVar.D1;
            f58 f58Var = kd8Var.J;
            if (kd8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    kd8Var.E = false;
                    kd8Var.F = System.currentTimeMillis();
                    kd8Var.G = motionEvent.getX();
                    kd8Var.H = motionEvent.getY();
                    md8 md8Var = kd8Var.x;
                    if (md8Var != null) {
                        kd8Var.I = md8Var.getEnhanceValue();
                    }
                    z = true;
                    if (motionEvent.getAction() == 0) {
                        this.y0 = System.currentTimeMillis();
                    } else if (motionEvent.getAction() == 1) {
                        if (System.currentTimeMillis() - this.y0 <= ViewConfiguration.getTapTimeout() && (runnable = this.z0) != null) {
                            runnable.run();
                        }
                        this.y0 = 0L;
                    } else if (motionEvent.getAction() == 3) {
                        this.y0 = 0L;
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
                    if (!kd8Var.E && System.currentTimeMillis() - kd8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(kd8Var.H - y) < Math.abs(kd8Var.G - x) && Math.abs(kd8Var.G - x) > gl.e) {
                        kd8Var.E = true;
                        gl.r(f58Var);
                        kd8Var.r = true;
                        kd8Var.invalidate();
                    }
                    if (kd8Var.E) {
                        float f = x - kd8Var.G;
                        if (kd8Var.x == null) {
                            kd8Var.y.run();
                        }
                        md8 md8Var2 = kd8Var.x;
                        if (md8Var2 == null) {
                            kd8Var.E = false;
                        } else {
                            float enhanceValue = md8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (gl.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(kd8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (wja.o() == 2 ? 5 : 10)) {
                                    gl.X3(kd8Var);
                                    kd8Var.I = i;
                                }
                            } else {
                                try {
                                    kd8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                kd8Var.I = i;
                            }
                            kd8Var.x.setEnhanceValue(i);
                            md8 md8Var3 = kd8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((md8Var3 == null ? 0.0f : md8Var3.getEnhanceValue()) * 100.0f)), kd8Var.b, kd8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            kd8Var.f = staticLayout;
                            kd8Var.h = staticLayout.getLineCount() > 0 ? kd8Var.f.getLineWidth(0) : 0.0f;
                            kd8Var.n = kd8Var.f.getLineCount() > 0 ? kd8Var.f.getLineLeft(0) : 0.0f;
                            kd8Var.invalidate();
                        }
                    }
                    kd8Var.G = x;
                    kd8Var.H = y;
                } else if (action == 1 || action == 3) {
                    kd8Var.E = false;
                    kd8Var.F = -1L;
                    md8 md8Var4 = kd8Var.x;
                    if (md8Var4 != null) {
                        kd8Var.I = md8Var4.getEnhanceValue();
                    }
                    gl.e3(f58Var, 600L);
                }
            } else if (kd8Var.r) {
                kd8Var.r = false;
                kd8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ddb ddbVar;
        ddb ddbVar2;
        rjc rjcVar = this.n;
        if (view == rjcVar && (ddbVar2 = this.d) != null && ddbVar2.u) {
            return false;
        }
        if ((view != rjcVar && view != this.r) || (ddbVar = this.d) == null || ddbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            ddb ddbVar3 = this.d;
            int i = ddbVar3.k0;
            int i2 = ddbVar3.l0;
            int i3 = ddbVar3.Q;
            jr6 jr6Var = ddbVar3.m0;
            if (((i3 + jr6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = jr6Var.e;
            float f2 = jr6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            ddb ddbVar4 = this.d;
            canvas.translate((-ddbVar4.k0) / 2.0f, (-ddbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(vhc vhcVar, View... viewArr) {
        rjc rjcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (rjcVar = this.n) != null) {
                    r5[i] = rjcVar.getBitmap();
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
        Utilities.e.c(new lu2(M, M2, M3, r5, vhcVar, (byte) 1));
    }

    public int getContentHeight() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 1;
        }
        return ddbVar.l0;
    }

    public int getContentWidth() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 1;
        }
        return ddbVar.k0;
    }

    public long getCurrentPosition() {
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            return rkcVar.S();
        }
        rkc rkcVar2 = this.y;
        if (rkcVar2 != null) {
            return rkcVar2.S();
        }
        rkc rkcVar3 = this.E;
        if (rkcVar3 != null) {
            return rkcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        ddb ddbVar = this.d;
        if (ddbVar != null) {
            double d = ddbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        rkc rkcVar = this.e;
        if (rkcVar == null || rkcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        ddb ddbVar = this.d;
        if (ddbVar == null) {
            return 0;
        }
        return ddbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public rjc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        ddb ddbVar;
        return (this.F == null || (ddbVar = this.d) == null || !ddbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ddb ddbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (ddbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? gl.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (ddbVar.K) {
                Bitmap bitmap = ddbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = ddbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(ddbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(ddbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && ddbVar.K && ddbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = ddbVar.Z0;
                        if (file == null) {
                            file = ddbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        xn1 xn1Var = new xn1((Object) this, (Object) ddbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = ddbVar.K;
                        bitmapArr[0] = ddb.q(xn1Var, measuredWidth, i, !z ? ddbVar.Q : 0, !z);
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
        gl.d3(new r17(this, bitmapArr, ddbVar, zArr, (byte) 25));
    }

    public final void l(ddb ddbVar) {
        this.d = ddbVar;
        if (ddbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ddbVar.K) {
            setupImage(ddbVar);
            if (ddbVar.A0 == 0 && ddbVar.B0 == 0) {
                ddbVar.y(new dr8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(ddbVar);
            r();
        }
        a();
        u(ddbVar);
        q(ddbVar, false);
        s(ddbVar, null, false);
    }

    public final void m(long j) {
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            rkcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            rkc rkcVar2 = this.y;
            if (rkcVar2 != null) {
                rkcVar2.p0(j, false);
            } else {
                rkc rkcVar3 = this.E;
                if (rkcVar3 != null) {
                    rkcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(ddb ddbVar, pdb pdbVar, long j) {
        this.d = ddbVar;
        byte b = 0;
        if (ddbVar == null) {
            t(null, pdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (ddbVar.v()) {
            setupImage(null);
            t(null, pdbVar, j);
            setupCollage(ddbVar);
        } else if (ddbVar.K) {
            setupImage(ddbVar);
            setupCollage(null);
            t(ddbVar, pdbVar, j);
            if (ddbVar.A0 == 0 && ddbVar.B0 == 0) {
                ddbVar.y(new dr8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pdbVar, 0L);
            setupImage(ddbVar);
            r();
        }
        a();
        u(ddbVar);
        q(ddbVar, false);
        s(ddbVar, null, false);
    }

    public final void o(TextureView textureView, md8 md8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = md8Var;
        this.r = textureView;
        if (md8Var != null) {
            int i = this.V;
            int i2 = this.W;
            qh4 qh4Var = md8Var.m0;
            if (qh4Var != null) {
                qh4Var.f(i, i2);
            } else {
                md8Var.K0 = i;
                md8Var.L0 = i2;
            }
        }
        TextureView textureView3 = this.r;
        if (textureView3 != null) {
            addView(textureView3);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.l0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        v(motionEvent);
        return true;
    }

    public final void p(z77 z77Var) {
        long duration;
        ddb ddbVar = this.d;
        if (ddbVar != null) {
            ddbVar.j = true;
            if (z77Var != null) {
                int i = z77Var.K1;
                if (z77Var.k != null) {
                    TLRPC.Document F0 = z77Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(z77Var.k.attachPath)) {
                        ud4.H(i);
                        File L = ud4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            ud4.H(i);
                            L = ud4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                ddb ddbVar2 = this.d;
                                ddbVar2.y = null;
                                ddbVar2.z = null;
                                ddbVar2.A = null;
                                ddbVar2.B = null;
                                ddbVar2.D = 0L;
                                ddbVar2.C = 0L;
                                ddbVar2.E = 0.0f;
                                ddbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = z77Var.k.attachPath;
                    }
                    ddb ddbVar3 = this.d;
                    ddbVar3.A = null;
                    ddbVar3.B = null;
                    if (F0 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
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
                    ddb ddbVar4 = this.d;
                    ddbVar4.D = 0L;
                    if (ddbVar4.K) {
                        ddbVar4.D = (long) (ddbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            ddb ddbVar5 = ((mm2) obj).n;
                            if (ddbVar5 != null && ddbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    ddb ddbVar6 = this.d;
                    duration = ddbVar6.K ? getDuration() : ddbVar6.C;
                    pxb pxbVar = this.G;
                    int maxCount = pxbVar == null ? 1 : pxbVar.getMaxCount();
                    ddb ddbVar7 = this.d;
                    ddbVar7.F = ddbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            ddbVar.y = null;
            ddbVar.z = null;
            ddbVar.A = null;
            ddbVar.B = null;
            ddbVar.D = 0L;
            ddbVar.C = 0L;
            ddbVar.E = 0.0f;
            ddbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(ddb ddbVar, boolean z) {
        boolean z2;
        rkc rkcVar = this.E;
        if (rkcVar != null) {
            rkcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (ddbVar != null) {
            pxb pxbVar = this.G;
            boolean z3 = false;
            if (pxbVar != null) {
                String str = ddbVar.y;
                String str2 = ddbVar.A;
                String str3 = ddbVar.B;
                long j = ddbVar.C;
                long j2 = ddbVar.D;
                float f = ddbVar.E;
                float f2 = ddbVar.F;
                float f3 = ddbVar.G;
                if (!TextUtils.equals(pxbVar.P, str)) {
                    ixb ixbVar = pxbVar.b0;
                    if (ixbVar != null) {
                        ixbVar.a();
                        pxbVar.b0 = null;
                        pxbVar.V = false;
                    }
                    pxbVar.P = str;
                    pxbVar.p();
                }
                pxbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                pxbVar.O = !isEmpty;
                if (isEmpty) {
                    pxbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (pxbVar.O) {
                    pxbVar.S = j;
                    pxbVar.R = j2 - ((long) (j * f));
                    pxbVar.T = f;
                    pxbVar.U = f2;
                    pxbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, pxbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        pxbVar.N0 = staticLayout;
                        pxbVar.O0 = staticLayout.getLineCount() > 0 ? pxbVar.N0.getLineWidth(0) : 0.0f;
                        pxbVar.P0 = pxbVar.N0.getLineCount() > 0 ? pxbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        pxbVar.O0 = 0.0f;
                        pxbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, pxbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        pxbVar.R0 = staticLayout2;
                        pxbVar.S0 = staticLayout2.getLineCount() > 0 ? pxbVar.R0.getLineWidth(0) : 0.0f;
                        pxbVar.T0 = pxbVar.R0.getLineCount() > 0 ? pxbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        pxbVar.S0 = 0.0f;
                        pxbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    pxbVar.f0.f(pxbVar.O, true);
                }
                pxbVar.invalidate();
            } else {
                z2 = true;
            }
            if (ddbVar.y != null) {
                rkc rkcVar2 = new rkc();
                this.E = rkcVar2;
                rkcVar2.E = z2;
                rkcVar2.K = new eo3((Object) this, (byte) 26);
                rkcVar2.i0(Uri.fromFile(new File(ddbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (ddbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            vgb vgbVar = ((kgb) this).D0;
            zfb zfbVar = vgbVar.w1;
            if (zfbVar != null) {
                ddb ddbVar2 = vgbVar.L1;
                if (ddbVar2 != null && ddbVar2.y != null) {
                    z3 = z2;
                }
                zfbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : gl.q.y;
        ddb ddbVar = this.d;
        int i = ddbVar.A0;
        Paint paint = this.U;
        if (i == 0 || ddbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new uq0((Object) this, measuredHeight, (byte) 3).a(ape.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            ddb ddbVar2 = this.d;
            int i2 = ddbVar2.A0;
            this.V = i2;
            int i3 = ddbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            rjc rjcVar = this.n;
            if (rjcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                qh4 qh4Var = rjcVar.b;
                if (qh4Var == null) {
                    rjcVar.n = i4;
                    rjcVar.r = i5;
                } else {
                    qh4Var.f(i4, i5);
                }
            }
            md8 md8Var = this.s;
            if (md8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                qh4 qh4Var2 = md8Var.m0;
                if (qh4Var2 != null) {
                    qh4Var2.f(i6, i7);
                } else {
                    md8Var.K0 = i6;
                    md8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(ddb ddbVar, ju9 ju9Var, boolean z) {
        rkc rkcVar;
        if (ddbVar == null || ddbVar.o0 == null) {
            rkc rkcVar2 = this.y;
            if (rkcVar2 != null) {
                rkcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            pxb pxbVar = this.G;
            if (pxbVar != null) {
                pxbVar.setRoundNull(z);
            }
            this.x = null;
            gl.r(this.L);
            return;
        }
        rkc rkcVar3 = this.y;
        if (rkcVar3 != null) {
            rkcVar3.l0();
            this.y = null;
        }
        rkc rkcVar4 = new rkc();
        this.y = rkcVar4;
        rkcVar4.E = true;
        rkcVar4.K = new xm8((Object) this, (byte) 1);
        this.y.i0(Uri.fromFile(ddbVar.o0), "other");
        b();
        this.x = ju9Var;
        if (ju9Var != null && (rkcVar = this.y) != null) {
            rkcVar.z0(ju9Var.w0);
        }
        this.G.n(ddbVar.o0.getAbsolutePath(), ddbVar.q0, ddbVar.r0, ddbVar.s0, ddbVar.t0, ddbVar.u0, z);
        y(true);
    }

    public void set(ddb ddbVar) {
        n(ddbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(nm2 nm2Var) {
        this.F = nm2Var;
    }

    public void setCropEditorDrawing(r43 r43Var) {
        if (this.B0 != r43Var) {
            this.B0 = r43Var;
            invalidate();
        }
    }

    public void setDraw(boolean z) {
        this.f0 = z;
        invalidate();
    }

    public void setOnTapListener(Runnable runnable) {
        this.z0 = runnable;
    }

    public void setVideoTimelineView(pxb pxbVar) {
        this.G = pxbVar;
        if (pxbVar != null) {
            pxbVar.setDelegate(new sq3(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(ddb ddbVar, pdb pdbVar, long j) {
        ArrayList arrayList;
        jm0 jm0Var;
        if (ddbVar == null || ddbVar.v()) {
            rkc rkcVar = this.e;
            if (rkcVar != null) {
                rkcVar.f0();
                this.e.l0();
                this.e = null;
            }
            y00 y00Var = this.I;
            if (y00Var == null || !y00Var.g) {
                rjc rjcVar = this.n;
                if (rjcVar != null) {
                    rjcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new dr8(this, (byte) 6)).start();
                }
            } else {
                y00Var.a(null);
            }
            pxb pxbVar = this.G;
            if (pxbVar != null) {
                pxbVar.o(false, null, 1L, 0.0f);
            }
            gl.r(this.L);
            if (pdbVar != null) {
                gl.d3(pdbVar);
                return;
            }
            return;
        }
        rkc rkcVar2 = this.e;
        if (rkcVar2 != null) {
            rkcVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        rkc rkcVar3 = new rkc();
        this.e = rkcVar3;
        rkcVar3.E = true;
        rkcVar3.K = new un3((ViewGroup) this, (Object) ddbVar, (Object) new Runnable[]{pdbVar}, (byte) 25);
        rjc rjcVar2 = this.n;
        if (rjcVar2 != null) {
            rjcVar2.clearAnimation();
            rjc rjcVar3 = this.n;
            qh4 qh4Var = rjcVar3.b;
            if (qh4Var != null) {
                qh4Var.postRunnable(new oh4(qh4Var, b2));
            }
            rjcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new rjc(this.e, getContext());
        this.H.e();
        rjc rjcVar4 = this.n;
        em0 em0Var = ddbVar.u ? null : this.H;
        rjcVar4.s = em0Var;
        qh4 qh4Var2 = rjcVar4.b;
        if (qh4Var2 != null && (jm0Var = qh4Var2.J) != null) {
            em0 em0Var2 = jm0Var.t;
            if (em0Var2 != null && em0Var2.m != null) {
                em0Var2.m = null;
            }
            jm0Var.t = em0Var;
            if (em0Var != null && em0Var.m != jm0Var) {
                em0Var.m = jm0Var;
                em0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        y00 y00Var2 = this.I;
        if (y00Var2 == null || !y00Var2.g) {
            this.n.setAlpha(pdbVar != null ? 1.0f : 0.0f);
            addView(this.n, vxe.e(-2, -2, 51));
        } else {
            y00Var2.a(this.n);
        }
        vl7 vl7Var = new vl7(this, (byte) 18);
        cdb cdbVar = ddbVar.d1;
        if (cdbVar != null) {
            vl7Var.a(cdbVar);
        } else if (!ddbVar.K || Build.VERSION.SDK_INT < 24) {
            cdb cdbVar2 = new cdb();
            ddbVar.d1 = cdbVar2;
            vl7Var.a(cdbVar2);
        } else {
            Utilities.e.c(new zcb(ddbVar, vl7Var, b));
        }
        File file = ddbVar.Z0;
        if (file == null) {
            file = ddbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        if (ddbVar.h) {
            j = (long) ((ddbVar.Z * ddbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = ddbVar.u && (arrayList = ddbVar.v) != null && arrayList.size() == 1 && ((z77) ddbVar.v.get(0)).D == 5;
        pxb pxbVar2 = this.G;
        File file2 = ddbVar.Z0;
        if (file2 == null) {
            file2 = ddbVar.L;
        }
        pxbVar2.o(z, file2.getAbsolutePath(), getDuration(), ddbVar.P);
        this.G.setVideoLeft(ddbVar.Z);
        this.G.setVideoRight(ddbVar.a0);
        pxb pxbVar3 = this.G;
        if (pxbVar3 == null || j <= 0) {
            return;
        }
        pxbVar3.setProgress(j);
    }

    public final void u(ddb ddbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (ddbVar == null) {
            this.T = null;
            return;
        }
        long j = ddbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, ddbVar.a, j, ddbVar.y0);
        ddbVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        em0 em0Var = this.H;
        if (em0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                em0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                em0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
            } else {
                int intrinsicWidth = drawable2.getIntrinsicWidth();
                int intrinsicHeight = this.T.getIntrinsicHeight();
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
                this.T.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.T.draw(new Canvas(createBitmap));
                em0Var.f(createBitmap, true);
            }
        }
        invalidate();
    }

    public final boolean v(MotionEvent motionEvent) {
        double d;
        float f;
        PointF pointF;
        if (this.l0) {
            boolean z = motionEvent.getPointerCount() > 1;
            PointF pointF2 = this.n0;
            if (z) {
                pointF2.x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pointF2.y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                f = aze.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                d = Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
            } else {
                pointF2.x = motionEvent.getX(0);
                pointF2.y = motionEvent.getY(0);
                d = 0.0d;
                f = 0.0f;
            }
            boolean z2 = this.q0;
            PointF pointF3 = this.m0;
            if (z2 != z) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y;
                this.o0 = f;
                this.p0 = d;
                this.q0 = z;
            }
            if (this.d != null) {
                float width = r2.i0 / getWidth();
                int actionMasked = motionEvent.getActionMasked();
                Matrix matrix = this.t0;
                if (actionMasked == 0) {
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                    this.x0 = true;
                    matrix.set(this.d.n0);
                }
                if (motionEvent.getActionMasked() == 2 && this.x0 && this.d != null) {
                    float f2 = pointF2.x * width;
                    float f3 = pointF2.y * width;
                    float f4 = pointF3.x * width;
                    float f5 = pointF3.y * width;
                    if (motionEvent.getPointerCount() > 1) {
                        float f6 = this.o0;
                        if (f6 != 0.0f) {
                            float f7 = f / f6;
                            matrix.postScale(f7, f7, f2, f3);
                        }
                        pointF = pointF2;
                        float degrees = (float) Math.toDegrees(d - this.p0);
                        float f8 = this.v0 + degrees;
                        this.v0 = f8;
                        if (!this.s0) {
                            boolean z3 = Math.abs(f8) > 20.0f;
                            this.s0 = z3;
                            if (!z3) {
                                c(matrix);
                                this.s0 = (((float) Math.round(this.e0 / 90.0f)) * 90.0f) - this.e0 > 20.0f;
                            }
                            if (!this.w0) {
                                gl.X3(this);
                                this.w0 = true;
                            }
                        }
                        if (this.s0) {
                            matrix.postRotate(degrees, f2, f3);
                        }
                        this.r0 = true;
                    } else {
                        pointF = pointF2;
                    }
                    if (motionEvent.getPointerCount() > 1 || this.r0) {
                        matrix.postTranslate(f2 - f4, f3 - f5);
                    }
                    Matrix matrix2 = this.u0;
                    matrix2.set(matrix);
                    Matrix matrix3 = this.a0;
                    matrix3.set(matrix);
                    c(matrix3);
                    float round = (Math.round(this.e0 / 90.0f) * 90.0f) - this.e0;
                    if (this.s0) {
                        if (Math.abs(round) < 3.5f) {
                            matrix2.postRotate(round, this.c0, this.d0);
                            if (!this.w0) {
                                gl.X3(this);
                                this.w0 = true;
                            }
                        } else {
                            this.w0 = false;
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
                        this.r0 = false;
                        vgb vgbVar = ((kgb) this).D0;
                        vgbVar.p1.a(true, false, vgbVar.j0);
                        vgbVar.p1.b(vgbVar.d1.getText());
                    }
                    this.x0 = false;
                    this.s0 = false;
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                }
                PointF pointF4 = pointF;
                pointF3.x = pointF4.x;
                pointF3.y = pointF4.y;
                this.o0 = f;
                this.p0 = d;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.T == drawable || super.verifyDrawable(drawable);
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
        if (this.E == null || this.d == null) {
            return;
        }
        boolean z2 = true;
        if (this.e == null && this.y == null && !i()) {
            this.E.t0(this.A0.isEmpty());
            this.E.r0(true);
            long S2 = this.E.S();
            if (!z || this.E.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.E.U();
            ddb ddbVar = this.d;
            if ((U < ddbVar.E || U > ddbVar.F) && System.currentTimeMillis() - this.K > 500) {
                this.K = System.currentTimeMillis();
                this.E.p0(-this.d.D, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.F.getPositionWithOffset();
            c0 = this.F.r0;
        } else {
            rkc rkcVar = this.e;
            if (rkcVar == null) {
                rkcVar = this.y;
            }
            S = rkcVar.S();
            c0 = rkcVar.c0();
        }
        ddb ddbVar2 = this.d;
        float f = ddbVar2.F;
        float f2 = ddbVar2.E;
        float f3 = ddbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = ddbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (ddbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? or7.W4 : or7.E1)) {
                this.E.p0(j3, false);
            }
        }
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        rkc rkcVar = this.e;
        if (rkcVar != null) {
            rkcVar.t0(hashSet.isEmpty());
        }
        nm2 nm2Var = this.F;
        if (nm2Var != null) {
            nm2Var.setPlaying(hashSet.isEmpty());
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
            this.y.t0(this.A0.isEmpty());
            this.y.r0(true);
            ju9 ju9Var = this.x;
            if (ju9Var != null && !ju9Var.D0) {
                ju9Var.D0 = true;
                ju9Var.E0.f(true, true);
                ju9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            ddb ddbVar = this.d;
            if ((U < ddbVar.s0 || U > ddbVar.t0) && System.currentTimeMillis() - this.K > 500) {
                this.K = System.currentTimeMillis();
                this.y.p0(-this.d.r0, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.F.getPositionWithOffset();
            c0 = this.F.r0;
        } else {
            S = this.e.S();
            c0 = this.e.c0();
        }
        ddb ddbVar2 = this.d;
        float f = ddbVar2.t0;
        float f2 = ddbVar2.s0;
        float f3 = ddbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = ddbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        ju9 ju9Var2 = this.x;
        if (ju9Var2 != null && ju9Var2.D0 != z2) {
            ju9Var2.D0 = z2;
            ju9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? or7.W4 : or7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
