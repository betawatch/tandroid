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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class sr8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public k53 B0;
    public llc E;
    public bn2 F;
    public hyb G;
    public final qm0 H;
    public final l10 I;
    public long J;
    public long K;
    public final rr8 L;
    public final rr8 M;
    public final rr8 N;
    public wfb O;
    public boolean P;
    public final tm Q;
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
    public vdb d;
    public float d0;
    public llc e;
    public float e0;
    public int f;
    public boolean f0;
    public final tm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public kkc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public be8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public wfb w;
    public boolean w0;
    public yu9 x;
    public boolean x0;
    public llc y;
    public long y0;
    public Runnable z0;

    public sr8(Activity activity, qm0 qm0Var, l10 l10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new rr8(this, (byte) 1);
        this.L = new rr8(this, (byte) 2);
        this.M = new rr8(this, (byte) 3);
        this.N = new rr8(this, (byte) 4);
        this.Q = new tm(this, 0L, 350L, j63.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new tm(this, 0L, 320L, j63.g);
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
        this.H = qm0Var;
        this.I = l10Var;
        paint.setStrokeWidth(ol.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = yg7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = yg7.s1(i).N0(-j);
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
        h14 h14Var;
        int[] iArr;
        utb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(qg2.h(wallPaper))) {
                return u92.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                h14Var = qg2.e(i).g(zub.d(wallPaper.settings.emoticon));
                if (h14Var == null) {
                    return f(i, h14Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) == null || wtb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) == null || !wtb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                vtb vtbVar = wtb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (vtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    vtb O0 = !z ? wtb.O0(str2) : wtb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? wtb.R0(null, str3, strArr) : wtb.R0(new File(O0.b), null, strArr);
                    iArr = wtb.hm;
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
                    rn2 I = wtb.I(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = wtb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                rn2 I2 = wtb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        h14Var = null;
        if (h14Var == null) {
        }
    }

    public static Drawable f(int i, final h14 h14Var, final boolean z) {
        if (h14Var.l()) {
            wtb.I(h14.d(z), h14Var.g(i, z ? 1 : 0), ((g14) h14Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = h14Var.g(i, z ? 1 : 0);
        int i2 = wtb.Ee;
        int i3 = g.get(i2, wtb.w0(null, i2, false));
        int i4 = wtb.Fe;
        int i5 = g.get(i4, wtb.w0(null, i4, false));
        int i6 = wtb.Ge;
        int i7 = g.get(i6, wtb.w0(null, i6, false));
        int i8 = wtb.He;
        int i9 = g.get(i8, wtb.w0(null, i8, false));
        final ml7 ml7Var = new ml7();
        ml7Var.u(h14Var.j(z ? 1 : 0).settings.intensity, ml7Var.p);
        ml7Var.p(true, i3, i5, i7, i9);
        ml7Var.w(0);
        final int e = ml7Var.e();
        h14Var.n(z ? 1 : 0, new ResultCallback() { // from class: qr8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((l1d) pair.second).a;
                    h14 h14Var2 = h14.this;
                    if (longValue != h14Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = h14Var2.j(z ? 1 : 0).settings.intensity;
                    ml7 ml7Var2 = ml7Var;
                    ml7Var2.u(i10, bitmap);
                    ml7Var2.v(e);
                    ml7Var2.t(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return ml7Var;
    }

    private void setupCollage(vdb vdbVar) {
        hyb hybVar = this.G;
        if (hybVar != null) {
            hybVar.setCollage(vdbVar != null ? vdbVar.T : null);
        }
    }

    private void setupImage(vdb vdbVar) {
        Utilities.g.c(new c78(this, vdbVar, (byte) 26));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        llc llcVar = this.e;
        float f3 = 0.0f;
        if (llcVar != null) {
            if (!this.P) {
                vdb vdbVar = this.d;
                if (vdbVar == null) {
                    f2 = 1.0f;
                } else if (!vdbVar.Y) {
                    f2 = vdbVar.P;
                }
                llcVar.A0(f2);
            }
            f2 = 0.0f;
            llcVar.A0(f2);
        }
        llc llcVar2 = this.y;
        if (llcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                vdb vdbVar2 = this.d;
                f = vdbVar2 != null ? vdbVar2.u0 : 1.0f;
            }
            llcVar2.A0(f);
        }
        llc llcVar3 = this.E;
        if (llcVar3 != null) {
            if (!this.P) {
                vdb vdbVar3 = this.d;
                f3 = vdbVar3 != null ? vdbVar3.G : 1.0f;
            }
            llcVar3.A0(f3);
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
        vdb vdbVar = this.d;
        fArr[0] = vdbVar.k0;
        fArr[1] = vdbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        vdb vdbVar2 = this.d;
        fArr[0] = vdbVar2.k0 / 2.0f;
        fArr[1] = vdbVar2.l0;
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
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof ml7) && ((ml7) drawable).p == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                vdb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            vdb.j(canvas, this.T, getWidth(), getHeight());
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
                    vdb vdbVar = this.d;
                    int i = vdbVar.k0;
                    int i2 = vdbVar.l0;
                    int i3 = vdbVar.Q;
                    cs6 cs6Var = vdbVar.m0;
                    if (((i3 + cs6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = cs6Var.e;
                    float f2 = cs6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    cs6 cs6Var2 = this.d.m0;
                    canvas2.translate(cs6Var2.a * f3, cs6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    vdb vdbVar2 = this.d;
                    canvas2.translate((-vdbVar2.k0) / 2.0f, (-vdbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                vdb vdbVar3 = this.d;
                int i4 = vdbVar3.k0;
                int i5 = vdbVar3.l0;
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
        nhb nhbVar = ((chb) this).D0;
        dhb dhbVar = nhbVar.d1;
        boolean z = false;
        if (dhbVar == null || !dhbVar.O1) {
            zd8 zd8Var = nhbVar.D1;
            u58 u58Var = zd8Var.J;
            if (zd8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    zd8Var.E = false;
                    zd8Var.F = System.currentTimeMillis();
                    zd8Var.G = motionEvent.getX();
                    zd8Var.H = motionEvent.getY();
                    be8 be8Var = zd8Var.x;
                    if (be8Var != null) {
                        zd8Var.I = be8Var.getEnhanceValue();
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
                    if (!zd8Var.E && System.currentTimeMillis() - zd8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(zd8Var.H - y) < Math.abs(zd8Var.G - x) && Math.abs(zd8Var.G - x) > ol.e) {
                        zd8Var.E = true;
                        ol.r(u58Var);
                        zd8Var.r = true;
                        zd8Var.invalidate();
                    }
                    if (zd8Var.E) {
                        float f = x - zd8Var.G;
                        if (zd8Var.x == null) {
                            zd8Var.y.run();
                        }
                        be8 be8Var2 = zd8Var.x;
                        if (be8Var2 == null) {
                            zd8Var.E = false;
                        } else {
                            float enhanceValue = be8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (ol.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(zd8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (lka.o() == 2 ? 5 : 10)) {
                                    ol.X3(zd8Var);
                                    zd8Var.I = i;
                                }
                            } else {
                                try {
                                    zd8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                zd8Var.I = i;
                            }
                            zd8Var.x.setEnhanceValue(i);
                            be8 be8Var3 = zd8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((be8Var3 == null ? 0.0f : be8Var3.getEnhanceValue()) * 100.0f)), zd8Var.b, zd8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            zd8Var.f = staticLayout;
                            zd8Var.h = staticLayout.getLineCount() > 0 ? zd8Var.f.getLineWidth(0) : 0.0f;
                            zd8Var.n = zd8Var.f.getLineCount() > 0 ? zd8Var.f.getLineLeft(0) : 0.0f;
                            zd8Var.invalidate();
                        }
                    }
                    zd8Var.G = x;
                    zd8Var.H = y;
                } else if (action == 1 || action == 3) {
                    zd8Var.E = false;
                    zd8Var.F = -1L;
                    be8 be8Var4 = zd8Var.x;
                    if (be8Var4 != null) {
                        zd8Var.I = be8Var4.getEnhanceValue();
                    }
                    ol.e3(u58Var, 600L);
                }
            } else if (zd8Var.r) {
                zd8Var.r = false;
                zd8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vdb vdbVar;
        vdb vdbVar2;
        kkc kkcVar = this.n;
        if (view == kkcVar && (vdbVar2 = this.d) != null && vdbVar2.u) {
            return false;
        }
        if ((view != kkcVar && view != this.r) || (vdbVar = this.d) == null || vdbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            vdb vdbVar3 = this.d;
            int i = vdbVar3.k0;
            int i2 = vdbVar3.l0;
            int i3 = vdbVar3.Q;
            cs6 cs6Var = vdbVar3.m0;
            if (((i3 + cs6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = cs6Var.e;
            float f2 = cs6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            vdb vdbVar4 = this.d;
            canvas.translate((-vdbVar4.k0) / 2.0f, (-vdbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(pic picVar, View... viewArr) {
        kkc kkcVar;
        int M = (int) (ol.M(26.0f) * ol.p);
        int M2 = (int) (ol.M(30.33f) * ol.p);
        int M3 = (int) (ol.M(4.0f) * ol.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (kkcVar = this.n) != null) {
                    r5[i] = kkcVar.getBitmap();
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
        Utilities.e.c(new ev2(M, M2, M3, r5, picVar, (byte) 1));
    }

    public int getContentHeight() {
        vdb vdbVar = this.d;
        if (vdbVar == null) {
            return 1;
        }
        return vdbVar.l0;
    }

    public int getContentWidth() {
        vdb vdbVar = this.d;
        if (vdbVar == null) {
            return 1;
        }
        return vdbVar.k0;
    }

    public long getCurrentPosition() {
        llc llcVar = this.e;
        if (llcVar != null) {
            return llcVar.S();
        }
        llc llcVar2 = this.y;
        if (llcVar2 != null) {
            return llcVar2.S();
        }
        llc llcVar3 = this.E;
        if (llcVar3 != null) {
            return llcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        vdb vdbVar = this.d;
        if (vdbVar != null) {
            double d = vdbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        llc llcVar = this.e;
        if (llcVar == null || llcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        vdb vdbVar = this.d;
        if (vdbVar == null) {
            return 0;
        }
        return vdbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public kkc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        vdb vdbVar;
        return (this.F == null || (vdbVar = this.d) == null || !vdbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(vdb vdbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (vdbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? ol.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (vdbVar.K) {
                Bitmap bitmap = vdbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = vdbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(vdbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(vdbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && vdbVar.K && vdbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = vdbVar.Z0;
                        if (file == null) {
                            file = vdbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        ko1 ko1Var = new ko1((Object) this, (Object) vdbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = vdbVar.K;
                        bitmapArr[0] = vdb.q(ko1Var, measuredWidth, i, !z ? vdbVar.Q : 0, !z);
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
        ol.d3(new k27(this, bitmapArr, vdbVar, zArr, (byte) 25));
    }

    public final void l(vdb vdbVar) {
        this.d = vdbVar;
        if (vdbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (vdbVar.K) {
            setupImage(vdbVar);
            if (vdbVar.A0 == 0 && vdbVar.B0 == 0) {
                vdbVar.y(new rr8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(vdbVar);
            r();
        }
        a();
        u(vdbVar);
        q(vdbVar, false);
        s(vdbVar, null, false);
    }

    public final void m(long j) {
        llc llcVar = this.e;
        if (llcVar != null) {
            llcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            llc llcVar2 = this.y;
            if (llcVar2 != null) {
                llcVar2.p0(j, false);
            } else {
                llc llcVar3 = this.E;
                if (llcVar3 != null) {
                    llcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(vdb vdbVar, heb hebVar, long j) {
        this.d = vdbVar;
        byte b = 0;
        if (vdbVar == null) {
            t(null, hebVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (vdbVar.v()) {
            setupImage(null);
            t(null, hebVar, j);
            setupCollage(vdbVar);
        } else if (vdbVar.K) {
            setupImage(vdbVar);
            setupCollage(null);
            t(vdbVar, hebVar, j);
            if (vdbVar.A0 == 0 && vdbVar.B0 == 0) {
                vdbVar.y(new rr8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, hebVar, 0L);
            setupImage(vdbVar);
            r();
        }
        a();
        u(vdbVar);
        q(vdbVar, false);
        s(vdbVar, null, false);
    }

    public final void o(TextureView textureView, be8 be8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = be8Var;
        this.r = textureView;
        if (be8Var != null) {
            int i = this.V;
            int i2 = this.W;
            li4 li4Var = be8Var.m0;
            if (li4Var != null) {
                li4Var.f(i, i2);
            } else {
                be8Var.K0 = i;
                be8Var.L0 = i2;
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

    public final void p(s87 s87Var) {
        long duration;
        vdb vdbVar = this.d;
        if (vdbVar != null) {
            vdbVar.j = true;
            if (s87Var != null) {
                int i = s87Var.K1;
                if (s87Var.k != null) {
                    TLRPC.Document F0 = s87Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(s87Var.k.attachPath)) {
                        pe4.H(i);
                        File L = pe4.L(F0, null, false, true);
                        if (L == null || !L.exists()) {
                            pe4.H(i);
                            L = pe4.L(F0, null, true, true);
                            if (L == null || !L.exists()) {
                                vdb vdbVar2 = this.d;
                                vdbVar2.y = null;
                                vdbVar2.z = null;
                                vdbVar2.A = null;
                                vdbVar2.B = null;
                                vdbVar2.D = 0L;
                                vdbVar2.C = 0L;
                                vdbVar2.E = 0.0f;
                                vdbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = s87Var.k.attachPath;
                    }
                    vdb vdbVar3 = this.d;
                    vdbVar3.A = null;
                    vdbVar3.B = null;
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
                    vdb vdbVar4 = this.d;
                    vdbVar4.D = 0L;
                    if (vdbVar4.K) {
                        vdbVar4.D = (long) (vdbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            vdb vdbVar5 = ((an2) obj).n;
                            if (vdbVar5 != null && vdbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    vdb vdbVar6 = this.d;
                    duration = vdbVar6.K ? getDuration() : vdbVar6.C;
                    hyb hybVar = this.G;
                    int maxCount = hybVar == null ? 1 : hybVar.getMaxCount();
                    vdb vdbVar7 = this.d;
                    vdbVar7.F = vdbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            vdbVar.y = null;
            vdbVar.z = null;
            vdbVar.A = null;
            vdbVar.B = null;
            vdbVar.D = 0L;
            vdbVar.C = 0L;
            vdbVar.E = 0.0f;
            vdbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(vdb vdbVar, boolean z) {
        boolean z2;
        llc llcVar = this.E;
        if (llcVar != null) {
            llcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (vdbVar != null) {
            hyb hybVar = this.G;
            boolean z3 = false;
            if (hybVar != null) {
                String str = vdbVar.y;
                String str2 = vdbVar.A;
                String str3 = vdbVar.B;
                long j = vdbVar.C;
                long j2 = vdbVar.D;
                float f = vdbVar.E;
                float f2 = vdbVar.F;
                float f3 = vdbVar.G;
                if (!TextUtils.equals(hybVar.P, str)) {
                    zxb zxbVar = hybVar.b0;
                    if (zxbVar != null) {
                        zxbVar.a();
                        hybVar.b0 = null;
                        hybVar.V = false;
                    }
                    hybVar.P = str;
                    hybVar.p();
                }
                hybVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                hybVar.O = !isEmpty;
                if (isEmpty) {
                    hybVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (hybVar.O) {
                    hybVar.S = j;
                    hybVar.R = j2 - ((long) (j * f));
                    hybVar.T = f;
                    hybVar.U = f2;
                    hybVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, hybVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hybVar.N0 = staticLayout;
                        hybVar.O0 = staticLayout.getLineCount() > 0 ? hybVar.N0.getLineWidth(0) : 0.0f;
                        hybVar.P0 = hybVar.N0.getLineCount() > 0 ? hybVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        hybVar.O0 = 0.0f;
                        hybVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, hybVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hybVar.R0 = staticLayout2;
                        hybVar.S0 = staticLayout2.getLineCount() > 0 ? hybVar.R0.getLineWidth(0) : 0.0f;
                        hybVar.T0 = hybVar.R0.getLineCount() > 0 ? hybVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        hybVar.S0 = 0.0f;
                        hybVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    hybVar.f0.f(hybVar.O, true);
                }
                hybVar.invalidate();
            } else {
                z2 = true;
            }
            if (vdbVar.y != null) {
                llc llcVar2 = new llc();
                this.E = llcVar2;
                llcVar2.E = z2;
                llcVar2.K = new bo4((Object) this, (byte) 29);
                llcVar2.i0(Uri.fromFile(new File(vdbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (vdbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            nhb nhbVar = ((chb) this).D0;
            rgb rgbVar = nhbVar.w1;
            if (rgbVar != null) {
                vdb vdbVar2 = nhbVar.L1;
                if (vdbVar2 != null && vdbVar2.y != null) {
                    z3 = z2;
                }
                rgbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : ol.q.y;
        vdb vdbVar = this.d;
        int i = vdbVar.A0;
        Paint paint = this.U;
        if (i == 0 || vdbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new gr0((Object) this, measuredHeight, (byte) 3).a(ype.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            vdb vdbVar2 = this.d;
            int i2 = vdbVar2.A0;
            this.V = i2;
            int i3 = vdbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            kkc kkcVar = this.n;
            if (kkcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                li4 li4Var = kkcVar.b;
                if (li4Var == null) {
                    kkcVar.n = i4;
                    kkcVar.r = i5;
                } else {
                    li4Var.f(i4, i5);
                }
            }
            be8 be8Var = this.s;
            if (be8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                li4 li4Var2 = be8Var.m0;
                if (li4Var2 != null) {
                    li4Var2.f(i6, i7);
                } else {
                    be8Var.K0 = i6;
                    be8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(vdb vdbVar, yu9 yu9Var, boolean z) {
        llc llcVar;
        if (vdbVar == null || vdbVar.o0 == null) {
            llc llcVar2 = this.y;
            if (llcVar2 != null) {
                llcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            hyb hybVar = this.G;
            if (hybVar != null) {
                hybVar.setRoundNull(z);
            }
            this.x = null;
            ol.r(this.L);
            return;
        }
        llc llcVar3 = this.y;
        if (llcVar3 != null) {
            llcVar3.l0();
            this.y = null;
        }
        llc llcVar4 = new llc();
        this.y = llcVar4;
        llcVar4.E = true;
        llcVar4.K = new zo3((Object) this, (byte) 25);
        this.y.i0(Uri.fromFile(vdbVar.o0), "other");
        b();
        this.x = yu9Var;
        if (yu9Var != null && (llcVar = this.y) != null) {
            llcVar.z0(yu9Var.w0);
        }
        this.G.n(vdbVar.o0.getAbsolutePath(), vdbVar.q0, vdbVar.r0, vdbVar.s0, vdbVar.t0, vdbVar.u0, z);
        y(true);
    }

    public void set(vdb vdbVar) {
        n(vdbVar, null, 0L);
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

    public void setVideoTimelineView(hyb hybVar) {
        this.G = hybVar;
        if (hybVar != null) {
            hybVar.setDelegate(new fj4((Object) this, (byte) 26));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(vdb vdbVar, heb hebVar, long j) {
        ArrayList arrayList;
        vm0 vm0Var;
        if (vdbVar == null || vdbVar.v()) {
            llc llcVar = this.e;
            if (llcVar != null) {
                llcVar.f0();
                this.e.l0();
                this.e = null;
            }
            l10 l10Var = this.I;
            if (l10Var == null || !l10Var.g) {
                kkc kkcVar = this.n;
                if (kkcVar != null) {
                    kkcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new rr8(this, (byte) 6)).start();
                }
            } else {
                l10Var.a(null);
            }
            hyb hybVar = this.G;
            if (hybVar != null) {
                hybVar.o(false, null, 1L, 0.0f);
            }
            ol.r(this.L);
            if (hebVar != null) {
                ol.d3(hebVar);
                return;
            }
            return;
        }
        llc llcVar2 = this.e;
        if (llcVar2 != null) {
            llcVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        llc llcVar3 = new llc();
        this.e = llcVar3;
        llcVar3.E = true;
        llcVar3.K = new no3((ViewGroup) this, (Object) vdbVar, (Object) new Runnable[]{hebVar}, (byte) 25);
        kkc kkcVar2 = this.n;
        if (kkcVar2 != null) {
            kkcVar2.clearAnimation();
            kkc kkcVar3 = this.n;
            li4 li4Var = kkcVar3.b;
            if (li4Var != null) {
                li4Var.postRunnable(new ji4(li4Var, b2));
            }
            kkcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new kkc(this.e, getContext());
        this.H.e();
        kkc kkcVar4 = this.n;
        qm0 qm0Var = vdbVar.u ? null : this.H;
        kkcVar4.s = qm0Var;
        li4 li4Var2 = kkcVar4.b;
        if (li4Var2 != null && (vm0Var = li4Var2.J) != null) {
            qm0 qm0Var2 = vm0Var.t;
            if (qm0Var2 != null && qm0Var2.m != null) {
                qm0Var2.m = null;
            }
            vm0Var.t = qm0Var;
            if (qm0Var != null && qm0Var.m != vm0Var) {
                qm0Var.m = vm0Var;
                qm0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        l10 l10Var2 = this.I;
        if (l10Var2 == null || !l10Var2.g) {
            this.n.setAlpha(hebVar != null ? 1.0f : 0.0f);
            addView(this.n, sye.e(-2, -2, 51));
        } else {
            l10Var2.a(this.n);
        }
        km7 km7Var = new km7(this, (byte) 18);
        udb udbVar = vdbVar.d1;
        if (udbVar != null) {
            km7Var.a(udbVar);
        } else if (!vdbVar.K || Build.VERSION.SDK_INT < 24) {
            udb udbVar2 = new udb();
            vdbVar.d1 = udbVar2;
            km7Var.a(udbVar2);
        } else {
            Utilities.e.c(new rdb(vdbVar, km7Var, b));
        }
        File file = vdbVar.Z0;
        if (file == null) {
            file = vdbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        if (vdbVar.h) {
            j = (long) ((vdbVar.Z * vdbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = vdbVar.u && (arrayList = vdbVar.v) != null && arrayList.size() == 1 && ((s87) vdbVar.v.get(0)).D == 5;
        hyb hybVar2 = this.G;
        File file2 = vdbVar.Z0;
        if (file2 == null) {
            file2 = vdbVar.L;
        }
        hybVar2.o(z, file2.getAbsolutePath(), getDuration(), vdbVar.P);
        this.G.setVideoLeft(vdbVar.Z);
        this.G.setVideoRight(vdbVar.a0);
        hyb hybVar3 = this.G;
        if (hybVar3 == null || j <= 0) {
            return;
        }
        hybVar3.setProgress(j);
    }

    public final void u(vdb vdbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (vdbVar == null) {
            this.T = null;
            return;
        }
        long j = vdbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, vdbVar.a, j, vdbVar.y0);
        vdbVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        qm0 qm0Var = this.H;
        if (qm0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                qm0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                qm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                qm0Var.f(createBitmap, true);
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
                f = xze.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                ol.X3(this);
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
                                ol.X3(this);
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
                        nhb nhbVar = ((chb) this).D0;
                        nhbVar.p1.a(true, false, nhbVar.j0);
                        nhbVar.p1.b(nhbVar.d1.getText());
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
            vdb vdbVar = this.d;
            if ((U < vdbVar.E || U > vdbVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            llc llcVar = this.e;
            if (llcVar == null) {
                llcVar = this.y;
            }
            S = llcVar.S();
            c0 = llcVar.c0();
        }
        vdb vdbVar2 = this.d;
        float f = vdbVar2.F;
        float f2 = vdbVar2.E;
        float f3 = vdbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = vdbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (vdbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? ds7.W4 : ds7.E1)) {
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
        llc llcVar = this.e;
        if (llcVar != null) {
            llcVar.t0(hashSet.isEmpty());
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
            yu9 yu9Var = this.x;
            if (yu9Var != null && !yu9Var.D0) {
                yu9Var.D0 = true;
                yu9Var.E0.f(true, true);
                yu9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            vdb vdbVar = this.d;
            if ((U < vdbVar.s0 || U > vdbVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        vdb vdbVar2 = this.d;
        float f = vdbVar2.t0;
        float f2 = vdbVar2.s0;
        float f3 = vdbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = vdbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        yu9 yu9Var2 = this.x;
        if (yu9Var2 != null && yu9Var2.D0 != z2) {
            yu9Var2.D0 = z2;
            yu9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? ds7.W4 : ds7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
