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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class kv8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public vpc E;
    public wn2 F;
    public u2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final iv8 L;
    public final iv8 M;
    public final iv8 N;
    public gkb O;
    public boolean P;
    public final gn Q;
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
    public gib d;
    public float d0;
    public vpc e;
    public float e0;
    public int f;
    public boolean f0;
    public final gn g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public voc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public sh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public gkb w;
    public boolean w0;
    public oy9 x;
    public boolean x0;
    public vpc y;
    public long y0;
    public Runnable z0;

    public kv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new iv8(this, (byte) 1);
        this.L = new iv8(this, (byte) 2);
        this.M = new iv8(this, (byte) 3);
        this.N = new iv8(this, (byte) 4);
        this.Q = new gn(this, 0L, 350L, f73.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new gn(this, 0L, 320L, f73.g);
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
        this.H = cn0Var;
        this.I = v10Var;
        paint.setStrokeWidth(bm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = mj7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = mj7.s1(i).N0(-j);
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
        f24 f24Var;
        int[] iArr;
        cyb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                return ba2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                f24Var = hh2.e(i).g(lzb.d(wallPaper.settings.emoticon));
                if (f24Var == null) {
                    return f(i, f24Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eyb.O0(string) == null || eyb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eyb.O0(string2) == null || !eyb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dyb dybVar = eyb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (dybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    dyb O0 = !z ? eyb.O0(str2) : eyb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? eyb.R0(null, str3, strArr) : eyb.R0(new File(O0.b), null, strArr);
                    iArr = eyb.Zl;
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
                    mo2 F = eyb.F(O0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) F.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) F.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = eyb.Zl;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                mo2 F2 = eyb.F(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) F2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        f24Var = null;
        if (f24Var == null) {
        }
    }

    public static Drawable f(int i, final f24 f24Var, final boolean z) {
        if (f24Var.l()) {
            eyb.F(f24.d(z), f24Var.g(i, z ? 1 : 0), ((e24) f24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f24Var.g(i, z ? 1 : 0);
        int i2 = eyb.ye;
        int i3 = g.get(i2, eyb.v0(null, i2, false));
        int i4 = eyb.ze;
        int i5 = g.get(i4, eyb.v0(null, i4, false));
        int i6 = eyb.Ae;
        int i7 = g.get(i6, eyb.v0(null, i6, false));
        int i8 = eyb.Be;
        int i9 = g.get(i8, eyb.v0(null, i8, false));
        final yn7 yn7Var = new yn7();
        yn7Var.v(f24Var.j(z ? 1 : 0).settings.intensity, yn7Var.t);
        yn7Var.q(true, i3, i5, i7, i9);
        yn7Var.x(0);
        final int f = yn7Var.f();
        f24Var.n(z ? 1 : 0, new ResultCallback() { // from class: hv8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((z5d) pair.second).a;
                    f24 f24Var2 = f24.this;
                    if (longValue != f24Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = f24Var2.j(z ? 1 : 0).settings.intensity;
                    yn7 yn7Var2 = yn7Var;
                    yn7Var2.v(i10, bitmap);
                    yn7Var2.w(f);
                    yn7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return yn7Var;
    }

    private void setupCollage(gib gibVar) {
        u2c u2cVar = this.G;
        if (u2cVar != null) {
            u2cVar.setCollage(gibVar != null ? gibVar.T : null);
        }
    }

    private void setupImage(gib gibVar) {
        Utilities.g.b(new fl8((Object) this, (Object) gibVar, (byte) 10));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        vpc vpcVar = this.e;
        float f3 = 0.0f;
        if (vpcVar != null) {
            if (!this.P) {
                gib gibVar = this.d;
                if (gibVar == null) {
                    f2 = 1.0f;
                } else if (!gibVar.Y) {
                    f2 = gibVar.P;
                }
                vpcVar.A0(f2);
            }
            f2 = 0.0f;
            vpcVar.A0(f2);
        }
        vpc vpcVar2 = this.y;
        if (vpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                gib gibVar2 = this.d;
                f = gibVar2 != null ? gibVar2.u0 : 1.0f;
            }
            vpcVar2.A0(f);
        }
        vpc vpcVar3 = this.E;
        if (vpcVar3 != null) {
            if (!this.P) {
                gib gibVar3 = this.d;
                f3 = gibVar3 != null ? gibVar3.G : 1.0f;
            }
            vpcVar3.A0(f3);
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setMuted(this.P);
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
        gib gibVar = this.d;
        fArr[0] = gibVar.k0;
        fArr[1] = gibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        gib gibVar2 = this.d;
        fArr[0] = gibVar2.k0 / 2.0f;
        fArr[1] = gibVar2.l0;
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
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof yn7) && ((yn7) drawable).t == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                gib.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            gib.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        g63 g63Var = this.B0;
        if (g63Var != null) {
            g63Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    gib gibVar = this.d;
                    int i = gibVar.k0;
                    int i2 = gibVar.l0;
                    int i3 = gibVar.Q;
                    lu6 lu6Var = gibVar.m0;
                    if (((i3 + lu6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = lu6Var.e;
                    float f2 = lu6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    lu6 lu6Var2 = this.d.m0;
                    canvas2.translate(lu6Var2.a * f3, lu6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    gib gibVar2 = this.d;
                    canvas2.translate((-gibVar2.k0) / 2.0f, (-gibVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                gib gibVar3 = this.d;
                int i4 = gibVar3.k0;
                int i5 = gibVar3.l0;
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
        xlb xlbVar = ((mlb) this).D0;
        nlb nlbVar = xlbVar.d1;
        boolean z = false;
        if (nlbVar == null || !nlbVar.O1) {
            qh8 qh8Var = xlbVar.D1;
            j38 j38Var = qh8Var.J;
            if (qh8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    qh8Var.E = false;
                    qh8Var.F = System.currentTimeMillis();
                    qh8Var.G = motionEvent.getX();
                    qh8Var.H = motionEvent.getY();
                    sh8 sh8Var = qh8Var.x;
                    if (sh8Var != null) {
                        qh8Var.I = sh8Var.getEnhanceValue();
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
                    if (!qh8Var.E && System.currentTimeMillis() - qh8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(qh8Var.H - y) < Math.abs(qh8Var.G - x) && Math.abs(qh8Var.G - x) > bm.e) {
                        qh8Var.E = true;
                        bm.r(j38Var);
                        qh8Var.r = true;
                        qh8Var.invalidate();
                    }
                    if (qh8Var.E) {
                        float f = x - qh8Var.G;
                        if (qh8Var.x == null) {
                            qh8Var.y.run();
                        }
                        sh8 sh8Var2 = qh8Var.x;
                        if (sh8Var2 == null) {
                            qh8Var.E = false;
                        } else {
                            float enhanceValue = sh8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (bm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(qh8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (hoa.o() == 2 ? 5 : 10)) {
                                    bm.Z3(qh8Var);
                                    qh8Var.I = i;
                                }
                            } else {
                                try {
                                    qh8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                qh8Var.I = i;
                            }
                            qh8Var.x.setEnhanceValue(i);
                            sh8 sh8Var3 = qh8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((sh8Var3 == null ? 0.0f : sh8Var3.getEnhanceValue()) * 100.0f)), qh8Var.b, qh8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            qh8Var.f = staticLayout;
                            qh8Var.h = staticLayout.getLineCount() > 0 ? qh8Var.f.getLineWidth(0) : 0.0f;
                            qh8Var.n = qh8Var.f.getLineCount() > 0 ? qh8Var.f.getLineLeft(0) : 0.0f;
                            qh8Var.invalidate();
                        }
                    }
                    qh8Var.G = x;
                    qh8Var.H = y;
                } else if (action == 1 || action == 3) {
                    qh8Var.E = false;
                    qh8Var.F = -1L;
                    sh8 sh8Var4 = qh8Var.x;
                    if (sh8Var4 != null) {
                        qh8Var.I = sh8Var4.getEnhanceValue();
                    }
                    bm.g3(j38Var, 600L);
                }
            } else if (qh8Var.r) {
                qh8Var.r = false;
                qh8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gib gibVar;
        gib gibVar2;
        voc vocVar = this.n;
        if (view == vocVar && (gibVar2 = this.d) != null && gibVar2.u) {
            return false;
        }
        if ((view != vocVar && view != this.r) || (gibVar = this.d) == null || gibVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            gib gibVar3 = this.d;
            int i = gibVar3.k0;
            int i2 = gibVar3.l0;
            int i3 = gibVar3.Q;
            lu6 lu6Var = gibVar3.m0;
            if (((i3 + lu6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = lu6Var.e;
            float f2 = lu6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            gib gibVar4 = this.d;
            canvas.translate((-gibVar4.k0) / 2.0f, (-gibVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(zmc zmcVar, View... viewArr) {
        voc vocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (vocVar = this.n) != null) {
                    r5[i] = vocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, zmcVar, (byte) 1));
    }

    public int getContentHeight() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 1;
        }
        return gibVar.l0;
    }

    public int getContentWidth() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 1;
        }
        return gibVar.k0;
    }

    public long getCurrentPosition() {
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        vpc vpcVar2 = this.y;
        if (vpcVar2 != null) {
            return vpcVar2.S();
        }
        vpc vpcVar3 = this.E;
        if (vpcVar3 != null) {
            return vpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        gib gibVar = this.d;
        if (gibVar != null) {
            double d = gibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        vpc vpcVar = this.e;
        if (vpcVar == null || vpcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        gib gibVar = this.d;
        if (gibVar == null) {
            return 0;
        }
        return gibVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public voc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        gib gibVar;
        return (this.F == null || (gibVar = this.d) == null || !gibVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(gib gibVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (gibVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? bm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (gibVar.K) {
                Bitmap bitmap = gibVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = gibVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(gibVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(gibVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && gibVar.K && gibVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = gibVar.Z0;
                        if (file == null) {
                            file = gibVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        fp1 fp1Var = new fp1((Object) this, (Object) gibVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = gibVar.K;
                        bitmapArr[0] = gib.q(fp1Var, measuredWidth, i, !z ? gibVar.Q : 0, !z);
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
        bm.f3(new y37(this, bitmapArr, gibVar, zArr, (byte) 26));
    }

    public final void l(gib gibVar) {
        this.d = gibVar;
        if (gibVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (gibVar.K) {
            setupImage(gibVar);
            if (gibVar.A0 == 0 && gibVar.B0 == 0) {
                gibVar.y(new hl8((mlb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(gibVar);
            r();
        }
        a();
        u(gibVar);
        q(gibVar, false);
        s(gibVar, null, false);
    }

    public final void m(long j) {
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            vpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            vpc vpcVar2 = this.y;
            if (vpcVar2 != null) {
                vpcVar2.p0(j, false);
            } else {
                vpc vpcVar3 = this.E;
                if (vpcVar3 != null) {
                    vpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(gib gibVar, teb tebVar, long j) {
        this.d = gibVar;
        byte b = 0;
        if (gibVar == null) {
            t(null, tebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (gibVar.v()) {
            setupImage(null);
            t(null, tebVar, j);
            setupCollage(gibVar);
        } else if (gibVar.K) {
            setupImage(gibVar);
            setupCollage(null);
            t(gibVar, tebVar, j);
            if (gibVar.A0 == 0 && gibVar.B0 == 0) {
                gibVar.y(new iv8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, tebVar, 0L);
            setupImage(gibVar);
            r();
        }
        a();
        u(gibVar);
        q(gibVar, false);
        s(gibVar, null, false);
    }

    public final void o(TextureView textureView, sh8 sh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = sh8Var;
        this.r = textureView;
        if (sh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            sj4 sj4Var = sh8Var.m0;
            if (sj4Var != null) {
                sj4Var.f(i, i2);
            } else {
                sh8Var.K0 = i;
                sh8Var.L0 = i2;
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

    public final void p(bb7 bb7Var) {
        long duration;
        gib gibVar = this.d;
        if (gibVar != null) {
            gibVar.j = true;
            if (bb7Var != null) {
                int i = bb7Var.K1;
                if (bb7Var.k != null) {
                    TLRPC.Document F0 = bb7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(bb7Var.k.attachPath)) {
                        xf4.H(i);
                        File L = xf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            xf4.H(i);
                            L = xf4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                gib gibVar2 = this.d;
                                gibVar2.y = null;
                                gibVar2.z = null;
                                gibVar2.A = null;
                                gibVar2.B = null;
                                gibVar2.D = 0L;
                                gibVar2.C = 0L;
                                gibVar2.E = 0.0f;
                                gibVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = bb7Var.k.attachPath;
                    }
                    gib gibVar3 = this.d;
                    gibVar3.A = null;
                    gibVar3.B = null;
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
                    gib gibVar4 = this.d;
                    gibVar4.D = 0L;
                    if (gibVar4.K) {
                        gibVar4.D = (long) (gibVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            gib gibVar5 = ((vn2) obj).n;
                            if (gibVar5 != null && gibVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    gib gibVar6 = this.d;
                    duration = gibVar6.K ? getDuration() : gibVar6.C;
                    u2c u2cVar = this.G;
                    int maxCount = u2cVar == null ? 1 : u2cVar.getMaxCount();
                    gib gibVar7 = this.d;
                    gibVar7.F = gibVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            gibVar.y = null;
            gibVar.z = null;
            gibVar.A = null;
            gibVar.B = null;
            gibVar.D = 0L;
            gibVar.C = 0L;
            gibVar.E = 0.0f;
            gibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(gib gibVar, boolean z) {
        boolean z2;
        vpc vpcVar = this.E;
        if (vpcVar != null) {
            vpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (gibVar != null) {
            u2c u2cVar = this.G;
            boolean z3 = false;
            if (u2cVar != null) {
                String str = gibVar.y;
                String str2 = gibVar.A;
                String str3 = gibVar.B;
                long j = gibVar.C;
                long j2 = gibVar.D;
                float f = gibVar.E;
                float f2 = gibVar.F;
                float f3 = gibVar.G;
                if (!TextUtils.equals(u2cVar.P, str)) {
                    n2c n2cVar = u2cVar.b0;
                    if (n2cVar != null) {
                        n2cVar.a();
                        u2cVar.b0 = null;
                        u2cVar.V = false;
                    }
                    u2cVar.P = str;
                    u2cVar.p();
                }
                u2cVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                u2cVar.O = !isEmpty;
                if (isEmpty) {
                    u2cVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (u2cVar.O) {
                    u2cVar.S = j;
                    u2cVar.R = j2 - ((long) (j * f));
                    u2cVar.T = f;
                    u2cVar.U = f2;
                    u2cVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, u2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        u2cVar.N0 = staticLayout;
                        u2cVar.O0 = staticLayout.getLineCount() > 0 ? u2cVar.N0.getLineWidth(0) : 0.0f;
                        u2cVar.P0 = u2cVar.N0.getLineCount() > 0 ? u2cVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        u2cVar.O0 = 0.0f;
                        u2cVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, u2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        u2cVar.R0 = staticLayout2;
                        u2cVar.S0 = staticLayout2.getLineCount() > 0 ? u2cVar.R0.getLineWidth(0) : 0.0f;
                        u2cVar.T0 = u2cVar.R0.getLineCount() > 0 ? u2cVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        u2cVar.S0 = 0.0f;
                        u2cVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    u2cVar.f0.f(u2cVar.O, true);
                }
                u2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (gibVar.y != null) {
                vpc vpcVar2 = new vpc();
                this.E = vpcVar2;
                vpcVar2.E = z2;
                vpcVar2.K = new yl4((Object) this, (byte) 29);
                vpcVar2.i0(Uri.fromFile(new File(gibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (gibVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            xlb xlbVar = ((mlb) this).D0;
            blb blbVar = xlbVar.w1;
            if (blbVar != null) {
                gib gibVar2 = xlbVar.L1;
                if (gibVar2 != null && gibVar2.y != null) {
                    z3 = z2;
                }
                blbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : bm.q.y;
        gib gibVar = this.d;
        int i = gibVar.A0;
        Paint paint = this.U;
        if (i == 0 || gibVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0((Object) this, measuredHeight, (byte) 4).a(nue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            gib gibVar2 = this.d;
            int i2 = gibVar2.A0;
            this.V = i2;
            int i3 = gibVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            voc vocVar = this.n;
            if (vocVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                sj4 sj4Var = vocVar.b;
                if (sj4Var == null) {
                    vocVar.n = i4;
                    vocVar.r = i5;
                } else {
                    sj4Var.f(i4, i5);
                }
            }
            sh8 sh8Var = this.s;
            if (sh8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                sj4 sj4Var2 = sh8Var.m0;
                if (sj4Var2 != null) {
                    sj4Var2.f(i6, i7);
                } else {
                    sh8Var.K0 = i6;
                    sh8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(gib gibVar, oy9 oy9Var, boolean z) {
        vpc vpcVar;
        if (gibVar == null || gibVar.o0 == null) {
            vpc vpcVar2 = this.y;
            if (vpcVar2 != null) {
                vpcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            u2c u2cVar = this.G;
            if (u2cVar != null) {
                u2cVar.setRoundNull(z);
            }
            this.x = null;
            bm.r(this.L);
            return;
        }
        vpc vpcVar3 = this.y;
        if (vpcVar3 != null) {
            vpcVar3.l0();
            this.y = null;
        }
        vpc vpcVar4 = new vpc();
        this.y = vpcVar4;
        vpcVar4.E = true;
        vpcVar4.K = new jv8(this, (byte) 0);
        this.y.i0(Uri.fromFile(gibVar.o0), "other");
        b();
        this.x = oy9Var;
        if (oy9Var != null && (vpcVar = this.y) != null) {
            vpcVar.z0(oy9Var.w0);
        }
        this.G.n(gibVar.o0.getAbsolutePath(), gibVar.q0, gibVar.r0, gibVar.s0, gibVar.t0, gibVar.u0, z);
        y(true);
    }

    public void set(gib gibVar) {
        n(gibVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(wn2 wn2Var) {
        this.F = wn2Var;
    }

    public void setCropEditorDrawing(g63 g63Var) {
        if (this.B0 != g63Var) {
            this.B0 = g63Var;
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

    public void setVideoTimelineView(u2c u2cVar) {
        this.G = u2cVar;
        if (u2cVar != null) {
            u2cVar.setDelegate(new w64(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(gib gibVar, teb tebVar, long j) {
        ArrayList arrayList;
        hn0 hn0Var;
        byte b = 5;
        if (gibVar == null || gibVar.v()) {
            vpc vpcVar = this.e;
            if (vpcVar != null) {
                vpcVar.f0();
                this.e.l0();
                this.e = null;
            }
            v10 v10Var = this.I;
            if (v10Var == null || !v10Var.g) {
                voc vocVar = this.n;
                if (vocVar != null) {
                    vocVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new iv8(this, b)).start();
                }
            } else {
                v10Var.a(null);
            }
            u2c u2cVar = this.G;
            if (u2cVar != null) {
                u2cVar.o(false, null, 1L, 0.0f);
            }
            bm.r(this.L);
            if (tebVar != null) {
                bm.f3(tebVar);
                return;
            }
            return;
        }
        vpc vpcVar2 = this.e;
        if (vpcVar2 != null) {
            vpcVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        vpc vpcVar3 = new vpc();
        this.e = vpcVar3;
        vpcVar3.E = true;
        vpcVar3.K = new lp3(this, gibVar, new Runnable[]{tebVar}, false, (byte) 26);
        voc vocVar2 = this.n;
        if (vocVar2 != null) {
            vocVar2.clearAnimation();
            voc vocVar3 = this.n;
            sj4 sj4Var = vocVar3.b;
            if (sj4Var != null) {
                sj4Var.postRunnable(new qj4(sj4Var, b3));
            }
            vocVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new voc(this.e, getContext());
        this.H.e();
        voc vocVar4 = this.n;
        cn0 cn0Var = gibVar.u ? null : this.H;
        vocVar4.s = cn0Var;
        sj4 sj4Var2 = vocVar4.b;
        if (sj4Var2 != null && (hn0Var = sj4Var2.J) != null) {
            cn0 cn0Var2 = hn0Var.t;
            if (cn0Var2 != null && cn0Var2.m != null) {
                cn0Var2.m = null;
            }
            hn0Var.t = cn0Var;
            if (cn0Var != null && cn0Var.m != hn0Var) {
                cn0Var.m = hn0Var;
                cn0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        v10 v10Var2 = this.I;
        if (v10Var2 == null || !v10Var2.g) {
            this.n.setAlpha(tebVar != null ? 1.0f : 0.0f);
            addView(this.n, j3f.e(-2, -2, 51));
        } else {
            v10Var2.a(this.n);
        }
        mb7 mb7Var = new mb7(this, (byte) 19);
        fib fibVar = gibVar.d1;
        if (fibVar != null) {
            mb7Var.a(fibVar);
        } else if (!gibVar.K || Build.VERSION.SDK_INT < 24) {
            fib fibVar2 = new fib();
            gibVar.d1 = fibVar2;
            mb7Var.a(fibVar2);
        } else {
            Utilities.e.b(new cib(gibVar, mb7Var, b2));
        }
        File file = gibVar.Z0;
        if (file == null) {
            file = gibVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = gibVar.h ? (long) ((gibVar.Z * gibVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = gibVar.u && (arrayList = gibVar.v) != null && arrayList.size() == 1 && ((bb7) gibVar.v.get(0)).D == 5;
        u2c u2cVar2 = this.G;
        File file2 = gibVar.Z0;
        if (file2 == null) {
            file2 = gibVar.L;
        }
        u2cVar2.o(z, file2.getAbsolutePath(), getDuration(), gibVar.P);
        this.G.setVideoLeft(gibVar.Z);
        this.G.setVideoRight(gibVar.a0);
        u2c u2cVar3 = this.G;
        if (u2cVar3 == null || j2 <= 0) {
            return;
        }
        u2cVar3.setProgress(j2);
    }

    public final void u(gib gibVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (gibVar == null) {
            this.T = null;
            return;
        }
        long j = gibVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, gibVar.a, j, gibVar.y0);
        gibVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        cn0 cn0Var = this.H;
        if (cn0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                cn0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                cn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                cn0Var.f(createBitmap, true);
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
                f = n4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                bm.Z3(this);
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
                                bm.Z3(this);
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
                        xlb xlbVar = ((mlb) this).D0;
                        xlbVar.p1.a(true, false, xlbVar.j0);
                        xlbVar.p1.b(xlbVar.d1.getText());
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
            gib gibVar = this.d;
            if ((U < gibVar.E || U > gibVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            vpc vpcVar = this.e;
            if (vpcVar == null) {
                vpcVar = this.y;
            }
            S = vpcVar.S();
            c0 = vpcVar.c0();
        }
        gib gibVar2 = this.d;
        float f = gibVar2.F;
        float f2 = gibVar2.E;
        float f3 = gibVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = gibVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (gibVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? sv7.W4 : sv7.E1)) {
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
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            vpcVar.t0(hashSet.isEmpty());
        }
        wn2 wn2Var = this.F;
        if (wn2Var != null) {
            wn2Var.setPlaying(hashSet.isEmpty());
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
            oy9 oy9Var = this.x;
            if (oy9Var != null && !oy9Var.D0) {
                oy9Var.D0 = true;
                oy9Var.E0.f(true, true);
                oy9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            gib gibVar = this.d;
            if ((U < gibVar.s0 || U > gibVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        gib gibVar2 = this.d;
        float f = gibVar2.t0;
        float f2 = gibVar2.s0;
        float f3 = gibVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = gibVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        oy9 oy9Var2 = this.x;
        if (oy9Var2 != null && oy9Var2.D0 != z2) {
            oy9Var2.D0 = z2;
            oy9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? sv7.W4 : sv7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
