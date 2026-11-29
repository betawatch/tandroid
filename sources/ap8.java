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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class ap8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public s43 B0;
    public mic E;
    public rm2 F;
    public mvb G;
    public final tm0 H;
    public final n10 I;
    public long J;
    public long K;
    public final zo8 L;
    public final zo8 M;
    public final zo8 N;
    public bdb O;
    public boolean P;
    public final mn Q;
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
    public zab d;
    public float d0;
    public mic e;
    public float e0;
    public int f;
    public boolean f0;
    public final mn g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public mhc n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public kb8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public bdb w;
    public boolean w0;
    public hs9 x;
    public boolean x0;
    public mic y;
    public long y0;
    public Runnable z0;

    public ap8(Activity activity, tm0 tm0Var, n10 n10Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new zo8(this, (byte) 1);
        this.L = new zo8(this, (byte) 2);
        this.M = new zo8(this, (byte) 3);
        this.N = new zo8(this, (byte) 4);
        this.Q = new mn(this, 0L, 350L, r53.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new mn(this, 0L, 320L, r53.g);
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
        this.H = tm0Var;
        this.I = n10Var;
        paint.setStrokeWidth(hm.L(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(hm.L(3.0f), 0.0f, hm.L(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
            if (Z1 != null) {
                wallPaper = Z1.wallpaper;
            }
        } else {
            TLRPC.ChatFull O0 = ye7.t1(i).O0(-j);
            if (O0 != null) {
                wallPaper = O0.wallpaper;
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
        j04 j04Var;
        int[] iArr;
        zqb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(gg2.h(wallPaper))) {
                return j92.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                j04Var = gg2.e(i).g(fsb.d(wallPaper.settings.emoticon));
                if (j04Var == null) {
                    return f(i, j04Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (brb.O0(string) == null || brb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (brb.O0(string2) == null || !brb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                arb arbVar = brb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (arbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    arb O0 = !z ? brb.O0(str2) : brb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? brb.R0(null, str3, strArr) : brb.R0(new File(O0.b), null, strArr);
                    iArr = brb.hm;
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
                    hn2 I = brb.I(O0, sparseIntArray, strArr[0], 0, true);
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
                iArr = brb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                hn2 I2 = brb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        j04Var = null;
        if (j04Var == null) {
        }
    }

    public static Drawable f(int i, final j04 j04Var, final boolean z) {
        if (j04Var.l()) {
            brb.I(j04.d(z), j04Var.g(i, z ? 1 : 0), ((i04) j04Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = j04Var.g(i, z ? 1 : 0);
        int i2 = brb.Ee;
        int i3 = g.get(i2, brb.w0(null, i2, false));
        int i4 = brb.Fe;
        int i5 = g.get(i4, brb.w0(null, i4, false));
        int i6 = brb.Ge;
        int i7 = g.get(i6, brb.w0(null, i6, false));
        int i8 = brb.He;
        int i9 = g.get(i8, brb.w0(null, i8, false));
        final lj7 lj7Var = new lj7();
        lj7Var.g = false;
        lj7Var.r(j04Var.j(z ? 1 : 0).settings.intensity, lj7Var.u);
        lj7Var.n(true, i3, i5, i7, i9);
        lj7Var.t(0);
        final int f = lj7Var.f();
        j04Var.n(z ? 1 : 0, new ResultCallback() { // from class: yo8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((fyc) pair.second).a;
                    j04 j04Var2 = j04.this;
                    if (longValue != j04Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = j04Var2.j(z ? 1 : 0).settings.intensity;
                    lj7 lj7Var2 = lj7Var;
                    lj7Var2.r(i10, bitmap);
                    lj7Var2.s(f);
                    lj7Var2.q(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return lj7Var;
    }

    private void setupCollage(zab zabVar) {
        mvb mvbVar = this.G;
        if (mvbVar != null) {
            mvbVar.setCollage(zabVar != null ? zabVar.T : null);
        }
    }

    private void setupImage(zab zabVar) {
        Utilities.g.c(new h78(this, zabVar, (byte) 21));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        mic micVar = this.e;
        float f3 = 0.0f;
        if (micVar != null) {
            if (!this.P) {
                zab zabVar = this.d;
                if (zabVar == null) {
                    f2 = 1.0f;
                } else if (!zabVar.Y) {
                    f2 = zabVar.P;
                }
                micVar.A0(f2);
            }
            f2 = 0.0f;
            micVar.A0(f2);
        }
        mic micVar2 = this.y;
        if (micVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                zab zabVar2 = this.d;
                f = zabVar2 != null ? zabVar2.u0 : 1.0f;
            }
            micVar2.A0(f);
        }
        mic micVar3 = this.E;
        if (micVar3 != null) {
            if (!this.P) {
                zab zabVar3 = this.d;
                f3 = zabVar3 != null ? zabVar3.G : 1.0f;
            }
            micVar3.A0(f3);
        }
        rm2 rm2Var = this.F;
        if (rm2Var != null) {
            rm2Var.setMuted(this.P);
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
        zab zabVar = this.d;
        fArr[0] = zabVar.k0;
        fArr[1] = zabVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        zab zabVar2 = this.d;
        fArr[0] = zabVar2.k0 / 2.0f;
        fArr[1] = zabVar2.l0;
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
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof lj7) && ((lj7) drawable).u == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                zab.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            zab.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        s43 s43Var = this.B0;
        if (s43Var != null) {
            s43Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    zab zabVar = this.d;
                    int i = zabVar.k0;
                    int i2 = zabVar.l0;
                    int i3 = zabVar.Q;
                    dq6 dq6Var = zabVar.m0;
                    if (((i3 + dq6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = dq6Var.e;
                    float f2 = dq6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    dq6 dq6Var2 = this.d.m0;
                    canvas2.translate(dq6Var2.a * f3, dq6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    zab zabVar2 = this.d;
                    canvas2.translate((-zabVar2.k0) / 2.0f, (-zabVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                zab zabVar3 = this.d;
                int i4 = zabVar3.k0;
                int i5 = zabVar3.l0;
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
        seb sebVar = ((heb) this).D0;
        ieb iebVar = sebVar.d1;
        boolean z = false;
        if (iebVar == null || !iebVar.O1) {
            jb8 jb8Var = sebVar.D1;
            z48 z48Var = jb8Var.J;
            if (jb8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    jb8Var.E = false;
                    jb8Var.F = System.currentTimeMillis();
                    jb8Var.G = motionEvent.getX();
                    jb8Var.H = motionEvent.getY();
                    kb8 kb8Var = jb8Var.x;
                    if (kb8Var != null) {
                        jb8Var.I = kb8Var.getEnhanceValue();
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
                    if (!jb8Var.E && System.currentTimeMillis() - jb8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(jb8Var.H - y) < Math.abs(jb8Var.G - x) && Math.abs(jb8Var.G - x) > hm.e) {
                        jb8Var.E = true;
                        hm.r(z48Var);
                        jb8Var.r = true;
                        jb8Var.invalidate();
                    }
                    if (jb8Var.E) {
                        float f = x - jb8Var.G;
                        if (jb8Var.x == null) {
                            jb8Var.y.run();
                        }
                        kb8 kb8Var2 = jb8Var.x;
                        if (kb8Var2 == null) {
                            jb8Var.E = false;
                        } else {
                            float enhanceValue = kb8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (hm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(jb8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (rha.o() == 2 ? 5 : 10)) {
                                    hm.W3(jb8Var);
                                    jb8Var.I = i;
                                }
                            } else {
                                try {
                                    jb8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                jb8Var.I = i;
                            }
                            jb8Var.x.setEnhanceValue(i);
                            kb8 kb8Var3 = jb8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((kb8Var3 == null ? 0.0f : kb8Var3.getEnhanceValue()) * 100.0f)), jb8Var.b, jb8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            jb8Var.f = staticLayout;
                            jb8Var.h = staticLayout.getLineCount() > 0 ? jb8Var.f.getLineWidth(0) : 0.0f;
                            jb8Var.n = jb8Var.f.getLineCount() > 0 ? jb8Var.f.getLineLeft(0) : 0.0f;
                            jb8Var.invalidate();
                        }
                    }
                    jb8Var.G = x;
                    jb8Var.H = y;
                } else if (action == 1 || action == 3) {
                    jb8Var.E = false;
                    jb8Var.F = -1L;
                    kb8 kb8Var4 = jb8Var.x;
                    if (kb8Var4 != null) {
                        jb8Var.I = kb8Var4.getEnhanceValue();
                    }
                    hm.d3(z48Var, 600L);
                }
            } else if (jb8Var.r) {
                jb8Var.r = false;
                jb8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zab zabVar;
        zab zabVar2;
        mhc mhcVar = this.n;
        if (view == mhcVar && (zabVar2 = this.d) != null && zabVar2.u) {
            return false;
        }
        if ((view != mhcVar && view != this.r) || (zabVar = this.d) == null || zabVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            zab zabVar3 = this.d;
            int i = zabVar3.k0;
            int i2 = zabVar3.l0;
            int i3 = zabVar3.Q;
            dq6 dq6Var = zabVar3.m0;
            if (((i3 + dq6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = dq6Var.e;
            float f2 = dq6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            zab zabVar4 = this.d;
            canvas.translate((-zabVar4.k0) / 2.0f, (-zabVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(rfc rfcVar, View... viewArr) {
        mhc mhcVar;
        int L = (int) (hm.L(26.0f) * hm.p);
        int L2 = (int) (hm.L(30.33f) * hm.p);
        int L3 = (int) (hm.L(4.0f) * hm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (mhcVar = this.n) != null) {
                    r5[i] = mhcVar.getBitmap();
                } else if (view2 instanceof TextureView) {
                    r5[i] = ((TextureView) view2).getBitmap();
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    r5[i] = Bitmap.createBitmap(L, L2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(r5[i]);
                    canvas.save();
                    float max = Math.max(L / viewArr[i].getWidth(), L2 / viewArr[i].getHeight());
                    canvas.scale(max, max);
                    viewArr[i].draw(canvas);
                    canvas.restore();
                }
            }
        }
        Utilities.e.c(new nu2(L, L2, L3, r5, rfcVar, (byte) 1));
    }

    public int getContentHeight() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 1;
        }
        return zabVar.l0;
    }

    public int getContentWidth() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 1;
        }
        return zabVar.k0;
    }

    public long getCurrentPosition() {
        mic micVar = this.e;
        if (micVar != null) {
            return micVar.S();
        }
        mic micVar2 = this.y;
        if (micVar2 != null) {
            return micVar2.S();
        }
        mic micVar3 = this.E;
        if (micVar3 != null) {
            return micVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        zab zabVar = this.d;
        if (zabVar != null) {
            double d = zabVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        mic micVar = this.e;
        if (micVar == null || micVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        zab zabVar = this.d;
        if (zabVar == null) {
            return 0;
        }
        return zabVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public mhc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        zab zabVar;
        return (this.F == null || (zabVar = this.d) == null || !zabVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(zab zabVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (zabVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? hm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (zabVar.K) {
                Bitmap bitmap = zabVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = zabVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(zabVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(zabVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && zabVar.K && zabVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = zabVar.Z0;
                        if (file == null) {
                            file = zabVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        jo1 jo1Var = new jo1((Object) this, (Object) zabVar, j2, (Object) file.getPath(), (byte) 6);
                        boolean z = zabVar.K;
                        bitmapArr[0] = zab.q(jo1Var, measuredWidth, i, !z ? zabVar.Q : 0, !z);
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
        hm.c3(new l07(this, bitmapArr, zabVar, zArr, (byte) 24));
    }

    public final void l(zab zabVar) {
        this.d = zabVar;
        if (zabVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zabVar.K) {
            setupImage(zabVar);
            if (zabVar.A0 == 0 && zabVar.B0 == 0) {
                zabVar.y(new zo8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(zabVar);
            r();
        }
        a();
        u(zabVar);
        q(zabVar, false);
        s(zabVar, null, false);
    }

    public final void m(long j) {
        mic micVar = this.e;
        if (micVar != null) {
            micVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            mic micVar2 = this.y;
            if (micVar2 != null) {
                micVar2.p0(j, false);
            } else {
                mic micVar3 = this.E;
                if (micVar3 != null) {
                    micVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(zab zabVar, wbb wbbVar, long j) {
        this.d = zabVar;
        byte b = 0;
        if (zabVar == null) {
            t(null, wbbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zabVar.v()) {
            setupImage(null);
            t(null, wbbVar, j);
            setupCollage(zabVar);
        } else if (zabVar.K) {
            setupImage(zabVar);
            setupCollage(null);
            t(zabVar, wbbVar, j);
            if (zabVar.A0 == 0 && zabVar.B0 == 0) {
                zabVar.y(new zo8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, wbbVar, 0L);
            setupImage(zabVar);
            r();
        }
        a();
        u(zabVar);
        q(zabVar, false);
        s(zabVar, null, false);
    }

    public final void o(TextureView textureView, kb8 kb8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = kb8Var;
        this.r = textureView;
        if (kb8Var != null) {
            int i = this.V;
            int i2 = this.W;
            vg4 vg4Var = kb8Var.m0;
            if (vg4Var != null) {
                vg4Var.f(i, i2);
            } else {
                kb8Var.K0 = i;
                kb8Var.L0 = i2;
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

    public final void p(s67 s67Var) {
        long duration;
        zab zabVar = this.d;
        if (zabVar != null) {
            zabVar.j = true;
            if (s67Var != null) {
                int i = s67Var.K1;
                if (s67Var.k != null) {
                    TLRPC.Document F0 = s67Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(s67Var.k.attachPath)) {
                        ad4.G(i);
                        File J = ad4.J(F0, null, false, true);
                        if (J == null || !J.exists()) {
                            ad4.G(i);
                            J = ad4.J(F0, null, true, true);
                            if (J == null || !J.exists()) {
                                zab zabVar2 = this.d;
                                zabVar2.y = null;
                                zabVar2.z = null;
                                zabVar2.A = null;
                                zabVar2.B = null;
                                zabVar2.D = 0L;
                                zabVar2.C = 0L;
                                zabVar2.E = 0.0f;
                                zabVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = J.getAbsolutePath();
                        }
                        this.d.y = J.getAbsolutePath();
                    } else {
                        this.d.y = s67Var.k.attachPath;
                    }
                    zab zabVar3 = this.d;
                    zabVar3.A = null;
                    zabVar3.B = null;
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
                    zab zabVar4 = this.d;
                    zabVar4.D = 0L;
                    if (zabVar4.K) {
                        zabVar4.D = (long) (zabVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zab zabVar5 = ((qm2) obj).n;
                            if (zabVar5 != null && zabVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    zab zabVar6 = this.d;
                    duration = zabVar6.K ? getDuration() : zabVar6.C;
                    mvb mvbVar = this.G;
                    int maxCount = mvbVar == null ? 1 : mvbVar.getMaxCount();
                    zab zabVar7 = this.d;
                    zabVar7.F = zabVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            zabVar.y = null;
            zabVar.z = null;
            zabVar.A = null;
            zabVar.B = null;
            zabVar.D = 0L;
            zabVar.C = 0L;
            zabVar.E = 0.0f;
            zabVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(zab zabVar, boolean z) {
        boolean z2;
        mic micVar = this.E;
        if (micVar != null) {
            micVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (zabVar != null) {
            mvb mvbVar = this.G;
            boolean z3 = false;
            if (mvbVar != null) {
                String str = zabVar.y;
                String str2 = zabVar.A;
                String str3 = zabVar.B;
                long j = zabVar.C;
                long j2 = zabVar.D;
                float f = zabVar.E;
                float f2 = zabVar.F;
                float f3 = zabVar.G;
                if (!TextUtils.equals(mvbVar.P, str)) {
                    fvb fvbVar = mvbVar.b0;
                    if (fvbVar != null) {
                        fvbVar.a();
                        mvbVar.b0 = null;
                        mvbVar.V = false;
                    }
                    mvbVar.P = str;
                    mvbVar.p();
                }
                mvbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                mvbVar.O = !isEmpty;
                if (isEmpty) {
                    mvbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (mvbVar.O) {
                    mvbVar.S = j;
                    mvbVar.R = j2 - ((long) (j * f));
                    mvbVar.T = f;
                    mvbVar.U = f2;
                    mvbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, mvbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        mvbVar.N0 = staticLayout;
                        mvbVar.O0 = staticLayout.getLineCount() > 0 ? mvbVar.N0.getLineWidth(0) : 0.0f;
                        mvbVar.P0 = mvbVar.N0.getLineCount() > 0 ? mvbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        mvbVar.O0 = 0.0f;
                        mvbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, mvbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        mvbVar.R0 = staticLayout2;
                        mvbVar.S0 = staticLayout2.getLineCount() > 0 ? mvbVar.R0.getLineWidth(0) : 0.0f;
                        mvbVar.T0 = mvbVar.R0.getLineCount() > 0 ? mvbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        mvbVar.S0 = 0.0f;
                        mvbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    mvbVar.f0.f(mvbVar.O, true);
                }
                mvbVar.invalidate();
            } else {
                z2 = true;
            }
            if (zabVar.y != null) {
                mic micVar2 = new mic();
                this.E = micVar2;
                micVar2.E = z2;
                micVar2.K = new a54((Object) this, (byte) 25);
                micVar2.i0(Uri.fromFile(new File(zabVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (zabVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            seb sebVar = ((heb) this).D0;
            wdb wdbVar = sebVar.w1;
            if (wdbVar != null) {
                zab zabVar2 = sebVar.L1;
                if (zabVar2 != null && zabVar2.y != null) {
                    z3 = z2;
                }
                wdbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : hm.q.y;
        zab zabVar = this.d;
        int i = zabVar.A0;
        Paint paint = this.U;
        if (i == 0 || zabVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new jr0((Object) this, measuredHeight, (byte) 3).a(lme.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            zab zabVar2 = this.d;
            int i2 = zabVar2.A0;
            this.V = i2;
            int i3 = zabVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            mhc mhcVar = this.n;
            if (mhcVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                vg4 vg4Var = mhcVar.b;
                if (vg4Var == null) {
                    mhcVar.n = i4;
                    mhcVar.r = i5;
                } else {
                    vg4Var.f(i4, i5);
                }
            }
            kb8 kb8Var = this.s;
            if (kb8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                vg4 vg4Var2 = kb8Var.m0;
                if (vg4Var2 != null) {
                    vg4Var2.f(i6, i7);
                } else {
                    kb8Var.K0 = i6;
                    kb8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(zab zabVar, hs9 hs9Var, boolean z) {
        mic micVar;
        if (zabVar == null || zabVar.o0 == null) {
            mic micVar2 = this.y;
            if (micVar2 != null) {
                micVar2.f0();
                this.y.l0();
                this.y = null;
            }
            mvb mvbVar = this.G;
            if (mvbVar != null) {
                mvbVar.setRoundNull(z);
            }
            this.x = null;
            hm.r(this.L);
            return;
        }
        mic micVar3 = this.y;
        if (micVar3 != null) {
            micVar3.l0();
            this.y = null;
        }
        mic micVar4 = new mic();
        this.y = micVar4;
        micVar4.E = true;
        micVar4.K = new dj4((Object) this, (byte) 29);
        this.y.i0(Uri.fromFile(zabVar.o0), "other");
        b();
        this.x = hs9Var;
        if (hs9Var != null && (micVar = this.y) != null) {
            micVar.z0(hs9Var.w0);
        }
        this.G.n(zabVar.o0.getAbsolutePath(), zabVar.q0, zabVar.r0, zabVar.s0, zabVar.t0, zabVar.u0, z);
        y(true);
    }

    public void set(zab zabVar) {
        n(zabVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(rm2 rm2Var) {
        this.F = rm2Var;
    }

    public void setCropEditorDrawing(s43 s43Var) {
        if (this.B0 != s43Var) {
            this.B0 = s43Var;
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

    public void setVideoTimelineView(mvb mvbVar) {
        this.G = mvbVar;
        if (mvbVar != null) {
            mvbVar.setDelegate(new ci4((Object) this, (byte) 27));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(zab zabVar, wbb wbbVar, long j) {
        ArrayList arrayList;
        ym0 ym0Var;
        if (zabVar == null || zabVar.v()) {
            mic micVar = this.e;
            if (micVar != null) {
                micVar.f0();
                this.e.l0();
                this.e = null;
            }
            n10 n10Var = this.I;
            if (n10Var == null || !n10Var.g) {
                mhc mhcVar = this.n;
                if (mhcVar != null) {
                    mhcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new zo8(this, (byte) 6)).start();
                }
            } else {
                n10Var.a(null);
            }
            mvb mvbVar = this.G;
            if (mvbVar != null) {
                mvbVar.o(false, null, 1L, 0.0f);
            }
            hm.r(this.L);
            if (wbbVar != null) {
                hm.c3(wbbVar);
                return;
            }
            return;
        }
        mic micVar2 = this.e;
        if (micVar2 != null) {
            micVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        mic micVar3 = new mic();
        this.e = micVar3;
        micVar3.E = true;
        micVar3.K = new wn3((ViewGroup) this, (Object) zabVar, (Object) new Runnable[]{wbbVar}, (byte) 25);
        mhc mhcVar2 = this.n;
        if (mhcVar2 != null) {
            mhcVar2.clearAnimation();
            mhc mhcVar3 = this.n;
            vg4 vg4Var = mhcVar3.b;
            if (vg4Var != null) {
                vg4Var.postRunnable(new tg4(vg4Var, b2));
            }
            mhcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new mhc(this.e, getContext());
        this.H.e();
        mhc mhcVar4 = this.n;
        tm0 tm0Var = zabVar.u ? null : this.H;
        mhcVar4.s = tm0Var;
        vg4 vg4Var2 = mhcVar4.b;
        if (vg4Var2 != null && (ym0Var = vg4Var2.J) != null) {
            tm0 tm0Var2 = ym0Var.t;
            if (tm0Var2 != null && tm0Var2.m != null) {
                tm0Var2.m = null;
            }
            ym0Var.t = tm0Var;
            if (tm0Var != null && tm0Var.m != ym0Var) {
                tm0Var.m = ym0Var;
                tm0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        n10 n10Var2 = this.I;
        if (n10Var2 == null || !n10Var2.g) {
            this.n.setAlpha(wbbVar != null ? 1.0f : 0.0f);
            addView(this.n, dve.e(-2, -2, 51));
        } else {
            n10Var2.a(this.n);
        }
        nk7 nk7Var = new nk7(this, (byte) 18);
        yab yabVar = zabVar.d1;
        if (yabVar != null) {
            nk7Var.a(yabVar);
        } else if (!zabVar.K || Build.VERSION.SDK_INT < 24) {
            yab yabVar2 = new yab();
            zabVar.d1 = yabVar2;
            nk7Var.a(yabVar2);
        } else {
            Utilities.e.c(new vab(zabVar, nk7Var, b));
        }
        File file = zabVar.Z0;
        if (file == null) {
            file = zabVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        if (zabVar.h) {
            j = (long) ((zabVar.Z * zabVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = zabVar.u && (arrayList = zabVar.v) != null && arrayList.size() == 1 && ((s67) zabVar.v.get(0)).D == 5;
        mvb mvbVar2 = this.G;
        File file2 = zabVar.Z0;
        if (file2 == null) {
            file2 = zabVar.L;
        }
        mvbVar2.o(z, file2.getAbsolutePath(), getDuration(), zabVar.P);
        this.G.setVideoLeft(zabVar.Z);
        this.G.setVideoRight(zabVar.a0);
        mvb mvbVar3 = this.G;
        if (mvbVar3 == null || j <= 0) {
            return;
        }
        mvbVar3.setProgress(j);
    }

    public final void u(zab zabVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (zabVar == null) {
            this.T = null;
            return;
        }
        long j = zabVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, zabVar.a, j, zabVar.y0);
        zabVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        tm0 tm0Var = this.H;
        if (tm0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                tm0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                tm0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                tm0Var.f(createBitmap, true);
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
                f = nwe.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                hm.W3(this);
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
                                hm.W3(this);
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
                        seb sebVar = ((heb) this).D0;
                        sebVar.p1.a(true, false, sebVar.j0);
                        sebVar.p1.b(sebVar.d1.getText());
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
            zab zabVar = this.d;
            if ((U < zabVar.E || U > zabVar.F) && System.currentTimeMillis() - this.K > 500) {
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
            mic micVar = this.e;
            if (micVar == null) {
                micVar = this.y;
            }
            S = micVar.S();
            c0 = micVar.c0();
        }
        zab zabVar2 = this.d;
        float f = zabVar2.F;
        float f2 = zabVar2.E;
        float f3 = zabVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = zabVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (zabVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? op7.W4 : op7.E1)) {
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
        mic micVar = this.e;
        if (micVar != null) {
            micVar.t0(hashSet.isEmpty());
        }
        rm2 rm2Var = this.F;
        if (rm2Var != null) {
            rm2Var.setPlaying(hashSet.isEmpty());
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
            hs9 hs9Var = this.x;
            if (hs9Var != null && !hs9Var.D0) {
                hs9Var.D0 = true;
                hs9Var.E0.f(true, true);
                hs9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            zab zabVar = this.d;
            if ((U < zabVar.s0 || U > zabVar.t0) && System.currentTimeMillis() - this.K > 500) {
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
        zab zabVar2 = this.d;
        float f = zabVar2.t0;
        float f2 = zabVar2.s0;
        float f3 = zabVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = zabVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        hs9 hs9Var2 = this.x;
        if (hs9Var2 != null && hs9Var2.D0 != z2) {
            hs9Var2.D0 = z2;
            hs9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? op7.W4 : op7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
