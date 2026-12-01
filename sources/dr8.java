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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class dr8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public r43 B0;
    public okc E;
    public nm2 F;
    public nxb G;
    public final em0 H;
    public final y00 I;
    public long J;
    public long K;
    public final cr8 L;
    public final cr8 M;
    public final cr8 N;
    public dfb O;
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
    public cdb d;
    public float d0;
    public okc e;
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
    public ojc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public ld8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public dfb w;
    public boolean w0;
    public iu9 x;
    public boolean x0;
    public okc y;
    public long y0;
    public Runnable z0;

    public dr8(Activity activity, em0 em0Var, y00 y00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new cr8(this, (byte) 1);
        this.L = new cr8(this, (byte) 2);
        this.M = new cr8(this, (byte) 3);
        this.N = new cr8(this, (byte) 4);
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
        n04 n04Var;
        int[] iArr;
        atb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(dg2.h(wallPaper))) {
                return h92.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                n04Var = dg2.e(i).g(fub.d(wallPaper.settings.emoticon));
                if (n04Var == null) {
                    return f(i, n04Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ctb.O0(string) == null || ctb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ctb.O0(string2) == null || !ctb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                btb btbVar = ctb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (btbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    btb O0 = !z ? ctb.O0(str2) : ctb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? ctb.R0(null, str3, strArr) : ctb.R0(new File(O0.b), null, strArr);
                    iArr = ctb.hm;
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
                    dn2 I = ctb.I(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = ctb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                dn2 I2 = ctb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        n04Var = null;
        if (n04Var == null) {
        }
    }

    public static Drawable f(int i, final n04 n04Var, final boolean z) {
        if (n04Var.l()) {
            ctb.I(n04.d(z), n04Var.g(i, z ? 1 : 0), ((m04) n04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = n04Var.g(i, z ? 1 : 0);
        int i2 = ctb.Ee;
        int i3 = g.get(i2, ctb.w0(null, i2, false));
        int i4 = ctb.Fe;
        int i5 = g.get(i4, ctb.w0(null, i4, false));
        int i6 = ctb.Ge;
        int i7 = g.get(i6, ctb.w0(null, i6, false));
        int i8 = ctb.He;
        int i9 = g.get(i8, ctb.w0(null, i8, false));
        final tk7 tk7Var = new tk7();
        tk7Var.g = false;
        tk7Var.r(n04Var.j(z ? 1 : 0).settings.intensity, tk7Var.u);
        tk7Var.n(true, i3, i5, i7, i9);
        tk7Var.t(0);
        final int f = tk7Var.f();
        n04Var.n(z ? 1 : 0, new ResultCallback() { // from class: br8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((q0d) pair.second).a;
                    n04 n04Var2 = n04.this;
                    if (longValue != n04Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = n04Var2.j(z ? 1 : 0).settings.intensity;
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

    private void setupCollage(cdb cdbVar) {
        nxb nxbVar = this.G;
        if (nxbVar != null) {
            nxbVar.setCollage(cdbVar != null ? cdbVar.T : null);
        }
    }

    private void setupImage(cdb cdbVar) {
        Utilities.g.c(new l68(this, cdbVar, (byte) 25));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        okc okcVar = this.e;
        float f3 = 0.0f;
        if (okcVar != null) {
            if (!this.P) {
                cdb cdbVar = this.d;
                if (cdbVar == null) {
                    f2 = 1.0f;
                } else if (!cdbVar.Y) {
                    f2 = cdbVar.P;
                }
                okcVar.A0(f2);
            }
            f2 = 0.0f;
            okcVar.A0(f2);
        }
        okc okcVar2 = this.y;
        if (okcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                cdb cdbVar2 = this.d;
                f = cdbVar2 != null ? cdbVar2.u0 : 1.0f;
            }
            okcVar2.A0(f);
        }
        okc okcVar3 = this.E;
        if (okcVar3 != null) {
            if (!this.P) {
                cdb cdbVar3 = this.d;
                f3 = cdbVar3 != null ? cdbVar3.G : 1.0f;
            }
            okcVar3.A0(f3);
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
        cdb cdbVar = this.d;
        fArr[0] = cdbVar.k0;
        fArr[1] = cdbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        cdb cdbVar2 = this.d;
        fArr[0] = cdbVar2.k0 / 2.0f;
        fArr[1] = cdbVar2.l0;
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
                cdb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            cdb.j(canvas, this.T, getWidth(), getHeight());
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
                    cdb cdbVar = this.d;
                    int i = cdbVar.k0;
                    int i2 = cdbVar.l0;
                    int i3 = cdbVar.Q;
                    kr6 kr6Var = cdbVar.m0;
                    if (((i3 + kr6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = kr6Var.e;
                    float f2 = kr6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    kr6 kr6Var2 = this.d.m0;
                    canvas2.translate(kr6Var2.a * f3, kr6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    cdb cdbVar2 = this.d;
                    canvas2.translate((-cdbVar2.k0) / 2.0f, (-cdbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                cdb cdbVar3 = this.d;
                int i4 = cdbVar3.k0;
                int i5 = cdbVar3.l0;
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
        ugb ugbVar = ((jgb) this).D0;
        kgb kgbVar = ugbVar.d1;
        boolean z = false;
        if (kgbVar == null || !kgbVar.O1) {
            jd8 jd8Var = ugbVar.D1;
            a78 a78Var = jd8Var.J;
            if (jd8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    jd8Var.E = false;
                    jd8Var.F = System.currentTimeMillis();
                    jd8Var.G = motionEvent.getX();
                    jd8Var.H = motionEvent.getY();
                    ld8 ld8Var = jd8Var.x;
                    if (ld8Var != null) {
                        jd8Var.I = ld8Var.getEnhanceValue();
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
                    if (!jd8Var.E && System.currentTimeMillis() - jd8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(jd8Var.H - y) < Math.abs(jd8Var.G - x) && Math.abs(jd8Var.G - x) > gl.e) {
                        jd8Var.E = true;
                        gl.r(a78Var);
                        jd8Var.r = true;
                        jd8Var.invalidate();
                    }
                    if (jd8Var.E) {
                        float f = x - jd8Var.G;
                        if (jd8Var.x == null) {
                            jd8Var.y.run();
                        }
                        ld8 ld8Var2 = jd8Var.x;
                        if (ld8Var2 == null) {
                            jd8Var.E = false;
                        } else {
                            float enhanceValue = ld8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (gl.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(jd8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (vja.o() == 2 ? 5 : 10)) {
                                    gl.X3(jd8Var);
                                    jd8Var.I = i;
                                }
                            } else {
                                try {
                                    jd8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                jd8Var.I = i;
                            }
                            jd8Var.x.setEnhanceValue(i);
                            ld8 ld8Var3 = jd8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ld8Var3 == null ? 0.0f : ld8Var3.getEnhanceValue()) * 100.0f)), jd8Var.b, jd8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            jd8Var.f = staticLayout;
                            jd8Var.h = staticLayout.getLineCount() > 0 ? jd8Var.f.getLineWidth(0) : 0.0f;
                            jd8Var.n = jd8Var.f.getLineCount() > 0 ? jd8Var.f.getLineLeft(0) : 0.0f;
                            jd8Var.invalidate();
                        }
                    }
                    jd8Var.G = x;
                    jd8Var.H = y;
                } else if (action == 1 || action == 3) {
                    jd8Var.E = false;
                    jd8Var.F = -1L;
                    ld8 ld8Var4 = jd8Var.x;
                    if (ld8Var4 != null) {
                        jd8Var.I = ld8Var4.getEnhanceValue();
                    }
                    gl.e3(a78Var, 600L);
                }
            } else if (jd8Var.r) {
                jd8Var.r = false;
                jd8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cdb cdbVar;
        cdb cdbVar2;
        ojc ojcVar = this.n;
        if (view == ojcVar && (cdbVar2 = this.d) != null && cdbVar2.u) {
            return false;
        }
        if ((view != ojcVar && view != this.r) || (cdbVar = this.d) == null || cdbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            cdb cdbVar3 = this.d;
            int i = cdbVar3.k0;
            int i2 = cdbVar3.l0;
            int i3 = cdbVar3.Q;
            kr6 kr6Var = cdbVar3.m0;
            if (((i3 + kr6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = kr6Var.e;
            float f2 = kr6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            cdb cdbVar4 = this.d;
            canvas.translate((-cdbVar4.k0) / 2.0f, (-cdbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(shc shcVar, View... viewArr) {
        ojc ojcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (ojcVar = this.n) != null) {
                    r5[i] = ojcVar.getBitmap();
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
        Utilities.e.c(new lu2(M, M2, M3, r5, shcVar, (byte) 1));
    }

    public int getContentHeight() {
        cdb cdbVar = this.d;
        if (cdbVar == null) {
            return 1;
        }
        return cdbVar.l0;
    }

    public int getContentWidth() {
        cdb cdbVar = this.d;
        if (cdbVar == null) {
            return 1;
        }
        return cdbVar.k0;
    }

    public long getCurrentPosition() {
        okc okcVar = this.e;
        if (okcVar != null) {
            return okcVar.S();
        }
        okc okcVar2 = this.y;
        if (okcVar2 != null) {
            return okcVar2.S();
        }
        okc okcVar3 = this.E;
        if (okcVar3 != null) {
            return okcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        cdb cdbVar = this.d;
        if (cdbVar != null) {
            double d = cdbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        okc okcVar = this.e;
        if (okcVar == null || okcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        cdb cdbVar = this.d;
        if (cdbVar == null) {
            return 0;
        }
        return cdbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public ojc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        cdb cdbVar;
        return (this.F == null || (cdbVar = this.d) == null || !cdbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(cdb cdbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (cdbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? gl.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (cdbVar.K) {
                Bitmap bitmap = cdbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = cdbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(cdbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(cdbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && cdbVar.K && cdbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = cdbVar.Z0;
                        if (file == null) {
                            file = cdbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        xn1 xn1Var = new xn1((Object) this, (Object) cdbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = cdbVar.K;
                        bitmapArr[0] = cdb.q(xn1Var, measuredWidth, i, !z ? cdbVar.Q : 0, !z);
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
        gl.d3(new s17(this, bitmapArr, cdbVar, zArr, (byte) 25));
    }

    public final void l(cdb cdbVar) {
        this.d = cdbVar;
        if (cdbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (cdbVar.K) {
            setupImage(cdbVar);
            if (cdbVar.A0 == 0 && cdbVar.B0 == 0) {
                cdbVar.y(new dl8((jgb) this, (byte) 6));
            } else {
                r();
            }
        } else {
            setupImage(cdbVar);
            r();
        }
        a();
        u(cdbVar);
        q(cdbVar, false);
        s(cdbVar, null, false);
    }

    public final void m(long j) {
        okc okcVar = this.e;
        if (okcVar != null) {
            okcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            okc okcVar2 = this.y;
            if (okcVar2 != null) {
                okcVar2.p0(j, false);
            } else {
                okc okcVar3 = this.E;
                if (okcVar3 != null) {
                    okcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(cdb cdbVar, sdb sdbVar, long j) {
        this.d = cdbVar;
        byte b = 0;
        if (cdbVar == null) {
            t(null, sdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (cdbVar.v()) {
            setupImage(null);
            t(null, sdbVar, j);
            setupCollage(cdbVar);
        } else if (cdbVar.K) {
            setupImage(cdbVar);
            setupCollage(null);
            t(cdbVar, sdbVar, j);
            if (cdbVar.A0 == 0 && cdbVar.B0 == 0) {
                cdbVar.y(new cr8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, sdbVar, 0L);
            setupImage(cdbVar);
            r();
        }
        a();
        u(cdbVar);
        q(cdbVar, false);
        s(cdbVar, null, false);
    }

    public final void o(TextureView textureView, ld8 ld8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ld8Var;
        this.r = textureView;
        if (ld8Var != null) {
            int i = this.V;
            int i2 = this.W;
            rh4 rh4Var = ld8Var.m0;
            if (rh4Var != null) {
                rh4Var.f(i, i2);
            } else {
                ld8Var.K0 = i;
                ld8Var.L0 = i2;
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

    public final void p(a87 a87Var) {
        long duration;
        cdb cdbVar = this.d;
        if (cdbVar != null) {
            cdbVar.j = true;
            if (a87Var != null) {
                int i = a87Var.K1;
                if (a87Var.k != null) {
                    TLRPC.Document F0 = a87Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(a87Var.k.attachPath)) {
                        vd4.H(i);
                        File L = vd4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            vd4.H(i);
                            L = vd4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                cdb cdbVar2 = this.d;
                                cdbVar2.y = null;
                                cdbVar2.z = null;
                                cdbVar2.A = null;
                                cdbVar2.B = null;
                                cdbVar2.D = 0L;
                                cdbVar2.C = 0L;
                                cdbVar2.E = 0.0f;
                                cdbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = a87Var.k.attachPath;
                    }
                    cdb cdbVar3 = this.d;
                    cdbVar3.A = null;
                    cdbVar3.B = null;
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
                    cdb cdbVar4 = this.d;
                    cdbVar4.D = 0L;
                    if (cdbVar4.K) {
                        cdbVar4.D = (long) (cdbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            cdb cdbVar5 = ((mm2) obj).n;
                            if (cdbVar5 != null && cdbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    cdb cdbVar6 = this.d;
                    duration = cdbVar6.K ? getDuration() : cdbVar6.C;
                    nxb nxbVar = this.G;
                    int maxCount = nxbVar == null ? 1 : nxbVar.getMaxCount();
                    cdb cdbVar7 = this.d;
                    cdbVar7.F = cdbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            cdbVar.y = null;
            cdbVar.z = null;
            cdbVar.A = null;
            cdbVar.B = null;
            cdbVar.D = 0L;
            cdbVar.C = 0L;
            cdbVar.E = 0.0f;
            cdbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(cdb cdbVar, boolean z) {
        boolean z2;
        okc okcVar = this.E;
        if (okcVar != null) {
            okcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (cdbVar != null) {
            nxb nxbVar = this.G;
            boolean z3 = false;
            if (nxbVar != null) {
                String str = cdbVar.y;
                String str2 = cdbVar.A;
                String str3 = cdbVar.B;
                long j = cdbVar.C;
                long j2 = cdbVar.D;
                float f = cdbVar.E;
                float f2 = cdbVar.F;
                float f3 = cdbVar.G;
                if (!TextUtils.equals(nxbVar.P, str)) {
                    fxb fxbVar = nxbVar.b0;
                    if (fxbVar != null) {
                        fxbVar.a();
                        nxbVar.b0 = null;
                        nxbVar.V = false;
                    }
                    nxbVar.P = str;
                    nxbVar.p();
                }
                nxbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                nxbVar.O = !isEmpty;
                if (isEmpty) {
                    nxbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (nxbVar.O) {
                    nxbVar.S = j;
                    nxbVar.R = j2 - ((long) (j * f));
                    nxbVar.T = f;
                    nxbVar.U = f2;
                    nxbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, nxbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        nxbVar.N0 = staticLayout;
                        nxbVar.O0 = staticLayout.getLineCount() > 0 ? nxbVar.N0.getLineWidth(0) : 0.0f;
                        nxbVar.P0 = nxbVar.N0.getLineCount() > 0 ? nxbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        nxbVar.O0 = 0.0f;
                        nxbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, nxbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        nxbVar.R0 = staticLayout2;
                        nxbVar.S0 = staticLayout2.getLineCount() > 0 ? nxbVar.R0.getLineWidth(0) : 0.0f;
                        nxbVar.T0 = nxbVar.R0.getLineCount() > 0 ? nxbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        nxbVar.S0 = 0.0f;
                        nxbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    nxbVar.f0.f(nxbVar.O, true);
                }
                nxbVar.invalidate();
            } else {
                z2 = true;
            }
            if (cdbVar.y != null) {
                okc okcVar2 = new okc();
                this.E = okcVar2;
                okcVar2.E = z2;
                okcVar2.K = new fo3((Object) this, (byte) 26);
                okcVar2.i0(Uri.fromFile(new File(cdbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (cdbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            ugb ugbVar = ((jgb) this).D0;
            yfb yfbVar = ugbVar.w1;
            if (yfbVar != null) {
                cdb cdbVar2 = ugbVar.L1;
                if (cdbVar2 != null && cdbVar2.y != null) {
                    z3 = z2;
                }
                yfbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : gl.q.y;
        cdb cdbVar = this.d;
        int i = cdbVar.A0;
        Paint paint = this.U;
        if (i == 0 || cdbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new uq0((Object) this, measuredHeight, (byte) 3).a(zoe.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            cdb cdbVar2 = this.d;
            int i2 = cdbVar2.A0;
            this.V = i2;
            int i3 = cdbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            ojc ojcVar = this.n;
            if (ojcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                rh4 rh4Var = ojcVar.b;
                if (rh4Var == null) {
                    ojcVar.n = i4;
                    ojcVar.r = i5;
                } else {
                    rh4Var.f(i4, i5);
                }
            }
            ld8 ld8Var = this.s;
            if (ld8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                rh4 rh4Var2 = ld8Var.m0;
                if (rh4Var2 != null) {
                    rh4Var2.f(i6, i7);
                } else {
                    ld8Var.K0 = i6;
                    ld8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(cdb cdbVar, iu9 iu9Var, boolean z) {
        okc okcVar;
        if (cdbVar == null || cdbVar.o0 == null) {
            okc okcVar2 = this.y;
            if (okcVar2 != null) {
                okcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            nxb nxbVar = this.G;
            if (nxbVar != null) {
                nxbVar.setRoundNull(z);
            }
            this.x = null;
            gl.r(this.L);
            return;
        }
        okc okcVar3 = this.y;
        if (okcVar3 != null) {
            okcVar3.l0();
            this.y = null;
        }
        okc okcVar4 = new okc();
        this.y = okcVar4;
        okcVar4.E = true;
        okcVar4.K = new wm8((Object) this, (byte) 1);
        this.y.i0(Uri.fromFile(cdbVar.o0), "other");
        b();
        this.x = iu9Var;
        if (iu9Var != null && (okcVar = this.y) != null) {
            okcVar.z0(iu9Var.w0);
        }
        this.G.n(cdbVar.o0.getAbsolutePath(), cdbVar.q0, cdbVar.r0, cdbVar.s0, cdbVar.t0, cdbVar.u0, z);
        y(true);
    }

    public void set(cdb cdbVar) {
        n(cdbVar, null, 0L);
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

    public void setVideoTimelineView(nxb nxbVar) {
        this.G = nxbVar;
        if (nxbVar != null) {
            nxbVar.setDelegate(new tq3(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(cdb cdbVar, sdb sdbVar, long j) {
        ArrayList arrayList;
        jm0 jm0Var;
        byte b = 5;
        if (cdbVar == null || cdbVar.v()) {
            okc okcVar = this.e;
            if (okcVar != null) {
                okcVar.f0();
                this.e.l0();
                this.e = null;
            }
            y00 y00Var = this.I;
            if (y00Var == null || !y00Var.g) {
                ojc ojcVar = this.n;
                if (ojcVar != null) {
                    ojcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new cr8(this, b)).start();
                }
            } else {
                y00Var.a(null);
            }
            nxb nxbVar = this.G;
            if (nxbVar != null) {
                nxbVar.o(false, null, 1L, 0.0f);
            }
            gl.r(this.L);
            if (sdbVar != null) {
                gl.d3(sdbVar);
                return;
            }
            return;
        }
        okc okcVar2 = this.e;
        if (okcVar2 != null) {
            okcVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        okc okcVar3 = new okc();
        this.e = okcVar3;
        okcVar3.E = true;
        okcVar3.K = new vn3((ViewGroup) this, (Object) cdbVar, (Object) new Runnable[]{sdbVar}, (byte) 25);
        ojc ojcVar2 = this.n;
        if (ojcVar2 != null) {
            ojcVar2.clearAnimation();
            ojc ojcVar3 = this.n;
            rh4 rh4Var = ojcVar3.b;
            if (rh4Var != null) {
                rh4Var.postRunnable(new ph4(rh4Var, b3));
            }
            ojcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new ojc(this.e, getContext());
        this.H.e();
        ojc ojcVar4 = this.n;
        em0 em0Var = cdbVar.u ? null : this.H;
        ojcVar4.s = em0Var;
        rh4 rh4Var2 = ojcVar4.b;
        if (rh4Var2 != null && (jm0Var = rh4Var2.J) != null) {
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
            this.n.setAlpha(sdbVar != null ? 1.0f : 0.0f);
            addView(this.n, uxe.e(-2, -2, 51));
        } else {
            y00Var2.a(this.n);
        }
        vl7 vl7Var = new vl7(this, (byte) 18);
        bdb bdbVar = cdbVar.d1;
        if (bdbVar != null) {
            vl7Var.a(bdbVar);
        } else if (!cdbVar.K || Build.VERSION.SDK_INT < 24) {
            bdb bdbVar2 = new bdb();
            cdbVar.d1 = bdbVar2;
            vl7Var.a(bdbVar2);
        } else {
            Utilities.e.c(new ycb(cdbVar, vl7Var, b2));
        }
        File file = cdbVar.Z0;
        if (file == null) {
            file = cdbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = cdbVar.h ? (long) ((cdbVar.Z * cdbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = cdbVar.u && (arrayList = cdbVar.v) != null && arrayList.size() == 1 && ((a87) cdbVar.v.get(0)).D == 5;
        nxb nxbVar2 = this.G;
        File file2 = cdbVar.Z0;
        if (file2 == null) {
            file2 = cdbVar.L;
        }
        nxbVar2.o(z, file2.getAbsolutePath(), getDuration(), cdbVar.P);
        this.G.setVideoLeft(cdbVar.Z);
        this.G.setVideoRight(cdbVar.a0);
        nxb nxbVar3 = this.G;
        if (nxbVar3 == null || j2 <= 0) {
            return;
        }
        nxbVar3.setProgress(j2);
    }

    public final void u(cdb cdbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (cdbVar == null) {
            this.T = null;
            return;
        }
        long j = cdbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, cdbVar.a, j, cdbVar.y0);
        cdbVar.x0 = d;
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
                f = zye.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        ugb ugbVar = ((jgb) this).D0;
                        ugbVar.p1.a(true, false, ugbVar.j0);
                        ugbVar.p1.b(ugbVar.d1.getText());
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
            cdb cdbVar = this.d;
            if ((U < cdbVar.E || U > cdbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            okc okcVar = this.e;
            if (okcVar == null) {
                okcVar = this.y;
            }
            S = okcVar.S();
            c0 = okcVar.c0();
        }
        cdb cdbVar2 = this.d;
        float f = cdbVar2.F;
        float f2 = cdbVar2.E;
        float f3 = cdbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = cdbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (cdbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? nr7.W4 : nr7.E1)) {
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
        okc okcVar = this.e;
        if (okcVar != null) {
            okcVar.t0(hashSet.isEmpty());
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
            iu9 iu9Var = this.x;
            if (iu9Var != null && !iu9Var.D0) {
                iu9Var.D0 = true;
                iu9Var.E0.f(true, true);
                iu9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            cdb cdbVar = this.d;
            if ((U < cdbVar.s0 || U > cdbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        cdb cdbVar2 = this.d;
        float f = cdbVar2.t0;
        float f2 = cdbVar2.s0;
        float f3 = cdbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = cdbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        iu9 iu9Var2 = this.x;
        if (iu9Var2 != null && iu9Var2.D0 != z2) {
            iu9Var2.D0 = z2;
            iu9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? nr7.W4 : nr7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
