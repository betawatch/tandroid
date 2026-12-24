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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class cx8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public b63 B0;
    public ctc E;
    public un2 F;
    public m5c G;
    public final an0 H;
    public final v10 I;
    public long J;
    public long K;
    public final bx8 L;
    public final bx8 M;
    public final bx8 N;
    public gmb O;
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
    public hkb d;
    public float d0;
    public ctc e;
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
    public bsc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public jj8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public gmb w;
    public boolean w0;
    public k0a x;
    public boolean x0;
    public ctc y;
    public long y0;
    public Runnable z0;

    public cx8(Activity activity, an0 an0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new bx8(this, (byte) 1);
        this.L = new bx8(this, (byte) 2);
        this.M = new bx8(this, (byte) 3);
        this.N = new bx8(this, (byte) 4);
        this.Q = new gn(this, 0L, 350L, a73.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new gn(this, 0L, 320L, a73.g);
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
        this.H = an0Var;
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
            TLRPC.UserFull a2 = pk7.u1(i).a2(j);
            if (a2 != null) {
                wallPaper = a2.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = pk7.u1(i).N0(-j);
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
        e24 e24Var;
        int[] iArr;
        n0c i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(hh2.h(wallPaper))) {
                return aa2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                e24Var = hh2.e(i).g(w1c.d(wallPaper.settings.emoticon));
                if (e24Var == null) {
                    return f(i, e24Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (p0c.P0(string) == null || p0c.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string2) == null || !p0c.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                o0c o0cVar = p0c.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (o0cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    o0c P0 = !z ? p0c.P0(str2) : p0c.P0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = P0.d;
                    SparseIntArray S0 = str3 == null ? p0c.S0(null, str3, strArr) : p0c.S0(new File(P0.b), null, strArr);
                    iArr = p0c.Zl;
                    if (iArr != null) {
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            sparseIntArray.put(i3, iArr[i3]);
                        }
                    }
                    i2 = P0.i(false);
                    if (i2 == null) {
                        i2.d(S0, sparseIntArray);
                    } else {
                        for (int i4 = 0; i4 < S0.size(); i4++) {
                            sparseIntArray.put(S0.keyAt(i4), S0.valueAt(i4));
                        }
                    }
                    ko2 G = p0c.G(P0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) G.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) G.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = p0c.Zl;
                if (iArr != null) {
                }
                i2 = P0.i(false);
                if (i2 == null) {
                }
                ko2 G2 = p0c.G(P0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        e24Var = null;
        if (e24Var == null) {
        }
    }

    public static Drawable f(int i, final e24 e24Var, final boolean z) {
        if (e24Var.l()) {
            p0c.G(e24.d(z), e24Var.g(i, z ? 1 : 0), ((d24) e24Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = e24Var.g(i, z ? 1 : 0);
        int i2 = p0c.ye;
        int i3 = g.get(i2, p0c.v0(null, i2, false));
        int i4 = p0c.ze;
        int i5 = g.get(i4, p0c.v0(null, i4, false));
        int i6 = p0c.Ae;
        int i7 = g.get(i6, p0c.v0(null, i6, false));
        int i8 = p0c.Be;
        int i9 = g.get(i8, p0c.v0(null, i8, false));
        final cp7 cp7Var = new cp7();
        cp7Var.v(e24Var.j(z ? 1 : 0).settings.intensity, cp7Var.t);
        cp7Var.q(true, i3, i5, i7, i9);
        cp7Var.x(0);
        final int f = cp7Var.f();
        e24Var.n(z ? 1 : 0, new ResultCallback() { // from class: ax8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((i9d) pair.second).a;
                    e24 e24Var2 = e24.this;
                    if (longValue != e24Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = e24Var2.j(z ? 1 : 0).settings.intensity;
                    cp7 cp7Var2 = cp7Var;
                    cp7Var2.v(i10, bitmap);
                    cp7Var2.w(f);
                    cp7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return cp7Var;
    }

    private void setupCollage(hkb hkbVar) {
        m5c m5cVar = this.G;
        if (m5cVar != null) {
            m5cVar.setCollage(hkbVar != null ? hkbVar.T : null);
        }
    }

    private void setupImage(hkb hkbVar) {
        Utilities.g.b(new vk8(this, hkbVar, (byte) 15));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        ctc ctcVar = this.e;
        float f3 = 0.0f;
        if (ctcVar != null) {
            if (!this.P) {
                hkb hkbVar = this.d;
                if (hkbVar == null) {
                    f2 = 1.0f;
                } else if (!hkbVar.Y) {
                    f2 = hkbVar.P;
                }
                ctcVar.A0(f2);
            }
            f2 = 0.0f;
            ctcVar.A0(f2);
        }
        ctc ctcVar2 = this.y;
        if (ctcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                hkb hkbVar2 = this.d;
                f = hkbVar2 != null ? hkbVar2.u0 : 1.0f;
            }
            ctcVar2.A0(f);
        }
        ctc ctcVar3 = this.E;
        if (ctcVar3 != null) {
            if (!this.P) {
                hkb hkbVar3 = this.d;
                f3 = hkbVar3 != null ? hkbVar3.G : 1.0f;
            }
            ctcVar3.A0(f3);
        }
        un2 un2Var = this.F;
        if (un2Var != null) {
            un2Var.setMuted(this.P);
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
        hkb hkbVar = this.d;
        fArr[0] = hkbVar.k0;
        fArr[1] = hkbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        hkb hkbVar2 = this.d;
        fArr[0] = hkbVar2.k0 / 2.0f;
        fArr[1] = hkbVar2.l0;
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
            float f = ((drawable instanceof cp7) && ((cp7) drawable).t == null) ? 0.0f : this.Q.f(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                hkb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (f * 255.0f));
            hkb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        b63 b63Var = this.B0;
        if (b63Var != null) {
            b63Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float e = this.g0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    hkb hkbVar = this.d;
                    int i = hkbVar.k0;
                    int i2 = hkbVar.l0;
                    int i3 = hkbVar.Q;
                    ov6 ov6Var = hkbVar.m0;
                    if (((i3 + ov6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = ov6Var.e;
                    float f3 = ov6Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    ov6 ov6Var2 = this.d.m0;
                    canvas2.translate(ov6Var2.a * f4, ov6Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    hkb hkbVar2 = this.d;
                    canvas2.translate((-hkbVar2.k0) / 2.0f, (-hkbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                hkb hkbVar3 = this.d;
                int i4 = hkbVar3.k0;
                int i5 = hkbVar3.l0;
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
        xnb xnbVar = ((nnb) this).D0;
        onb onbVar = xnbVar.d1;
        boolean z = false;
        if (onbVar == null || !onbVar.O1) {
            hj8 hj8Var = xnbVar.D1;
            a58 a58Var = hj8Var.J;
            if (hj8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    hj8Var.E = false;
                    hj8Var.F = System.currentTimeMillis();
                    hj8Var.G = motionEvent.getX();
                    hj8Var.H = motionEvent.getY();
                    jj8 jj8Var = hj8Var.x;
                    if (jj8Var != null) {
                        hj8Var.I = jj8Var.getEnhanceValue();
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
                    if (!hj8Var.E && System.currentTimeMillis() - hj8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(hj8Var.H - y) < Math.abs(hj8Var.G - x) && Math.abs(hj8Var.G - x) > bm.e) {
                        hj8Var.E = true;
                        bm.r(a58Var);
                        hj8Var.r = true;
                        hj8Var.invalidate();
                    }
                    if (hj8Var.E) {
                        float f = x - hj8Var.G;
                        if (hj8Var.x == null) {
                            hj8Var.y.run();
                        }
                        jj8 jj8Var2 = hj8Var.x;
                        if (jj8Var2 == null) {
                            hj8Var.E = false;
                        } else {
                            float enhanceValue = jj8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (bm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(hj8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (hqa.o() == 2 ? 5 : 10)) {
                                    bm.b4(hj8Var);
                                    hj8Var.I = i;
                                }
                            } else {
                                try {
                                    hj8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                hj8Var.I = i;
                            }
                            hj8Var.x.setEnhanceValue(i);
                            jj8 jj8Var3 = hj8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((jj8Var3 == null ? 0.0f : jj8Var3.getEnhanceValue()) * 100.0f)), hj8Var.b, hj8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            hj8Var.f = staticLayout;
                            hj8Var.h = staticLayout.getLineCount() > 0 ? hj8Var.f.getLineWidth(0) : 0.0f;
                            hj8Var.n = hj8Var.f.getLineCount() > 0 ? hj8Var.f.getLineLeft(0) : 0.0f;
                            hj8Var.invalidate();
                        }
                    }
                    hj8Var.G = x;
                    hj8Var.H = y;
                } else if (action == 1 || action == 3) {
                    hj8Var.E = false;
                    hj8Var.F = -1L;
                    jj8 jj8Var4 = hj8Var.x;
                    if (jj8Var4 != null) {
                        hj8Var.I = jj8Var4.getEnhanceValue();
                    }
                    bm.h3(a58Var, 600L);
                }
            } else if (hj8Var.r) {
                hj8Var.r = false;
                hj8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hkb hkbVar;
        hkb hkbVar2;
        bsc bscVar = this.n;
        if (view == bscVar && (hkbVar2 = this.d) != null && hkbVar2.u) {
            return false;
        }
        if ((view != bscVar && view != this.r) || (hkbVar = this.d) == null || hkbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            hkb hkbVar3 = this.d;
            int i = hkbVar3.k0;
            int i2 = hkbVar3.l0;
            int i3 = hkbVar3.Q;
            ov6 ov6Var = hkbVar3.m0;
            if (((i3 + ov6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = ov6Var.e;
            float f2 = ov6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            hkb hkbVar4 = this.d;
            canvas.translate((-hkbVar4.k0) / 2.0f, (-hkbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(cqc cqcVar, View... viewArr) {
        bsc bscVar;
        int M = (int) (bm.M(26.0f) * bm.p);
        int M2 = (int) (bm.M(30.33f) * bm.p);
        int M3 = (int) (bm.M(4.0f) * bm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (bscVar = this.n) != null) {
                    r5[i] = bscVar.getBitmap();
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
        Utilities.e.b(new wv2(M, M2, M3, r5, cqcVar, (byte) 1));
    }

    public int getContentHeight() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 1;
        }
        return hkbVar.l0;
    }

    public int getContentWidth() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 1;
        }
        return hkbVar.k0;
    }

    public long getCurrentPosition() {
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        ctc ctcVar2 = this.y;
        if (ctcVar2 != null) {
            return ctcVar2.S();
        }
        ctc ctcVar3 = this.E;
        if (ctcVar3 != null) {
            return ctcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        hkb hkbVar = this.d;
        if (hkbVar != null) {
            double d = hkbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        ctc ctcVar = this.e;
        if (ctcVar == null || ctcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        hkb hkbVar = this.d;
        if (hkbVar == null) {
            return 0;
        }
        return hkbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public bsc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        hkb hkbVar;
        return (this.F == null || (hkbVar = this.d) == null || !hkbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(hkb hkbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (hkbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? bm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (hkbVar.K) {
                Bitmap bitmap = hkbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = hkbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(hkbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(hkbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && hkbVar.K && hkbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = hkbVar.Z0;
                        if (file == null) {
                            file = hkbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        cp1 cp1Var = new cp1((Object) this, (Object) hkbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = hkbVar.K;
                        bitmapArr[0] = hkb.q(cp1Var, measuredWidth, i, !z ? hkbVar.Q : 0, !z);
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
        bm.g3(new h67(this, bitmapArr, hkbVar, zArr, (byte) 24));
    }

    public final void l(hkb hkbVar) {
        this.d = hkbVar;
        if (hkbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (hkbVar.K) {
            setupImage(hkbVar);
            if (hkbVar.A0 == 0 && hkbVar.B0 == 0) {
                hkbVar.y(new zm8((nnb) this, (byte) 16));
            } else {
                r();
            }
        } else {
            setupImage(hkbVar);
            r();
        }
        a();
        u(hkbVar);
        q(hkbVar, false);
        s(hkbVar, null, false);
    }

    public final void m(long j) {
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            ctc ctcVar2 = this.y;
            if (ctcVar2 != null) {
                ctcVar2.p0(j, false);
            } else {
                ctc ctcVar3 = this.E;
                if (ctcVar3 != null) {
                    ctcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(hkb hkbVar, ijb ijbVar, long j) {
        this.d = hkbVar;
        byte b = 0;
        if (hkbVar == null) {
            t(null, ijbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (hkbVar.v()) {
            setupImage(null);
            t(null, ijbVar, j);
            setupCollage(hkbVar);
        } else if (hkbVar.K) {
            setupImage(hkbVar);
            setupCollage(null);
            t(hkbVar, ijbVar, j);
            if (hkbVar.A0 == 0 && hkbVar.B0 == 0) {
                hkbVar.y(new bx8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, ijbVar, 0L);
            setupImage(hkbVar);
            r();
        }
        a();
        u(hkbVar);
        q(hkbVar, false);
        s(hkbVar, null, false);
    }

    public final void o(TextureView textureView, jj8 jj8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = jj8Var;
        this.r = textureView;
        if (jj8Var != null) {
            int i = this.V;
            int i2 = this.W;
            oj4 oj4Var = jj8Var.m0;
            if (oj4Var != null) {
                oj4Var.f(i, i2);
            } else {
                jj8Var.K0 = i;
                jj8Var.L0 = i2;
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

    public final void p(fc7 fc7Var) {
        long duration;
        hkb hkbVar = this.d;
        if (hkbVar != null) {
            hkbVar.j = true;
            if (fc7Var != null) {
                int i = fc7Var.K1;
                if (fc7Var.k != null) {
                    TLRPC.Document I0 = fc7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(fc7Var.k.attachPath)) {
                        uf4.I(i);
                        File M = uf4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            uf4.I(i);
                            M = uf4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                hkb hkbVar2 = this.d;
                                hkbVar2.y = null;
                                hkbVar2.z = null;
                                hkbVar2.A = null;
                                hkbVar2.B = null;
                                hkbVar2.D = 0L;
                                hkbVar2.C = 0L;
                                hkbVar2.E = 0.0f;
                                hkbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = fc7Var.k.attachPath;
                    }
                    hkb hkbVar3 = this.d;
                    hkbVar3.A = null;
                    hkbVar3.B = null;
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
                    hkb hkbVar4 = this.d;
                    hkbVar4.D = 0L;
                    if (hkbVar4.K) {
                        hkbVar4.D = (long) (hkbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            hkb hkbVar5 = ((tn2) obj).n;
                            if (hkbVar5 != null && hkbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    hkb hkbVar6 = this.d;
                    duration = hkbVar6.K ? getDuration() : hkbVar6.C;
                    m5c m5cVar = this.G;
                    int maxCount = m5cVar == null ? 1 : m5cVar.getMaxCount();
                    hkb hkbVar7 = this.d;
                    hkbVar7.F = hkbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            hkbVar.y = null;
            hkbVar.z = null;
            hkbVar.A = null;
            hkbVar.B = null;
            hkbVar.D = 0L;
            hkbVar.C = 0L;
            hkbVar.E = 0.0f;
            hkbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(hkb hkbVar, boolean z) {
        boolean z2;
        ctc ctcVar = this.E;
        if (ctcVar != null) {
            ctcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (hkbVar != null) {
            m5c m5cVar = this.G;
            boolean z3 = false;
            if (m5cVar != null) {
                String str = hkbVar.y;
                String str2 = hkbVar.A;
                String str3 = hkbVar.B;
                long j = hkbVar.C;
                long j2 = hkbVar.D;
                float f = hkbVar.E;
                float f2 = hkbVar.F;
                float f3 = hkbVar.G;
                if (!TextUtils.equals(m5cVar.P, str)) {
                    e5c e5cVar = m5cVar.b0;
                    if (e5cVar != null) {
                        e5cVar.a();
                        m5cVar.b0 = null;
                        m5cVar.V = false;
                    }
                    m5cVar.P = str;
                    m5cVar.v();
                }
                m5cVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                m5cVar.O = !isEmpty;
                if (isEmpty) {
                    m5cVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (m5cVar.O) {
                    m5cVar.S = j;
                    m5cVar.R = j2 - ((long) (j * f));
                    m5cVar.T = f;
                    m5cVar.U = f2;
                    m5cVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, m5cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        m5cVar.N0 = staticLayout;
                        m5cVar.O0 = staticLayout.getLineCount() > 0 ? m5cVar.N0.getLineWidth(0) : 0.0f;
                        m5cVar.P0 = m5cVar.N0.getLineCount() > 0 ? m5cVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        m5cVar.O0 = 0.0f;
                        m5cVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, m5cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        m5cVar.R0 = staticLayout2;
                        m5cVar.S0 = staticLayout2.getLineCount() > 0 ? m5cVar.R0.getLineWidth(0) : 0.0f;
                        m5cVar.T0 = m5cVar.R0.getLineCount() > 0 ? m5cVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        m5cVar.S0 = 0.0f;
                        m5cVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    m5cVar.f0.g(m5cVar.O, true);
                }
                m5cVar.invalidate();
            } else {
                z2 = true;
            }
            if (hkbVar.y != null) {
                ctc ctcVar2 = new ctc();
                this.E = ctcVar2;
                ctcVar2.E = z2;
                ctcVar2.K = new hm8(this, (byte) 2);
                ctcVar2.i0(Uri.fromFile(new File(hkbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (hkbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            xnb xnbVar = ((nnb) this).D0;
            bnb bnbVar = xnbVar.w1;
            if (bnbVar != null) {
                hkb hkbVar2 = xnbVar.L1;
                if (hkbVar2 != null && hkbVar2.y != null) {
                    z3 = z2;
                }
                bnbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : bm.q.y;
        hkb hkbVar = this.d;
        int i = hkbVar.A0;
        Paint paint = this.U;
        if (i == 0 || hkbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new qr0((Object) this, measuredHeight, (byte) 3).a(sxe.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            hkb hkbVar2 = this.d;
            int i2 = hkbVar2.A0;
            this.V = i2;
            int i3 = hkbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            bsc bscVar = this.n;
            if (bscVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                oj4 oj4Var = bscVar.b;
                if (oj4Var == null) {
                    bscVar.n = i4;
                    bscVar.r = i5;
                } else {
                    oj4Var.f(i4, i5);
                }
            }
            jj8 jj8Var = this.s;
            if (jj8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                oj4 oj4Var2 = jj8Var.m0;
                if (oj4Var2 != null) {
                    oj4Var2.f(i6, i7);
                } else {
                    jj8Var.K0 = i6;
                    jj8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(hkb hkbVar, k0a k0aVar, boolean z) {
        ctc ctcVar;
        if (hkbVar == null || hkbVar.o0 == null) {
            ctc ctcVar2 = this.y;
            if (ctcVar2 != null) {
                ctcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            m5c m5cVar = this.G;
            if (m5cVar != null) {
                m5cVar.setRoundNull(z);
            }
            this.x = null;
            bm.r(this.L);
            return;
        }
        ctc ctcVar3 = this.y;
        if (ctcVar3 != null) {
            ctcVar3.l0();
            this.y = null;
        }
        ctc ctcVar4 = new ctc();
        this.y = ctcVar4;
        ctcVar4.E = true;
        ctcVar4.K = new en4((Object) this, (byte) 23);
        this.y.i0(Uri.fromFile(hkbVar.o0), "other");
        b();
        this.x = k0aVar;
        if (k0aVar != null && (ctcVar = this.y) != null) {
            ctcVar.z0(k0aVar.w0);
        }
        this.G.t(hkbVar.o0.getAbsolutePath(), hkbVar.q0, hkbVar.r0, hkbVar.s0, hkbVar.t0, hkbVar.u0, z);
        y(true);
    }

    public void set(hkb hkbVar) {
        n(hkbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(un2 un2Var) {
        this.F = un2Var;
    }

    public void setCropEditorDrawing(b63 b63Var) {
        if (this.B0 != b63Var) {
            this.B0 = b63Var;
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

    public void setVideoTimelineView(m5c m5cVar) {
        this.G = m5cVar;
        if (m5cVar != null) {
            m5cVar.setDelegate(new wh8((Object) this, (byte) 3));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(hkb hkbVar, ijb ijbVar, long j) {
        ArrayList arrayList;
        fn0 fn0Var;
        byte b = 5;
        if (hkbVar == null || hkbVar.v()) {
            ctc ctcVar = this.e;
            if (ctcVar != null) {
                ctcVar.f0();
                this.e.l0();
                this.e = null;
            }
            v10 v10Var = this.I;
            if (v10Var == null || !v10Var.g) {
                bsc bscVar = this.n;
                if (bscVar != null) {
                    bscVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new bx8(this, b)).start();
                }
            } else {
                v10Var.a(null);
            }
            m5c m5cVar = this.G;
            if (m5cVar != null) {
                m5cVar.u(false, null, 1L, 0.0f);
            }
            bm.r(this.L);
            if (ijbVar != null) {
                bm.g3(ijbVar);
                return;
            }
            return;
        }
        ctc ctcVar2 = this.e;
        if (ctcVar2 != null) {
            ctcVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        ctc ctcVar3 = new ctc();
        this.e = ctcVar3;
        ctcVar3.E = true;
        ctcVar3.K = new ue3((Object) this, (Object) hkbVar, (Object) new Runnable[]{ijbVar}, (byte) 27, (byte) 0);
        bsc bscVar2 = this.n;
        if (bscVar2 != null) {
            bscVar2.clearAnimation();
            bsc bscVar3 = this.n;
            oj4 oj4Var = bscVar3.b;
            if (oj4Var != null) {
                oj4Var.postRunnable(new mj4(oj4Var, b3));
            }
            bscVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new bsc(this.e, getContext());
        this.H.e();
        bsc bscVar4 = this.n;
        an0 an0Var = hkbVar.u ? null : this.H;
        bscVar4.s = an0Var;
        oj4 oj4Var2 = bscVar4.b;
        if (oj4Var2 != null && (fn0Var = oj4Var2.J) != null) {
            an0 an0Var2 = fn0Var.t;
            if (an0Var2 != null && an0Var2.m != null) {
                an0Var2.m = null;
            }
            fn0Var.t = an0Var;
            if (an0Var != null && an0Var.m != fn0Var) {
                an0Var.m = fn0Var;
                an0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        v10 v10Var2 = this.I;
        if (v10Var2 == null || !v10Var2.g) {
            this.n.setAlpha(ijbVar != null ? 1.0f : 0.0f);
            addView(this.n, o6f.e(-2, -2, 51));
        } else {
            v10Var2.a(this.n);
        }
        qc7 qc7Var = new qc7(this, (byte) 19);
        gkb gkbVar = hkbVar.d1;
        if (gkbVar != null) {
            qc7Var.a(gkbVar);
        } else if (!hkbVar.K || Build.VERSION.SDK_INT < 24) {
            gkb gkbVar2 = new gkb();
            hkbVar.d1 = gkbVar2;
            qc7Var.a(gkbVar2);
        } else {
            Utilities.e.b(new dkb(hkbVar, qc7Var, b2));
        }
        File file = hkbVar.Z0;
        if (file == null) {
            file = hkbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = hkbVar.h ? (long) ((hkbVar.Z * hkbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = hkbVar.u && (arrayList = hkbVar.v) != null && arrayList.size() == 1 && ((fc7) hkbVar.v.get(0)).D == 5;
        m5c m5cVar2 = this.G;
        File file2 = hkbVar.Z0;
        if (file2 == null) {
            file2 = hkbVar.L;
        }
        m5cVar2.u(z, file2.getAbsolutePath(), getDuration(), hkbVar.P);
        this.G.setVideoLeft(hkbVar.Z);
        this.G.setVideoRight(hkbVar.a0);
        m5c m5cVar3 = this.G;
        if (m5cVar3 == null || j2 <= 0) {
            return;
        }
        m5cVar3.setProgress(j2);
    }

    public final void u(hkb hkbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (hkbVar == null) {
            this.T = null;
            return;
        }
        long j = hkbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, hkbVar.a, j, hkbVar.y0);
        hkbVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        an0 an0Var = this.H;
        if (an0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                an0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                an0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                an0Var.f(createBitmap, true);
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
                f = t7f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                bm.b4(this);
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
                                bm.b4(this);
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
                        xnb xnbVar = ((nnb) this).D0;
                        xnbVar.p1.a(true, false, xnbVar.j0);
                        xnbVar.p1.b(xnbVar.d1.getText());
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
            hkb hkbVar = this.d;
            if ((U < hkbVar.E || U > hkbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            ctc ctcVar = this.e;
            if (ctcVar == null) {
                ctcVar = this.y;
            }
            S = ctcVar.S();
            c0 = ctcVar.c0();
        }
        hkb hkbVar2 = this.d;
        float f = hkbVar2.F;
        float f2 = hkbVar2.E;
        float f3 = hkbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = hkbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (hkbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? xw7.W4 : xw7.E1)) {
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
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.t0(hashSet.isEmpty());
        }
        un2 un2Var = this.F;
        if (un2Var != null) {
            un2Var.setPlaying(hashSet.isEmpty());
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
            k0a k0aVar = this.x;
            if (k0aVar != null && !k0aVar.D0) {
                k0aVar.D0 = true;
                k0aVar.E0.g(true, true);
                k0aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            hkb hkbVar = this.d;
            if ((U < hkbVar.s0 || U > hkbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        hkb hkbVar2 = this.d;
        float f = hkbVar2.t0;
        float f2 = hkbVar2.s0;
        float f3 = hkbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = hkbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        k0a k0aVar2 = this.x;
        if (k0aVar2 != null && k0aVar2.D0 != z2) {
            k0aVar2.D0 = z2;
            k0aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? xw7.W4 : xw7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
