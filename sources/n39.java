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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class n39 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public e83 E0;
    public rle H;
    public tp2 I;
    public owd J;
    public final po0 K;
    public final e30 L;
    public long M;
    public long N;
    public final m39 O;
    public final m39 P;
    public final m39 Q;
    public utb R;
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
    public urb d;
    public final Matrix d0;
    public rle e;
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
    public oje n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public sp8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public utb w;
    public final Matrix w0;
    public k7a x;
    public final Matrix x0;
    public rle y;
    public float y0;
    public boolean z0;

    public n39(Activity activity, po0 po0Var, e30 e30Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new m39(this, (byte) 1);
        this.O = new m39(this, (byte) 2);
        this.P = new m39(this, (byte) 3);
        this.Q = new m39(this, (byte) 4);
        this.T = new go(this, 0L, 350L, d93.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new go(this, 0L, 320L, d93.g);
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
            TLRPC.UserFull c2 = kq7.w1(i).c2(j);
            if (c2 != null) {
                wallPaper = c2.wallpaper;
            }
        } else {
            TLRPC.ChatFull P0 = kq7.w1(i).P0(-j);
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
        b64 b64Var;
        int[] iArr;
        mrd i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(fj2.h(wallPaper))) {
                return xb2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                b64Var = fj2.e(i).g(vsd.d(wallPaper.settings.emoticon));
                if (b64Var == null) {
                    return f(i, b64Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ord.Q0(string) == null || ord.Q0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ord.Q0(string2) == null || !ord.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                nrd nrdVar = ord.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (nrdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    nrd Q0 = !z ? ord.Q0(str2) : ord.Q0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = Q0.d;
                    SparseIntArray T0 = str3 == null ? ord.T0(null, str3, strArr) : ord.T0(new File(Q0.b), null, strArr);
                    iArr = ord.Zl;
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
                    jq2 G = ord.G(Q0, sparseIntArray, strArr[0], 0, true);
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
                iArr = ord.Zl;
                if (iArr != null) {
                }
                i2 = Q0.i(false);
                if (i2 == null) {
                }
                jq2 G2 = ord.G(Q0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) G2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        b64Var = null;
        if (b64Var == null) {
        }
    }

    public static Drawable f(int i, final b64 b64Var, final boolean z) {
        if (b64Var.m()) {
            ord.G(b64.d(z), b64Var.g(i, z ? 1 : 0), ((a64) b64Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = b64Var.g(i, z ? 1 : 0);
        int i2 = ord.ye;
        int i3 = g.get(i2, ord.v0(null, i2, false));
        int i4 = ord.ze;
        int i5 = g.get(i4, ord.v0(null, i4, false));
        int i6 = ord.Ae;
        int i7 = g.get(i6, ord.v0(null, i6, false));
        int i8 = ord.Be;
        int i9 = g.get(i8, ord.v0(null, i8, false));
        final zu7 zu7Var = new zu7();
        zu7Var.v(b64Var.k(z ? 1 : 0).settings.intensity, zu7Var.t);
        zu7Var.q(true, i3, i5, i7, i9);
        zu7Var.x(0);
        final int f = zu7Var.f();
        b64Var.o(z ? 1 : 0, new ResultCallback() { // from class: l39
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((f2f) pair.second).a;
                    b64 b64Var2 = b64.this;
                    if (longValue != b64Var2.i(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = b64Var2.k(z ? 1 : 0).settings.intensity;
                    zu7 zu7Var2 = zu7Var;
                    zu7Var2.v(i10, bitmap);
                    zu7Var2.w(f);
                    zu7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return zu7Var;
    }

    private void setupCollage(urb urbVar) {
        owd owdVar = this.J;
        if (owdVar != null) {
            owdVar.setCollage(urbVar != null ? urbVar.T : null);
        }
    }

    private void setupImage(urb urbVar) {
        Utilities.g.b(new wi8(this, urbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        rle rleVar = this.e;
        float f3 = 0.0f;
        if (rleVar != null) {
            if (!this.S) {
                urb urbVar = this.d;
                if (urbVar == null) {
                    f2 = 1.0f;
                } else if (!urbVar.Y) {
                    f2 = urbVar.P;
                }
                rleVar.B0(f2);
            }
            f2 = 0.0f;
            rleVar.B0(f2);
        }
        rle rleVar2 = this.y;
        if (rleVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                urb urbVar2 = this.d;
                f = urbVar2 != null ? urbVar2.u0 : 1.0f;
            }
            rleVar2.B0(f);
        }
        rle rleVar3 = this.H;
        if (rleVar3 != null) {
            if (!this.S) {
                urb urbVar3 = this.d;
                f3 = urbVar3 != null ? urbVar3.G : 1.0f;
            }
            rleVar3.B0(f3);
        }
        tp2 tp2Var = this.I;
        if (tp2Var != null) {
            tp2Var.setMuted(this.S);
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
        urb urbVar = this.d;
        fArr[0] = urbVar.k0;
        fArr[1] = urbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        urb urbVar2 = this.d;
        fArr[0] = urbVar2.k0 / 2.0f;
        fArr[1] = urbVar2.l0;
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
            float f = ((drawable instanceof zu7) && ((zu7) drawable).t == null) ? 0.0f : this.T.f(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && f < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - f) * 255.0f));
                urb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (f * 255.0f));
            urb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        e83 e83Var = this.E0;
        if (e83Var != null) {
            e83Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float e = this.j0.e(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    urb urbVar = this.d;
                    int i = urbVar.k0;
                    int i2 = urbVar.l0;
                    int i3 = urbVar.Q;
                    l17 l17Var = urbVar.m0;
                    if (((i3 + l17Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f2 = l17Var.e;
                    float f3 = l17Var.f;
                    float f4 = i;
                    float f5 = i2;
                    canvas2.clipRect(((-i) * f2) / 2.0f, ((-i2) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                    float f6 = this.d.m0.c;
                    canvas2.scale(f6, f6);
                    l17 l17Var2 = this.d.m0;
                    canvas2.translate(l17Var2.a * f4, l17Var2.b * f5);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    urb urbVar2 = this.d;
                    canvas2.translate((-urbVar2.k0) / 2.0f, (-urbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - e) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                urb urbVar3 = this.d;
                int i4 = urbVar3.k0;
                int i5 = urbVar3.l0;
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
        lvb lvbVar = ((bvb) this).G0;
        cvb cvbVar = lvbVar.g1;
        boolean z = false;
        if (cvbVar == null || !cvbVar.R1) {
            qp8 qp8Var = lvbVar.G1;
            s28 s28Var = qp8Var.M;
            if (qp8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    qp8Var.H = false;
                    qp8Var.I = System.currentTimeMillis();
                    qp8Var.J = motionEvent.getX();
                    qp8Var.K = motionEvent.getY();
                    sp8 sp8Var = qp8Var.x;
                    if (sp8Var != null) {
                        qp8Var.L = sp8Var.getEnhanceValue();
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
                    if (!qp8Var.H && System.currentTimeMillis() - qp8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(qp8Var.K - y) < Math.abs(qp8Var.J - x) && Math.abs(qp8Var.J - x) > an.e) {
                        qp8Var.H = true;
                        an.r(s28Var);
                        qp8Var.r = true;
                        qp8Var.invalidate();
                    }
                    if (qp8Var.H) {
                        float f = x - qp8Var.J;
                        if (qp8Var.x == null) {
                            qp8Var.y.run();
                        }
                        sp8 sp8Var2 = qp8Var.x;
                        if (sp8Var2 == null) {
                            qp8Var.H = false;
                        } else {
                            float enhanceValue = sp8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (an.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(qp8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (pxa.o() == 2 ? 5 : 10)) {
                                    an.c4(qp8Var);
                                    qp8Var.L = i;
                                }
                            } else {
                                try {
                                    qp8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                qp8Var.L = i;
                            }
                            qp8Var.x.setEnhanceValue(i);
                            sp8 sp8Var3 = qp8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((sp8Var3 == null ? 0.0f : sp8Var3.getEnhanceValue()) * 100.0f)), qp8Var.b, qp8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            qp8Var.f = staticLayout;
                            qp8Var.h = staticLayout.getLineCount() > 0 ? qp8Var.f.getLineWidth(0) : 0.0f;
                            qp8Var.n = qp8Var.f.getLineCount() > 0 ? qp8Var.f.getLineLeft(0) : 0.0f;
                            qp8Var.invalidate();
                        }
                    }
                    qp8Var.J = x;
                    qp8Var.K = y;
                } else if (action == 1 || action == 3) {
                    qp8Var.H = false;
                    qp8Var.I = -1L;
                    sp8 sp8Var4 = qp8Var.x;
                    if (sp8Var4 != null) {
                        qp8Var.L = sp8Var4.getEnhanceValue();
                    }
                    an.i3(s28Var, 600L);
                }
            } else if (qp8Var.r) {
                qp8Var.r = false;
                qp8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        urb urbVar;
        urb urbVar2;
        oje ojeVar = this.n;
        if (view == ojeVar && (urbVar2 = this.d) != null && urbVar2.u) {
            return false;
        }
        if ((view != ojeVar && view != this.r) || (urbVar = this.d) == null || urbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            urb urbVar3 = this.d;
            int i = urbVar3.k0;
            int i2 = urbVar3.l0;
            int i3 = urbVar3.Q;
            l17 l17Var = urbVar3.m0;
            if (((i3 + l17Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = l17Var.e;
            float f2 = l17Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            urb urbVar4 = this.d;
            canvas.translate((-urbVar4.k0) / 2.0f, (-urbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(qhe qheVar, View... viewArr) {
        oje ojeVar;
        int M = (int) (an.M(26.0f) * an.p);
        int M2 = (int) (an.M(30.33f) * an.p);
        int M3 = (int) (an.M(4.0f) * an.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (ojeVar = this.n) != null) {
                    r5[i] = ojeVar.getBitmap();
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
        Utilities.e.b(new yx2(M, M2, M3, r5, qheVar, (byte) 1));
    }

    public int getContentHeight() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 1;
        }
        return urbVar.l0;
    }

    public int getContentWidth() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 1;
        }
        return urbVar.k0;
    }

    public long getCurrentPosition() {
        rle rleVar = this.e;
        if (rleVar != null) {
            return rleVar.S();
        }
        rle rleVar2 = this.y;
        if (rleVar2 != null) {
            return rleVar2.S();
        }
        rle rleVar3 = this.H;
        if (rleVar3 != null) {
            return rleVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        urb urbVar = this.d;
        if (urbVar != null) {
            double d = urbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        rle rleVar = this.e;
        if (rleVar == null || rleVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        urb urbVar = this.d;
        if (urbVar == null) {
            return 0;
        }
        return urbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public oje getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        urb urbVar;
        return (this.I == null || (urbVar = this.d) == null || !urbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(urb urbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (urbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? an.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (urbVar.K) {
                Bitmap bitmap = urbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = urbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(urbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(urbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && urbVar.K && urbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = urbVar.Z0;
                        if (file == null) {
                            file = urbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        pq1 pq1Var = new pq1((Object) this, (Object) urbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = urbVar.K;
                        bitmapArr[0] = urb.q(pq1Var, measuredWidth, i, !z ? urbVar.Q : 0, !z);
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
        an.h3(new qb7(this, bitmapArr, urbVar, zArr, (byte) 25));
    }

    public final void l(urb urbVar) {
        this.d = urbVar;
        if (urbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (urbVar.K) {
            setupImage(urbVar);
            if (urbVar.A0 == 0 && urbVar.B0 == 0) {
                urbVar.y(new m39(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(urbVar);
            r();
        }
        a();
        u(urbVar);
        q(urbVar, false);
        s(urbVar, null, false);
    }

    public final void m(long j) {
        rle rleVar = this.e;
        if (rleVar != null) {
            rleVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            rle rleVar2 = this.y;
            if (rleVar2 != null) {
                rleVar2.p0(j, false);
            } else {
                rle rleVar3 = this.H;
                if (rleVar3 != null) {
                    rleVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(urb urbVar, lpb lpbVar, long j) {
        this.d = urbVar;
        byte b = 0;
        if (urbVar == null) {
            t(null, lpbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (urbVar.v()) {
            setupImage(null);
            t(null, lpbVar, j);
            setupCollage(urbVar);
        } else if (urbVar.K) {
            setupImage(urbVar);
            setupCollage(null);
            t(urbVar, lpbVar, j);
            if (urbVar.A0 == 0 && urbVar.B0 == 0) {
                urbVar.y(new m39(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, lpbVar, 0L);
            setupImage(urbVar);
            r();
        }
        a();
        u(urbVar);
        q(urbVar, false);
        s(urbVar, null, false);
    }

    public final void o(TextureView textureView, sp8 sp8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = sp8Var;
        this.r = textureView;
        if (sp8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            do4 do4Var = sp8Var.p0;
            if (do4Var != null) {
                do4Var.f(i, i2);
            } else {
                sp8Var.N0 = i;
                sp8Var.O0 = i2;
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

    public final void p(vh7 vh7Var) {
        long duration;
        urb urbVar = this.d;
        if (urbVar != null) {
            urbVar.j = true;
            if (vh7Var != null) {
                int i = vh7Var.K1;
                if (vh7Var.k != null) {
                    TLRPC.Document I0 = vh7Var.I0();
                    if (I0 != null && I0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = I0.id;
                        inputDocument.file_reference = I0.file_reference;
                        inputDocument.access_hash = I0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(vh7Var.k.attachPath)) {
                        hk4.I(i);
                        File M = hk4.M(I0, null, false, true);
                        if (M == null || !M.exists()) {
                            hk4.I(i);
                            M = hk4.M(I0, null, true, true);
                            if (M == null || !M.exists()) {
                                urb urbVar2 = this.d;
                                urbVar2.y = null;
                                urbVar2.z = null;
                                urbVar2.A = null;
                                urbVar2.B = null;
                                urbVar2.D = 0L;
                                urbVar2.C = 0L;
                                urbVar2.E = 0.0f;
                                urbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = M.getAbsolutePath();
                        }
                        this.d.y = M.getAbsolutePath();
                    } else {
                        this.d.y = vh7Var.k.attachPath;
                    }
                    urb urbVar3 = this.d;
                    urbVar3.A = null;
                    urbVar3.B = null;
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
                    urb urbVar4 = this.d;
                    urbVar4.D = 0L;
                    if (urbVar4.K) {
                        urbVar4.D = (long) (urbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            urb urbVar5 = ((sp2) obj).n;
                            if (urbVar5 != null && urbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    urb urbVar6 = this.d;
                    duration = urbVar6.K ? getDuration() : urbVar6.C;
                    owd owdVar = this.J;
                    int maxCount = owdVar == null ? 1 : owdVar.getMaxCount();
                    urb urbVar7 = this.d;
                    urbVar7.F = urbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            urbVar.y = null;
            urbVar.z = null;
            urbVar.A = null;
            urbVar.B = null;
            urbVar.D = 0L;
            urbVar.C = 0L;
            urbVar.E = 0.0f;
            urbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(urb urbVar, boolean z) {
        boolean z2;
        rle rleVar = this.H;
        if (rleVar != null) {
            rleVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (urbVar != null) {
            owd owdVar = this.J;
            boolean z3 = false;
            if (owdVar != null) {
                String str = urbVar.y;
                String str2 = urbVar.A;
                String str3 = urbVar.B;
                long j = urbVar.C;
                long j2 = urbVar.D;
                float f = urbVar.E;
                float f2 = urbVar.F;
                float f3 = urbVar.G;
                if (!TextUtils.equals(owdVar.S, str)) {
                    gwd gwdVar = owdVar.e0;
                    if (gwdVar != null) {
                        gwdVar.a();
                        owdVar.e0 = null;
                        owdVar.b0 = false;
                    }
                    owdVar.S = str;
                    owdVar.v();
                }
                owdVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                owdVar.R = !isEmpty;
                if (isEmpty) {
                    owdVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (owdVar.R) {
                    owdVar.V = j;
                    owdVar.U = j2 - ((long) (j * f));
                    owdVar.W = f;
                    owdVar.a0 = f2;
                    owdVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, owdVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        owdVar.Q0 = staticLayout;
                        owdVar.R0 = staticLayout.getLineCount() > 0 ? owdVar.Q0.getLineWidth(0) : 0.0f;
                        owdVar.S0 = owdVar.Q0.getLineCount() > 0 ? owdVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        owdVar.R0 = 0.0f;
                        owdVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, owdVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        owdVar.U0 = staticLayout2;
                        owdVar.V0 = staticLayout2.getLineCount() > 0 ? owdVar.U0.getLineWidth(0) : 0.0f;
                        owdVar.W0 = owdVar.U0.getLineCount() > 0 ? owdVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        owdVar.V0 = 0.0f;
                        owdVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    owdVar.i0.g(owdVar.R, true);
                }
                owdVar.invalidate();
            } else {
                z2 = true;
            }
            if (urbVar.y != null) {
                rle rleVar2 = new rle();
                this.H = rleVar2;
                rleVar2.H = z2;
                rleVar2.N = new zo4((Object) this, (byte) 29);
                rleVar2.i0(Uri.fromFile(new File(urbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (urbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            lvb lvbVar = ((bvb) this).G0;
            qub qubVar = lvbVar.z1;
            if (qubVar != null) {
                urb urbVar2 = lvbVar.O1;
                if (urbVar2 != null && urbVar2.y != null) {
                    z3 = z2;
                }
                qubVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : an.q.y;
        urb urbVar = this.d;
        int i = urbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || urbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new dt0((Object) this, measuredHeight, (byte) 3).a(irg.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            urb urbVar2 = this.d;
            int i2 = urbVar2.A0;
            this.b0 = i2;
            int i3 = urbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            oje ojeVar = this.n;
            if (ojeVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                do4 do4Var = ojeVar.b;
                if (do4Var == null) {
                    ojeVar.n = i4;
                    ojeVar.r = i5;
                } else {
                    do4Var.f(i4, i5);
                }
            }
            sp8 sp8Var = this.s;
            if (sp8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                do4 do4Var2 = sp8Var.p0;
                if (do4Var2 != null) {
                    do4Var2.f(i6, i7);
                } else {
                    sp8Var.N0 = i6;
                    sp8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(urb urbVar, k7a k7aVar, boolean z) {
        rle rleVar;
        if (urbVar == null || urbVar.o0 == null) {
            rle rleVar2 = this.y;
            if (rleVar2 != null) {
                rleVar2.f0();
                this.y.l0();
                this.y = null;
            }
            owd owdVar = this.J;
            if (owdVar != null) {
                owdVar.setRoundNull(z);
            }
            this.x = null;
            an.r(this.O);
            return;
        }
        rle rleVar3 = this.y;
        if (rleVar3 != null) {
            rleVar3.l0();
            this.y = null;
        }
        rle rleVar4 = new rle();
        this.y = rleVar4;
        rleVar4.H = true;
        rleVar4.N = new zl8(this, (byte) 6);
        this.y.i0(Uri.fromFile(urbVar.o0), "other");
        b();
        this.x = k7aVar;
        if (k7aVar != null && (rleVar = this.y) != null) {
            rleVar.z0(k7aVar.z0);
        }
        this.J.t(urbVar.o0.getAbsolutePath(), urbVar.q0, urbVar.r0, urbVar.s0, urbVar.t0, urbVar.u0, z);
        y(true);
    }

    public void set(urb urbVar) {
        n(urbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(tp2 tp2Var) {
        this.I = tp2Var;
    }

    public void setCropEditorDrawing(e83 e83Var) {
        if (this.E0 != e83Var) {
            this.E0 = e83Var;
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

    public void setVideoTimelineView(owd owdVar) {
        this.J = owdVar;
        if (owdVar != null) {
            owdVar.setDelegate(new kc5(this, (byte) 20));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(urb urbVar, lpb lpbVar, long j) {
        ArrayList arrayList;
        uo0 uo0Var;
        if (urbVar == null || urbVar.v()) {
            rle rleVar = this.e;
            if (rleVar != null) {
                rleVar.f0();
                this.e.l0();
                this.e = null;
            }
            e30 e30Var = this.L;
            if (e30Var == null || !e30Var.g) {
                oje ojeVar = this.n;
                if (ojeVar != null) {
                    ojeVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new m39(this, (byte) 6)).start();
                }
            } else {
                e30Var.a(null);
            }
            owd owdVar = this.J;
            if (owdVar != null) {
                owdVar.u(false, null, 1L, 0.0f);
            }
            an.r(this.O);
            if (lpbVar != null) {
                an.h3(lpbVar);
                return;
            }
            return;
        }
        rle rleVar2 = this.e;
        if (rleVar2 != null) {
            rleVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        rle rleVar3 = new rle();
        this.e = rleVar3;
        rleVar3.H = true;
        rleVar3.N = new sh8(this, urbVar, new Runnable[]{lpbVar}, b);
        oje ojeVar2 = this.n;
        if (ojeVar2 != null) {
            ojeVar2.clearAnimation();
            oje ojeVar3 = this.n;
            do4 do4Var = ojeVar3.b;
            if (do4Var != null) {
                do4Var.postRunnable(new bo4(do4Var, b2));
            }
            ojeVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new oje(this.e, getContext());
        this.K.e();
        oje ojeVar4 = this.n;
        po0 po0Var = urbVar.u ? null : this.K;
        ojeVar4.s = po0Var;
        do4 do4Var2 = ojeVar4.b;
        if (do4Var2 != null && (uo0Var = do4Var2.M) != null) {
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
            this.n.setAlpha(lpbVar != null ? 1.0f : 0.0f);
            addView(this.n, tzg.e(-2, -2, 51));
        } else {
            e30Var2.a(this.n);
        }
        gi7 gi7Var = new gi7(this, (byte) 19);
        trb trbVar = urbVar.d1;
        if (trbVar != null) {
            gi7Var.a(trbVar);
        } else if (!urbVar.K || Build.VERSION.SDK_INT < 24) {
            trb trbVar2 = new trb();
            urbVar.d1 = trbVar2;
            gi7Var.a(trbVar2);
        } else {
            Utilities.e.b(new qrb(urbVar, gi7Var, b));
        }
        File file = urbVar.Z0;
        if (file == null) {
            file = urbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        if (urbVar.h) {
            j = (long) ((urbVar.Z * urbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = urbVar.u && (arrayList = urbVar.v) != null && arrayList.size() == 1 && ((vh7) urbVar.v.get(0)).D == 5;
        owd owdVar2 = this.J;
        File file2 = urbVar.Z0;
        if (file2 == null) {
            file2 = urbVar.L;
        }
        owdVar2.u(z, file2.getAbsolutePath(), getDuration(), urbVar.P);
        this.J.setVideoLeft(urbVar.Z);
        this.J.setVideoRight(urbVar.a0);
        owd owdVar3 = this.J;
        if (owdVar3 == null || j <= 0) {
            return;
        }
        owdVar3.setProgress(j);
    }

    public final void u(urb urbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (urbVar == null) {
            this.W = null;
            return;
        }
        long j = urbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, urbVar.a, j, urbVar.y0);
        urbVar.x0 = d;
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
                f = w0h.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                        lvb lvbVar = ((bvb) this).G0;
                        lvbVar.s1.a(true, false, lvbVar.m0);
                        lvbVar.s1.b(lvbVar.g1.getText());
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
            urb urbVar = this.d;
            if ((U < urbVar.E || U > urbVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            rle rleVar = this.e;
            if (rleVar == null) {
                rleVar = this.y;
            }
            S = rleVar.S();
            c0 = rleVar.c0();
        }
        urb urbVar2 = this.d;
        float f = urbVar2.F;
        float f2 = urbVar2.E;
        float f3 = urbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = urbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (urbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? e38.W4 : e38.E1)) {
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
        rle rleVar = this.e;
        if (rleVar != null) {
            rleVar.t0(hashSet.isEmpty());
        }
        tp2 tp2Var = this.I;
        if (tp2Var != null) {
            tp2Var.setPlaying(hashSet.isEmpty());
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
            k7a k7aVar = this.x;
            if (k7aVar != null && !k7aVar.G0) {
                k7aVar.G0 = true;
                k7aVar.H0.g(true, true);
                k7aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            urb urbVar = this.d;
            if ((U < urbVar.s0 || U > urbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        urb urbVar2 = this.d;
        float f = urbVar2.t0;
        float f2 = urbVar2.s0;
        float f3 = urbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = urbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        k7a k7aVar2 = this.x;
        if (k7aVar2 != null && k7aVar2.G0 != z2) {
            k7aVar2.G0 = z2;
            k7aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? e38.W4 : e38.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
