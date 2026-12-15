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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class mv8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public xpc E;
    public wn2 F;
    public w2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final kv8 L;
    public final kv8 M;
    public final kv8 N;
    public ikb O;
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
    public iib d;
    public float d0;
    public xpc e;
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
    public xoc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public uh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public ikb w;
    public boolean w0;
    public qy9 x;
    public boolean x0;
    public xpc y;
    public long y0;
    public Runnable z0;

    public mv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new kv8(this, (byte) 1);
        this.L = new kv8(this, (byte) 2);
        this.M = new kv8(this, (byte) 3);
        this.N = new kv8(this, (byte) 4);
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
            TLRPC.UserFull Y1 = oj7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = oj7.s1(i).N0(-j);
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
        eyb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                return ba2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                f24Var = hh2.e(i).g(nzb.d(wallPaper.settings.emoticon));
                if (f24Var == null) {
                    return f(i, f24Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (gyb.O0(string) == null || gyb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (gyb.O0(string2) == null || !gyb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                fyb fybVar = gyb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (fybVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    fyb O0 = !z ? gyb.O0(str2) : gyb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? gyb.R0(null, str3, strArr) : gyb.R0(new File(O0.b), null, strArr);
                    iArr = gyb.Zl;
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
                    mo2 F = gyb.F(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = gyb.Zl;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                mo2 F2 = gyb.F(O0, sparseIntArray2, strArr2[0], 0, true);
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
            gyb.F(f24.d(z), f24Var.g(i, z ? 1 : 0), ((e24) f24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = f24Var.g(i, z ? 1 : 0);
        int i2 = gyb.ye;
        int i3 = g.get(i2, gyb.v0(null, i2, false));
        int i4 = gyb.ze;
        int i5 = g.get(i4, gyb.v0(null, i4, false));
        int i6 = gyb.Ae;
        int i7 = g.get(i6, gyb.v0(null, i6, false));
        int i8 = gyb.Be;
        int i9 = g.get(i8, gyb.v0(null, i8, false));
        final ao7 ao7Var = new ao7();
        ao7Var.v(f24Var.j(z ? 1 : 0).settings.intensity, ao7Var.t);
        ao7Var.q(true, i3, i5, i7, i9);
        ao7Var.x(0);
        final int f = ao7Var.f();
        f24Var.n(z ? 1 : 0, new ResultCallback() { // from class: jv8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((b6d) pair.second).a;
                    f24 f24Var2 = f24.this;
                    if (longValue != f24Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = f24Var2.j(z ? 1 : 0).settings.intensity;
                    ao7 ao7Var2 = ao7Var;
                    ao7Var2.v(i10, bitmap);
                    ao7Var2.w(f);
                    ao7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return ao7Var;
    }

    private void setupCollage(iib iibVar) {
        w2c w2cVar = this.G;
        if (w2cVar != null) {
            w2cVar.setCollage(iibVar != null ? iibVar.T : null);
        }
    }

    private void setupImage(iib iibVar) {
        Utilities.g.b(new hl8((Object) this, (Object) iibVar, (byte) 10));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        xpc xpcVar = this.e;
        float f3 = 0.0f;
        if (xpcVar != null) {
            if (!this.P) {
                iib iibVar = this.d;
                if (iibVar == null) {
                    f2 = 1.0f;
                } else if (!iibVar.Y) {
                    f2 = iibVar.P;
                }
                xpcVar.A0(f2);
            }
            f2 = 0.0f;
            xpcVar.A0(f2);
        }
        xpc xpcVar2 = this.y;
        if (xpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                iib iibVar2 = this.d;
                f = iibVar2 != null ? iibVar2.u0 : 1.0f;
            }
            xpcVar2.A0(f);
        }
        xpc xpcVar3 = this.E;
        if (xpcVar3 != null) {
            if (!this.P) {
                iib iibVar3 = this.d;
                f3 = iibVar3 != null ? iibVar3.G : 1.0f;
            }
            xpcVar3.A0(f3);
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
        iib iibVar = this.d;
        fArr[0] = iibVar.k0;
        fArr[1] = iibVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        iib iibVar2 = this.d;
        fArr[0] = iibVar2.k0 / 2.0f;
        fArr[1] = iibVar2.l0;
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
            float e = ((drawable instanceof ao7) && ((ao7) drawable).t == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                iib.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            iib.j(canvas, this.T, getWidth(), getHeight());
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
                    iib iibVar = this.d;
                    int i = iibVar.k0;
                    int i2 = iibVar.l0;
                    int i3 = iibVar.Q;
                    nu6 nu6Var = iibVar.m0;
                    if (((i3 + nu6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = nu6Var.e;
                    float f2 = nu6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    nu6 nu6Var2 = this.d.m0;
                    canvas2.translate(nu6Var2.a * f3, nu6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    iib iibVar2 = this.d;
                    canvas2.translate((-iibVar2.k0) / 2.0f, (-iibVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                iib iibVar3 = this.d;
                int i4 = iibVar3.k0;
                int i5 = iibVar3.l0;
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
        zlb zlbVar = ((olb) this).D0;
        plb plbVar = zlbVar.d1;
        boolean z = false;
        if (plbVar == null || !plbVar.O1) {
            sh8 sh8Var = zlbVar.D1;
            j28 j28Var = sh8Var.J;
            if (sh8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    sh8Var.E = false;
                    sh8Var.F = System.currentTimeMillis();
                    sh8Var.G = motionEvent.getX();
                    sh8Var.H = motionEvent.getY();
                    uh8 uh8Var = sh8Var.x;
                    if (uh8Var != null) {
                        sh8Var.I = uh8Var.getEnhanceValue();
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
                    if (!sh8Var.E && System.currentTimeMillis() - sh8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(sh8Var.H - y) < Math.abs(sh8Var.G - x) && Math.abs(sh8Var.G - x) > bm.e) {
                        sh8Var.E = true;
                        bm.r(j28Var);
                        sh8Var.r = true;
                        sh8Var.invalidate();
                    }
                    if (sh8Var.E) {
                        float f = x - sh8Var.G;
                        if (sh8Var.x == null) {
                            sh8Var.y.run();
                        }
                        uh8 uh8Var2 = sh8Var.x;
                        if (uh8Var2 == null) {
                            sh8Var.E = false;
                        } else {
                            float enhanceValue = uh8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (bm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(sh8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (joa.o() == 2 ? 5 : 10)) {
                                    bm.Z3(sh8Var);
                                    sh8Var.I = i;
                                }
                            } else {
                                try {
                                    sh8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                sh8Var.I = i;
                            }
                            sh8Var.x.setEnhanceValue(i);
                            uh8 uh8Var3 = sh8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((uh8Var3 == null ? 0.0f : uh8Var3.getEnhanceValue()) * 100.0f)), sh8Var.b, sh8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            sh8Var.f = staticLayout;
                            sh8Var.h = staticLayout.getLineCount() > 0 ? sh8Var.f.getLineWidth(0) : 0.0f;
                            sh8Var.n = sh8Var.f.getLineCount() > 0 ? sh8Var.f.getLineLeft(0) : 0.0f;
                            sh8Var.invalidate();
                        }
                    }
                    sh8Var.G = x;
                    sh8Var.H = y;
                } else if (action == 1 || action == 3) {
                    sh8Var.E = false;
                    sh8Var.F = -1L;
                    uh8 uh8Var4 = sh8Var.x;
                    if (uh8Var4 != null) {
                        sh8Var.I = uh8Var4.getEnhanceValue();
                    }
                    bm.g3(j28Var, 600L);
                }
            } else if (sh8Var.r) {
                sh8Var.r = false;
                sh8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        iib iibVar;
        iib iibVar2;
        xoc xocVar = this.n;
        if (view == xocVar && (iibVar2 = this.d) != null && iibVar2.u) {
            return false;
        }
        if ((view != xocVar && view != this.r) || (iibVar = this.d) == null || iibVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            iib iibVar3 = this.d;
            int i = iibVar3.k0;
            int i2 = iibVar3.l0;
            int i3 = iibVar3.Q;
            nu6 nu6Var = iibVar3.m0;
            if (((i3 + nu6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = nu6Var.e;
            float f2 = nu6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            iib iibVar4 = this.d;
            canvas.translate((-iibVar4.k0) / 2.0f, (-iibVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(cnc cncVar, View... viewArr) {
        xoc xocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xocVar = this.n) != null) {
                    r5[i] = xocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, cncVar, (byte) 1));
    }

    public int getContentHeight() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 1;
        }
        return iibVar.l0;
    }

    public int getContentWidth() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 1;
        }
        return iibVar.k0;
    }

    public long getCurrentPosition() {
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            return xpcVar.S();
        }
        xpc xpcVar2 = this.y;
        if (xpcVar2 != null) {
            return xpcVar2.S();
        }
        xpc xpcVar3 = this.E;
        if (xpcVar3 != null) {
            return xpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        iib iibVar = this.d;
        if (iibVar != null) {
            double d = iibVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        xpc xpcVar = this.e;
        if (xpcVar == null || xpcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        iib iibVar = this.d;
        if (iibVar == null) {
            return 0;
        }
        return iibVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public xoc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        iib iibVar;
        return (this.F == null || (iibVar = this.d) == null || !iibVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(iib iibVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (iibVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? bm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (iibVar.K) {
                Bitmap bitmap = iibVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = iibVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(iibVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(iibVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && iibVar.K && iibVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = iibVar.Z0;
                        if (file == null) {
                            file = iibVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        fp1 fp1Var = new fp1((Object) this, (Object) iibVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = iibVar.K;
                        bitmapArr[0] = iib.q(fp1Var, measuredWidth, i, !z ? iibVar.Q : 0, !z);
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
        bm.f3(new a47(this, bitmapArr, iibVar, zArr, (byte) 26));
    }

    public final void l(iib iibVar) {
        this.d = iibVar;
        if (iibVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (iibVar.K) {
            setupImage(iibVar);
            if (iibVar.A0 == 0 && iibVar.B0 == 0) {
                iibVar.y(new il8((olb) this, (byte) 18));
            } else {
                r();
            }
        } else {
            setupImage(iibVar);
            r();
        }
        a();
        u(iibVar);
        q(iibVar, false);
        s(iibVar, null, false);
    }

    public final void m(long j) {
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            xpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            xpc xpcVar2 = this.y;
            if (xpcVar2 != null) {
                xpcVar2.p0(j, false);
            } else {
                xpc xpcVar3 = this.E;
                if (xpcVar3 != null) {
                    xpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(iib iibVar, veb vebVar, long j) {
        this.d = iibVar;
        byte b = 0;
        if (iibVar == null) {
            t(null, vebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (iibVar.v()) {
            setupImage(null);
            t(null, vebVar, j);
            setupCollage(iibVar);
        } else if (iibVar.K) {
            setupImage(iibVar);
            setupCollage(null);
            t(iibVar, vebVar, j);
            if (iibVar.A0 == 0 && iibVar.B0 == 0) {
                iibVar.y(new kv8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, vebVar, 0L);
            setupImage(iibVar);
            r();
        }
        a();
        u(iibVar);
        q(iibVar, false);
        s(iibVar, null, false);
    }

    public final void o(TextureView textureView, uh8 uh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = uh8Var;
        this.r = textureView;
        if (uh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            sj4 sj4Var = uh8Var.m0;
            if (sj4Var != null) {
                sj4Var.f(i, i2);
            } else {
                uh8Var.K0 = i;
                uh8Var.L0 = i2;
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

    public final void p(db7 db7Var) {
        long duration;
        iib iibVar = this.d;
        if (iibVar != null) {
            iibVar.j = true;
            if (db7Var != null) {
                int i = db7Var.K1;
                if (db7Var.k != null) {
                    TLRPC.Document F0 = db7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(db7Var.k.attachPath)) {
                        xf4.H(i);
                        File L = xf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            xf4.H(i);
                            L = xf4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                iib iibVar2 = this.d;
                                iibVar2.y = null;
                                iibVar2.z = null;
                                iibVar2.A = null;
                                iibVar2.B = null;
                                iibVar2.D = 0L;
                                iibVar2.C = 0L;
                                iibVar2.E = 0.0f;
                                iibVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = db7Var.k.attachPath;
                    }
                    iib iibVar3 = this.d;
                    iibVar3.A = null;
                    iibVar3.B = null;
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
                    iib iibVar4 = this.d;
                    iibVar4.D = 0L;
                    if (iibVar4.K) {
                        iibVar4.D = (long) (iibVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            iib iibVar5 = ((vn2) obj).n;
                            if (iibVar5 != null && iibVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    iib iibVar6 = this.d;
                    duration = iibVar6.K ? getDuration() : iibVar6.C;
                    w2c w2cVar = this.G;
                    int maxCount = w2cVar == null ? 1 : w2cVar.getMaxCount();
                    iib iibVar7 = this.d;
                    iibVar7.F = iibVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            iibVar.y = null;
            iibVar.z = null;
            iibVar.A = null;
            iibVar.B = null;
            iibVar.D = 0L;
            iibVar.C = 0L;
            iibVar.E = 0.0f;
            iibVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(iib iibVar, boolean z) {
        boolean z2;
        xpc xpcVar = this.E;
        if (xpcVar != null) {
            xpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (iibVar != null) {
            w2c w2cVar = this.G;
            boolean z3 = false;
            if (w2cVar != null) {
                String str = iibVar.y;
                String str2 = iibVar.A;
                String str3 = iibVar.B;
                long j = iibVar.C;
                long j2 = iibVar.D;
                float f = iibVar.E;
                float f2 = iibVar.F;
                float f3 = iibVar.G;
                if (!TextUtils.equals(w2cVar.P, str)) {
                    p2c p2cVar = w2cVar.b0;
                    if (p2cVar != null) {
                        p2cVar.a();
                        w2cVar.b0 = null;
                        w2cVar.V = false;
                    }
                    w2cVar.P = str;
                    w2cVar.p();
                }
                w2cVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                w2cVar.O = !isEmpty;
                if (isEmpty) {
                    w2cVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (w2cVar.O) {
                    w2cVar.S = j;
                    w2cVar.R = j2 - ((long) (j * f));
                    w2cVar.T = f;
                    w2cVar.U = f2;
                    w2cVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, w2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        w2cVar.N0 = staticLayout;
                        w2cVar.O0 = staticLayout.getLineCount() > 0 ? w2cVar.N0.getLineWidth(0) : 0.0f;
                        w2cVar.P0 = w2cVar.N0.getLineCount() > 0 ? w2cVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        w2cVar.O0 = 0.0f;
                        w2cVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, w2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        w2cVar.R0 = staticLayout2;
                        w2cVar.S0 = staticLayout2.getLineCount() > 0 ? w2cVar.R0.getLineWidth(0) : 0.0f;
                        w2cVar.T0 = w2cVar.R0.getLineCount() > 0 ? w2cVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        w2cVar.S0 = 0.0f;
                        w2cVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    w2cVar.f0.f(w2cVar.O, true);
                }
                w2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (iibVar.y != null) {
                xpc xpcVar2 = new xpc();
                this.E = xpcVar2;
                xpcVar2.E = z2;
                xpcVar2.K = new yl4((Object) this, (byte) 29);
                xpcVar2.i0(Uri.fromFile(new File(iibVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (iibVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            zlb zlbVar = ((olb) this).D0;
            dlb dlbVar = zlbVar.w1;
            if (dlbVar != null) {
                iib iibVar2 = zlbVar.L1;
                if (iibVar2 != null && iibVar2.y != null) {
                    z3 = z2;
                }
                dlbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : bm.q.y;
        iib iibVar = this.d;
        int i = iibVar.A0;
        Paint paint = this.U;
        if (i == 0 || iibVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0((Object) this, measuredHeight, (byte) 4).a(pue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            iib iibVar2 = this.d;
            int i2 = iibVar2.A0;
            this.V = i2;
            int i3 = iibVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xoc xocVar = this.n;
            if (xocVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                sj4 sj4Var = xocVar.b;
                if (sj4Var == null) {
                    xocVar.n = i4;
                    xocVar.r = i5;
                } else {
                    sj4Var.f(i4, i5);
                }
            }
            uh8 uh8Var = this.s;
            if (uh8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                sj4 sj4Var2 = uh8Var.m0;
                if (sj4Var2 != null) {
                    sj4Var2.f(i6, i7);
                } else {
                    uh8Var.K0 = i6;
                    uh8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(iib iibVar, qy9 qy9Var, boolean z) {
        xpc xpcVar;
        if (iibVar == null || iibVar.o0 == null) {
            xpc xpcVar2 = this.y;
            if (xpcVar2 != null) {
                xpcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            w2c w2cVar = this.G;
            if (w2cVar != null) {
                w2cVar.setRoundNull(z);
            }
            this.x = null;
            bm.r(this.L);
            return;
        }
        xpc xpcVar3 = this.y;
        if (xpcVar3 != null) {
            xpcVar3.l0();
            this.y = null;
        }
        xpc xpcVar4 = new xpc();
        this.y = xpcVar4;
        xpcVar4.E = true;
        xpcVar4.K = new lv8(this, (byte) 0);
        this.y.i0(Uri.fromFile(iibVar.o0), "other");
        b();
        this.x = qy9Var;
        if (qy9Var != null && (xpcVar = this.y) != null) {
            xpcVar.z0(qy9Var.w0);
        }
        this.G.n(iibVar.o0.getAbsolutePath(), iibVar.q0, iibVar.r0, iibVar.s0, iibVar.t0, iibVar.u0, z);
        y(true);
    }

    public void set(iib iibVar) {
        n(iibVar, null, 0L);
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

    public void setVideoTimelineView(w2c w2cVar) {
        this.G = w2cVar;
        if (w2cVar != null) {
            w2cVar.setDelegate(new w64(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(iib iibVar, veb vebVar, long j) {
        ArrayList arrayList;
        hn0 hn0Var;
        byte b = 5;
        if (iibVar == null || iibVar.v()) {
            xpc xpcVar = this.e;
            if (xpcVar != null) {
                xpcVar.f0();
                this.e.l0();
                this.e = null;
            }
            v10 v10Var = this.I;
            if (v10Var == null || !v10Var.g) {
                xoc xocVar = this.n;
                if (xocVar != null) {
                    xocVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new kv8(this, b)).start();
                }
            } else {
                v10Var.a(null);
            }
            w2c w2cVar = this.G;
            if (w2cVar != null) {
                w2cVar.o(false, null, 1L, 0.0f);
            }
            bm.r(this.L);
            if (vebVar != null) {
                bm.f3(vebVar);
                return;
            }
            return;
        }
        xpc xpcVar2 = this.e;
        if (xpcVar2 != null) {
            xpcVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        xpc xpcVar3 = new xpc();
        this.e = xpcVar3;
        xpcVar3.E = true;
        xpcVar3.K = new lp3(this, iibVar, new Runnable[]{vebVar}, false, (byte) 26);
        xoc xocVar2 = this.n;
        if (xocVar2 != null) {
            xocVar2.clearAnimation();
            xoc xocVar3 = this.n;
            sj4 sj4Var = xocVar3.b;
            if (sj4Var != null) {
                sj4Var.postRunnable(new qj4(sj4Var, b3));
            }
            xocVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new xoc(this.e, getContext());
        this.H.e();
        xoc xocVar4 = this.n;
        cn0 cn0Var = iibVar.u ? null : this.H;
        xocVar4.s = cn0Var;
        sj4 sj4Var2 = xocVar4.b;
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
            this.n.setAlpha(vebVar != null ? 1.0f : 0.0f);
            addView(this.n, l3f.e(-2, -2, 51));
        } else {
            v10Var2.a(this.n);
        }
        ob7 ob7Var = new ob7(this, (byte) 19);
        hib hibVar = iibVar.d1;
        if (hibVar != null) {
            ob7Var.a(hibVar);
        } else if (!iibVar.K || Build.VERSION.SDK_INT < 24) {
            hib hibVar2 = new hib();
            iibVar.d1 = hibVar2;
            ob7Var.a(hibVar2);
        } else {
            Utilities.e.b(new eib(iibVar, ob7Var, b2));
        }
        File file = iibVar.Z0;
        if (file == null) {
            file = iibVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = iibVar.h ? (long) ((iibVar.Z * iibVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = iibVar.u && (arrayList = iibVar.v) != null && arrayList.size() == 1 && ((db7) iibVar.v.get(0)).D == 5;
        w2c w2cVar2 = this.G;
        File file2 = iibVar.Z0;
        if (file2 == null) {
            file2 = iibVar.L;
        }
        w2cVar2.o(z, file2.getAbsolutePath(), getDuration(), iibVar.P);
        this.G.setVideoLeft(iibVar.Z);
        this.G.setVideoRight(iibVar.a0);
        w2c w2cVar3 = this.G;
        if (w2cVar3 == null || j2 <= 0) {
            return;
        }
        w2cVar3.setProgress(j2);
    }

    public final void u(iib iibVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (iibVar == null) {
            this.T = null;
            return;
        }
        long j = iibVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, iibVar.a, j, iibVar.y0);
        iibVar.x0 = d;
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
                f = p4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        zlb zlbVar = ((olb) this).D0;
                        zlbVar.p1.a(true, false, zlbVar.j0);
                        zlbVar.p1.b(zlbVar.d1.getText());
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
            iib iibVar = this.d;
            if ((U < iibVar.E || U > iibVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            xpc xpcVar = this.e;
            if (xpcVar == null) {
                xpcVar = this.y;
            }
            S = xpcVar.S();
            c0 = xpcVar.c0();
        }
        iib iibVar2 = this.d;
        float f = iibVar2.F;
        float f2 = iibVar2.E;
        float f3 = iibVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = iibVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (iibVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? uv7.W4 : uv7.E1)) {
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
        xpc xpcVar = this.e;
        if (xpcVar != null) {
            xpcVar.t0(hashSet.isEmpty());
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
            qy9 qy9Var = this.x;
            if (qy9Var != null && !qy9Var.D0) {
                qy9Var.D0 = true;
                qy9Var.E0.f(true, true);
                qy9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            iib iibVar = this.d;
            if ((U < iibVar.s0 || U > iibVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        iib iibVar2 = this.d;
        float f = iibVar2.t0;
        float f2 = iibVar2.s0;
        float f3 = iibVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = iibVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        qy9 qy9Var2 = this.x;
        if (qy9Var2 != null && qy9Var2.D0 != z2) {
            qy9Var2.D0 = z2;
            qy9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? uv7.W4 : uv7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
