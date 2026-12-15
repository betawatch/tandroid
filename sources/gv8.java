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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class gv8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public g63 B0;
    public mpc E;
    public wn2 F;
    public k2c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final ev8 L;
    public final ev8 M;
    public final ev8 N;
    public wjb O;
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
    public whb d;
    public float d0;
    public mpc e;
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
    public moc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public oh8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public wjb w;
    public boolean w0;
    public ky9 x;
    public boolean x0;
    public mpc y;
    public long y0;
    public Runnable z0;

    public gv8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new ev8(this, (byte) 1);
        this.L = new ev8(this, (byte) 2);
        this.M = new ev8(this, (byte) 3);
        this.N = new ev8(this, (byte) 4);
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
            TLRPC.UserFull Y1 = ij7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ij7.s1(i).N0(-j);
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
        c24 c24Var;
        int[] iArr;
        txb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                return ba2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                c24Var = hh2.e(i).g(czb.d(wallPaper.settings.emoticon));
                if (c24Var == null) {
                    return f(i, c24Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (vxb.O0(string) == null || vxb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (vxb.O0(string2) == null || !vxb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                uxb uxbVar = vxb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (uxbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    uxb O0 = !z ? vxb.O0(str2) : vxb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? vxb.R0(null, str3, strArr) : vxb.R0(new File(O0.b), null, strArr);
                    iArr = vxb.Zl;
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
                    mo2 F = vxb.F(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = vxb.Zl;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                mo2 F2 = vxb.F(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) F2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        c24Var = null;
        if (c24Var == null) {
        }
    }

    public static Drawable f(int i, final c24 c24Var, final boolean z) {
        if (c24Var.l()) {
            vxb.F(c24.d(z), c24Var.g(i, z ? 1 : 0), ((b24) c24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = c24Var.g(i, z ? 1 : 0);
        int i2 = vxb.ye;
        int i3 = g.get(i2, vxb.v0(null, i2, false));
        int i4 = vxb.ze;
        int i5 = g.get(i4, vxb.v0(null, i4, false));
        int i6 = vxb.Ae;
        int i7 = g.get(i6, vxb.v0(null, i6, false));
        int i8 = vxb.Be;
        int i9 = g.get(i8, vxb.v0(null, i8, false));
        final un7 un7Var = new un7();
        un7Var.v(c24Var.j(z ? 1 : 0).settings.intensity, un7Var.t);
        un7Var.q(true, i3, i5, i7, i9);
        un7Var.x(0);
        final int f = un7Var.f();
        c24Var.n(z ? 1 : 0, new ResultCallback() { // from class: dv8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((n5d) pair.second).a;
                    c24 c24Var2 = c24.this;
                    if (longValue != c24Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = c24Var2.j(z ? 1 : 0).settings.intensity;
                    un7 un7Var2 = un7Var;
                    un7Var2.v(i10, bitmap);
                    un7Var2.w(f);
                    un7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return un7Var;
    }

    private void setupCollage(whb whbVar) {
        k2c k2cVar = this.G;
        if (k2cVar != null) {
            k2cVar.setCollage(whbVar != null ? whbVar.T : null);
        }
    }

    private void setupImage(whb whbVar) {
        Utilities.g.b(new bl8(this, whbVar, (byte) 9));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        mpc mpcVar = this.e;
        float f3 = 0.0f;
        if (mpcVar != null) {
            if (!this.P) {
                whb whbVar = this.d;
                if (whbVar == null) {
                    f2 = 1.0f;
                } else if (!whbVar.Y) {
                    f2 = whbVar.P;
                }
                mpcVar.A0(f2);
            }
            f2 = 0.0f;
            mpcVar.A0(f2);
        }
        mpc mpcVar2 = this.y;
        if (mpcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                whb whbVar2 = this.d;
                f = whbVar2 != null ? whbVar2.u0 : 1.0f;
            }
            mpcVar2.A0(f);
        }
        mpc mpcVar3 = this.E;
        if (mpcVar3 != null) {
            if (!this.P) {
                whb whbVar3 = this.d;
                f3 = whbVar3 != null ? whbVar3.G : 1.0f;
            }
            mpcVar3.A0(f3);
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
        whb whbVar = this.d;
        fArr[0] = whbVar.k0;
        fArr[1] = whbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        whb whbVar2 = this.d;
        fArr[0] = whbVar2.k0 / 2.0f;
        fArr[1] = whbVar2.l0;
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
            float e = ((drawable instanceof un7) && ((un7) drawable).t == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                whb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            whb.j(canvas, this.T, getWidth(), getHeight());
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
                    whb whbVar = this.d;
                    int i = whbVar.k0;
                    int i2 = whbVar.l0;
                    int i3 = whbVar.Q;
                    iu6 iu6Var = whbVar.m0;
                    if (((i3 + iu6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = iu6Var.e;
                    float f2 = iu6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    iu6 iu6Var2 = this.d.m0;
                    canvas2.translate(iu6Var2.a * f3, iu6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    whb whbVar2 = this.d;
                    canvas2.translate((-whbVar2.k0) / 2.0f, (-whbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                whb whbVar3 = this.d;
                int i4 = whbVar3.k0;
                int i5 = whbVar3.l0;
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
        nlb nlbVar = ((clb) this).D0;
        dlb dlbVar = nlbVar.d1;
        boolean z = false;
        if (dlbVar == null || !dlbVar.O1) {
            mh8 mh8Var = nlbVar.D1;
            e38 e38Var = mh8Var.J;
            if (mh8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    mh8Var.E = false;
                    mh8Var.F = System.currentTimeMillis();
                    mh8Var.G = motionEvent.getX();
                    mh8Var.H = motionEvent.getY();
                    oh8 oh8Var = mh8Var.x;
                    if (oh8Var != null) {
                        mh8Var.I = oh8Var.getEnhanceValue();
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
                    if (!mh8Var.E && System.currentTimeMillis() - mh8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(mh8Var.H - y) < Math.abs(mh8Var.G - x) && Math.abs(mh8Var.G - x) > bm.e) {
                        mh8Var.E = true;
                        bm.r(e38Var);
                        mh8Var.r = true;
                        mh8Var.invalidate();
                    }
                    if (mh8Var.E) {
                        float f = x - mh8Var.G;
                        if (mh8Var.x == null) {
                            mh8Var.y.run();
                        }
                        oh8 oh8Var2 = mh8Var.x;
                        if (oh8Var2 == null) {
                            mh8Var.E = false;
                        } else {
                            float enhanceValue = oh8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (bm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(mh8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (doa.o() == 2 ? 5 : 10)) {
                                    bm.Z3(mh8Var);
                                    mh8Var.I = i;
                                }
                            } else {
                                try {
                                    mh8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                mh8Var.I = i;
                            }
                            mh8Var.x.setEnhanceValue(i);
                            oh8 oh8Var3 = mh8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((oh8Var3 == null ? 0.0f : oh8Var3.getEnhanceValue()) * 100.0f)), mh8Var.b, mh8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            mh8Var.f = staticLayout;
                            mh8Var.h = staticLayout.getLineCount() > 0 ? mh8Var.f.getLineWidth(0) : 0.0f;
                            mh8Var.n = mh8Var.f.getLineCount() > 0 ? mh8Var.f.getLineLeft(0) : 0.0f;
                            mh8Var.invalidate();
                        }
                    }
                    mh8Var.G = x;
                    mh8Var.H = y;
                } else if (action == 1 || action == 3) {
                    mh8Var.E = false;
                    mh8Var.F = -1L;
                    oh8 oh8Var4 = mh8Var.x;
                    if (oh8Var4 != null) {
                        mh8Var.I = oh8Var4.getEnhanceValue();
                    }
                    bm.g3(e38Var, 600L);
                }
            } else if (mh8Var.r) {
                mh8Var.r = false;
                mh8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        whb whbVar;
        whb whbVar2;
        moc mocVar = this.n;
        if (view == mocVar && (whbVar2 = this.d) != null && whbVar2.u) {
            return false;
        }
        if ((view != mocVar && view != this.r) || (whbVar = this.d) == null || whbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            whb whbVar3 = this.d;
            int i = whbVar3.k0;
            int i2 = whbVar3.l0;
            int i3 = whbVar3.Q;
            iu6 iu6Var = whbVar3.m0;
            if (((i3 + iu6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = iu6Var.e;
            float f2 = iu6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            whb whbVar4 = this.d;
            canvas.translate((-whbVar4.k0) / 2.0f, (-whbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(qmc qmcVar, View... viewArr) {
        moc mocVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (mocVar = this.n) != null) {
                    r5[i] = mocVar.getBitmap();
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
        Utilities.e.b(new yv2(M, M2, M3, r5, qmcVar, (byte) 1));
    }

    public int getContentHeight() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 1;
        }
        return whbVar.l0;
    }

    public int getContentWidth() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 1;
        }
        return whbVar.k0;
    }

    public long getCurrentPosition() {
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        mpc mpcVar2 = this.y;
        if (mpcVar2 != null) {
            return mpcVar2.S();
        }
        mpc mpcVar3 = this.E;
        if (mpcVar3 != null) {
            return mpcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        whb whbVar = this.d;
        if (whbVar != null) {
            double d = whbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        mpc mpcVar = this.e;
        if (mpcVar == null || mpcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        whb whbVar = this.d;
        if (whbVar == null) {
            return 0;
        }
        return whbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public moc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        whb whbVar;
        return (this.F == null || (whbVar = this.d) == null || !whbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(whb whbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (whbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? bm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (whbVar.K) {
                Bitmap bitmap = whbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = whbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(whbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(whbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && whbVar.K && whbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = whbVar.Z0;
                        if (file == null) {
                            file = whbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        fp1 fp1Var = new fp1((Object) this, (Object) whbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = whbVar.K;
                        bitmapArr[0] = whb.q(fp1Var, measuredWidth, i, !z ? whbVar.Q : 0, !z);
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
        bm.f3(new u37(this, bitmapArr, whbVar, zArr, (byte) 26));
    }

    public final void l(whb whbVar) {
        this.d = whbVar;
        if (whbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (whbVar.K) {
            setupImage(whbVar);
            if (whbVar.A0 == 0 && whbVar.B0 == 0) {
                whbVar.y(new dl8((clb) this, (byte) 17));
            } else {
                r();
            }
        } else {
            setupImage(whbVar);
            r();
        }
        a();
        u(whbVar);
        q(whbVar, false);
        s(whbVar, null, false);
    }

    public final void m(long j) {
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            mpcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            mpc mpcVar2 = this.y;
            if (mpcVar2 != null) {
                mpcVar2.p0(j, false);
            } else {
                mpc mpcVar3 = this.E;
                if (mpcVar3 != null) {
                    mpcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(whb whbVar, efb efbVar, long j) {
        this.d = whbVar;
        byte b = 0;
        if (whbVar == null) {
            t(null, efbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (whbVar.v()) {
            setupImage(null);
            t(null, efbVar, j);
            setupCollage(whbVar);
        } else if (whbVar.K) {
            setupImage(whbVar);
            setupCollage(null);
            t(whbVar, efbVar, j);
            if (whbVar.A0 == 0 && whbVar.B0 == 0) {
                whbVar.y(new ev8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, efbVar, 0L);
            setupImage(whbVar);
            r();
        }
        a();
        u(whbVar);
        q(whbVar, false);
        s(whbVar, null, false);
    }

    public final void o(TextureView textureView, oh8 oh8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = oh8Var;
        this.r = textureView;
        if (oh8Var != null) {
            int i = this.V;
            int i2 = this.W;
            pj4 pj4Var = oh8Var.m0;
            if (pj4Var != null) {
                pj4Var.f(i, i2);
            } else {
                oh8Var.K0 = i;
                oh8Var.L0 = i2;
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

    public final void p(xa7 xa7Var) {
        long duration;
        whb whbVar = this.d;
        if (whbVar != null) {
            whbVar.j = true;
            if (xa7Var != null) {
                int i = xa7Var.K1;
                if (xa7Var.k != null) {
                    TLRPC.Document F0 = xa7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(xa7Var.k.attachPath)) {
                        uf4.H(i);
                        File L = uf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            uf4.H(i);
                            L = uf4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                whb whbVar2 = this.d;
                                whbVar2.y = null;
                                whbVar2.z = null;
                                whbVar2.A = null;
                                whbVar2.B = null;
                                whbVar2.D = 0L;
                                whbVar2.C = 0L;
                                whbVar2.E = 0.0f;
                                whbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = xa7Var.k.attachPath;
                    }
                    whb whbVar3 = this.d;
                    whbVar3.A = null;
                    whbVar3.B = null;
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
                    whb whbVar4 = this.d;
                    whbVar4.D = 0L;
                    if (whbVar4.K) {
                        whbVar4.D = (long) (whbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            whb whbVar5 = ((vn2) obj).n;
                            if (whbVar5 != null && whbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    whb whbVar6 = this.d;
                    duration = whbVar6.K ? getDuration() : whbVar6.C;
                    k2c k2cVar = this.G;
                    int maxCount = k2cVar == null ? 1 : k2cVar.getMaxCount();
                    whb whbVar7 = this.d;
                    whbVar7.F = whbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            whbVar.y = null;
            whbVar.z = null;
            whbVar.A = null;
            whbVar.B = null;
            whbVar.D = 0L;
            whbVar.C = 0L;
            whbVar.E = 0.0f;
            whbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(whb whbVar, boolean z) {
        boolean z2;
        mpc mpcVar = this.E;
        if (mpcVar != null) {
            mpcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (whbVar != null) {
            k2c k2cVar = this.G;
            boolean z3 = false;
            if (k2cVar != null) {
                String str = whbVar.y;
                String str2 = whbVar.A;
                String str3 = whbVar.B;
                long j = whbVar.C;
                long j2 = whbVar.D;
                float f = whbVar.E;
                float f2 = whbVar.F;
                float f3 = whbVar.G;
                if (!TextUtils.equals(k2cVar.P, str)) {
                    d2c d2cVar = k2cVar.b0;
                    if (d2cVar != null) {
                        d2cVar.a();
                        k2cVar.b0 = null;
                        k2cVar.V = false;
                    }
                    k2cVar.P = str;
                    k2cVar.p();
                }
                k2cVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                k2cVar.O = !isEmpty;
                if (isEmpty) {
                    k2cVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (k2cVar.O) {
                    k2cVar.S = j;
                    k2cVar.R = j2 - ((long) (j * f));
                    k2cVar.T = f;
                    k2cVar.U = f2;
                    k2cVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, k2cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        k2cVar.N0 = staticLayout;
                        k2cVar.O0 = staticLayout.getLineCount() > 0 ? k2cVar.N0.getLineWidth(0) : 0.0f;
                        k2cVar.P0 = k2cVar.N0.getLineCount() > 0 ? k2cVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        k2cVar.O0 = 0.0f;
                        k2cVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, k2cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        k2cVar.R0 = staticLayout2;
                        k2cVar.S0 = staticLayout2.getLineCount() > 0 ? k2cVar.R0.getLineWidth(0) : 0.0f;
                        k2cVar.T0 = k2cVar.R0.getLineCount() > 0 ? k2cVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        k2cVar.S0 = 0.0f;
                        k2cVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    k2cVar.f0.f(k2cVar.O, true);
                }
                k2cVar.invalidate();
            } else {
                z2 = true;
            }
            if (whbVar.y != null) {
                mpc mpcVar2 = new mpc();
                this.E = mpcVar2;
                mpcVar2.E = z2;
                mpcVar2.K = new vl4((Object) this, (byte) 29);
                mpcVar2.i0(Uri.fromFile(new File(whbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (whbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            nlb nlbVar = ((clb) this).D0;
            rkb rkbVar = nlbVar.w1;
            if (rkbVar != null) {
                whb whbVar2 = nlbVar.L1;
                if (whbVar2 != null && whbVar2.y != null) {
                    z3 = z2;
                }
                rkbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : bm.q.y;
        whb whbVar = this.d;
        int i = whbVar.A0;
        Paint paint = this.U;
        if (i == 0 || whbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0((Object) this, measuredHeight, (byte) 4).a(bue.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            whb whbVar2 = this.d;
            int i2 = whbVar2.A0;
            this.V = i2;
            int i3 = whbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            moc mocVar = this.n;
            if (mocVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                pj4 pj4Var = mocVar.b;
                if (pj4Var == null) {
                    mocVar.n = i4;
                    mocVar.r = i5;
                } else {
                    pj4Var.f(i4, i5);
                }
            }
            oh8 oh8Var = this.s;
            if (oh8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                pj4 pj4Var2 = oh8Var.m0;
                if (pj4Var2 != null) {
                    pj4Var2.f(i6, i7);
                } else {
                    oh8Var.K0 = i6;
                    oh8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(whb whbVar, ky9 ky9Var, boolean z) {
        mpc mpcVar;
        if (whbVar == null || whbVar.o0 == null) {
            mpc mpcVar2 = this.y;
            if (mpcVar2 != null) {
                mpcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            k2c k2cVar = this.G;
            if (k2cVar != null) {
                k2cVar.setRoundNull(z);
            }
            this.x = null;
            bm.r(this.L);
            return;
        }
        mpc mpcVar3 = this.y;
        if (mpcVar3 != null) {
            mpcVar3.l0();
            this.y = null;
        }
        mpc mpcVar4 = new mpc();
        this.y = mpcVar4;
        mpcVar4.E = true;
        mpcVar4.K = new fv8(this, (byte) 0);
        this.y.i0(Uri.fromFile(whbVar.o0), "other");
        b();
        this.x = ky9Var;
        if (ky9Var != null && (mpcVar = this.y) != null) {
            mpcVar.z0(ky9Var.w0);
        }
        this.G.n(whbVar.o0.getAbsolutePath(), whbVar.q0, whbVar.r0, whbVar.s0, whbVar.t0, whbVar.u0, z);
        y(true);
    }

    public void set(whb whbVar) {
        n(whbVar, null, 0L);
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

    public void setVideoTimelineView(k2c k2cVar) {
        this.G = k2cVar;
        if (k2cVar != null) {
            k2cVar.setDelegate(new t64(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(whb whbVar, efb efbVar, long j) {
        ArrayList arrayList;
        hn0 hn0Var;
        byte b = 5;
        if (whbVar == null || whbVar.v()) {
            mpc mpcVar = this.e;
            if (mpcVar != null) {
                mpcVar.f0();
                this.e.l0();
                this.e = null;
            }
            v10 v10Var = this.I;
            if (v10Var == null || !v10Var.g) {
                moc mocVar = this.n;
                if (mocVar != null) {
                    mocVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new ev8(this, b)).start();
                }
            } else {
                v10Var.a(null);
            }
            k2c k2cVar = this.G;
            if (k2cVar != null) {
                k2cVar.o(false, null, 1L, 0.0f);
            }
            bm.r(this.L);
            if (efbVar != null) {
                bm.f3(efbVar);
                return;
            }
            return;
        }
        mpc mpcVar2 = this.e;
        if (mpcVar2 != null) {
            mpcVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        mpc mpcVar3 = new mpc();
        this.e = mpcVar3;
        mpcVar3.E = true;
        mpcVar3.K = new jp3(this, whbVar, new Runnable[]{efbVar}, false, (byte) 26);
        moc mocVar2 = this.n;
        if (mocVar2 != null) {
            mocVar2.clearAnimation();
            moc mocVar3 = this.n;
            pj4 pj4Var = mocVar3.b;
            if (pj4Var != null) {
                pj4Var.postRunnable(new nj4(pj4Var, b3));
            }
            mocVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new moc(this.e, getContext());
        this.H.e();
        moc mocVar4 = this.n;
        cn0 cn0Var = whbVar.u ? null : this.H;
        mocVar4.s = cn0Var;
        pj4 pj4Var2 = mocVar4.b;
        if (pj4Var2 != null && (hn0Var = pj4Var2.J) != null) {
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
            this.n.setAlpha(efbVar != null ? 1.0f : 0.0f);
            addView(this.n, x2f.e(-2, -2, 51));
        } else {
            v10Var2.a(this.n);
        }
        lc7 lc7Var = new lc7(this, (byte) 18);
        vhb vhbVar = whbVar.d1;
        if (vhbVar != null) {
            lc7Var.a(vhbVar);
        } else if (!whbVar.K || Build.VERSION.SDK_INT < 24) {
            vhb vhbVar2 = new vhb();
            whbVar.d1 = vhbVar2;
            lc7Var.a(vhbVar2);
        } else {
            Utilities.e.b(new shb(whbVar, lc7Var, b2));
        }
        File file = whbVar.Z0;
        if (file == null) {
            file = whbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = whbVar.h ? (long) ((whbVar.Z * whbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = whbVar.u && (arrayList = whbVar.v) != null && arrayList.size() == 1 && ((xa7) whbVar.v.get(0)).D == 5;
        k2c k2cVar2 = this.G;
        File file2 = whbVar.Z0;
        if (file2 == null) {
            file2 = whbVar.L;
        }
        k2cVar2.o(z, file2.getAbsolutePath(), getDuration(), whbVar.P);
        this.G.setVideoLeft(whbVar.Z);
        this.G.setVideoRight(whbVar.a0);
        k2c k2cVar3 = this.G;
        if (k2cVar3 == null || j2 <= 0) {
            return;
        }
        k2cVar3.setProgress(j2);
    }

    public final void u(whb whbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (whbVar == null) {
            this.T = null;
            return;
        }
        long j = whbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, whbVar.a, j, whbVar.y0);
        whbVar.x0 = d;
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
                f = b4f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        nlb nlbVar = ((clb) this).D0;
                        nlbVar.p1.a(true, false, nlbVar.j0);
                        nlbVar.p1.b(nlbVar.d1.getText());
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
            whb whbVar = this.d;
            if ((U < whbVar.E || U > whbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            mpc mpcVar = this.e;
            if (mpcVar == null) {
                mpcVar = this.y;
            }
            S = mpcVar.S();
            c0 = mpcVar.c0();
        }
        whb whbVar2 = this.d;
        float f = whbVar2.F;
        float f2 = whbVar2.E;
        float f3 = whbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = whbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (whbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? ov7.W4 : ov7.E1)) {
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
        mpc mpcVar = this.e;
        if (mpcVar != null) {
            mpcVar.t0(hashSet.isEmpty());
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
            ky9 ky9Var = this.x;
            if (ky9Var != null && !ky9Var.D0) {
                ky9Var.D0 = true;
                ky9Var.E0.f(true, true);
                ky9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            whb whbVar = this.d;
            if ((U < whbVar.s0 || U > whbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        whb whbVar2 = this.d;
        float f = whbVar2.t0;
        float f2 = whbVar2.s0;
        float f3 = whbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = whbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        ky9 ky9Var2 = this.x;
        if (ky9Var2 != null && ky9Var2.D0 != z2) {
            ky9Var2.D0 = z2;
            ky9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? ov7.W4 : ov7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
