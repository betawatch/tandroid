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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class ur8 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public u33 E0;
    public bof H;
    public rl2 I;
    public oze J;
    public final nn0 K;
    public final k20 L;
    public long M;
    public long N;
    public final tr8 O;
    public final tr8 P;
    public final tr8 Q;
    public xcb R;
    public boolean S;
    public final un T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public bbb d;
    public final Matrix d0;
    public bof e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final un j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xlf n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public ge8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public xcb w;
    public final Matrix w0;
    public wt9 x;
    public final Matrix x0;
    public bof y;
    public float y0;
    public boolean z0;

    public ur8(Activity activity, nn0 nn0Var, k20 k20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new tr8(this, (byte) 1);
        this.O = new tr8(this, (byte) 2);
        this.P = new tr8(this, (byte) 3);
        this.Q = new tr8(this, (byte) 4);
        this.T = new un(this, 0L, 350L, t43.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new un(this, 0L, 320L, t43.g);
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
        this.K = nn0Var;
        this.L = k20Var;
        paint.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        ibd ibdVar = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            t8d c2 = gg7.w1(i).c2(j);
            if (c2 != null) {
                ibdVar = c2.wallpaper;
            }
        } else {
            lqb P0 = gg7.w1(i).P0(-j);
            if (P0 != null) {
                ibdVar = P0.wallpaper;
            }
        }
        return e(drawable, i, ibdVar, z);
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
    public static Drawable e(Drawable drawable, int i, ibd ibdVar, boolean z) {
        e14 e14Var;
        int[] iArr;
        yue i2;
        if (ibdVar != null) {
            if (TextUtils.isEmpty(gf2.h(ibdVar))) {
                return p82.d(drawable, ibdVar, z);
            }
            if (ibdVar.settings != null) {
                e14Var = gf2.e(i).g(gwe.d(ibdVar.settings.emoticon));
                if (e14Var == null) {
                    return f(i, e14Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ave.Q0(string) == null || ave.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                zue zueVar = ave.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    zue Q0 = !z ? ave.Q0(str2) : ave.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? ave.T0(null, str3, strArr) : ave.T0(new File(Q0.b), null, strArr);
                    iArr = ave.Zl;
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
                    hm2 G = ave.G(Q0, sparseIntArray, strArr[0], 0, true);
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
                iArr = ave.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                hm2 G2 = ave.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        e14Var = null;
        if (e14Var == null) {
        }
    }

    public static Drawable f(int i, final e14 e14Var, final boolean z) {
        if (e14Var.m()) {
            ave.G(e14.d(z), e14Var.g(i, z ? 1 : 0), ((d14) e14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = e14Var.g(i, z ? 1 : 0);
        int i2 = ave.ye;
        int i3 = g.get(i2, ave.v0(null, i2, false));
        int i4 = ave.ze;
        int i5 = g.get(i4, ave.v0(null, i4, false));
        int i6 = ave.Ae;
        int i7 = g.get(i6, ave.v0(null, i6, false));
        int i8 = ave.Be;
        int i9 = g.get(i8, ave.v0(null, i8, false));
        final vk7 vk7Var = new vk7();
        vk7Var.v(e14Var.k(z ? 1 : 0).settings.intensity, vk7Var.t);
        vk7Var.q(true, i3, i5, i7, i9);
        vk7Var.x(0);
        final int f = vk7Var.f();
        e14Var.o(z ? 1 : 0, new ResultCallback() { // from class: sr8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((e4g) pair.second).a;
                    e14 e14Var2 = e14.this;
                    if (longValue != e14Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = e14Var2.k(z ? 1 : 0).settings.intensity;
                    vk7 vk7Var2 = vk7Var;
                    vk7Var2.v(i10, bitmap);
                    vk7Var2.w(f);
                    vk7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(jxb jxbVar) {
            }
        });
        return vk7Var;
    }

    private void setupCollage(bbb bbbVar) {
        oze ozeVar = this.J;
        if (ozeVar != null) {
            ozeVar.setCollage(bbbVar != null ? bbbVar.T : null);
        }
    }

    private void setupImage(bbb bbbVar) {
        Utilities.g.b(new y78(this, bbbVar, (byte) 28));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bof bofVar = this.e;
        float f3 = 0.0f;
        if (bofVar != null) {
            if (!this.S) {
                bbb bbbVar = this.d;
                if (bbbVar == null) {
                    f2 = 1.0f;
                } else if (!bbbVar.Y) {
                    f2 = bbbVar.P;
                }
                bofVar.B0(f2);
            }
            f2 = 0.0f;
            bofVar.B0(f2);
        }
        bof bofVar2 = this.y;
        if (bofVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                bbb bbbVar2 = this.d;
                f = bbbVar2 != null ? bbbVar2.u0 : 1.0f;
            }
            bofVar2.B0(f);
        }
        bof bofVar3 = this.H;
        if (bofVar3 != null) {
            if (!this.S) {
                bbb bbbVar3 = this.d;
                f3 = bbbVar3 != null ? bbbVar3.G : 1.0f;
            }
            bofVar3.B0(f3);
        }
        rl2 rl2Var = this.I;
        if (rl2Var != null) {
            rl2Var.setMuted(this.S);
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
        bbb bbbVar = this.d;
        fArr[0] = bbbVar.k0;
        fArr[1] = bbbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        bbb bbbVar2 = this.d;
        fArr[0] = bbbVar2.k0 / 2.0f;
        fArr[1] = bbbVar2.l0;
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
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            float f = ((drawable instanceof vk7) && ((vk7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                bbb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            bbb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        u33 u33Var = this.E0;
        if (u33Var != null) {
            u33Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    bbb bbbVar = this.d;
                    int i = bbbVar.k0;
                    int i2 = bbbVar.l0;
                    int i3 = bbbVar.Q;
                    wr6 wr6Var = bbbVar.m0;
                    if (((i3 + wr6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = wr6Var.e;
                    float f3 = wr6Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    wr6 wr6Var2 = this.d.m0;
                    canvas2.translate(wr6Var2.a * f4, wr6Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    bbb bbbVar2 = this.d;
                    canvas2.translate((-bbbVar2.k0) / 2.0f, (-bbbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                bbb bbbVar3 = this.d;
                int i4 = bbbVar3.k0;
                int i5 = bbbVar3.l0;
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
        neb nebVar = ((deb) this).G0;
        eeb eebVar = nebVar.g1;
        boolean z = false;
        if (eebVar == null || !eebVar.R1) {
            ee8 ee8Var = nebVar.G1;
            sr7 sr7Var = ee8Var.M;
            if (ee8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    ee8Var.H = false;
                    ee8Var.I = System.currentTimeMillis();
                    ee8Var.J = motionEvent.getX();
                    ee8Var.K = motionEvent.getY();
                    ge8 ge8Var = ee8Var.x;
                    if (ge8Var != null) {
                        ee8Var.L = ge8Var.getEnhanceValue();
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
                    if (!ee8Var.H && System.currentTimeMillis() - ee8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(ee8Var.K - y) < Math.abs(ee8Var.J - x) && Math.abs(ee8Var.J - x) > pm.e) {
                        ee8Var.H = true;
                        pm.r(sr7Var);
                        ee8Var.r = true;
                        ee8Var.invalidate();
                    }
                    if (ee8Var.H) {
                        float f = x - ee8Var.J;
                        if (ee8Var.x == null) {
                            ee8Var.y.run();
                        }
                        ge8 ge8Var2 = ee8Var.x;
                        if (ge8Var2 == null) {
                            ee8Var.H = false;
                        } else {
                            float enhanceValue = ge8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (pm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(ee8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (oia.o() == 2 ? 5 : 10)) {
                                    pm.c4(ee8Var);
                                    ee8Var.L = i;
                                }
                            } else {
                                try {
                                    ee8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                ee8Var.L = i;
                            }
                            ee8Var.x.setEnhanceValue(i);
                            ge8 ge8Var3 = ee8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ge8Var3 == null ? 0.0f : ge8Var3.getEnhanceValue()) * 100.0f)), ee8Var.b, ee8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            ee8Var.f = staticLayout;
                            ee8Var.h = staticLayout.getLineCount() > 0 ? ee8Var.f.getLineWidth(0) : 0.0f;
                            ee8Var.n = ee8Var.f.getLineCount() > 0 ? ee8Var.f.getLineLeft(0) : 0.0f;
                            ee8Var.invalidate();
                        }
                    }
                    ee8Var.J = x;
                    ee8Var.K = y;
                } else if (action == 1 || action == 3) {
                    ee8Var.H = false;
                    ee8Var.I = -1L;
                    ge8 ge8Var4 = ee8Var.x;
                    if (ge8Var4 != null) {
                        ee8Var.L = ge8Var4.getEnhanceValue();
                    }
                    pm.i3(sr7Var, 600L);
                }
            } else if (ee8Var.r) {
                ee8Var.r = false;
                ee8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bbb bbbVar;
        bbb bbbVar2;
        xlf xlfVar = this.n;
        if (view == xlfVar && (bbbVar2 = this.d) != null && bbbVar2.u) {
            return false;
        }
        if ((view != xlfVar && view != this.r) || (bbbVar = this.d) == null || bbbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            bbb bbbVar3 = this.d;
            int i = bbbVar3.k0;
            int i2 = bbbVar3.l0;
            int i3 = bbbVar3.Q;
            wr6 wr6Var = bbbVar3.m0;
            if (((i3 + wr6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = wr6Var.e;
            float f2 = wr6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            bbb bbbVar4 = this.d;
            canvas.translate((-bbbVar4.k0) / 2.0f, (-bbbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(yjf yjfVar, View... viewArr) {
        xlf xlfVar;
        int M = (int) (pm.M(26.0f) * pm.p);
        int M2 = (int) (pm.M(30.33f) * pm.p);
        int M3 = (int) (pm.M(4.0f) * pm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xlfVar = this.n) != null) {
                    r5[i] = xlfVar.getBitmap();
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
        Utilities.e.b(new st2(M, M2, M3, r5, yjfVar, (byte) 1));
    }

    public int getContentHeight() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 1;
        }
        return bbbVar.l0;
    }

    public int getContentWidth() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 1;
        }
        return bbbVar.k0;
    }

    public long getCurrentPosition() {
        bof bofVar = this.e;
        if (bofVar != null) {
            return bofVar.S();
        }
        bof bofVar2 = this.y;
        if (bofVar2 != null) {
            return bofVar2.S();
        }
        bof bofVar3 = this.H;
        if (bofVar3 != null) {
            return bofVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        bbb bbbVar = this.d;
        if (bbbVar != null) {
            double d = bbbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bof bofVar = this.e;
        if (bofVar == null || bofVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        bbb bbbVar = this.d;
        if (bbbVar == null) {
            return 0;
        }
        return bbbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public xlf getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        bbb bbbVar;
        return (this.I == null || (bbbVar = this.d) == null || !bbbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(bbb bbbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (bbbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? pm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (bbbVar.K) {
                Bitmap bitmap = bbbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = bbbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(bbbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(bbbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && bbbVar.K && bbbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = bbbVar.Z0;
                        if (file == null) {
                            file = bbbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        bo1 bo1Var = new bo1((Object) this, (Object) bbbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = bbbVar.K;
                        bitmapArr[0] = bbb.q(bo1Var, measuredWidth, i, !z ? bbbVar.Q : 0, !z);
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
        pm.h3(new h17(this, bitmapArr, bbbVar, zArr, (byte) 26));
    }

    public final void l(bbb bbbVar) {
        this.d = bbbVar;
        if (bbbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bbbVar.K) {
            setupImage(bbbVar);
            if (bbbVar.A0 == 0 && bbbVar.B0 == 0) {
                bbbVar.y(new ke8((deb) this, (byte) 25));
            } else {
                r();
            }
        } else {
            setupImage(bbbVar);
            r();
        }
        a();
        u(bbbVar);
        q(bbbVar, false);
        s(bbbVar, null, false);
    }

    public final void m(long j) {
        bof bofVar = this.e;
        if (bofVar != null) {
            bofVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            bof bofVar2 = this.y;
            if (bofVar2 != null) {
                bofVar2.p0(j, false);
            } else {
                bof bofVar3 = this.H;
                if (bofVar3 != null) {
                    bofVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(bbb bbbVar, q8b q8bVar, long j) {
        this.d = bbbVar;
        byte b = 0;
        if (bbbVar == null) {
            t(null, q8bVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (bbbVar.v()) {
            setupImage(null);
            t(null, q8bVar, j);
            setupCollage(bbbVar);
        } else if (bbbVar.K) {
            setupImage(bbbVar);
            setupCollage(null);
            t(bbbVar, q8bVar, j);
            if (bbbVar.A0 == 0 && bbbVar.B0 == 0) {
                bbbVar.y(new tr8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, q8bVar, 0L);
            setupImage(bbbVar);
            r();
        }
        a();
        u(bbbVar);
        q(bbbVar, false);
        s(bbbVar, null, false);
    }

    public final void o(TextureView textureView, ge8 ge8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ge8Var;
        this.r = textureView;
        if (ge8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            ci4 ci4Var = ge8Var.p0;
            if (ci4Var != null) {
                ci4Var.f(i, i2);
            } else {
                ge8Var.N0 = i;
                ge8Var.O0 = i2;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(z77 z77Var) {
        long duration;
        bbb bbbVar = this.d;
        if (bbbVar != null) {
            bbbVar.j = true;
            if (z77Var != null) {
                int i = z77Var.K1;
                if (z77Var.k != null) {
                    TLRPC.Document I0 = z77Var.I0();
                    int i2 = 0;
                    Object[] objArr = 0;
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new d1c(objArr == true ? 1 : 0);
                        c1c c1cVar = this.d.z;
                        c1cVar.id = I0.id;
                        c1cVar.file_reference = I0.file_reference;
                        c1cVar.access_hash = I0.access_hash;
                    }
                    if (TextUtils.isEmpty(z77Var.k.attachPath)) {
                        le4.I(i);
                        File M = le4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            le4.I(i);
                            M = le4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                bbb bbbVar2 = this.d;
                                bbbVar2.y = null;
                                bbbVar2.z = null;
                                bbbVar2.A = null;
                                bbbVar2.B = null;
                                bbbVar2.D = 0L;
                                bbbVar2.C = 0L;
                                bbbVar2.E = 0.0f;
                                bbbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = z77Var.k.attachPath;
                    }
                    bbb bbbVar3 = this.d;
                    bbbVar3.A = null;
                    bbbVar3.B = null;
                    if (I0 != null) {
                        ArrayList<jvb> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            jvb jvbVar = arrayList.get(i3);
                            i3++;
                            jvb jvbVar2 = jvbVar;
                            if (jvbVar2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = jvbVar2.performer;
                                if (!TextUtils.isEmpty(jvbVar2.title)) {
                                    this.d.B = jvbVar2.title;
                                }
                                this.d.C = (long) (jvbVar2.duration * 1000.0d);
                            } else if (jvbVar2 instanceof mvb) {
                                this.d.B = jvbVar2.file_name;
                            }
                        }
                    }
                    bbb bbbVar4 = this.d;
                    bbbVar4.D = 0L;
                    if (bbbVar4.K) {
                        bbbVar4.D = (long) (bbbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bbb bbbVar5 = ((ql2) obj).n;
                            if (bbbVar5 != null && bbbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    bbb bbbVar6 = this.d;
                    duration = bbbVar6.K ? getDuration() : bbbVar6.C;
                    oze ozeVar = this.J;
                    int maxCount = ozeVar == null ? 1 : ozeVar.getMaxCount();
                    bbb bbbVar7 = this.d;
                    bbbVar7.F = bbbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            bbbVar.y = null;
            bbbVar.z = null;
            bbbVar.A = null;
            bbbVar.B = null;
            bbbVar.D = 0L;
            bbbVar.C = 0L;
            bbbVar.E = 0.0f;
            bbbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(bbb bbbVar, boolean z) {
        boolean z2;
        bof bofVar = this.H;
        if (bofVar != null) {
            bofVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (bbbVar != null) {
            oze ozeVar = this.J;
            boolean z3 = false;
            if (ozeVar != null) {
                String str = bbbVar.y;
                String str2 = bbbVar.A;
                String str3 = bbbVar.B;
                long j = bbbVar.C;
                long j2 = bbbVar.D;
                float f = bbbVar.E;
                float f2 = bbbVar.F;
                float f3 = bbbVar.G;
                if (!TextUtils.equals(ozeVar.S, str)) {
                    gze gzeVar = ozeVar.e0;
                    if (gzeVar != null) {
                        gzeVar.a();
                        ozeVar.e0 = null;
                        ozeVar.b0 = false;
                    }
                    ozeVar.S = str;
                    ozeVar.v();
                }
                ozeVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                ozeVar.R = !isEmpty;
                if (isEmpty) {
                    ozeVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (ozeVar.R) {
                    ozeVar.V = j;
                    ozeVar.U = j2 - ((long) (j * f));
                    ozeVar.W = f;
                    ozeVar.a0 = f2;
                    ozeVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, ozeVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        ozeVar.Q0 = staticLayout;
                        ozeVar.R0 = staticLayout.getLineCount() > 0 ? ozeVar.Q0.getLineWidth(0) : 0.0f;
                        ozeVar.S0 = ozeVar.Q0.getLineCount() > 0 ? ozeVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        ozeVar.R0 = 0.0f;
                        ozeVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, ozeVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        ozeVar.U0 = staticLayout2;
                        ozeVar.V0 = staticLayout2.getLineCount() > 0 ? ozeVar.U0.getLineWidth(0) : 0.0f;
                        ozeVar.W0 = ozeVar.U0.getLineCount() > 0 ? ozeVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        ozeVar.V0 = 0.0f;
                        ozeVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    ozeVar.i0.g(ozeVar.R, true);
                }
                ozeVar.invalidate();
            } else {
                z2 = true;
            }
            if (bbbVar.y != null) {
                bof bofVar2 = new bof();
                this.H = bofVar2;
                bofVar2.H = z2;
                bofVar2.N = new je8(this, (byte) 3);
                bofVar2.i0(Uri.fromFile(new File(bbbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (bbbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            neb nebVar = ((deb) this).G0;
            sdb sdbVar = nebVar.z1;
            if (sdbVar != null) {
                bbb bbbVar2 = nebVar.O1;
                if (bbbVar2 != null && bbbVar2.y != null) {
                    z3 = z2;
                }
                sdbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : pm.q.y;
        bbb bbbVar = this.d;
        int i = bbbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || bbbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new xr0((Object) this, measuredHeight, (byte) 3).a(luh.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            bbb bbbVar2 = this.d;
            int i2 = bbbVar2.A0;
            this.b0 = i2;
            int i3 = bbbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xlf xlfVar = this.n;
            if (xlfVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                ci4 ci4Var = xlfVar.b;
                if (ci4Var == null) {
                    xlfVar.n = i4;
                    xlfVar.r = i5;
                } else {
                    ci4Var.f(i4, i5);
                }
            }
            ge8 ge8Var = this.s;
            if (ge8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                ci4 ci4Var2 = ge8Var.p0;
                if (ci4Var2 != null) {
                    ci4Var2.f(i6, i7);
                } else {
                    ge8Var.N0 = i6;
                    ge8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(bbb bbbVar, wt9 wt9Var, boolean z) {
        bof bofVar;
        if (bbbVar == null || bbbVar.o0 == null) {
            bof bofVar2 = this.y;
            if (bofVar2 != null) {
                bofVar2.f0();
                this.y.l0();
                this.y = null;
            }
            oze ozeVar = this.J;
            if (ozeVar != null) {
                ozeVar.setRoundNull(z);
            }
            this.x = null;
            pm.r(this.O);
            return;
        }
        bof bofVar3 = this.y;
        if (bofVar3 != null) {
            bofVar3.l0();
            this.y = null;
        }
        bof bofVar4 = new bof();
        this.y = bofVar4;
        bofVar4.H = true;
        bofVar4.N = new fx6((Object) this, (byte) 14);
        this.y.i0(Uri.fromFile(bbbVar.o0), "other");
        b();
        this.x = wt9Var;
        if (wt9Var != null && (bofVar = this.y) != null) {
            bofVar.z0(wt9Var.z0);
        }
        this.J.t(bbbVar.o0.getAbsolutePath(), bbbVar.q0, bbbVar.r0, bbbVar.s0, bbbVar.t0, bbbVar.u0, z);
        y(true);
    }

    public void set(bbb bbbVar) {
        n(bbbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(rl2 rl2Var) {
        this.I = rl2Var;
    }

    public void setCropEditorDrawing(u33 u33Var) {
        if (this.E0 != u33Var) {
            this.E0 = u33Var;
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

    public void setVideoTimelineView(oze ozeVar) {
        this.J = ozeVar;
        if (ozeVar != null) {
            ozeVar.setDelegate(new g88(this, (byte) 8));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(bbb bbbVar, q8b q8bVar, long j) {
        ArrayList arrayList;
        sn0 sn0Var;
        byte b = 5;
        if (bbbVar == null || bbbVar.v()) {
            bof bofVar = this.e;
            if (bofVar != null) {
                bofVar.f0();
                this.e.l0();
                this.e = null;
            }
            k20 k20Var = this.L;
            if (k20Var == null || !k20Var.g) {
                xlf xlfVar = this.n;
                if (xlfVar != null) {
                    xlfVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new tr8(this, b)).start();
                }
            } else {
                k20Var.a(null);
            }
            oze ozeVar = this.J;
            if (ozeVar != null) {
                ozeVar.u(false, null, 1L, 0.0f);
            }
            pm.r(this.O);
            if (q8bVar != null) {
                pm.h3(q8bVar);
                return;
            }
            return;
        }
        bof bofVar2 = this.e;
        if (bofVar2 != null) {
            bofVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        bof bofVar3 = new bof();
        this.e = bofVar3;
        bofVar3.H = true;
        bofVar3.N = new c27((Object) this, (Object) bbbVar, (Object) new Runnable[]{q8bVar}, (byte) 8);
        xlf xlfVar2 = this.n;
        if (xlfVar2 != null) {
            xlfVar2.clearAnimation();
            xlf xlfVar3 = this.n;
            ci4 ci4Var = xlfVar3.b;
            if (ci4Var != null) {
                ci4Var.postRunnable(new ai4(ci4Var, b3));
            }
            xlfVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new xlf(this.e, getContext());
        this.K.e();
        xlf xlfVar4 = this.n;
        nn0 nn0Var = bbbVar.u ? null : this.K;
        xlfVar4.s = nn0Var;
        ci4 ci4Var2 = xlfVar4.b;
        if (ci4Var2 != null && (sn0Var = ci4Var2.M) != null) {
            nn0 nn0Var2 = sn0Var.t;
            if (nn0Var2 != null && nn0Var2.m != null) {
                nn0Var2.m = null;
            }
            sn0Var.t = nn0Var;
            if (nn0Var != null && nn0Var.m != sn0Var) {
                nn0Var.m = sn0Var;
                nn0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        k20 k20Var2 = this.L;
        if (k20Var2 == null || !k20Var2.g) {
            this.n.setAlpha(q8bVar != null ? 1.0f : 0.0f);
            addView(this.n, g2i.e(-2, -2, 51));
        } else {
            k20Var2.a(this.n);
        }
        i87 i87Var = new i87(this, (byte) 19);
        abb abbVar = bbbVar.d1;
        if (abbVar != null) {
            i87Var.a(abbVar);
        } else if (!bbbVar.K || Build.VERSION.SDK_INT < 24) {
            abb abbVar2 = new abb();
            bbbVar.d1 = abbVar2;
            i87Var.a(abbVar2);
        } else {
            Utilities.e.b(new xab(bbbVar, i87Var, b2));
        }
        File file = bbbVar.Z0;
        if (file == null) {
            file = bbbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        long j2 = bbbVar.h ? (long) ((bbbVar.Z * bbbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = bbbVar.u && (arrayList = bbbVar.v) != null && arrayList.size() == 1 && ((z77) bbbVar.v.get(0)).D == 5;
        oze ozeVar2 = this.J;
        File file2 = bbbVar.Z0;
        if (file2 == null) {
            file2 = bbbVar.L;
        }
        ozeVar2.u(z, file2.getAbsolutePath(), getDuration(), bbbVar.P);
        this.J.setVideoLeft(bbbVar.Z);
        this.J.setVideoRight(bbbVar.a0);
        oze ozeVar3 = this.J;
        if (ozeVar3 == null || j2 <= 0) {
            return;
        }
        ozeVar3.setProgress(j2);
    }

    public final void u(bbb bbbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (bbbVar == null) {
            this.W = null;
            return;
        }
        long j = bbbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, bbbVar.a, j, bbbVar.y0);
        bbbVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        nn0 nn0Var = this.K;
        if (nn0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                nn0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                nn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                nn0Var.f(createBitmap, true);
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
                f = n3i.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                pm.c4(this);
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
                                pm.c4(this);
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
                        neb nebVar = ((deb) this).G0;
                        nebVar.s1.a(true, false, nebVar.m0);
                        nebVar.s1.b(nebVar.g1.getText());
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
            bbb bbbVar = this.d;
            if ((U < bbbVar.E || U > bbbVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            bof bofVar = this.e;
            if (bofVar == null) {
                bofVar = this.y;
            }
            S = bofVar.S();
            c0 = bofVar.c0();
        }
        bbb bbbVar2 = this.d;
        float f = bbbVar2.F;
        float f2 = bbbVar2.E;
        float f3 = bbbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = bbbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (bbbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? ws7.W4 : ws7.E1)) {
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
        bof bofVar = this.e;
        if (bofVar != null) {
            bofVar.t0(hashSet.isEmpty());
        }
        rl2 rl2Var = this.I;
        if (rl2Var != null) {
            rl2Var.setPlaying(hashSet.isEmpty());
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
            wt9 wt9Var = this.x;
            if (wt9Var != null && !wt9Var.G0) {
                wt9Var.G0 = true;
                wt9Var.H0.g(true, true);
                wt9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            bbb bbbVar = this.d;
            if ((U < bbbVar.s0 || U > bbbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        bbb bbbVar2 = this.d;
        float f = bbbVar2.t0;
        float f2 = bbbVar2.s0;
        float f3 = bbbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = bbbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        wt9 wt9Var2 = this.x;
        if (wt9Var2 != null && wt9Var2.G0 != z2) {
            wt9Var2.G0 = z2;
            wt9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? ws7.W4 : ws7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
