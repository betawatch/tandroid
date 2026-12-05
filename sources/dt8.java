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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class dt8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public k53 B0;
    public bnc E;
    public bn2 F;
    public xzb G;
    public final rm0 H;
    public final m10 I;
    public long J;
    public long K;
    public final bt8 L;
    public final bt8 M;
    public final bt8 N;
    public khb O;
    public boolean P;
    public final um Q;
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
    public lfb d;
    public float d0;
    public bnc e;
    public float e0;
    public int f;
    public boolean f0;
    public final um g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public amc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public kf8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public khb w;
    public boolean w0;
    public gw9 x;
    public boolean x0;
    public bnc y;
    public long y0;
    public Runnable z0;

    public dt8(Activity activity, rm0 rm0Var, m10 m10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new bt8(this, (byte) 1);
        this.L = new bt8(this, (byte) 2);
        this.M = new bt8(this, (byte) 3);
        this.N = new bt8(this, (byte) 4);
        this.Q = new um(this, 0L, 350L, j63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new um(this, 0L, 320L, j63.g);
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
        this.H = rm0Var;
        this.I = m10Var;
        paint.setStrokeWidth(pl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(pl.M(3.0f), 0.0f, pl.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = kh7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = kh7.s1(i).N0(-j);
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
        i14 i14Var;
        int[] iArr;
        jvb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(qg2.h(wallPaper))) {
                return u92.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                i14Var = qg2.e(i).g(owb.d(wallPaper.settings.emoticon));
                if (i14Var == null) {
                    return f(i, i14Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (lvb.O0(string) == null || lvb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                kvb kvbVar = lvb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    kvb O0 = !z ? lvb.O0(str2) : lvb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? lvb.R0(null, str3, strArr) : lvb.R0(new File(O0.b), null, strArr);
                    iArr = lvb.hm;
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
                    rn2 I = lvb.I(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = lvb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                rn2 I2 = lvb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        i14Var = null;
        if (i14Var == null) {
        }
    }

    public static Drawable f(int i, final i14 i14Var, final boolean z) {
        if (i14Var.l()) {
            lvb.I(i14.d(z), i14Var.g(i, z ? 1 : 0), ((h14) i14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = i14Var.g(i, z ? 1 : 0);
        int i2 = lvb.Ee;
        int i3 = g.get(i2, lvb.w0(null, i2, false));
        int i4 = lvb.Fe;
        int i5 = g.get(i4, lvb.w0(null, i4, false));
        int i6 = lvb.Ge;
        int i7 = g.get(i6, lvb.w0(null, i6, false));
        int i8 = lvb.He;
        int i9 = g.get(i8, lvb.w0(null, i8, false));
        final yl7 yl7Var = new yl7();
        yl7Var.u(i14Var.j(z ? 1 : 0).settings.intensity, yl7Var.t);
        yl7Var.p(true, i3, i5, i7, i9);
        yl7Var.w(0);
        final int e = yl7Var.e();
        i14Var.n(z ? 1 : 0, new ResultCallback() { // from class: at8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((c3d) pair.second).a;
                    i14 i14Var2 = i14.this;
                    if (longValue != i14Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = i14Var2.j(z ? 1 : 0).settings.intensity;
                    yl7 yl7Var2 = yl7Var;
                    yl7Var2.u(i10, bitmap);
                    yl7Var2.v(e);
                    yl7Var2.t(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return yl7Var;
    }

    private void setupCollage(lfb lfbVar) {
        xzb xzbVar = this.G;
        if (xzbVar != null) {
            xzbVar.setCollage(lfbVar != null ? lfbVar.T : null);
        }
    }

    private void setupImage(lfb lfbVar) {
        Utilities.g.b(new ro8(this, lfbVar, (byte) 6));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bnc bncVar = this.e;
        float f3 = 0.0f;
        if (bncVar != null) {
            if (!this.P) {
                lfb lfbVar = this.d;
                if (lfbVar == null) {
                    f2 = 1.0f;
                } else if (!lfbVar.Y) {
                    f2 = lfbVar.P;
                }
                bncVar.A0(f2);
            }
            f2 = 0.0f;
            bncVar.A0(f2);
        }
        bnc bncVar2 = this.y;
        if (bncVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                lfb lfbVar2 = this.d;
                f = lfbVar2 != null ? lfbVar2.u0 : 1.0f;
            }
            bncVar2.A0(f);
        }
        bnc bncVar3 = this.E;
        if (bncVar3 != null) {
            if (!this.P) {
                lfb lfbVar3 = this.d;
                f3 = lfbVar3 != null ? lfbVar3.G : 1.0f;
            }
            bncVar3.A0(f3);
        }
        bn2 bn2Var = this.F;
        if (bn2Var != null) {
            bn2Var.setMuted(this.P);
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
        lfb lfbVar = this.d;
        fArr[0] = lfbVar.k0;
        fArr[1] = lfbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        lfb lfbVar2 = this.d;
        fArr[0] = lfbVar2.k0 / 2.0f;
        fArr[1] = lfbVar2.l0;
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
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof yl7) && ((yl7) drawable).t == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                lfb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            lfb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        k53 k53Var = this.B0;
        if (k53Var != null) {
            k53Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    lfb lfbVar = this.d;
                    int i = lfbVar.k0;
                    int i2 = lfbVar.l0;
                    int i3 = lfbVar.Q;
                    os6 os6Var = lfbVar.m0;
                    if (((i3 + os6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = os6Var.e;
                    float f2 = os6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    os6 os6Var2 = this.d.m0;
                    canvas2.translate(os6Var2.a * f3, os6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    lfb lfbVar2 = this.d;
                    canvas2.translate((-lfbVar2.k0) / 2.0f, (-lfbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                lfb lfbVar3 = this.d;
                int i4 = lfbVar3.k0;
                int i5 = lfbVar3.l0;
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
        bjb bjbVar = ((qib) this).D0;
        rib ribVar = bjbVar.d1;
        boolean z = false;
        if (ribVar == null || !ribVar.O1) {
            if8 if8Var = bjbVar.D1;
            s58 s58Var = if8Var.J;
            if (if8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    if8Var.E = false;
                    if8Var.F = System.currentTimeMillis();
                    if8Var.G = motionEvent.getX();
                    if8Var.H = motionEvent.getY();
                    kf8 kf8Var = if8Var.x;
                    if (kf8Var != null) {
                        if8Var.I = kf8Var.getEnhanceValue();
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
                    if (!if8Var.E && System.currentTimeMillis() - if8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(if8Var.H - y) < Math.abs(if8Var.G - x) && Math.abs(if8Var.G - x) > pl.e) {
                        if8Var.E = true;
                        pl.r(s58Var);
                        if8Var.r = true;
                        if8Var.invalidate();
                    }
                    if (if8Var.E) {
                        float f = x - if8Var.G;
                        if (if8Var.x == null) {
                            if8Var.y.run();
                        }
                        kf8 kf8Var2 = if8Var.x;
                        if (kf8Var2 == null) {
                            if8Var.E = false;
                        } else {
                            float enhanceValue = kf8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (pl.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(if8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (tla.o() == 2 ? 5 : 10)) {
                                    pl.Y3(if8Var);
                                    if8Var.I = i;
                                }
                            } else {
                                try {
                                    if8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                if8Var.I = i;
                            }
                            if8Var.x.setEnhanceValue(i);
                            kf8 kf8Var3 = if8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((kf8Var3 == null ? 0.0f : kf8Var3.getEnhanceValue()) * 100.0f)), if8Var.b, if8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if8Var.f = staticLayout;
                            if8Var.h = staticLayout.getLineCount() > 0 ? if8Var.f.getLineWidth(0) : 0.0f;
                            if8Var.n = if8Var.f.getLineCount() > 0 ? if8Var.f.getLineLeft(0) : 0.0f;
                            if8Var.invalidate();
                        }
                    }
                    if8Var.G = x;
                    if8Var.H = y;
                } else if (action == 1 || action == 3) {
                    if8Var.E = false;
                    if8Var.F = -1L;
                    kf8 kf8Var4 = if8Var.x;
                    if (kf8Var4 != null) {
                        if8Var.I = kf8Var4.getEnhanceValue();
                    }
                    pl.f3(s58Var, 600L);
                }
            } else if (if8Var.r) {
                if8Var.r = false;
                if8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lfb lfbVar;
        lfb lfbVar2;
        amc amcVar = this.n;
        if (view == amcVar && (lfbVar2 = this.d) != null && lfbVar2.u) {
            return false;
        }
        if ((view != amcVar && view != this.r) || (lfbVar = this.d) == null || lfbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            lfb lfbVar3 = this.d;
            int i = lfbVar3.k0;
            int i2 = lfbVar3.l0;
            int i3 = lfbVar3.Q;
            os6 os6Var = lfbVar3.m0;
            if (((i3 + os6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = os6Var.e;
            float f2 = os6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            lfb lfbVar4 = this.d;
            canvas.translate((-lfbVar4.k0) / 2.0f, (-lfbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(fkc fkcVar, View... viewArr) {
        amc amcVar;
        int M = (int) (pl.M(26.0f) * pl.p);
        int M2 = (int) (pl.M(30.33f) * pl.p);
        int M3 = (int) (pl.M(4.0f) * pl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (amcVar = this.n) != null) {
                    r5[i] = amcVar.getBitmap();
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
        Utilities.e.b(new ev2(M, M2, M3, r5, fkcVar, (byte) 1));
    }

    public int getContentHeight() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 1;
        }
        return lfbVar.l0;
    }

    public int getContentWidth() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 1;
        }
        return lfbVar.k0;
    }

    public long getCurrentPosition() {
        bnc bncVar = this.e;
        if (bncVar != null) {
            return bncVar.S();
        }
        bnc bncVar2 = this.y;
        if (bncVar2 != null) {
            return bncVar2.S();
        }
        bnc bncVar3 = this.E;
        if (bncVar3 != null) {
            return bncVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        lfb lfbVar = this.d;
        if (lfbVar != null) {
            double d = lfbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bnc bncVar = this.e;
        if (bncVar == null || bncVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        lfb lfbVar = this.d;
        if (lfbVar == null) {
            return 0;
        }
        return lfbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public amc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        lfb lfbVar;
        return (this.F == null || (lfbVar = this.d) == null || !lfbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(lfb lfbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (lfbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? pl.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (lfbVar.K) {
                Bitmap bitmap = lfbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = lfbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(lfbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(lfbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && lfbVar.K && lfbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = lfbVar.Z0;
                        if (file == null) {
                            file = lfbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        zo1 zo1Var = new zo1((Object) this, (Object) lfbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = lfbVar.K;
                        bitmapArr[0] = lfb.q(zo1Var, measuredWidth, i, !z ? lfbVar.Q : 0, !z);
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
        pl.e3(new w27(this, bitmapArr, lfbVar, zArr, (byte) 25));
    }

    public final void l(lfb lfbVar) {
        this.d = lfbVar;
        if (lfbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (lfbVar.K) {
            setupImage(lfbVar);
            if (lfbVar.A0 == 0 && lfbVar.B0 == 0) {
                lfbVar.y(new vj8((qib) this, (byte) 12));
            } else {
                r();
            }
        } else {
            setupImage(lfbVar);
            r();
        }
        a();
        u(lfbVar);
        q(lfbVar, false);
        s(lfbVar, null, false);
    }

    public final void m(long j) {
        bnc bncVar = this.e;
        if (bncVar != null) {
            bncVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            bnc bncVar2 = this.y;
            if (bncVar2 != null) {
                bncVar2.p0(j, false);
            } else {
                bnc bncVar3 = this.E;
                if (bncVar3 != null) {
                    bncVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(lfb lfbVar, xdb xdbVar, long j) {
        this.d = lfbVar;
        byte b = 0;
        if (lfbVar == null) {
            t(null, xdbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (lfbVar.v()) {
            setupImage(null);
            t(null, xdbVar, j);
            setupCollage(lfbVar);
        } else if (lfbVar.K) {
            setupImage(lfbVar);
            setupCollage(null);
            t(lfbVar, xdbVar, j);
            if (lfbVar.A0 == 0 && lfbVar.B0 == 0) {
                lfbVar.y(new bt8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, xdbVar, 0L);
            setupImage(lfbVar);
            r();
        }
        a();
        u(lfbVar);
        q(lfbVar, false);
        s(lfbVar, null, false);
    }

    public final void o(TextureView textureView, kf8 kf8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = kf8Var;
        this.r = textureView;
        if (kf8Var != null) {
            int i = this.V;
            int i2 = this.W;
            vi4 vi4Var = kf8Var.m0;
            if (vi4Var != null) {
                vi4Var.f(i, i2);
            } else {
                kf8Var.K0 = i;
                kf8Var.L0 = i2;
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

    public final void p(e97 e97Var) {
        long duration;
        lfb lfbVar = this.d;
        if (lfbVar != null) {
            lfbVar.j = true;
            if (e97Var != null) {
                int i = e97Var.K1;
                if (e97Var.k != null) {
                    TLRPC.Document F0 = e97Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(e97Var.k.attachPath)) {
                        ze4.H(i);
                        File L = ze4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            ze4.H(i);
                            L = ze4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                lfb lfbVar2 = this.d;
                                lfbVar2.y = null;
                                lfbVar2.z = null;
                                lfbVar2.A = null;
                                lfbVar2.B = null;
                                lfbVar2.D = 0L;
                                lfbVar2.C = 0L;
                                lfbVar2.E = 0.0f;
                                lfbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = e97Var.k.attachPath;
                    }
                    lfb lfbVar3 = this.d;
                    lfbVar3.A = null;
                    lfbVar3.B = null;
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
                    lfb lfbVar4 = this.d;
                    lfbVar4.D = 0L;
                    if (lfbVar4.K) {
                        lfbVar4.D = (long) (lfbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            lfb lfbVar5 = ((an2) obj).n;
                            if (lfbVar5 != null && lfbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    lfb lfbVar6 = this.d;
                    duration = lfbVar6.K ? getDuration() : lfbVar6.C;
                    xzb xzbVar = this.G;
                    int maxCount = xzbVar == null ? 1 : xzbVar.getMaxCount();
                    lfb lfbVar7 = this.d;
                    lfbVar7.F = lfbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            lfbVar.y = null;
            lfbVar.z = null;
            lfbVar.A = null;
            lfbVar.B = null;
            lfbVar.D = 0L;
            lfbVar.C = 0L;
            lfbVar.E = 0.0f;
            lfbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(lfb lfbVar, boolean z) {
        boolean z2;
        bnc bncVar = this.E;
        if (bncVar != null) {
            bncVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (lfbVar != null) {
            xzb xzbVar = this.G;
            boolean z3 = false;
            if (xzbVar != null) {
                String str = lfbVar.y;
                String str2 = lfbVar.A;
                String str3 = lfbVar.B;
                long j = lfbVar.C;
                long j2 = lfbVar.D;
                float f = lfbVar.E;
                float f2 = lfbVar.F;
                float f3 = lfbVar.G;
                if (!TextUtils.equals(xzbVar.P, str)) {
                    qzb qzbVar = xzbVar.b0;
                    if (qzbVar != null) {
                        qzbVar.a();
                        xzbVar.b0 = null;
                        xzbVar.V = false;
                    }
                    xzbVar.P = str;
                    xzbVar.p();
                }
                xzbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                xzbVar.O = !isEmpty;
                if (isEmpty) {
                    xzbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (xzbVar.O) {
                    xzbVar.S = j;
                    xzbVar.R = j2 - ((long) (j * f));
                    xzbVar.T = f;
                    xzbVar.U = f2;
                    xzbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, xzbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        xzbVar.N0 = staticLayout;
                        xzbVar.O0 = staticLayout.getLineCount() > 0 ? xzbVar.N0.getLineWidth(0) : 0.0f;
                        xzbVar.P0 = xzbVar.N0.getLineCount() > 0 ? xzbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        xzbVar.O0 = 0.0f;
                        xzbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, xzbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        xzbVar.R0 = staticLayout2;
                        xzbVar.S0 = staticLayout2.getLineCount() > 0 ? xzbVar.R0.getLineWidth(0) : 0.0f;
                        xzbVar.T0 = xzbVar.R0.getLineCount() > 0 ? xzbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        xzbVar.S0 = 0.0f;
                        xzbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    xzbVar.f0.f(xzbVar.O, true);
                }
                xzbVar.invalidate();
            } else {
                z2 = true;
            }
            if (lfbVar.y != null) {
                bnc bncVar2 = new bnc();
                this.E = bncVar2;
                bncVar2.E = z2;
                bncVar2.K = new qj4((Object) this, (byte) 28);
                bncVar2.i0(Uri.fromFile(new File(lfbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (lfbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            bjb bjbVar = ((qib) this).D0;
            fib fibVar = bjbVar.w1;
            if (fibVar != null) {
                lfb lfbVar2 = bjbVar.L1;
                if (lfbVar2 != null && lfbVar2.y != null) {
                    z3 = z2;
                }
                fibVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : pl.q.y;
        lfb lfbVar = this.d;
        int i = lfbVar.A0;
        Paint paint = this.U;
        if (i == 0 || lfbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new hr0((Object) this, measuredHeight, (byte) 3).a(ore.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            lfb lfbVar2 = this.d;
            int i2 = lfbVar2.A0;
            this.V = i2;
            int i3 = lfbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            amc amcVar = this.n;
            if (amcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                vi4 vi4Var = amcVar.b;
                if (vi4Var == null) {
                    amcVar.n = i4;
                    amcVar.r = i5;
                } else {
                    vi4Var.f(i4, i5);
                }
            }
            kf8 kf8Var = this.s;
            if (kf8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                vi4 vi4Var2 = kf8Var.m0;
                if (vi4Var2 != null) {
                    vi4Var2.f(i6, i7);
                } else {
                    kf8Var.K0 = i6;
                    kf8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(lfb lfbVar, gw9 gw9Var, boolean z) {
        bnc bncVar;
        if (lfbVar == null || lfbVar.o0 == null) {
            bnc bncVar2 = this.y;
            if (bncVar2 != null) {
                bncVar2.f0();
                this.y.l0();
                this.y = null;
            }
            xzb xzbVar = this.G;
            if (xzbVar != null) {
                xzbVar.setRoundNull(z);
            }
            this.x = null;
            pl.r(this.L);
            return;
        }
        bnc bncVar3 = this.y;
        if (bncVar3 != null) {
            bncVar3.l0();
            this.y = null;
        }
        bnc bncVar4 = new bnc();
        this.y = bncVar4;
        bncVar4.E = true;
        bncVar4.K = new or3(this);
        this.y.i0(Uri.fromFile(lfbVar.o0), "other");
        b();
        this.x = gw9Var;
        if (gw9Var != null && (bncVar = this.y) != null) {
            bncVar.z0(gw9Var.w0);
        }
        this.G.n(lfbVar.o0.getAbsolutePath(), lfbVar.q0, lfbVar.r0, lfbVar.s0, lfbVar.t0, lfbVar.u0, z);
        y(true);
    }

    public void set(lfb lfbVar) {
        n(lfbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(bn2 bn2Var) {
        this.F = bn2Var;
    }

    public void setCropEditorDrawing(k53 k53Var) {
        if (this.B0 != k53Var) {
            this.B0 = k53Var;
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

    public void setVideoTimelineView(xzb xzbVar) {
        this.G = xzbVar;
        if (xzbVar != null) {
            xzbVar.setDelegate(new ct8(this, (byte) 0));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(lfb lfbVar, xdb xdbVar, long j) {
        ArrayList arrayList;
        wm0 wm0Var;
        byte b = 5;
        if (lfbVar == null || lfbVar.v()) {
            bnc bncVar = this.e;
            if (bncVar != null) {
                bncVar.f0();
                this.e.l0();
                this.e = null;
            }
            m10 m10Var = this.I;
            if (m10Var == null || !m10Var.g) {
                amc amcVar = this.n;
                if (amcVar != null) {
                    amcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new bt8(this, b)).start();
                }
            } else {
                m10Var.a(null);
            }
            xzb xzbVar = this.G;
            if (xzbVar != null) {
                xzbVar.o(false, null, 1L, 0.0f);
            }
            pl.r(this.L);
            if (xdbVar != null) {
                pl.e3(xdbVar);
                return;
            }
            return;
        }
        bnc bncVar2 = this.e;
        if (bncVar2 != null) {
            bncVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        bnc bncVar3 = new bnc();
        this.e = bncVar3;
        bncVar3.E = true;
        bncVar3.K = new oo3((ViewGroup) this, (Object) lfbVar, (Object) new Runnable[]{xdbVar}, (byte) 25);
        amc amcVar2 = this.n;
        if (amcVar2 != null) {
            amcVar2.clearAnimation();
            amc amcVar3 = this.n;
            vi4 vi4Var = amcVar3.b;
            if (vi4Var != null) {
                vi4Var.postRunnable(new ti4(vi4Var, b3));
            }
            amcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new amc(this.e, getContext());
        this.H.e();
        amc amcVar4 = this.n;
        rm0 rm0Var = lfbVar.u ? null : this.H;
        amcVar4.s = rm0Var;
        vi4 vi4Var2 = amcVar4.b;
        if (vi4Var2 != null && (wm0Var = vi4Var2.J) != null) {
            rm0 rm0Var2 = wm0Var.t;
            if (rm0Var2 != null && rm0Var2.m != null) {
                rm0Var2.m = null;
            }
            wm0Var.t = rm0Var;
            if (rm0Var != null && rm0Var.m != wm0Var) {
                rm0Var.m = wm0Var;
                rm0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        m10 m10Var2 = this.I;
        if (m10Var2 == null || !m10Var2.g) {
            this.n.setAlpha(xdbVar != null ? 1.0f : 0.0f);
            addView(this.n, j0f.e(-2, -2, 51));
        } else {
            m10Var2.a(this.n);
        }
        wm7 wm7Var = new wm7(this, (byte) 17);
        kfb kfbVar = lfbVar.d1;
        if (kfbVar != null) {
            wm7Var.a(kfbVar);
        } else if (!lfbVar.K || Build.VERSION.SDK_INT < 24) {
            kfb kfbVar2 = new kfb();
            lfbVar.d1 = kfbVar2;
            wm7Var.a(kfbVar2);
        } else {
            Utilities.e.b(new hfb(lfbVar, wm7Var, b2));
        }
        File file = lfbVar.Z0;
        if (file == null) {
            file = lfbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = lfbVar.h ? (long) ((lfbVar.Z * lfbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = lfbVar.u && (arrayList = lfbVar.v) != null && arrayList.size() == 1 && ((e97) lfbVar.v.get(0)).D == 5;
        xzb xzbVar2 = this.G;
        File file2 = lfbVar.Z0;
        if (file2 == null) {
            file2 = lfbVar.L;
        }
        xzbVar2.o(z, file2.getAbsolutePath(), getDuration(), lfbVar.P);
        this.G.setVideoLeft(lfbVar.Z);
        this.G.setVideoRight(lfbVar.a0);
        xzb xzbVar3 = this.G;
        if (xzbVar3 == null || j2 <= 0) {
            return;
        }
        xzbVar3.setProgress(j2);
    }

    public final void u(lfb lfbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (lfbVar == null) {
            this.T = null;
            return;
        }
        long j = lfbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, lfbVar.a, j, lfbVar.y0);
        lfbVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        rm0 rm0Var = this.H;
        if (rm0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                rm0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                rm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                rm0Var.f(createBitmap, true);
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
                f = o1f.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                pl.Y3(this);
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
                                pl.Y3(this);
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
                        bjb bjbVar = ((qib) this).D0;
                        bjbVar.p1.a(true, false, bjbVar.j0);
                        bjbVar.p1.b(bjbVar.d1.getText());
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
            lfb lfbVar = this.d;
            if ((U < lfbVar.E || U > lfbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            bnc bncVar = this.e;
            if (bncVar == null) {
                bncVar = this.y;
            }
            S = bncVar.S();
            c0 = bncVar.c0();
        }
        lfb lfbVar2 = this.d;
        float f = lfbVar2.F;
        float f2 = lfbVar2.E;
        float f3 = lfbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = lfbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (lfbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? rt7.W4 : rt7.E1)) {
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
        bnc bncVar = this.e;
        if (bncVar != null) {
            bncVar.t0(hashSet.isEmpty());
        }
        bn2 bn2Var = this.F;
        if (bn2Var != null) {
            bn2Var.setPlaying(hashSet.isEmpty());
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
            gw9 gw9Var = this.x;
            if (gw9Var != null && !gw9Var.D0) {
                gw9Var.D0 = true;
                gw9Var.E0.f(true, true);
                gw9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            lfb lfbVar = this.d;
            if ((U < lfbVar.s0 || U > lfbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        lfb lfbVar2 = this.d;
        float f = lfbVar2.t0;
        float f2 = lfbVar2.s0;
        float f3 = lfbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = lfbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        gw9 gw9Var2 = this.x;
        if (gw9Var2 != null && gw9Var2.D0 != z2) {
            gw9Var2.D0 = z2;
            gw9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? rt7.W4 : rt7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
