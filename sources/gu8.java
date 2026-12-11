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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class gu8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public s53 B0;
    public tnc E;
    public kn2 F;
    public t0c G;
    public final cn0 H;
    public final v10 I;
    public long J;
    public long K;
    public final eu8 L;
    public final eu8 M;
    public final eu8 N;
    public jib O;
    public boolean P;
    public final fn Q;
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
    public kgb d;
    public float d0;
    public tnc e;
    public float e0;
    public int f;
    public boolean f0;
    public final fn g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public smc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public ng8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public jib w;
    public boolean w0;
    public ex9 x;
    public boolean x0;
    public tnc y;
    public long y0;
    public Runnable z0;

    public gu8(Activity activity, cn0 cn0Var, v10 v10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new eu8(this, (byte) 1);
        this.L = new eu8(this, (byte) 2);
        this.M = new eu8(this, (byte) 3);
        this.N = new eu8(this, (byte) 4);
        this.Q = new fn(this, 0L, 350L, r63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new fn(this, 0L, 320L, r63.g);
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
        paint.setStrokeWidth(am.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(am.M(3.0f), 0.0f, am.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = li7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = li7.s1(i).N0(-j);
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
        p14 p14Var;
        int[] iArr;
        hwb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(yg2.h(wallPaper))) {
                return ba2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                p14Var = yg2.e(i).g(mxb.d(wallPaper.settings.emoticon));
                if (p14Var == null) {
                    return f(i, p14Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (jwb.P0(string) == null || jwb.P0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string2) == null || !jwb.P0(string2).o()) {
                    string2 = "Dark Blue";
                }
                iwb iwbVar = jwb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (iwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    iwb P0 = !z ? jwb.P0(str2) : jwb.P0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = P0.d;
                    SparseIntArray S0 = str3 == null ? jwb.S0(null, str3, strArr) : jwb.S0(new File(P0.b), null, strArr);
                    iArr = jwb.fm;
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
                    ao2 I = jwb.I(P0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) I.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) I.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = P0.d;
                if (str32 == null) {
                }
                iArr = jwb.fm;
                if (iArr != null) {
                }
                i2 = P0.i(false);
                if (i2 == null) {
                }
                ao2 I2 = jwb.I(P0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        p14Var = null;
        if (p14Var == null) {
        }
    }

    public static Drawable f(int i, final p14 p14Var, final boolean z) {
        if (p14Var.l()) {
            jwb.I(p14.d(z), p14Var.g(i, z ? 1 : 0), ((o14) p14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = p14Var.g(i, z ? 1 : 0);
        int i2 = jwb.Ee;
        int i3 = g.get(i2, jwb.x0(null, i2, false));
        int i4 = jwb.Fe;
        int i5 = g.get(i4, jwb.x0(null, i4, false));
        int i6 = jwb.Ge;
        int i7 = g.get(i6, jwb.x0(null, i6, false));
        int i8 = jwb.He;
        int i9 = g.get(i8, jwb.x0(null, i8, false));
        final xm7 xm7Var = new xm7();
        xm7Var.u(p14Var.j(z ? 1 : 0).settings.intensity, xm7Var.t);
        xm7Var.p(true, i3, i5, i7, i9);
        xm7Var.w(0);
        final int e = xm7Var.e();
        p14Var.n(z ? 1 : 0, new ResultCallback() { // from class: du8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((u3d) pair.second).a;
                    p14 p14Var2 = p14.this;
                    if (longValue != p14Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = p14Var2.j(z ? 1 : 0).settings.intensity;
                    xm7 xm7Var2 = xm7Var;
                    xm7Var2.u(i10, bitmap);
                    xm7Var2.v(e);
                    xm7Var2.t(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return xm7Var;
    }

    private void setupCollage(kgb kgbVar) {
        t0c t0cVar = this.G;
        if (t0cVar != null) {
            t0cVar.setCollage(kgbVar != null ? kgbVar.T : null);
        }
    }

    private void setupImage(kgb kgbVar) {
        Utilities.g.b(new bk8(this, kgbVar, (byte) 9));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        tnc tncVar = this.e;
        float f3 = 0.0f;
        if (tncVar != null) {
            if (!this.P) {
                kgb kgbVar = this.d;
                if (kgbVar == null) {
                    f2 = 1.0f;
                } else if (!kgbVar.Y) {
                    f2 = kgbVar.P;
                }
                tncVar.A0(f2);
            }
            f2 = 0.0f;
            tncVar.A0(f2);
        }
        tnc tncVar2 = this.y;
        if (tncVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                kgb kgbVar2 = this.d;
                f = kgbVar2 != null ? kgbVar2.u0 : 1.0f;
            }
            tncVar2.A0(f);
        }
        tnc tncVar3 = this.E;
        if (tncVar3 != null) {
            if (!this.P) {
                kgb kgbVar3 = this.d;
                f3 = kgbVar3 != null ? kgbVar3.G : 1.0f;
            }
            tncVar3.A0(f3);
        }
        kn2 kn2Var = this.F;
        if (kn2Var != null) {
            kn2Var.setMuted(this.P);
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
        kgb kgbVar = this.d;
        fArr[0] = kgbVar.k0;
        fArr[1] = kgbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        kgb kgbVar2 = this.d;
        fArr[0] = kgbVar2.k0 / 2.0f;
        fArr[1] = kgbVar2.l0;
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
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, am.M(12.0f), am.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof xm7) && ((xm7) drawable).t == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                kgb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            kgb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        s53 s53Var = this.B0;
        if (s53Var != null) {
            s53Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    kgb kgbVar = this.d;
                    int i = kgbVar.k0;
                    int i2 = kgbVar.l0;
                    int i3 = kgbVar.Q;
                    nt6 nt6Var = kgbVar.m0;
                    if (((i3 + nt6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = nt6Var.e;
                    float f2 = nt6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    nt6 nt6Var2 = this.d.m0;
                    canvas2.translate(nt6Var2.a * f3, nt6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    kgb kgbVar2 = this.d;
                    canvas2.translate((-kgbVar2.k0) / 2.0f, (-kgbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                kgb kgbVar3 = this.d;
                int i4 = kgbVar3.k0;
                int i5 = kgbVar3.l0;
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
        bkb bkbVar = ((qjb) this).D0;
        rjb rjbVar = bkbVar.d1;
        boolean z = false;
        if (rjbVar == null || !rjbVar.O1) {
            lg8 lg8Var = bkbVar.D1;
            w48 w48Var = lg8Var.J;
            if (lg8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    lg8Var.E = false;
                    lg8Var.F = System.currentTimeMillis();
                    lg8Var.G = motionEvent.getX();
                    lg8Var.H = motionEvent.getY();
                    ng8 ng8Var = lg8Var.x;
                    if (ng8Var != null) {
                        lg8Var.I = ng8Var.getEnhanceValue();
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
                    if (!lg8Var.E && System.currentTimeMillis() - lg8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(lg8Var.H - y) < Math.abs(lg8Var.G - x) && Math.abs(lg8Var.G - x) > am.e) {
                        lg8Var.E = true;
                        am.r(w48Var);
                        lg8Var.r = true;
                        lg8Var.invalidate();
                    }
                    if (lg8Var.E) {
                        float f = x - lg8Var.G;
                        if (lg8Var.x == null) {
                            lg8Var.y.run();
                        }
                        ng8 ng8Var2 = lg8Var.x;
                        if (ng8Var2 == null) {
                            lg8Var.E = false;
                        } else {
                            float enhanceValue = ng8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (am.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(lg8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (uma.o() == 2 ? 5 : 10)) {
                                    am.Z3(lg8Var);
                                    lg8Var.I = i;
                                }
                            } else {
                                try {
                                    lg8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                lg8Var.I = i;
                            }
                            lg8Var.x.setEnhanceValue(i);
                            ng8 ng8Var3 = lg8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ng8Var3 == null ? 0.0f : ng8Var3.getEnhanceValue()) * 100.0f)), lg8Var.b, lg8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            lg8Var.f = staticLayout;
                            lg8Var.h = staticLayout.getLineCount() > 0 ? lg8Var.f.getLineWidth(0) : 0.0f;
                            lg8Var.n = lg8Var.f.getLineCount() > 0 ? lg8Var.f.getLineLeft(0) : 0.0f;
                            lg8Var.invalidate();
                        }
                    }
                    lg8Var.G = x;
                    lg8Var.H = y;
                } else if (action == 1 || action == 3) {
                    lg8Var.E = false;
                    lg8Var.F = -1L;
                    ng8 ng8Var4 = lg8Var.x;
                    if (ng8Var4 != null) {
                        lg8Var.I = ng8Var4.getEnhanceValue();
                    }
                    am.g3(w48Var, 600L);
                }
            } else if (lg8Var.r) {
                lg8Var.r = false;
                lg8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kgb kgbVar;
        kgb kgbVar2;
        smc smcVar = this.n;
        if (view == smcVar && (kgbVar2 = this.d) != null && kgbVar2.u) {
            return false;
        }
        if ((view != smcVar && view != this.r) || (kgbVar = this.d) == null || kgbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            kgb kgbVar3 = this.d;
            int i = kgbVar3.k0;
            int i2 = kgbVar3.l0;
            int i3 = kgbVar3.Q;
            nt6 nt6Var = kgbVar3.m0;
            if (((i3 + nt6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = nt6Var.e;
            float f2 = nt6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            kgb kgbVar4 = this.d;
            canvas.translate((-kgbVar4.k0) / 2.0f, (-kgbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(xkc xkcVar, View... viewArr) {
        smc smcVar;
        int M = (int) (am.M(26.0f) * am.p);
        int M2 = (int) (am.M(30.33f) * am.p);
        int M3 = (int) (am.M(4.0f) * am.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (smcVar = this.n) != null) {
                    r5[i] = smcVar.getBitmap();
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
        Utilities.e.b(new mv2(M, M2, M3, r5, xkcVar, (byte) 1));
    }

    public int getContentHeight() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 1;
        }
        return kgbVar.l0;
    }

    public int getContentWidth() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 1;
        }
        return kgbVar.k0;
    }

    public long getCurrentPosition() {
        tnc tncVar = this.e;
        if (tncVar != null) {
            return tncVar.S();
        }
        tnc tncVar2 = this.y;
        if (tncVar2 != null) {
            return tncVar2.S();
        }
        tnc tncVar3 = this.E;
        if (tncVar3 != null) {
            return tncVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        kgb kgbVar = this.d;
        if (kgbVar != null) {
            double d = kgbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        tnc tncVar = this.e;
        if (tncVar == null || tncVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        kgb kgbVar = this.d;
        if (kgbVar == null) {
            return 0;
        }
        return kgbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public smc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        kgb kgbVar;
        return (this.F == null || (kgbVar = this.d) == null || !kgbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(kgb kgbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (kgbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? am.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (kgbVar.K) {
                Bitmap bitmap = kgbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = kgbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(kgbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(kgbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && kgbVar.K && kgbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = kgbVar.Z0;
                        if (file == null) {
                            file = kgbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        hp1 hp1Var = new hp1((Object) this, (Object) kgbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = kgbVar.K;
                        bitmapArr[0] = kgb.q(hp1Var, measuredWidth, i, !z ? kgbVar.Q : 0, !z);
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
        am.f3(new u37(this, bitmapArr, kgbVar, zArr, (byte) 25));
    }

    public final void l(kgb kgbVar) {
        this.d = kgbVar;
        if (kgbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (kgbVar.K) {
            setupImage(kgbVar);
            if (kgbVar.A0 == 0 && kgbVar.B0 == 0) {
                kgbVar.y(new ok8((qjb) this, (byte) 15));
            } else {
                r();
            }
        } else {
            setupImage(kgbVar);
            r();
        }
        a();
        u(kgbVar);
        q(kgbVar, false);
        s(kgbVar, null, false);
    }

    public final void m(long j) {
        tnc tncVar = this.e;
        if (tncVar != null) {
            tncVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            tnc tncVar2 = this.y;
            if (tncVar2 != null) {
                tncVar2.p0(j, false);
            } else {
                tnc tncVar3 = this.E;
                if (tncVar3 != null) {
                    tncVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(kgb kgbVar, sdb sdbVar, long j) {
        this.d = kgbVar;
        byte b = 0;
        if (kgbVar == null) {
            t(null, sdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (kgbVar.v()) {
            setupImage(null);
            t(null, sdbVar, j);
            setupCollage(kgbVar);
        } else if (kgbVar.K) {
            setupImage(kgbVar);
            setupCollage(null);
            t(kgbVar, sdbVar, j);
            if (kgbVar.A0 == 0 && kgbVar.B0 == 0) {
                kgbVar.y(new eu8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, sdbVar, 0L);
            setupImage(kgbVar);
            r();
        }
        a();
        u(kgbVar);
        q(kgbVar, false);
        s(kgbVar, null, false);
    }

    public final void o(TextureView textureView, ng8 ng8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ng8Var;
        this.r = textureView;
        if (ng8Var != null) {
            int i = this.V;
            int i2 = this.W;
            cj4 cj4Var = ng8Var.m0;
            if (cj4Var != null) {
                cj4Var.f(i, i2);
            } else {
                ng8Var.K0 = i;
                ng8Var.L0 = i2;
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

    public final void p(ca7 ca7Var) {
        long duration;
        kgb kgbVar = this.d;
        if (kgbVar != null) {
            kgbVar.j = true;
            if (ca7Var != null) {
                int i = ca7Var.K1;
                if (ca7Var.k != null) {
                    TLRPC.Document F0 = ca7Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(ca7Var.k.attachPath)) {
                        gf4.H(i);
                        File L = gf4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            gf4.H(i);
                            L = gf4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                kgb kgbVar2 = this.d;
                                kgbVar2.y = null;
                                kgbVar2.z = null;
                                kgbVar2.A = null;
                                kgbVar2.B = null;
                                kgbVar2.D = 0L;
                                kgbVar2.C = 0L;
                                kgbVar2.E = 0.0f;
                                kgbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = ca7Var.k.attachPath;
                    }
                    kgb kgbVar3 = this.d;
                    kgbVar3.A = null;
                    kgbVar3.B = null;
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
                    kgb kgbVar4 = this.d;
                    kgbVar4.D = 0L;
                    if (kgbVar4.K) {
                        kgbVar4.D = (long) (kgbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            kgb kgbVar5 = ((jn2) obj).n;
                            if (kgbVar5 != null && kgbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    kgb kgbVar6 = this.d;
                    duration = kgbVar6.K ? getDuration() : kgbVar6.C;
                    t0c t0cVar = this.G;
                    int maxCount = t0cVar == null ? 1 : t0cVar.getMaxCount();
                    kgb kgbVar7 = this.d;
                    kgbVar7.F = kgbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            kgbVar.y = null;
            kgbVar.z = null;
            kgbVar.A = null;
            kgbVar.B = null;
            kgbVar.D = 0L;
            kgbVar.C = 0L;
            kgbVar.E = 0.0f;
            kgbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(kgb kgbVar, boolean z) {
        boolean z2;
        tnc tncVar = this.E;
        if (tncVar != null) {
            tncVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (kgbVar != null) {
            t0c t0cVar = this.G;
            boolean z3 = false;
            z3 = false;
            if (t0cVar != null) {
                String str = kgbVar.y;
                String str2 = kgbVar.A;
                String str3 = kgbVar.B;
                long j = kgbVar.C;
                long j2 = kgbVar.D;
                float f = kgbVar.E;
                float f2 = kgbVar.F;
                float f3 = kgbVar.G;
                if (!TextUtils.equals(t0cVar.P, str)) {
                    m0c m0cVar = t0cVar.b0;
                    if (m0cVar != null) {
                        m0cVar.a();
                        t0cVar.b0 = null;
                        t0cVar.V = false;
                    }
                    t0cVar.P = str;
                    t0cVar.p();
                }
                t0cVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                t0cVar.O = !isEmpty;
                if (isEmpty) {
                    t0cVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (t0cVar.O) {
                    t0cVar.S = j;
                    t0cVar.R = j2 - ((long) (j * f));
                    t0cVar.T = f;
                    t0cVar.U = f2;
                    t0cVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, t0cVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        t0cVar.N0 = staticLayout;
                        t0cVar.O0 = staticLayout.getLineCount() > 0 ? t0cVar.N0.getLineWidth(0) : 0.0f;
                        t0cVar.P0 = t0cVar.N0.getLineCount() > 0 ? t0cVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        t0cVar.O0 = 0.0f;
                        t0cVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, t0cVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        t0cVar.R0 = staticLayout2;
                        t0cVar.S0 = staticLayout2.getLineCount() > 0 ? t0cVar.R0.getLineWidth(0) : 0.0f;
                        t0cVar.T0 = t0cVar.R0.getLineCount() > 0 ? t0cVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        t0cVar.S0 = 0.0f;
                        t0cVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    t0cVar.f0.f(t0cVar.O, true);
                }
                t0cVar.invalidate();
            } else {
                z2 = true;
            }
            if (kgbVar.y != null) {
                tnc tncVar2 = new tnc();
                this.E = tncVar2;
                tncVar2.E = z2;
                tncVar2.K = new fu8(this, z3 ? (byte) 1 : (byte) 0);
                tncVar2.i0(Uri.fromFile(new File(kgbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (kgbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            bkb bkbVar = ((qjb) this).D0;
            fjb fjbVar = bkbVar.w1;
            if (fjbVar != null) {
                kgb kgbVar2 = bkbVar.L1;
                if (kgbVar2 != null && kgbVar2.y != null) {
                    z3 = z2;
                }
                fjbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : am.q.y;
        kgb kgbVar = this.d;
        int i = kgbVar.A0;
        Paint paint = this.U;
        if (i == 0 || kgbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new sr0((Object) this, measuredHeight, (byte) 4).a(ese.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            kgb kgbVar2 = this.d;
            int i2 = kgbVar2.A0;
            this.V = i2;
            int i3 = kgbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            smc smcVar = this.n;
            if (smcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                cj4 cj4Var = smcVar.b;
                if (cj4Var == null) {
                    smcVar.n = i4;
                    smcVar.r = i5;
                } else {
                    cj4Var.f(i4, i5);
                }
            }
            ng8 ng8Var = this.s;
            if (ng8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                cj4 cj4Var2 = ng8Var.m0;
                if (cj4Var2 != null) {
                    cj4Var2.f(i6, i7);
                } else {
                    ng8Var.K0 = i6;
                    ng8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(kgb kgbVar, ex9 ex9Var, boolean z) {
        tnc tncVar;
        if (kgbVar == null || kgbVar.o0 == null) {
            tnc tncVar2 = this.y;
            if (tncVar2 != null) {
                tncVar2.f0();
                this.y.l0();
                this.y = null;
            }
            t0c t0cVar = this.G;
            if (t0cVar != null) {
                t0cVar.setRoundNull(z);
            }
            this.x = null;
            am.r(this.L);
            return;
        }
        tnc tncVar3 = this.y;
        if (tncVar3 != null) {
            tncVar3.l0();
            this.y = null;
        }
        tnc tncVar4 = new tnc();
        this.y = tncVar4;
        tncVar4.E = true;
        tncVar4.K = new w64((Object) this, (byte) 28);
        this.y.i0(Uri.fromFile(kgbVar.o0), "other");
        b();
        this.x = ex9Var;
        if (ex9Var != null && (tncVar = this.y) != null) {
            tncVar.z0(ex9Var.w0);
        }
        this.G.n(kgbVar.o0.getAbsolutePath(), kgbVar.q0, kgbVar.r0, kgbVar.s0, kgbVar.t0, kgbVar.u0, z);
        y(true);
    }

    public void set(kgb kgbVar) {
        n(kgbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(kn2 kn2Var) {
        this.F = kn2Var;
    }

    public void setCropEditorDrawing(s53 s53Var) {
        if (this.B0 != s53Var) {
            this.B0 = s53Var;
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

    public void setVideoTimelineView(t0c t0cVar) {
        this.G = t0cVar;
        if (t0cVar != null) {
            t0cVar.setDelegate(new av4(this));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(kgb kgbVar, sdb sdbVar, long j) {
        ArrayList arrayList;
        hn0 hn0Var;
        byte b = 5;
        if (kgbVar == null || kgbVar.v()) {
            tnc tncVar = this.e;
            if (tncVar != null) {
                tncVar.f0();
                this.e.l0();
                this.e = null;
            }
            v10 v10Var = this.I;
            if (v10Var == null || !v10Var.g) {
                smc smcVar = this.n;
                if (smcVar != null) {
                    smcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new eu8(this, b)).start();
                }
            } else {
                v10Var.a(null);
            }
            t0c t0cVar = this.G;
            if (t0cVar != null) {
                t0cVar.o(false, null, 1L, 0.0f);
            }
            am.r(this.L);
            if (sdbVar != null) {
                am.f3(sdbVar);
                return;
            }
            return;
        }
        tnc tncVar2 = this.e;
        if (tncVar2 != null) {
            tncVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        tnc tncVar3 = new tnc();
        this.e = tncVar3;
        tncVar3.E = true;
        tncVar3.K = new wo3(this, kgbVar, new Runnable[]{sdbVar});
        smc smcVar2 = this.n;
        if (smcVar2 != null) {
            smcVar2.clearAnimation();
            smc smcVar3 = this.n;
            cj4 cj4Var = smcVar3.b;
            if (cj4Var != null) {
                cj4Var.postRunnable(new aj4(cj4Var, b3));
            }
            smcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new smc(this.e, getContext());
        this.H.e();
        smc smcVar4 = this.n;
        cn0 cn0Var = kgbVar.u ? null : this.H;
        smcVar4.s = cn0Var;
        cj4 cj4Var2 = smcVar4.b;
        if (cj4Var2 != null && (hn0Var = cj4Var2.J) != null) {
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
            this.n.setAlpha(sdbVar != null ? 1.0f : 0.0f);
            addView(this.n, b1f.e(-2, -2, 51));
        } else {
            v10Var2.a(this.n);
        }
        vn7 vn7Var = new vn7(this, (byte) 17);
        jgb jgbVar = kgbVar.d1;
        if (jgbVar != null) {
            vn7Var.a(jgbVar);
        } else if (!kgbVar.K || Build.VERSION.SDK_INT < 24) {
            jgb jgbVar2 = new jgb();
            kgbVar.d1 = jgbVar2;
            vn7Var.a(jgbVar2);
        } else {
            Utilities.e.b(new ggb(kgbVar, vn7Var, b2));
        }
        File file = kgbVar.Z0;
        if (file == null) {
            file = kgbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = kgbVar.h ? (long) ((kgbVar.Z * kgbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = kgbVar.u && (arrayList = kgbVar.v) != null && arrayList.size() == 1 && ((ca7) kgbVar.v.get(0)).D == 5;
        t0c t0cVar2 = this.G;
        File file2 = kgbVar.Z0;
        if (file2 == null) {
            file2 = kgbVar.L;
        }
        t0cVar2.o(z, file2.getAbsolutePath(), getDuration(), kgbVar.P);
        this.G.setVideoLeft(kgbVar.Z);
        this.G.setVideoRight(kgbVar.a0);
        t0c t0cVar3 = this.G;
        if (t0cVar3 == null || j2 <= 0) {
            return;
        }
        t0cVar3.setProgress(j2);
    }

    public final void u(kgb kgbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (kgbVar == null) {
            this.T = null;
            return;
        }
        long j = kgbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, kgbVar.a, j, kgbVar.y0);
        kgbVar.x0 = d;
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
                f = e2f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                am.Z3(this);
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
                                am.Z3(this);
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
                        bkb bkbVar = ((qjb) this).D0;
                        bkbVar.p1.a(true, false, bkbVar.j0);
                        bkbVar.p1.b(bkbVar.d1.getText());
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
            kgb kgbVar = this.d;
            if ((U < kgbVar.E || U > kgbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            tnc tncVar = this.e;
            if (tncVar == null) {
                tncVar = this.y;
            }
            S = tncVar.S();
            c0 = tncVar.c0();
        }
        kgb kgbVar2 = this.d;
        float f = kgbVar2.F;
        float f2 = kgbVar2.E;
        float f3 = kgbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = kgbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (kgbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? ru7.W4 : ru7.E1)) {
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
        tnc tncVar = this.e;
        if (tncVar != null) {
            tncVar.t0(hashSet.isEmpty());
        }
        kn2 kn2Var = this.F;
        if (kn2Var != null) {
            kn2Var.setPlaying(hashSet.isEmpty());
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
            ex9 ex9Var = this.x;
            if (ex9Var != null && !ex9Var.D0) {
                ex9Var.D0 = true;
                ex9Var.E0.f(true, true);
                ex9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            kgb kgbVar = this.d;
            if ((U < kgbVar.s0 || U > kgbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        kgb kgbVar2 = this.d;
        float f = kgbVar2.t0;
        float f2 = kgbVar2.s0;
        float f3 = kgbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = kgbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        ex9 ex9Var2 = this.x;
        if (ex9Var2 != null && ex9Var2.D0 != z2) {
            ex9Var2.D0 = z2;
            ex9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? ru7.W4 : ru7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
