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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class n29 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public d83 E0;
    public cke H;
    public sp2 I;
    public bvd J;
    public final po0 K;
    public final e30 L;
    public long M;
    public long N;
    public final m29 O;
    public final m29 P;
    public final m29 Q;
    public vsb R;
    public boolean S;
    public final go T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public vqb d;
    public final Matrix d0;
    public cke e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final go j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public zhe n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public so8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public vsb w;
    public final Matrix w0;
    public l6a x;
    public final Matrix x0;
    public cke y;
    public float y0;
    public boolean z0;

    public n29(Activity activity, po0 po0Var, e30 e30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new m29(this, (byte) 1);
        this.O = new m29(this, (byte) 2);
        this.P = new m29(this, (byte) 3);
        this.Q = new m29(this, (byte) 4);
        this.T = new go(this, 0L, 350L, c93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new go(this, 0L, 320L, c93.g);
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
        this.K = po0Var;
        this.L = e30Var;
        paint.setStrokeWidth(an.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(an.M(3.0f), 0.0f, an.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull c2 = wp7.w1(i).c2(j);
            if (c2 != null) {
                wallPaper = c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = wp7.w1(i).P0(-j);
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
        a64 a64Var;
        int[] iArr;
        dqd i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(ej2.h(wallPaper))) {
                return wb2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                a64Var = ej2.e(i).g(mrd.d(wallPaper.settings.emoticon));
                if (a64Var == null) {
                    return f(i, a64Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                eqd eqdVar = fqd.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    eqd Q0 = !z ? fqd.Q0(str2) : fqd.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? fqd.T0(null, str3, strArr) : fqd.T0(new File(Q0.b), null, strArr);
                    iArr = fqd.Zl;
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
                    iq2 G = fqd.G(Q0, sparseIntArray, strArr[0], 0, true);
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
                iArr = fqd.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                iq2 G2 = fqd.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        a64Var = null;
        if (a64Var == null) {
        }
    }

    public static Drawable f(int i, final a64 a64Var, final boolean z) {
        if (a64Var.m()) {
            fqd.G(a64.d(z), a64Var.g(i, z ? 1 : 0), ((z54) a64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = a64Var.g(i, z ? 1 : 0);
        int i2 = fqd.ye;
        int i3 = g.get(i2, fqd.v0(null, i2, false));
        int i4 = fqd.ze;
        int i5 = g.get(i4, fqd.v0(null, i4, false));
        int i6 = fqd.Ae;
        int i7 = g.get(i6, fqd.v0(null, i6, false));
        int i8 = fqd.Be;
        int i9 = g.get(i8, fqd.v0(null, i8, false));
        final lu7 lu7Var = new lu7();
        lu7Var.v(a64Var.k(z ? 1 : 0).settings.intensity, lu7Var.t);
        lu7Var.q(true, i3, i5, i7, i9);
        lu7Var.x(0);
        final int f = lu7Var.f();
        a64Var.o(z ? 1 : 0, new ResultCallback() { // from class: l29
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((q0f) pair.second).a;
                    a64 a64Var2 = a64.this;
                    if (longValue != a64Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = a64Var2.k(z ? 1 : 0).settings.intensity;
                    lu7 lu7Var2 = lu7Var;
                    lu7Var2.v(i10, bitmap);
                    lu7Var2.w(f);
                    lu7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return lu7Var;
    }

    private void setupCollage(vqb vqbVar) {
        bvd bvdVar = this.J;
        if (bvdVar != null) {
            bvdVar.setCollage(vqbVar != null ? vqbVar.T : null);
        }
    }

    private void setupImage(vqb vqbVar) {
        Utilities.g.b(new qk8(this, vqbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        cke ckeVar = this.e;
        float f3 = 0.0f;
        if (ckeVar != null) {
            if (!this.S) {
                vqb vqbVar = this.d;
                if (vqbVar == null) {
                    f2 = 1.0f;
                } else if (!vqbVar.Y) {
                    f2 = vqbVar.P;
                }
                ckeVar.B0(f2);
            }
            f2 = 0.0f;
            ckeVar.B0(f2);
        }
        cke ckeVar2 = this.y;
        if (ckeVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                vqb vqbVar2 = this.d;
                f = vqbVar2 != null ? vqbVar2.u0 : 1.0f;
            }
            ckeVar2.B0(f);
        }
        cke ckeVar3 = this.H;
        if (ckeVar3 != null) {
            if (!this.S) {
                vqb vqbVar3 = this.d;
                f3 = vqbVar3 != null ? vqbVar3.G : 1.0f;
            }
            ckeVar3.B0(f3);
        }
        sp2 sp2Var = this.I;
        if (sp2Var != null) {
            sp2Var.setMuted(this.S);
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
        vqb vqbVar = this.d;
        fArr[0] = vqbVar.k0;
        fArr[1] = vqbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        vqb vqbVar2 = this.d;
        fArr[0] = vqbVar2.k0 / 2.0f;
        fArr[1] = vqbVar2.l0;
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
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            float f = ((drawable instanceof lu7) && ((lu7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                vqb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            vqb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        d83 d83Var = this.E0;
        if (d83Var != null) {
            d83Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    vqb vqbVar = this.d;
                    int i = vqbVar.k0;
                    int i2 = vqbVar.l0;
                    int i3 = vqbVar.Q;
                    x07 x07Var = vqbVar.m0;
                    if (((i3 + x07Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = x07Var.e;
                    float f3 = x07Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    x07 x07Var2 = this.d.m0;
                    canvas2.translate(x07Var2.a * f4, x07Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    vqb vqbVar2 = this.d;
                    canvas2.translate((-vqbVar2.k0) / 2.0f, (-vqbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                vqb vqbVar3 = this.d;
                int i4 = vqbVar3.k0;
                int i5 = vqbVar3.l0;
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
        nub nubVar = ((cub) this).G0;
        dub dubVar = nubVar.g1;
        boolean z = false;
        if (dubVar == null || !dubVar.R1) {
            qo8 qo8Var = nubVar.G1;
            e28 e28Var = qo8Var.M;
            if (qo8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    qo8Var.H = false;
                    qo8Var.I = System.currentTimeMillis();
                    qo8Var.J = motionEvent.getX();
                    qo8Var.K = motionEvent.getY();
                    so8 so8Var = qo8Var.x;
                    if (so8Var != null) {
                        qo8Var.L = so8Var.getEnhanceValue();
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
                    if (!qo8Var.H && System.currentTimeMillis() - qo8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(qo8Var.K - y) < Math.abs(qo8Var.J - x) && Math.abs(qo8Var.J - x) > an.e) {
                        qo8Var.H = true;
                        an.r(e28Var);
                        qo8Var.r = true;
                        qo8Var.invalidate();
                    }
                    if (qo8Var.H) {
                        float f = x - qo8Var.J;
                        if (qo8Var.x == null) {
                            qo8Var.y.run();
                        }
                        so8 so8Var2 = qo8Var.x;
                        if (so8Var2 == null) {
                            qo8Var.H = false;
                        } else {
                            float enhanceValue = so8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (an.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(qo8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (pwa.o() == 2 ? 5 : 10)) {
                                    an.c4(qo8Var);
                                    qo8Var.L = i;
                                }
                            } else {
                                try {
                                    qo8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                qo8Var.L = i;
                            }
                            qo8Var.x.setEnhanceValue(i);
                            so8 so8Var3 = qo8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((so8Var3 == null ? 0.0f : so8Var3.getEnhanceValue()) * 100.0f)), qo8Var.b, qo8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            qo8Var.f = staticLayout;
                            qo8Var.h = staticLayout.getLineCount() > 0 ? qo8Var.f.getLineWidth(0) : 0.0f;
                            qo8Var.n = qo8Var.f.getLineCount() > 0 ? qo8Var.f.getLineLeft(0) : 0.0f;
                            qo8Var.invalidate();
                        }
                    }
                    qo8Var.J = x;
                    qo8Var.K = y;
                } else if (action == 1 || action == 3) {
                    qo8Var.H = false;
                    qo8Var.I = -1L;
                    so8 so8Var4 = qo8Var.x;
                    if (so8Var4 != null) {
                        qo8Var.L = so8Var4.getEnhanceValue();
                    }
                    an.i3(e28Var, 600L);
                }
            } else if (qo8Var.r) {
                qo8Var.r = false;
                qo8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vqb vqbVar;
        vqb vqbVar2;
        zhe zheVar = this.n;
        if (view == zheVar && (vqbVar2 = this.d) != null && vqbVar2.u) {
            return false;
        }
        if ((view != zheVar && view != this.r) || (vqbVar = this.d) == null || vqbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            vqb vqbVar3 = this.d;
            int i = vqbVar3.k0;
            int i2 = vqbVar3.l0;
            int i3 = vqbVar3.Q;
            x07 x07Var = vqbVar3.m0;
            if (((i3 + x07Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = x07Var.e;
            float f2 = x07Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            vqb vqbVar4 = this.d;
            canvas.translate((-vqbVar4.k0) / 2.0f, (-vqbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(ege egeVar, View... viewArr) {
        zhe zheVar;
        int M = (int) (an.M(26.0f) * an.p);
        int M2 = (int) (an.M(30.33f) * an.p);
        int M3 = (int) (an.M(4.0f) * an.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (zheVar = this.n) != null) {
                    r5[i] = zheVar.getBitmap();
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
        Utilities.e.b(new xx2(M, M2, M3, r5, egeVar, (byte) 1));
    }

    public int getContentHeight() {
        vqb vqbVar = this.d;
        if (vqbVar == null) {
            return 1;
        }
        return vqbVar.l0;
    }

    public int getContentWidth() {
        vqb vqbVar = this.d;
        if (vqbVar == null) {
            return 1;
        }
        return vqbVar.k0;
    }

    public long getCurrentPosition() {
        cke ckeVar = this.e;
        if (ckeVar != null) {
            return ckeVar.S();
        }
        cke ckeVar2 = this.y;
        if (ckeVar2 != null) {
            return ckeVar2.S();
        }
        cke ckeVar3 = this.H;
        if (ckeVar3 != null) {
            return ckeVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        vqb vqbVar = this.d;
        if (vqbVar != null) {
            double d = vqbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        cke ckeVar = this.e;
        if (ckeVar == null || ckeVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        vqb vqbVar = this.d;
        if (vqbVar == null) {
            return 0;
        }
        return vqbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public zhe getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        vqb vqbVar;
        return (this.I == null || (vqbVar = this.d) == null || !vqbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(vqb vqbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (vqbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? an.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (vqbVar.K) {
                Bitmap bitmap = vqbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = vqbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(vqbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(vqbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && vqbVar.K && vqbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = vqbVar.Z0;
                        if (file == null) {
                            file = vqbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        oq1 oq1Var = new oq1((Object) this, (Object) vqbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = vqbVar.K;
                        bitmapArr[0] = vqb.q(oq1Var, measuredWidth, i, !z ? vqbVar.Q : 0, !z);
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
        an.h3(new cb7(this, bitmapArr, vqbVar, zArr, (byte) 25));
    }

    public final void l(vqb vqbVar) {
        this.d = vqbVar;
        if (vqbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (vqbVar.K) {
            setupImage(vqbVar);
            if (vqbVar.A0 == 0 && vqbVar.B0 == 0) {
                vqbVar.y(new m29(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(vqbVar);
            r();
        }
        a();
        u(vqbVar);
        q(vqbVar, false);
        s(vqbVar, null, false);
    }

    public final void m(long j) {
        cke ckeVar = this.e;
        if (ckeVar != null) {
            ckeVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            cke ckeVar2 = this.y;
            if (ckeVar2 != null) {
                ckeVar2.p0(j, false);
            } else {
                cke ckeVar3 = this.H;
                if (ckeVar3 != null) {
                    ckeVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(vqb vqbVar, yob yobVar, long j) {
        this.d = vqbVar;
        byte b = 0;
        if (vqbVar == null) {
            t(null, yobVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (vqbVar.v()) {
            setupImage(null);
            t(null, yobVar, j);
            setupCollage(vqbVar);
        } else if (vqbVar.K) {
            setupImage(vqbVar);
            setupCollage(null);
            t(vqbVar, yobVar, j);
            if (vqbVar.A0 == 0 && vqbVar.B0 == 0) {
                vqbVar.y(new m29(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, yobVar, 0L);
            setupImage(vqbVar);
            r();
        }
        a();
        u(vqbVar);
        q(vqbVar, false);
        s(vqbVar, null, false);
    }

    public final void o(TextureView textureView, so8 so8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = so8Var;
        this.r = textureView;
        if (so8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            co4 co4Var = so8Var.p0;
            if (co4Var != null) {
                co4Var.f(i, i2);
            } else {
                so8Var.N0 = i;
                so8Var.O0 = i2;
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

    public final void p(hh7 hh7Var) {
        long duration;
        vqb vqbVar = this.d;
        if (vqbVar != null) {
            vqbVar.j = true;
            if (hh7Var != null) {
                int i = hh7Var.K1;
                if (hh7Var.k != null) {
                    TLRPC.Document I0 = hh7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(hh7Var.k.attachPath)) {
                        gk4.I(i);
                        File M = gk4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            gk4.I(i);
                            M = gk4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                vqb vqbVar2 = this.d;
                                vqbVar2.y = null;
                                vqbVar2.z = null;
                                vqbVar2.A = null;
                                vqbVar2.B = null;
                                vqbVar2.D = 0L;
                                vqbVar2.C = 0L;
                                vqbVar2.E = 0.0f;
                                vqbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = hh7Var.k.attachPath;
                    }
                    vqb vqbVar3 = this.d;
                    vqbVar3.A = null;
                    vqbVar3.B = null;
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
                    vqb vqbVar4 = this.d;
                    vqbVar4.D = 0L;
                    if (vqbVar4.K) {
                        vqbVar4.D = (long) (vqbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            vqb vqbVar5 = ((rp2) obj).n;
                            if (vqbVar5 != null && vqbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    vqb vqbVar6 = this.d;
                    duration = vqbVar6.K ? getDuration() : vqbVar6.C;
                    bvd bvdVar = this.J;
                    int maxCount = bvdVar == null ? 1 : bvdVar.getMaxCount();
                    vqb vqbVar7 = this.d;
                    vqbVar7.F = vqbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            vqbVar.y = null;
            vqbVar.z = null;
            vqbVar.A = null;
            vqbVar.B = null;
            vqbVar.D = 0L;
            vqbVar.C = 0L;
            vqbVar.E = 0.0f;
            vqbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(vqb vqbVar, boolean z) {
        boolean z2;
        cke ckeVar = this.H;
        if (ckeVar != null) {
            ckeVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (vqbVar != null) {
            bvd bvdVar = this.J;
            boolean z3 = false;
            if (bvdVar != null) {
                String str = vqbVar.y;
                String str2 = vqbVar.A;
                String str3 = vqbVar.B;
                long j = vqbVar.C;
                long j2 = vqbVar.D;
                float f = vqbVar.E;
                float f2 = vqbVar.F;
                float f3 = vqbVar.G;
                if (!TextUtils.equals(bvdVar.S, str)) {
                    tud tudVar = bvdVar.e0;
                    if (tudVar != null) {
                        tudVar.a();
                        bvdVar.e0 = null;
                        bvdVar.b0 = false;
                    }
                    bvdVar.S = str;
                    bvdVar.v();
                }
                bvdVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                bvdVar.R = !isEmpty;
                if (isEmpty) {
                    bvdVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (bvdVar.R) {
                    bvdVar.V = j;
                    bvdVar.U = j2 - ((long) (j * f));
                    bvdVar.W = f;
                    bvdVar.a0 = f2;
                    bvdVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, bvdVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        bvdVar.Q0 = staticLayout;
                        bvdVar.R0 = staticLayout.getLineCount() > 0 ? bvdVar.Q0.getLineWidth(0) : 0.0f;
                        bvdVar.S0 = bvdVar.Q0.getLineCount() > 0 ? bvdVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        bvdVar.R0 = 0.0f;
                        bvdVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, bvdVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        bvdVar.U0 = staticLayout2;
                        bvdVar.V0 = staticLayout2.getLineCount() > 0 ? bvdVar.U0.getLineWidth(0) : 0.0f;
                        bvdVar.W0 = bvdVar.U0.getLineCount() > 0 ? bvdVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        bvdVar.V0 = 0.0f;
                        bvdVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    bvdVar.i0.g(bvdVar.R, true);
                }
                bvdVar.invalidate();
            } else {
                z2 = true;
            }
            if (vqbVar.y != null) {
                cke ckeVar2 = new cke();
                this.H = ckeVar2;
                ckeVar2.H = z2;
                ckeVar2.N = new yo4((Object) this, (byte) 29);
                ckeVar2.i0(Uri.fromFile(new File(vqbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (vqbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            nub nubVar = ((cub) this).G0;
            rtb rtbVar = nubVar.z1;
            if (rtbVar != null) {
                vqb vqbVar2 = nubVar.O1;
                if (vqbVar2 != null && vqbVar2.y != null) {
                    z3 = z2;
                }
                rtbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : an.q.y;
        vqb vqbVar = this.d;
        int i = vqbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || vqbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new dt0((Object) this, measuredHeight, (byte) 3).a(upg.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            vqb vqbVar2 = this.d;
            int i2 = vqbVar2.A0;
            this.b0 = i2;
            int i3 = vqbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            zhe zheVar = this.n;
            if (zheVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                co4 co4Var = zheVar.b;
                if (co4Var == null) {
                    zheVar.n = i4;
                    zheVar.r = i5;
                } else {
                    co4Var.f(i4, i5);
                }
            }
            so8 so8Var = this.s;
            if (so8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                co4 co4Var2 = so8Var.p0;
                if (co4Var2 != null) {
                    co4Var2.f(i6, i7);
                } else {
                    so8Var.N0 = i6;
                    so8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(vqb vqbVar, l6a l6aVar, boolean z) {
        cke ckeVar;
        if (vqbVar == null || vqbVar.o0 == null) {
            cke ckeVar2 = this.y;
            if (ckeVar2 != null) {
                ckeVar2.f0();
                this.y.l0();
                this.y = null;
            }
            bvd bvdVar = this.J;
            if (bvdVar != null) {
                bvdVar.setRoundNull(z);
            }
            this.x = null;
            an.r(this.O);
            return;
        }
        cke ckeVar3 = this.y;
        if (ckeVar3 != null) {
            ckeVar3.l0();
            this.y = null;
        }
        cke ckeVar4 = new cke();
        this.y = ckeVar4;
        ckeVar4.H = true;
        ckeVar4.N = new zk8(this, (byte) 6);
        this.y.i0(Uri.fromFile(vqbVar.o0), "other");
        b();
        this.x = l6aVar;
        if (l6aVar != null && (ckeVar = this.y) != null) {
            ckeVar.z0(l6aVar.z0);
        }
        this.J.t(vqbVar.o0.getAbsolutePath(), vqbVar.q0, vqbVar.r0, vqbVar.s0, vqbVar.t0, vqbVar.u0, z);
        y(true);
    }

    public void set(vqb vqbVar) {
        n(vqbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(sp2 sp2Var) {
        this.I = sp2Var;
    }

    public void setCropEditorDrawing(d83 d83Var) {
        if (this.E0 != d83Var) {
            this.E0 = d83Var;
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

    public void setVideoTimelineView(bvd bvdVar) {
        this.J = bvdVar;
        if (bvdVar != null) {
            bvdVar.setDelegate(new jc5(this, (byte) 20));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(vqb vqbVar, yob yobVar, long j) {
        ArrayList arrayList;
        uo0 uo0Var;
        if (vqbVar == null || vqbVar.v()) {
            cke ckeVar = this.e;
            if (ckeVar != null) {
                ckeVar.f0();
                this.e.l0();
                this.e = null;
            }
            e30 e30Var = this.L;
            if (e30Var == null || !e30Var.g) {
                zhe zheVar = this.n;
                if (zheVar != null) {
                    zheVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new m29(this, (byte) 6)).start();
                }
            } else {
                e30Var.a(null);
            }
            bvd bvdVar = this.J;
            if (bvdVar != null) {
                bvdVar.u(false, null, 1L, 0.0f);
            }
            an.r(this.O);
            if (yobVar != null) {
                an.h3(yobVar);
                return;
            }
            return;
        }
        cke ckeVar2 = this.e;
        if (ckeVar2 != null) {
            ckeVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        cke ckeVar3 = new cke();
        this.e = ckeVar3;
        ckeVar3.H = true;
        ckeVar3.N = new sg8(this, vqbVar, new Runnable[]{yobVar}, b);
        zhe zheVar2 = this.n;
        if (zheVar2 != null) {
            zheVar2.clearAnimation();
            zhe zheVar3 = this.n;
            co4 co4Var = zheVar3.b;
            if (co4Var != null) {
                co4Var.postRunnable(new ao4(co4Var, b2));
            }
            zheVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new zhe(this.e, getContext());
        this.K.e();
        zhe zheVar4 = this.n;
        po0 po0Var = vqbVar.u ? null : this.K;
        zheVar4.s = po0Var;
        co4 co4Var2 = zheVar4.b;
        if (co4Var2 != null && (uo0Var = co4Var2.M) != null) {
            po0 po0Var2 = uo0Var.t;
            if (po0Var2 != null && po0Var2.m != null) {
                po0Var2.m = null;
            }
            uo0Var.t = po0Var;
            if (po0Var != null && po0Var.m != uo0Var) {
                po0Var.m = uo0Var;
                po0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        e30 e30Var2 = this.L;
        if (e30Var2 == null || !e30Var2.g) {
            this.n.setAlpha(yobVar != null ? 1.0f : 0.0f);
            addView(this.n, hyg.e(-2, -2, 51));
        } else {
            e30Var2.a(this.n);
        }
        sh7 sh7Var = new sh7(this, (byte) 19);
        uqb uqbVar = vqbVar.d1;
        if (uqbVar != null) {
            sh7Var.a(uqbVar);
        } else if (!vqbVar.K || Build.VERSION.SDK_INT < 24) {
            uqb uqbVar2 = new uqb();
            vqbVar.d1 = uqbVar2;
            sh7Var.a(uqbVar2);
        } else {
            Utilities.e.b(new rqb(vqbVar, sh7Var, b));
        }
        File file = vqbVar.Z0;
        if (file == null) {
            file = vqbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        if (vqbVar.h) {
            j = (long) ((vqbVar.Z * vqbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = vqbVar.u && (arrayList = vqbVar.v) != null && arrayList.size() == 1 && ((hh7) vqbVar.v.get(0)).D == 5;
        bvd bvdVar2 = this.J;
        File file2 = vqbVar.Z0;
        if (file2 == null) {
            file2 = vqbVar.L;
        }
        bvdVar2.u(z, file2.getAbsolutePath(), getDuration(), vqbVar.P);
        this.J.setVideoLeft(vqbVar.Z);
        this.J.setVideoRight(vqbVar.a0);
        bvd bvdVar3 = this.J;
        if (bvdVar3 == null || j <= 0) {
            return;
        }
        bvdVar3.setProgress(j);
    }

    public final void u(vqb vqbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (vqbVar == null) {
            this.W = null;
            return;
        }
        long j = vqbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, vqbVar.a, j, vqbVar.y0);
        vqbVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        po0 po0Var = this.K;
        if (po0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                po0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                po0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                po0Var.f(createBitmap, true);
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
                f = izg.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                an.c4(this);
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
                                an.c4(this);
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
                        nub nubVar = ((cub) this).G0;
                        nubVar.s1.a(true, false, nubVar.m0);
                        nubVar.s1.b(nubVar.g1.getText());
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
            vqb vqbVar = this.d;
            if ((U < vqbVar.E || U > vqbVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            cke ckeVar = this.e;
            if (ckeVar == null) {
                ckeVar = this.y;
            }
            S = ckeVar.S();
            c0 = ckeVar.c0();
        }
        vqb vqbVar2 = this.d;
        float f = vqbVar2.F;
        float f2 = vqbVar2.E;
        float f3 = vqbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = vqbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (vqbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? q28.W4 : q28.E1)) {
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
        cke ckeVar = this.e;
        if (ckeVar != null) {
            ckeVar.t0(hashSet.isEmpty());
        }
        sp2 sp2Var = this.I;
        if (sp2Var != null) {
            sp2Var.setPlaying(hashSet.isEmpty());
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
            l6a l6aVar = this.x;
            if (l6aVar != null && !l6aVar.G0) {
                l6aVar.G0 = true;
                l6aVar.H0.g(true, true);
                l6aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            vqb vqbVar = this.d;
            if ((U < vqbVar.s0 || U > vqbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        vqb vqbVar2 = this.d;
        float f = vqbVar2.t0;
        float f2 = vqbVar2.s0;
        float f3 = vqbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = vqbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        l6a l6aVar2 = this.x;
        if (l6aVar2 != null && l6aVar2.G0 != z2) {
            l6aVar2.G0 = z2;
            l6aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? q28.W4 : q28.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
