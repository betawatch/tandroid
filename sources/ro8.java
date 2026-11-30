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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class ro8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public u33 B0;
    public bic E;
    public tl2 F;
    public avb G;
    public final tl0 H;
    public final n00 I;
    public long J;
    public long K;
    public final qo8 L;
    public final qo8 M;
    public final qo8 N;
    public tcb O;
    public boolean P;
    public final lm Q;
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
    public rab d;
    public float d0;
    public bic e;
    public float e0;
    public int f;
    public boolean f0;
    public final lm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public bhc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public ab8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public tcb w;
    public boolean w0;
    public zr9 x;
    public boolean x0;
    public bic y;
    public long y0;
    public Runnable z0;

    public ro8(Activity activity, tl0 tl0Var, n00 n00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new qo8(this, (byte) 1);
        this.L = new qo8(this, (byte) 2);
        this.M = new qo8(this, (byte) 3);
        this.N = new qo8(this, (byte) 4);
        this.Q = new lm(this, 0L, 350L, t43.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new lm(this, 0L, 320L, t43.g);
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
        this.H = tl0Var;
        this.I = n00Var;
        paint.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = ce7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ce7.s1(i).N0(-j);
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
        nz3 nz3Var;
        int[] iArr;
        nqb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(jf2.h(wallPaper))) {
                return m82.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                nz3Var = jf2.e(i).g(srb.d(wallPaper.settings.emoticon));
                if (nz3Var == null) {
                    return f(i, nz3Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (pqb.O0(string) == null || pqb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (pqb.O0(string2) == null || !pqb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                oqb oqbVar = pqb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (oqbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    oqb O0 = !z ? pqb.O0(str2) : pqb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? pqb.R0(null, str3, strArr) : pqb.R0(new File(O0.b), null, strArr);
                    iArr = pqb.hm;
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
                    jm2 I = pqb.I(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = pqb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                jm2 I2 = pqb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        nz3Var = null;
        if (nz3Var == null) {
        }
    }

    public static Drawable f(int i, final nz3 nz3Var, final boolean z) {
        if (nz3Var.l()) {
            pqb.I(nz3.d(z), nz3Var.g(i, z ? 1 : 0), ((mz3) nz3Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = nz3Var.g(i, z ? 1 : 0);
        int i2 = pqb.Ee;
        int i3 = g.get(i2, pqb.w0(null, i2, false));
        int i4 = pqb.Fe;
        int i5 = g.get(i4, pqb.w0(null, i4, false));
        int i6 = pqb.Ge;
        int i7 = g.get(i6, pqb.w0(null, i6, false));
        int i8 = pqb.He;
        int i9 = g.get(i8, pqb.w0(null, i8, false));
        final pi7 pi7Var = new pi7();
        pi7Var.g = false;
        pi7Var.r(nz3Var.j(z ? 1 : 0).settings.intensity, pi7Var.u);
        pi7Var.n(true, i3, i5, i7, i9);
        pi7Var.t(0);
        final int f = pi7Var.f();
        nz3Var.n(z ? 1 : 0, new ResultCallback() { // from class: po8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((vxc) pair.second).a;
                    nz3 nz3Var2 = nz3.this;
                    if (longValue != nz3Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = nz3Var2.j(z ? 1 : 0).settings.intensity;
                    pi7 pi7Var2 = pi7Var;
                    pi7Var2.r(i10, bitmap);
                    pi7Var2.s(f);
                    pi7Var2.q(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return pi7Var;
    }

    private void setupCollage(rab rabVar) {
        avb avbVar = this.G;
        if (avbVar != null) {
            avbVar.setCollage(rabVar != null ? rabVar.T : null);
        }
    }

    private void setupImage(rab rabVar) {
        Utilities.g.c(new b48(this, rabVar, (byte) 24));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        bic bicVar = this.e;
        float f3 = 0.0f;
        if (bicVar != null) {
            if (!this.P) {
                rab rabVar = this.d;
                if (rabVar == null) {
                    f2 = 1.0f;
                } else if (!rabVar.Y) {
                    f2 = rabVar.P;
                }
                bicVar.A0(f2);
            }
            f2 = 0.0f;
            bicVar.A0(f2);
        }
        bic bicVar2 = this.y;
        if (bicVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                rab rabVar2 = this.d;
                f = rabVar2 != null ? rabVar2.u0 : 1.0f;
            }
            bicVar2.A0(f);
        }
        bic bicVar3 = this.E;
        if (bicVar3 != null) {
            if (!this.P) {
                rab rabVar3 = this.d;
                f3 = rabVar3 != null ? rabVar3.G : 1.0f;
            }
            bicVar3.A0(f3);
        }
        tl2 tl2Var = this.F;
        if (tl2Var != null) {
            tl2Var.setMuted(this.P);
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
        rab rabVar = this.d;
        fArr[0] = rabVar.k0;
        fArr[1] = rabVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        rab rabVar2 = this.d;
        fArr[0] = rabVar2.k0 / 2.0f;
        fArr[1] = rabVar2.l0;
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
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof pi7) && ((pi7) drawable).u == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                rab.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            rab.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        u33 u33Var = this.B0;
        if (u33Var != null) {
            u33Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    rab rabVar = this.d;
                    int i = rabVar.k0;
                    int i2 = rabVar.l0;
                    int i3 = rabVar.Q;
                    jp6 jp6Var = rabVar.m0;
                    if (((i3 + jp6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = jp6Var.e;
                    float f2 = jp6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    jp6 jp6Var2 = this.d.m0;
                    canvas2.translate(jp6Var2.a * f3, jp6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    rab rabVar2 = this.d;
                    canvas2.translate((-rabVar2.k0) / 2.0f, (-rabVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                rab rabVar3 = this.d;
                int i4 = rabVar3.k0;
                int i5 = rabVar3.l0;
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
        jeb jebVar = ((ydb) this).D0;
        zdb zdbVar = jebVar.d1;
        boolean z = false;
        if (zdbVar == null || !zdbVar.O1) {
            za8 za8Var = jebVar.D1;
            h58 h58Var = za8Var.J;
            if (za8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    za8Var.E = false;
                    za8Var.F = System.currentTimeMillis();
                    za8Var.G = motionEvent.getX();
                    za8Var.H = motionEvent.getY();
                    ab8 ab8Var = za8Var.x;
                    if (ab8Var != null) {
                        za8Var.I = ab8Var.getEnhanceValue();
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
                    if (!za8Var.E && System.currentTimeMillis() - za8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(za8Var.H - y) < Math.abs(za8Var.G - x) && Math.abs(za8Var.G - x) > gl.e) {
                        za8Var.E = true;
                        gl.r(h58Var);
                        za8Var.r = true;
                        za8Var.invalidate();
                    }
                    if (za8Var.E) {
                        float f = x - za8Var.G;
                        if (za8Var.x == null) {
                            za8Var.y.run();
                        }
                        ab8 ab8Var2 = za8Var.x;
                        if (ab8Var2 == null) {
                            za8Var.E = false;
                        } else {
                            float enhanceValue = ab8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (gl.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(za8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (kha.o() == 2 ? 5 : 10)) {
                                    gl.X3(za8Var);
                                    za8Var.I = i;
                                }
                            } else {
                                try {
                                    za8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                za8Var.I = i;
                            }
                            za8Var.x.setEnhanceValue(i);
                            ab8 ab8Var3 = za8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ab8Var3 == null ? 0.0f : ab8Var3.getEnhanceValue()) * 100.0f)), za8Var.b, za8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            za8Var.f = staticLayout;
                            za8Var.h = staticLayout.getLineCount() > 0 ? za8Var.f.getLineWidth(0) : 0.0f;
                            za8Var.n = za8Var.f.getLineCount() > 0 ? za8Var.f.getLineLeft(0) : 0.0f;
                            za8Var.invalidate();
                        }
                    }
                    za8Var.G = x;
                    za8Var.H = y;
                } else if (action == 1 || action == 3) {
                    za8Var.E = false;
                    za8Var.F = -1L;
                    ab8 ab8Var4 = za8Var.x;
                    if (ab8Var4 != null) {
                        za8Var.I = ab8Var4.getEnhanceValue();
                    }
                    gl.e3(h58Var, 600L);
                }
            } else if (za8Var.r) {
                za8Var.r = false;
                za8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rab rabVar;
        rab rabVar2;
        bhc bhcVar = this.n;
        if (view == bhcVar && (rabVar2 = this.d) != null && rabVar2.u) {
            return false;
        }
        if ((view != bhcVar && view != this.r) || (rabVar = this.d) == null || rabVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            rab rabVar3 = this.d;
            int i = rabVar3.k0;
            int i2 = rabVar3.l0;
            int i3 = rabVar3.Q;
            jp6 jp6Var = rabVar3.m0;
            if (((i3 + jp6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = jp6Var.e;
            float f2 = jp6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            rab rabVar4 = this.d;
            canvas.translate((-rabVar4.k0) / 2.0f, (-rabVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(gfc gfcVar, View... viewArr) {
        bhc bhcVar;
        int M = (int) (gl.M(26.0f) * gl.p);
        int M2 = (int) (gl.M(30.33f) * gl.p);
        int M3 = (int) (gl.M(4.0f) * gl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (bhcVar = this.n) != null) {
                    r5[i] = bhcVar.getBitmap();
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
        Utilities.e.c(new rt2(M, M2, M3, r5, gfcVar, (byte) 1));
    }

    public int getContentHeight() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 1;
        }
        return rabVar.l0;
    }

    public int getContentWidth() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 1;
        }
        return rabVar.k0;
    }

    public long getCurrentPosition() {
        bic bicVar = this.e;
        if (bicVar != null) {
            return bicVar.S();
        }
        bic bicVar2 = this.y;
        if (bicVar2 != null) {
            return bicVar2.S();
        }
        bic bicVar3 = this.E;
        if (bicVar3 != null) {
            return bicVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        rab rabVar = this.d;
        if (rabVar != null) {
            double d = rabVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        bic bicVar = this.e;
        if (bicVar == null || bicVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        rab rabVar = this.d;
        if (rabVar == null) {
            return 0;
        }
        return rabVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public bhc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        rab rabVar;
        return (this.F == null || (rabVar = this.d) == null || !rabVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(rab rabVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (rabVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? gl.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (rabVar.K) {
                Bitmap bitmap = rabVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = rabVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(rabVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(rabVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && rabVar.K && rabVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = rabVar.Z0;
                        if (file == null) {
                            file = rabVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        ln1 ln1Var = new ln1((Object) this, (Object) rabVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = rabVar.K;
                        bitmapArr[0] = rab.q(ln1Var, measuredWidth, i, !z ? rabVar.Q : 0, !z);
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
        gl.d3(new sz6(this, bitmapArr, rabVar, zArr, (byte) 25));
    }

    public final void l(rab rabVar) {
        this.d = rabVar;
        if (rabVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (rabVar.K) {
            setupImage(rabVar);
            if (rabVar.A0 == 0 && rabVar.B0 == 0) {
                rabVar.y(new om8((ydb) this, (byte) 4));
            } else {
                r();
            }
        } else {
            setupImage(rabVar);
            r();
        }
        a();
        u(rabVar);
        q(rabVar, false);
        s(rabVar, null, false);
    }

    public final void m(long j) {
        bic bicVar = this.e;
        if (bicVar != null) {
            bicVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            bic bicVar2 = this.y;
            if (bicVar2 != null) {
                bicVar2.p0(j, false);
            } else {
                bic bicVar3 = this.E;
                if (bicVar3 != null) {
                    bicVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(rab rabVar, pbb pbbVar, long j) {
        this.d = rabVar;
        byte b = 0;
        if (rabVar == null) {
            t(null, pbbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (rabVar.v()) {
            setupImage(null);
            t(null, pbbVar, j);
            setupCollage(rabVar);
        } else if (rabVar.K) {
            setupImage(rabVar);
            setupCollage(null);
            t(rabVar, pbbVar, j);
            if (rabVar.A0 == 0 && rabVar.B0 == 0) {
                rabVar.y(new qo8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pbbVar, 0L);
            setupImage(rabVar);
            r();
        }
        a();
        u(rabVar);
        q(rabVar, false);
        s(rabVar, null, false);
    }

    public final void o(TextureView textureView, ab8 ab8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ab8Var;
        this.r = textureView;
        if (ab8Var != null) {
            int i = this.V;
            int i2 = this.W;
            og4 og4Var = ab8Var.m0;
            if (og4Var != null) {
                og4Var.f(i, i2);
            } else {
                ab8Var.K0 = i;
                ab8Var.L0 = i2;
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

    public final void p(y57 y57Var) {
        long duration;
        rab rabVar = this.d;
        if (rabVar != null) {
            rabVar.j = true;
            if (y57Var != null) {
                int i = y57Var.K1;
                if (y57Var.k != null) {
                    TLRPC.Document F0 = y57Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(y57Var.k.attachPath)) {
                        tc4.H(i);
                        File K = tc4.K(F0, null, false, true);
                        if (K == null || !K.exists()) {
                            tc4.H(i);
                            K = tc4.K(F0, null, true, true);
                            if (K == null || !K.exists()) {
                                rab rabVar2 = this.d;
                                rabVar2.y = null;
                                rabVar2.z = null;
                                rabVar2.A = null;
                                rabVar2.B = null;
                                rabVar2.D = 0L;
                                rabVar2.C = 0L;
                                rabVar2.E = 0.0f;
                                rabVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = K.getAbsolutePath();
                        }
                        this.d.y = K.getAbsolutePath();
                    } else {
                        this.d.y = y57Var.k.attachPath;
                    }
                    rab rabVar3 = this.d;
                    rabVar3.A = null;
                    rabVar3.B = null;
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
                    rab rabVar4 = this.d;
                    rabVar4.D = 0L;
                    if (rabVar4.K) {
                        rabVar4.D = (long) (rabVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            rab rabVar5 = ((sl2) obj).n;
                            if (rabVar5 != null && rabVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    rab rabVar6 = this.d;
                    duration = rabVar6.K ? getDuration() : rabVar6.C;
                    avb avbVar = this.G;
                    int maxCount = avbVar == null ? 1 : avbVar.getMaxCount();
                    rab rabVar7 = this.d;
                    rabVar7.F = rabVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            rabVar.y = null;
            rabVar.z = null;
            rabVar.A = null;
            rabVar.B = null;
            rabVar.D = 0L;
            rabVar.C = 0L;
            rabVar.E = 0.0f;
            rabVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(rab rabVar, boolean z) {
        boolean z2;
        bic bicVar = this.E;
        if (bicVar != null) {
            bicVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (rabVar != null) {
            avb avbVar = this.G;
            boolean z3 = false;
            if (avbVar != null) {
                String str = rabVar.y;
                String str2 = rabVar.A;
                String str3 = rabVar.B;
                long j = rabVar.C;
                long j2 = rabVar.D;
                float f = rabVar.E;
                float f2 = rabVar.F;
                float f3 = rabVar.G;
                if (!TextUtils.equals(avbVar.P, str)) {
                    tub tubVar = avbVar.b0;
                    if (tubVar != null) {
                        tubVar.a();
                        avbVar.b0 = null;
                        avbVar.V = false;
                    }
                    avbVar.P = str;
                    avbVar.p();
                }
                avbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                avbVar.O = !isEmpty;
                if (isEmpty) {
                    avbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (avbVar.O) {
                    avbVar.S = j;
                    avbVar.R = j2 - ((long) (j * f));
                    avbVar.T = f;
                    avbVar.U = f2;
                    avbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, avbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        avbVar.N0 = staticLayout;
                        avbVar.O0 = staticLayout.getLineCount() > 0 ? avbVar.N0.getLineWidth(0) : 0.0f;
                        avbVar.P0 = avbVar.N0.getLineCount() > 0 ? avbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        avbVar.O0 = 0.0f;
                        avbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, avbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        avbVar.R0 = staticLayout2;
                        avbVar.S0 = staticLayout2.getLineCount() > 0 ? avbVar.R0.getLineWidth(0) : 0.0f;
                        avbVar.T0 = avbVar.R0.getLineCount() > 0 ? avbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        avbVar.S0 = 0.0f;
                        avbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    avbVar.f0.f(avbVar.O, true);
                }
                avbVar.invalidate();
            } else {
                z2 = true;
            }
            if (rabVar.y != null) {
                bic bicVar2 = new bic();
                this.E = bicVar2;
                bicVar2.E = z2;
                bicVar2.K = new jj3((Object) this, (byte) 27);
                bicVar2.i0(Uri.fromFile(new File(rabVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (rabVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            jeb jebVar = ((ydb) this).D0;
            ndb ndbVar = jebVar.w1;
            if (ndbVar != null) {
                rab rabVar2 = jebVar.L1;
                if (rabVar2 != null && rabVar2.y != null) {
                    z3 = z2;
                }
                ndbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : gl.q.y;
        rab rabVar = this.d;
        int i = rabVar.A0;
        Paint paint = this.U;
        if (i == 0 || rabVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new jq0((Object) this, measuredHeight, (byte) 3).a(yle.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            rab rabVar2 = this.d;
            int i2 = rabVar2.A0;
            this.V = i2;
            int i3 = rabVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            bhc bhcVar = this.n;
            if (bhcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                og4 og4Var = bhcVar.b;
                if (og4Var == null) {
                    bhcVar.n = i4;
                    bhcVar.r = i5;
                } else {
                    og4Var.f(i4, i5);
                }
            }
            ab8 ab8Var = this.s;
            if (ab8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                og4 og4Var2 = ab8Var.m0;
                if (og4Var2 != null) {
                    og4Var2.f(i6, i7);
                } else {
                    ab8Var.K0 = i6;
                    ab8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(rab rabVar, zr9 zr9Var, boolean z) {
        bic bicVar;
        if (rabVar == null || rabVar.o0 == null) {
            bic bicVar2 = this.y;
            if (bicVar2 != null) {
                bicVar2.f0();
                this.y.l0();
                this.y = null;
            }
            avb avbVar = this.G;
            if (avbVar != null) {
                avbVar.setRoundNull(z);
            }
            this.x = null;
            gl.r(this.L);
            return;
        }
        bic bicVar3 = this.y;
        if (bicVar3 != null) {
            bicVar3.l0();
            this.y = null;
        }
        bic bicVar4 = new bic();
        this.y = bicVar4;
        bicVar4.E = true;
        bicVar4.K = new hk4((Object) this, (byte) 29);
        this.y.i0(Uri.fromFile(rabVar.o0), "other");
        b();
        this.x = zr9Var;
        if (zr9Var != null && (bicVar = this.y) != null) {
            bicVar.z0(zr9Var.w0);
        }
        this.G.n(rabVar.o0.getAbsolutePath(), rabVar.q0, rabVar.r0, rabVar.s0, rabVar.t0, rabVar.u0, z);
        y(true);
    }

    public void set(rab rabVar) {
        n(rabVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(tl2 tl2Var) {
        this.F = tl2Var;
    }

    public void setCropEditorDrawing(u33 u33Var) {
        if (this.B0 != u33Var) {
            this.B0 = u33Var;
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

    public void setVideoTimelineView(avb avbVar) {
        this.G = avbVar;
        if (avbVar != null) {
            avbVar.setDelegate(new e44(this, (byte) 26));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(rab rabVar, pbb pbbVar, long j) {
        ArrayList arrayList;
        yl0 yl0Var;
        byte b = 5;
        if (rabVar == null || rabVar.v()) {
            bic bicVar = this.e;
            if (bicVar != null) {
                bicVar.f0();
                this.e.l0();
                this.e = null;
            }
            n00 n00Var = this.I;
            if (n00Var == null || !n00Var.g) {
                bhc bhcVar = this.n;
                if (bhcVar != null) {
                    bhcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new qo8(this, b)).start();
                }
            } else {
                n00Var.a(null);
            }
            avb avbVar = this.G;
            if (avbVar != null) {
                avbVar.o(false, null, 1L, 0.0f);
            }
            gl.r(this.L);
            if (pbbVar != null) {
                gl.d3(pbbVar);
                return;
            }
            return;
        }
        bic bicVar2 = this.e;
        if (bicVar2 != null) {
            bicVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        bic bicVar3 = new bic();
        this.e = bicVar3;
        bicVar3.E = true;
        bicVar3.K = new zm3((ViewGroup) this, (Object) rabVar, (Object) new Runnable[]{pbbVar}, (byte) 24);
        bhc bhcVar2 = this.n;
        if (bhcVar2 != null) {
            bhcVar2.clearAnimation();
            bhc bhcVar3 = this.n;
            og4 og4Var = bhcVar3.b;
            if (og4Var != null) {
                og4Var.postRunnable(new mg4(og4Var, b3));
            }
            bhcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new bhc(this.e, getContext());
        this.H.e();
        bhc bhcVar4 = this.n;
        tl0 tl0Var = rabVar.u ? null : this.H;
        bhcVar4.s = tl0Var;
        og4 og4Var2 = bhcVar4.b;
        if (og4Var2 != null && (yl0Var = og4Var2.J) != null) {
            tl0 tl0Var2 = yl0Var.t;
            if (tl0Var2 != null && tl0Var2.m != null) {
                tl0Var2.m = null;
            }
            yl0Var.t = tl0Var;
            if (tl0Var != null && tl0Var.m != yl0Var) {
                tl0Var.m = yl0Var;
                tl0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        n00 n00Var2 = this.I;
        if (n00Var2 == null || !n00Var2.g) {
            this.n.setAlpha(pbbVar != null ? 1.0f : 0.0f);
            addView(this.n, que.e(-2, -2, 51));
        } else {
            n00Var2.a(this.n);
        }
        sj7 sj7Var = new sj7(this, (byte) 18);
        qab qabVar = rabVar.d1;
        if (qabVar != null) {
            sj7Var.a(qabVar);
        } else if (!rabVar.K || Build.VERSION.SDK_INT < 24) {
            qab qabVar2 = new qab();
            rabVar.d1 = qabVar2;
            sj7Var.a(qabVar2);
        } else {
            Utilities.e.c(new nab(rabVar, sj7Var, b2));
        }
        File file = rabVar.Z0;
        if (file == null) {
            file = rabVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        long j2 = rabVar.h ? (long) ((rabVar.Z * rabVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = rabVar.u && (arrayList = rabVar.v) != null && arrayList.size() == 1 && ((y57) rabVar.v.get(0)).D == 5;
        avb avbVar2 = this.G;
        File file2 = rabVar.Z0;
        if (file2 == null) {
            file2 = rabVar.L;
        }
        avbVar2.o(z, file2.getAbsolutePath(), getDuration(), rabVar.P);
        this.G.setVideoLeft(rabVar.Z);
        this.G.setVideoRight(rabVar.a0);
        avb avbVar3 = this.G;
        if (avbVar3 == null || j2 <= 0) {
            return;
        }
        avbVar3.setProgress(j2);
    }

    public final void u(rab rabVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (rabVar == null) {
            this.T = null;
            return;
        }
        long j = rabVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, rabVar.a, j, rabVar.y0);
        rabVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        tl0 tl0Var = this.H;
        if (tl0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                tl0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                tl0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                tl0Var.f(createBitmap, true);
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
                f = awe.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                gl.X3(this);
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
                                gl.X3(this);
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
                        jeb jebVar = ((ydb) this).D0;
                        jebVar.p1.a(true, false, jebVar.j0);
                        jebVar.p1.b(jebVar.d1.getText());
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
            rab rabVar = this.d;
            if ((U < rabVar.E || U > rabVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            bic bicVar = this.e;
            if (bicVar == null) {
                bicVar = this.y;
            }
            S = bicVar.S();
            c0 = bicVar.c0();
        }
        rab rabVar2 = this.d;
        float f = rabVar2.F;
        float f2 = rabVar2.E;
        float f3 = rabVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = rabVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (rabVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? ep7.W4 : ep7.E1)) {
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
        bic bicVar = this.e;
        if (bicVar != null) {
            bicVar.t0(hashSet.isEmpty());
        }
        tl2 tl2Var = this.F;
        if (tl2Var != null) {
            tl2Var.setPlaying(hashSet.isEmpty());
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
            zr9 zr9Var = this.x;
            if (zr9Var != null && !zr9Var.D0) {
                zr9Var.D0 = true;
                zr9Var.E0.f(true, true);
                zr9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            rab rabVar = this.d;
            if ((U < rabVar.s0 || U > rabVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        rab rabVar2 = this.d;
        float f = rabVar2.t0;
        float f2 = rabVar2.s0;
        float f3 = rabVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = rabVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        zr9 zr9Var2 = this.x;
        if (zr9Var2 != null && zr9Var2.D0 != z2) {
            zr9Var2.D0 = z2;
            zr9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? ep7.W4 : ep7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
