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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class ro8 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public r23 E0;
    public aof H;
    public vk2 I;
    public sze J;
    public final kn0 K;
    public final j20 L;
    public long M;
    public long N;
    public final qo8 O;
    public final qo8 P;
    public final qo8 Q;
    public n7b R;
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
    public s5b d;
    public final Matrix d0;
    public aof e;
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
    public ob8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public n7b w;
    public final Matrix w0;
    public np9 x;
    public final Matrix x0;
    public aof y;
    public float y0;
    public boolean z0;

    public ro8(Activity activity, kn0 kn0Var, j20 j20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new qo8(this, (byte) 1);
        this.O = new qo8(this, (byte) 2);
        this.P = new qo8(this, (byte) 3);
        this.Q = new qo8(this, (byte) 4);
        this.T = new un(this, 0L, 350L, q33.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new un(this, 0L, 320L, q33.g);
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
        this.K = kn0Var;
        this.L = j20Var;
        paint.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        mbd mbdVar = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            x8d c2 = rd7.w1(i).c2(j);
            if (c2 != null) {
                mbdVar = c2.wallpaper;
            }
        } else {
            nlb P0 = rd7.w1(i).P0(-j);
            if (P0 != null) {
                mbdVar = P0.wallpaper;
            }
        }
        return e(drawable, i, mbdVar, z);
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
    public static Drawable e(Drawable drawable, int i, mbd mbdVar, boolean z) {
        oz3 oz3Var;
        int[] iArr;
        cve i2;
        if (mbdVar != null) {
            if (TextUtils.isEmpty(le2.h(mbdVar))) {
                return y72.d(drawable, mbdVar, z);
            }
            if (mbdVar.settings != null) {
                oz3Var = le2.e(i).g(kwe.d(mbdVar.settings.emoticon));
                if (oz3Var == null) {
                    return f(i, oz3Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eve.Q0(string) == null || eve.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dve dveVar = eve.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    dve Q0 = !z ? eve.Q0(str2) : eve.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? eve.T0(null, str3, strArr) : eve.T0(new File(Q0.b), null, strArr);
                    iArr = eve.Zl;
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
                    ll2 G = eve.G(Q0, sparseIntArray, strArr[0], 0, true);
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
                iArr = eve.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                ll2 G2 = eve.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        oz3Var = null;
        if (oz3Var == null) {
        }
    }

    public static Drawable f(int i, final oz3 oz3Var, final boolean z) {
        if (oz3Var.m()) {
            eve.G(oz3.d(z), oz3Var.g(i, z ? 1 : 0), ((nz3) oz3Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = oz3Var.g(i, z ? 1 : 0);
        int i2 = eve.ye;
        int i3 = g.get(i2, eve.v0(null, i2, false));
        int i4 = eve.ze;
        int i5 = g.get(i4, eve.v0(null, i4, false));
        int i6 = eve.Ae;
        int i7 = g.get(i6, eve.v0(null, i6, false));
        int i8 = eve.Be;
        int i9 = g.get(i8, eve.v0(null, i8, false));
        final gi7 gi7Var = new gi7();
        gi7Var.v(oz3Var.k(z ? 1 : 0).settings.intensity, gi7Var.t);
        gi7Var.q(true, i3, i5, i7, i9);
        gi7Var.x(0);
        final int f = gi7Var.f();
        oz3Var.o(z ? 1 : 0, new ResultCallback() { // from class: po8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((b4g) pair.second).a;
                    oz3 oz3Var2 = oz3.this;
                    if (longValue != oz3Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = oz3Var2.k(z ? 1 : 0).settings.intensity;
                    gi7 gi7Var2 = gi7Var;
                    gi7Var2.v(i10, bitmap);
                    gi7Var2.w(f);
                    gi7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(bvb bvbVar) {
            }
        });
        return gi7Var;
    }

    private void setupCollage(s5b s5bVar) {
        sze szeVar = this.J;
        if (szeVar != null) {
            szeVar.setCollage(s5bVar != null ? s5bVar.T : null);
        }
    }

    private void setupImage(s5b s5bVar) {
        Utilities.g.b(new j58(this, s5bVar, (byte) 28));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        aof aofVar = this.e;
        float f3 = 0.0f;
        if (aofVar != null) {
            if (!this.S) {
                s5b s5bVar = this.d;
                if (s5bVar == null) {
                    f2 = 1.0f;
                } else if (!s5bVar.Y) {
                    f2 = s5bVar.P;
                }
                aofVar.B0(f2);
            }
            f2 = 0.0f;
            aofVar.B0(f2);
        }
        aof aofVar2 = this.y;
        if (aofVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                s5b s5bVar2 = this.d;
                f = s5bVar2 != null ? s5bVar2.u0 : 1.0f;
            }
            aofVar2.B0(f);
        }
        aof aofVar3 = this.H;
        if (aofVar3 != null) {
            if (!this.S) {
                s5b s5bVar3 = this.d;
                f3 = s5bVar3 != null ? s5bVar3.G : 1.0f;
            }
            aofVar3.B0(f3);
        }
        vk2 vk2Var = this.I;
        if (vk2Var != null) {
            vk2Var.setMuted(this.S);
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
        s5b s5bVar = this.d;
        fArr[0] = s5bVar.k0;
        fArr[1] = s5bVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        s5b s5bVar2 = this.d;
        fArr[0] = s5bVar2.k0 / 2.0f;
        fArr[1] = s5bVar2.l0;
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
            float f = ((drawable instanceof gi7) && ((gi7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                s5b.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            s5b.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        r23 r23Var = this.E0;
        if (r23Var != null) {
            r23Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    s5b s5bVar = this.d;
                    int i = s5bVar.k0;
                    int i2 = s5bVar.l0;
                    int i3 = s5bVar.Q;
                    op6 op6Var = s5bVar.m0;
                    if (((i3 + op6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = op6Var.e;
                    float f3 = op6Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    op6 op6Var2 = this.d.m0;
                    canvas2.translate(op6Var2.a * f4, op6Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    s5b s5bVar2 = this.d;
                    canvas2.translate((-s5bVar2.k0) / 2.0f, (-s5bVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                s5b s5bVar3 = this.d;
                int i4 = s5bVar3.k0;
                int i5 = s5bVar3.l0;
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
        e9b e9bVar = ((u8b) this).G0;
        v8b v8bVar = e9bVar.g1;
        boolean z = false;
        if (v8bVar == null || !v8bVar.R1) {
            mb8 mb8Var = e9bVar.G1;
            xp7 xp7Var = mb8Var.M;
            if (mb8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    mb8Var.H = false;
                    mb8Var.I = System.currentTimeMillis();
                    mb8Var.J = motionEvent.getX();
                    mb8Var.K = motionEvent.getY();
                    ob8 ob8Var = mb8Var.x;
                    if (ob8Var != null) {
                        mb8Var.L = ob8Var.getEnhanceValue();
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
                    if (!mb8Var.H && System.currentTimeMillis() - mb8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(mb8Var.K - y) < Math.abs(mb8Var.J - x) && Math.abs(mb8Var.J - x) > pm.e) {
                        mb8Var.H = true;
                        pm.r(xp7Var);
                        mb8Var.r = true;
                        mb8Var.invalidate();
                    }
                    if (mb8Var.H) {
                        float f = x - mb8Var.J;
                        if (mb8Var.x == null) {
                            mb8Var.y.run();
                        }
                        ob8 ob8Var2 = mb8Var.x;
                        if (ob8Var2 == null) {
                            mb8Var.H = false;
                        } else {
                            float enhanceValue = ob8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (pm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(mb8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (yda.o() == 2 ? 5 : 10)) {
                                    pm.c4(mb8Var);
                                    mb8Var.L = i;
                                }
                            } else {
                                try {
                                    mb8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                mb8Var.L = i;
                            }
                            mb8Var.x.setEnhanceValue(i);
                            ob8 ob8Var3 = mb8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ob8Var3 == null ? 0.0f : ob8Var3.getEnhanceValue()) * 100.0f)), mb8Var.b, mb8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            mb8Var.f = staticLayout;
                            mb8Var.h = staticLayout.getLineCount() > 0 ? mb8Var.f.getLineWidth(0) : 0.0f;
                            mb8Var.n = mb8Var.f.getLineCount() > 0 ? mb8Var.f.getLineLeft(0) : 0.0f;
                            mb8Var.invalidate();
                        }
                    }
                    mb8Var.J = x;
                    mb8Var.K = y;
                } else if (action == 1 || action == 3) {
                    mb8Var.H = false;
                    mb8Var.I = -1L;
                    ob8 ob8Var4 = mb8Var.x;
                    if (ob8Var4 != null) {
                        mb8Var.L = ob8Var4.getEnhanceValue();
                    }
                    pm.i3(xp7Var, 600L);
                }
            } else if (mb8Var.r) {
                mb8Var.r = false;
                mb8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s5b s5bVar;
        s5b s5bVar2;
        xlf xlfVar = this.n;
        if (view == xlfVar && (s5bVar2 = this.d) != null && s5bVar2.u) {
            return false;
        }
        if ((view != xlfVar && view != this.r) || (s5bVar = this.d) == null || s5bVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            s5b s5bVar3 = this.d;
            int i = s5bVar3.k0;
            int i2 = s5bVar3.l0;
            int i3 = s5bVar3.Q;
            op6 op6Var = s5bVar3.m0;
            if (((i3 + op6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = op6Var.e;
            float f2 = op6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            s5b s5bVar4 = this.d;
            canvas.translate((-s5bVar4.k0) / 2.0f, (-s5bVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(xjf xjfVar, View... viewArr) {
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
        Utilities.e.b(new vs2(M, M2, M3, r5, xjfVar, (byte) 1));
    }

    public int getContentHeight() {
        s5b s5bVar = this.d;
        if (s5bVar == null) {
            return 1;
        }
        return s5bVar.l0;
    }

    public int getContentWidth() {
        s5b s5bVar = this.d;
        if (s5bVar == null) {
            return 1;
        }
        return s5bVar.k0;
    }

    public long getCurrentPosition() {
        aof aofVar = this.e;
        if (aofVar != null) {
            return aofVar.S();
        }
        aof aofVar2 = this.y;
        if (aofVar2 != null) {
            return aofVar2.S();
        }
        aof aofVar3 = this.H;
        if (aofVar3 != null) {
            return aofVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        s5b s5bVar = this.d;
        if (s5bVar != null) {
            double d = s5bVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        aof aofVar = this.e;
        if (aofVar == null || aofVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        s5b s5bVar = this.d;
        if (s5bVar == null) {
            return 0;
        }
        return s5bVar.Q;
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
        s5b s5bVar;
        return (this.I == null || (s5bVar = this.d) == null || !s5bVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(s5b s5bVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (s5bVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? pm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (s5bVar.K) {
                Bitmap bitmap = s5bVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = s5bVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(s5bVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(s5bVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && s5bVar.K && s5bVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = s5bVar.Z0;
                        if (file == null) {
                            file = s5bVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        un1 un1Var = new un1((Object) this, (Object) s5bVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = s5bVar.K;
                        bitmapArr[0] = s5b.q(un1Var, measuredWidth, i, !z ? s5bVar.Q : 0, !z);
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
        pm.h3(new az6(this, bitmapArr, s5bVar, zArr, (byte) 26));
    }

    public final void l(s5b s5bVar) {
        this.d = s5bVar;
        if (s5bVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (s5bVar.K) {
            setupImage(s5bVar);
            if (s5bVar.A0 == 0 && s5bVar.B0 == 0) {
                s5bVar.y(new rb8((u8b) this, (byte) 24));
            } else {
                r();
            }
        } else {
            setupImage(s5bVar);
            r();
        }
        a();
        u(s5bVar);
        q(s5bVar, false);
        s(s5bVar, null, false);
    }

    public final void m(long j) {
        aof aofVar = this.e;
        if (aofVar != null) {
            aofVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            aof aofVar2 = this.y;
            if (aofVar2 != null) {
                aofVar2.p0(j, false);
            } else {
                aof aofVar3 = this.H;
                if (aofVar3 != null) {
                    aofVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(s5b s5bVar, l3b l3bVar, long j) {
        this.d = s5bVar;
        byte b = 0;
        if (s5bVar == null) {
            t(null, l3bVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (s5bVar.v()) {
            setupImage(null);
            t(null, l3bVar, j);
            setupCollage(s5bVar);
        } else if (s5bVar.K) {
            setupImage(s5bVar);
            setupCollage(null);
            t(s5bVar, l3bVar, j);
            if (s5bVar.A0 == 0 && s5bVar.B0 == 0) {
                s5bVar.y(new qo8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, l3bVar, 0L);
            setupImage(s5bVar);
            r();
        }
        a();
        u(s5bVar);
        q(s5bVar, false);
        s(s5bVar, null, false);
    }

    public final void o(TextureView textureView, ob8 ob8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ob8Var;
        this.r = textureView;
        if (ob8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            jg4 jg4Var = ob8Var.p0;
            if (jg4Var != null) {
                jg4Var.f(i, i2);
            } else {
                ob8Var.N0 = i;
                ob8Var.O0 = i2;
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
    public final void p(n57 n57Var) {
        long duration;
        s5b s5bVar = this.d;
        if (s5bVar != null) {
            s5bVar.j = true;
            if (n57Var != null) {
                int i = n57Var.K1;
                if (n57Var.k != null) {
                    dsb I0 = n57Var.I0();
                    int i2 = 0;
                    Object[] objArr = 0;
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new izb(objArr == true ? 1 : 0);
                        hzb hzbVar = this.d.z;
                        hzbVar.id = I0.id;
                        hzbVar.file_reference = I0.file_reference;
                        hzbVar.access_hash = I0.access_hash;
                    }
                    if (TextUtils.isEmpty(n57Var.k.attachPath)) {
                        sc4.I(i);
                        File M = sc4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            sc4.I(i);
                            M = sc4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                s5b s5bVar2 = this.d;
                                s5bVar2.y = null;
                                s5bVar2.z = null;
                                s5bVar2.A = null;
                                s5bVar2.B = null;
                                s5bVar2.D = 0L;
                                s5bVar2.C = 0L;
                                s5bVar2.E = 0.0f;
                                s5bVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = n57Var.k.attachPath;
                    }
                    s5b s5bVar3 = this.d;
                    s5bVar3.A = null;
                    s5bVar3.B = null;
                    if (I0 != null) {
                        ArrayList<esb> arrayList = I0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            esb esbVar = arrayList.get(i3);
                            i3++;
                            esb esbVar2 = esbVar;
                            if (esbVar2 instanceof gsb) {
                                this.d.A = esbVar2.performer;
                                if (!TextUtils.isEmpty(esbVar2.title)) {
                                    this.d.B = esbVar2.title;
                                }
                                this.d.C = (long) (esbVar2.duration * 1000.0d);
                            } else if (esbVar2 instanceof jsb) {
                                this.d.B = ((jsb) esbVar2).file_name;
                            }
                        }
                    }
                    s5b s5bVar4 = this.d;
                    s5bVar4.D = 0L;
                    if (s5bVar4.K) {
                        s5bVar4.D = (long) (s5bVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            s5b s5bVar5 = ((uk2) obj).n;
                            if (s5bVar5 != null && s5bVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    s5b s5bVar6 = this.d;
                    duration = s5bVar6.K ? getDuration() : s5bVar6.C;
                    sze szeVar = this.J;
                    int maxCount = szeVar == null ? 1 : szeVar.getMaxCount();
                    s5b s5bVar7 = this.d;
                    s5bVar7.F = s5bVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            s5bVar.y = null;
            s5bVar.z = null;
            s5bVar.A = null;
            s5bVar.B = null;
            s5bVar.D = 0L;
            s5bVar.C = 0L;
            s5bVar.E = 0.0f;
            s5bVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(s5b s5bVar, boolean z) {
        boolean z2;
        aof aofVar = this.H;
        if (aofVar != null) {
            aofVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (s5bVar != null) {
            sze szeVar = this.J;
            boolean z3 = false;
            if (szeVar != null) {
                String str = s5bVar.y;
                String str2 = s5bVar.A;
                String str3 = s5bVar.B;
                long j = s5bVar.C;
                long j2 = s5bVar.D;
                float f = s5bVar.E;
                float f2 = s5bVar.F;
                float f3 = s5bVar.G;
                if (!TextUtils.equals(szeVar.S, str)) {
                    kze kzeVar = szeVar.e0;
                    if (kzeVar != null) {
                        kzeVar.a();
                        szeVar.e0 = null;
                        szeVar.b0 = false;
                    }
                    szeVar.S = str;
                    szeVar.v();
                }
                szeVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                szeVar.R = !isEmpty;
                if (isEmpty) {
                    szeVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (szeVar.R) {
                    szeVar.V = j;
                    szeVar.U = j2 - ((long) (j * f));
                    szeVar.W = f;
                    szeVar.a0 = f2;
                    szeVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, szeVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        szeVar.Q0 = staticLayout;
                        szeVar.R0 = staticLayout.getLineCount() > 0 ? szeVar.Q0.getLineWidth(0) : 0.0f;
                        szeVar.S0 = szeVar.Q0.getLineCount() > 0 ? szeVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        szeVar.R0 = 0.0f;
                        szeVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, szeVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        szeVar.U0 = staticLayout2;
                        szeVar.V0 = staticLayout2.getLineCount() > 0 ? szeVar.U0.getLineWidth(0) : 0.0f;
                        szeVar.W0 = szeVar.U0.getLineCount() > 0 ? szeVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        szeVar.V0 = 0.0f;
                        szeVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    szeVar.i0.g(szeVar.R, true);
                }
                szeVar.invalidate();
            } else {
                z2 = true;
            }
            if (s5bVar.y != null) {
                aof aofVar2 = new aof();
                this.H = aofVar2;
                aofVar2.H = z2;
                aofVar2.N = new dk8(this, z2 ? (byte) 1 : (byte) 0);
                aofVar2.i0(Uri.fromFile(new File(s5bVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (s5bVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            e9b e9bVar = ((u8b) this).G0;
            j8b j8bVar = e9bVar.z1;
            if (j8bVar != null) {
                s5b s5bVar2 = e9bVar.O1;
                if (s5bVar2 != null && s5bVar2.y != null) {
                    z3 = z2;
                }
                j8bVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : pm.q.y;
        s5b s5bVar = this.d;
        int i = s5bVar.A0;
        Paint paint = this.a0;
        if (i == 0 || s5bVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new ur0((Object) this, measuredHeight, (byte) 3).a(bvh.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            s5b s5bVar2 = this.d;
            int i2 = s5bVar2.A0;
            this.b0 = i2;
            int i3 = s5bVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xlf xlfVar = this.n;
            if (xlfVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                jg4 jg4Var = xlfVar.b;
                if (jg4Var == null) {
                    xlfVar.n = i4;
                    xlfVar.r = i5;
                } else {
                    jg4Var.f(i4, i5);
                }
            }
            ob8 ob8Var = this.s;
            if (ob8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                jg4 jg4Var2 = ob8Var.p0;
                if (jg4Var2 != null) {
                    jg4Var2.f(i6, i7);
                } else {
                    ob8Var.N0 = i6;
                    ob8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(s5b s5bVar, np9 np9Var, boolean z) {
        aof aofVar;
        if (s5bVar == null || s5bVar.o0 == null) {
            aof aofVar2 = this.y;
            if (aofVar2 != null) {
                aofVar2.f0();
                this.y.l0();
                this.y = null;
            }
            sze szeVar = this.J;
            if (szeVar != null) {
                szeVar.setRoundNull(z);
            }
            this.x = null;
            pm.r(this.O);
            return;
        }
        aof aofVar3 = this.y;
        if (aofVar3 != null) {
            aofVar3.l0();
            this.y = null;
        }
        aof aofVar4 = new aof();
        this.y = aofVar4;
        aofVar4.H = true;
        aofVar4.N = new mq6((Object) this, (byte) 12);
        this.y.i0(Uri.fromFile(s5bVar.o0), "other");
        b();
        this.x = np9Var;
        if (np9Var != null && (aofVar = this.y) != null) {
            aofVar.z0(np9Var.z0);
        }
        this.J.t(s5bVar.o0.getAbsolutePath(), s5bVar.q0, s5bVar.r0, s5bVar.s0, s5bVar.t0, s5bVar.u0, z);
        y(true);
    }

    public void set(s5b s5bVar) {
        n(s5bVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(vk2 vk2Var) {
        this.I = vk2Var;
    }

    public void setCropEditorDrawing(r23 r23Var) {
        if (this.E0 != r23Var) {
            this.E0 = r23Var;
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

    public void setVideoTimelineView(sze szeVar) {
        this.J = szeVar;
        if (szeVar != null) {
            szeVar.setDelegate(new vm7(this, (byte) 8));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(s5b s5bVar, l3b l3bVar, long j) {
        ArrayList arrayList;
        pn0 pn0Var;
        byte b = 5;
        if (s5bVar == null || s5bVar.v()) {
            aof aofVar = this.e;
            if (aofVar != null) {
                aofVar.f0();
                this.e.l0();
                this.e = null;
            }
            j20 j20Var = this.L;
            if (j20Var == null || !j20Var.g) {
                xlf xlfVar = this.n;
                if (xlfVar != null) {
                    xlfVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new qo8(this, b)).start();
                }
            } else {
                j20Var.a(null);
            }
            sze szeVar = this.J;
            if (szeVar != null) {
                szeVar.u(false, null, 1L, 0.0f);
            }
            pm.r(this.O);
            if (l3bVar != null) {
                pm.h3(l3bVar);
                return;
            }
            return;
        }
        aof aofVar2 = this.e;
        if (aofVar2 != null) {
            aofVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        aof aofVar3 = new aof();
        this.e = aofVar3;
        aofVar3.H = true;
        aofVar3.N = new lu6((Object) this, (Object) s5bVar, (Object) new Runnable[]{l3bVar}, (byte) 9);
        xlf xlfVar2 = this.n;
        if (xlfVar2 != null) {
            xlfVar2.clearAnimation();
            xlf xlfVar3 = this.n;
            jg4 jg4Var = xlfVar3.b;
            if (jg4Var != null) {
                jg4Var.postRunnable(new hg4(jg4Var, b3));
            }
            xlfVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new xlf(this.e, getContext());
        this.K.e();
        xlf xlfVar4 = this.n;
        kn0 kn0Var = s5bVar.u ? null : this.K;
        xlfVar4.s = kn0Var;
        jg4 jg4Var2 = xlfVar4.b;
        if (jg4Var2 != null && (pn0Var = jg4Var2.M) != null) {
            kn0 kn0Var2 = pn0Var.t;
            if (kn0Var2 != null && kn0Var2.m != null) {
                kn0Var2.m = null;
            }
            pn0Var.t = kn0Var;
            if (kn0Var != null && kn0Var.m != pn0Var) {
                kn0Var.m = pn0Var;
                kn0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        j20 j20Var2 = this.L;
        if (j20Var2 == null || !j20Var2.g) {
            this.n.setAlpha(l3bVar != null ? 1.0f : 0.0f);
            addView(this.n, f2i.e(-2, -2, 51));
        } else {
            j20Var2.a(this.n);
        }
        w57 w57Var = new w57(this, (byte) 19);
        r5b r5bVar = s5bVar.d1;
        if (r5bVar != null) {
            w57Var.a(r5bVar);
        } else if (!s5bVar.K || Build.VERSION.SDK_INT < 24) {
            r5b r5bVar2 = new r5b();
            s5bVar.d1 = r5bVar2;
            w57Var.a(r5bVar2);
        } else {
            Utilities.e.b(new o5b(s5bVar, w57Var, b2));
        }
        File file = s5bVar.Z0;
        if (file == null) {
            file = s5bVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        long j2 = s5bVar.h ? (long) ((s5bVar.Z * s5bVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = s5bVar.u && (arrayList = s5bVar.v) != null && arrayList.size() == 1 && ((n57) s5bVar.v.get(0)).D == 5;
        sze szeVar2 = this.J;
        File file2 = s5bVar.Z0;
        if (file2 == null) {
            file2 = s5bVar.L;
        }
        szeVar2.u(z, file2.getAbsolutePath(), getDuration(), s5bVar.P);
        this.J.setVideoLeft(s5bVar.Z);
        this.J.setVideoRight(s5bVar.a0);
        sze szeVar3 = this.J;
        if (szeVar3 == null || j2 <= 0) {
            return;
        }
        szeVar3.setProgress(j2);
    }

    public final void u(s5b s5bVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (s5bVar == null) {
            this.W = null;
            return;
        }
        long j = s5bVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, s5bVar.a, j, s5bVar.y0);
        s5bVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        kn0 kn0Var = this.K;
        if (kn0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                kn0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                kn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                kn0Var.f(createBitmap, true);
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
                f = o3i.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        e9b e9bVar = ((u8b) this).G0;
                        e9bVar.s1.a(true, false, e9bVar.m0);
                        e9bVar.s1.b(e9bVar.g1.getText());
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
            s5b s5bVar = this.d;
            if ((U < s5bVar.E || U > s5bVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            aof aofVar = this.e;
            if (aofVar == null) {
                aofVar = this.y;
            }
            S = aofVar.S();
            c0 = aofVar.c0();
        }
        s5b s5bVar2 = this.d;
        float f = s5bVar2.F;
        float f2 = s5bVar2.E;
        float f3 = s5bVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = s5bVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (s5bVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? jq7.W4 : jq7.E1)) {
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
        aof aofVar = this.e;
        if (aofVar != null) {
            aofVar.t0(hashSet.isEmpty());
        }
        vk2 vk2Var = this.I;
        if (vk2Var != null) {
            vk2Var.setPlaying(hashSet.isEmpty());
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
            np9 np9Var = this.x;
            if (np9Var != null && !np9Var.G0) {
                np9Var.G0 = true;
                np9Var.H0.g(true, true);
                np9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            s5b s5bVar = this.d;
            if ((U < s5bVar.s0 || U > s5bVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        s5b s5bVar2 = this.d;
        float f = s5bVar2.t0;
        float f2 = s5bVar2.s0;
        float f3 = s5bVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = s5bVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        np9 np9Var2 = this.x;
        if (np9Var2 != null && np9Var2.G0 != z2) {
            np9Var2.G0 = z2;
            np9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? jq7.W4 : jq7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
