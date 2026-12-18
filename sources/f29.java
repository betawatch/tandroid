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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class f29 extends FrameLayout {
    public static final /* synthetic */ int F0 = 0;
    public boolean A0;
    public long B0;
    public Runnable C0;
    public final HashSet D0;
    public j73 E0;
    public b0d H;
    public zo2 I;
    public fbc J;
    public final tn0 K;
    public final f20 L;
    public long M;
    public long N;
    public final d29 O;
    public final d29 P;
    public final d29 Q;
    public zrb R;
    public boolean S;
    public final hn T;
    public final Paint U;
    public Drawable V;
    public Drawable W;
    public Bitmap a;
    public final Paint a0;
    public final Rect b;
    public int b0;
    public final Rect c;
    public int c0;
    public aqb d;
    public final Matrix d0;
    public b0d e;
    public final float[] e0;
    public int f;
    public float f0;
    public float g0;
    public int h;
    public float h0;
    public boolean i0;
    public final hn j0;
    public boolean k0;
    public final Matrix l0;
    public final Matrix m0;
    public xxc n;
    public final Matrix n0;
    public boolean o0;
    public final PointF p0;
    public final PointF q0;
    public TextureView r;
    public float r0;
    public ko8 s;
    public double s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public zrb w;
    public final Matrix w0;
    public d6a x;
    public final Matrix x0;
    public b0d y;
    public float y0;
    public boolean z0;

    public f29(Activity activity, tn0 tn0Var, f20 f20Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new d29(this, (byte) 1);
        this.O = new d29(this, (byte) 2);
        this.P = new d29(this, (byte) 3);
        this.Q = new d29(this, (byte) 4);
        this.T = new hn(this, 0L, 350L, i83.h);
        this.U = new Paint(7);
        this.a0 = new Paint(1);
        this.d0 = new Matrix();
        this.e0 = new float[2];
        this.i0 = true;
        this.j0 = new hn(this, 0L, 320L, i83.g);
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
        this.K = tn0Var;
        this.L = f20Var;
        paint.setStrokeWidth(cm.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(cm.M(3.0f), 0.0f, cm.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ep7.s1(i).N0(-j);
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
        a54 a54Var;
        int[] iArr;
        h6c i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(ki2.h(wallPaper))) {
                return eb2.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                a54Var = ki2.e(i).g(r7c.d(wallPaper.settings.emoticon));
                if (a54Var == null) {
                    return f(i, a54Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (j6c.O0(string) == null || j6c.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (j6c.O0(string2) == null || !j6c.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                i6c i6cVar = j6c.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (i6cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    i6c O0 = !z ? j6c.O0(str2) : j6c.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? j6c.R0(null, str3, strArr) : j6c.R0(new File(O0.b), null, strArr);
                    iArr = j6c.Zl;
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
                    pp2 F = j6c.F(O0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) F.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) F.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = j6c.Zl;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                pp2 F2 = j6c.F(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) F2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        a54Var = null;
        if (a54Var == null) {
        }
    }

    public static Drawable f(int i, final a54 a54Var, final boolean z) {
        if (a54Var.l()) {
            j6c.F(a54.d(z), a54Var.g(i, z ? 1 : 0), ((z44) a54Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = a54Var.g(i, z ? 1 : 0);
        int i2 = j6c.ye;
        int i3 = g.get(i2, j6c.v0(null, i2, false));
        int i4 = j6c.ze;
        int i5 = g.get(i4, j6c.v0(null, i4, false));
        int i6 = j6c.Ae;
        int i7 = g.get(i6, j6c.v0(null, i6, false));
        int i8 = j6c.Be;
        int i9 = g.get(i8, j6c.v0(null, i8, false));
        final rt7 rt7Var = new rt7();
        rt7Var.v(a54Var.j(z ? 1 : 0).settings.intensity, rt7Var.t);
        rt7Var.q(true, i3, i5, i7, i9);
        rt7Var.x(0);
        final int f = rt7Var.f();
        a54Var.n(z ? 1 : 0, new ResultCallback() { // from class: c29
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((jgd) pair.second).a;
                    a54 a54Var2 = a54.this;
                    if (longValue != a54Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = a54Var2.j(z ? 1 : 0).settings.intensity;
                    rt7 rt7Var2 = rt7Var;
                    rt7Var2.v(i10, bitmap);
                    rt7Var2.w(f);
                    rt7Var2.u(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return rt7Var;
    }

    private void setupCollage(aqb aqbVar) {
        fbc fbcVar = this.J;
        if (fbcVar != null) {
            fbcVar.setCollage(aqbVar != null ? aqbVar.T : null);
        }
    }

    private void setupImage(aqb aqbVar) {
        Utilities.g.b(new ik8(this, aqbVar, (byte) 23));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        b0d b0dVar = this.e;
        float f3 = 0.0f;
        if (b0dVar != null) {
            if (!this.S) {
                aqb aqbVar = this.d;
                if (aqbVar == null) {
                    f2 = 1.0f;
                } else if (!aqbVar.Y) {
                    f2 = aqbVar.P;
                }
                b0dVar.B0(f2);
            }
            f2 = 0.0f;
            b0dVar.B0(f2);
        }
        b0d b0dVar2 = this.y;
        if (b0dVar2 != null) {
            if (this.S) {
                f = 0.0f;
            } else {
                aqb aqbVar2 = this.d;
                f = aqbVar2 != null ? aqbVar2.u0 : 1.0f;
            }
            b0dVar2.B0(f);
        }
        b0d b0dVar3 = this.H;
        if (b0dVar3 != null) {
            if (!this.S) {
                aqb aqbVar3 = this.d;
                f3 = aqbVar3 != null ? aqbVar3.G : 1.0f;
            }
            b0dVar3.B0(f3);
        }
        zo2 zo2Var = this.I;
        if (zo2Var != null) {
            zo2Var.setMuted(this.S);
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
        aqb aqbVar = this.d;
        fArr[0] = aqbVar.k0;
        fArr[1] = aqbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.h0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.g0, fArr[0] - this.f0));
        float f = fArr[0];
        float f2 = fArr[1];
        aqb aqbVar2 = this.d;
        fArr[0] = aqbVar2.k0 / 2.0f;
        fArr[1] = aqbVar2.l0;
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
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.W;
            float e = ((drawable instanceof rt7) && ((rt7) drawable).t == null) ? 0.0f : this.T.e(false, 1.0f);
            Drawable drawable2 = this.V;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                aqb.j(canvas, this.V, getWidth(), getHeight());
            }
            this.W.setAlpha((int) (e * 255.0f));
            aqb.j(canvas, this.W, getWidth(), getHeight());
            if (this.k0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a0);
        }
        j73 j73Var = this.E0;
        if (j73Var != null) {
            j73Var.d.b(canvas2, true);
        } else if (this.i0 && this.d != null && !i()) {
            float d = this.j0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    aqb aqbVar = this.d;
                    int i = aqbVar.k0;
                    int i2 = aqbVar.l0;
                    int i3 = aqbVar.Q;
                    h07 h07Var = aqbVar.m0;
                    if (((i3 + h07Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = h07Var.e;
                    float f2 = h07Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    h07 h07Var2 = this.d.m0;
                    canvas2.translate(h07Var2.a * f3, h07Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    aqb aqbVar2 = this.d;
                    canvas2.translate((-aqbVar2.k0) / 2.0f, (-aqbVar2.l0) / 2.0f);
                }
                Paint paint = this.U;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                aqb aqbVar3 = this.d;
                int i4 = aqbVar3.k0;
                int i5 = aqbVar3.l0;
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
        qtb qtbVar = ((gtb) this).G0;
        htb htbVar = qtbVar.g1;
        boolean z = false;
        if (htbVar == null || !htbVar.R1) {
            io8 io8Var = qtbVar.G1;
            p88 p88Var = io8Var.M;
            if (io8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    io8Var.H = false;
                    io8Var.I = System.currentTimeMillis();
                    io8Var.J = motionEvent.getX();
                    io8Var.K = motionEvent.getY();
                    ko8 ko8Var = io8Var.x;
                    if (ko8Var != null) {
                        io8Var.L = ko8Var.getEnhanceValue();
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
                    if (!io8Var.H && System.currentTimeMillis() - io8Var.I <= ViewConfiguration.getLongPressTimeout() && Math.abs(io8Var.K - y) < Math.abs(io8Var.J - x) && Math.abs(io8Var.J - x) > cm.e) {
                        io8Var.H = true;
                        cm.r(p88Var);
                        io8Var.r = true;
                        io8Var.invalidate();
                    }
                    if (io8Var.H) {
                        float f = x - io8Var.J;
                        if (io8Var.x == null) {
                            io8Var.y.run();
                        }
                        ko8 ko8Var2 = io8Var.x;
                        if (ko8Var2 == null) {
                            io8Var.H = false;
                        } else {
                            float enhanceValue = ko8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (cm.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(io8Var.L * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (hwa.o() == 2 ? 5 : 10)) {
                                    cm.Z3(io8Var);
                                    io8Var.L = i;
                                }
                            } else {
                                try {
                                    io8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                io8Var.L = i;
                            }
                            io8Var.x.setEnhanceValue(i);
                            ko8 ko8Var3 = io8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((ko8Var3 == null ? 0.0f : ko8Var3.getEnhanceValue()) * 100.0f)), io8Var.b, io8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            io8Var.f = staticLayout;
                            io8Var.h = staticLayout.getLineCount() > 0 ? io8Var.f.getLineWidth(0) : 0.0f;
                            io8Var.n = io8Var.f.getLineCount() > 0 ? io8Var.f.getLineLeft(0) : 0.0f;
                            io8Var.invalidate();
                        }
                    }
                    io8Var.J = x;
                    io8Var.K = y;
                } else if (action == 1 || action == 3) {
                    io8Var.H = false;
                    io8Var.I = -1L;
                    ko8 ko8Var4 = io8Var.x;
                    if (ko8Var4 != null) {
                        io8Var.L = ko8Var4.getEnhanceValue();
                    }
                    cm.g3(p88Var, 600L);
                }
            } else if (io8Var.r) {
                io8Var.r = false;
                io8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        aqb aqbVar;
        aqb aqbVar2;
        xxc xxcVar = this.n;
        if (view == xxcVar && (aqbVar2 = this.d) != null && aqbVar2.u) {
            return false;
        }
        if ((view != xxcVar && view != this.r) || (aqbVar = this.d) == null || aqbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            aqb aqbVar3 = this.d;
            int i = aqbVar3.k0;
            int i2 = aqbVar3.l0;
            int i3 = aqbVar3.Q;
            h07 h07Var = aqbVar3.m0;
            if (((i3 + h07Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = h07Var.e;
            float f2 = h07Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            aqb aqbVar4 = this.d;
            canvas.translate((-aqbVar4.k0) / 2.0f, (-aqbVar4.l0) / 2.0f);
        }
        canvas.concat(this.l0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(yvc yvcVar, View... viewArr) {
        xxc xxcVar;
        int M = (int) (cm.M(26.0f) * cm.p);
        int M2 = (int) (cm.M(30.33f) * cm.p);
        int M3 = (int) (cm.M(4.0f) * cm.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (xxcVar = this.n) != null) {
                    r5[i] = xxcVar.getBitmap();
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
        Utilities.e.b(new dx2(M, M2, M3, r5, yvcVar, (byte) 1));
    }

    public int getContentHeight() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 1;
        }
        return aqbVar.l0;
    }

    public int getContentWidth() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 1;
        }
        return aqbVar.k0;
    }

    public long getCurrentPosition() {
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        b0d b0dVar2 = this.y;
        if (b0dVar2 != null) {
            return b0dVar2.S();
        }
        b0d b0dVar3 = this.H;
        if (b0dVar3 != null) {
            return b0dVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        aqb aqbVar = this.d;
        if (aqbVar != null) {
            double d = aqbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        b0d b0dVar = this.e;
        if (b0dVar == null || b0dVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        aqb aqbVar = this.d;
        if (aqbVar == null) {
            return 0;
        }
        return aqbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public xxc getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        aqb aqbVar;
        return (this.I == null || (aqbVar = this.d) == null || !aqbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.D0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(aqb aqbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (aqbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? cm.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (aqbVar.K) {
                Bitmap bitmap = aqbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = aqbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(aqbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(aqbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && aqbVar.K && aqbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = aqbVar.Z0;
                        if (file == null) {
                            file = aqbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        yp1 yp1Var = new yp1((Object) this, (Object) aqbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = aqbVar.K;
                        bitmapArr[0] = aqb.q(yp1Var, measuredWidth, i, !z ? aqbVar.Q : 0, !z);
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
        cm.f3(new j37((Object) this, (Object) bitmapArr, (Object) aqbVar, (Object) zArr, (byte) 27));
    }

    public final void l(aqb aqbVar) {
        this.d = aqbVar;
        if (aqbVar == null) {
            setupImage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (aqbVar.K) {
            setupImage(aqbVar);
            if (aqbVar.A0 == 0 && aqbVar.B0 == 0) {
                aqbVar.y(new pr8((gtb) this, (byte) 18));
            } else {
                r();
            }
        } else {
            setupImage(aqbVar);
            r();
        }
        a();
        u(aqbVar);
        q(aqbVar, false);
        s(aqbVar, null, false);
    }

    public final void m(long j) {
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            b0dVar.p0(j, false);
        } else if (i()) {
            this.I.m(j, false);
        } else {
            b0d b0dVar2 = this.y;
            if (b0dVar2 != null) {
                b0dVar2.p0(j, false);
            } else {
                b0d b0dVar3 = this.H;
                if (b0dVar3 != null) {
                    b0dVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(aqb aqbVar, hob hobVar, long j) {
        this.d = aqbVar;
        byte b = 0;
        if (aqbVar == null) {
            t(null, hobVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.a0.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (aqbVar.v()) {
            setupImage(null);
            t(null, hobVar, j);
            setupCollage(aqbVar);
        } else if (aqbVar.K) {
            setupImage(aqbVar);
            setupCollage(null);
            t(aqbVar, hobVar, j);
            if (aqbVar.A0 == 0 && aqbVar.B0 == 0) {
                aqbVar.y(new d29(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, hobVar, 0L);
            setupImage(aqbVar);
            r();
        }
        a();
        u(aqbVar);
        q(aqbVar, false);
        s(aqbVar, null, false);
    }

    public final void o(TextureView textureView, ko8 ko8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = ko8Var;
        this.r = textureView;
        if (ko8Var != null) {
            int i = this.b0;
            int i2 = this.c0;
            gn4 gn4Var = ko8Var.p0;
            if (gn4Var != null) {
                gn4Var.f(i, i2);
            } else {
                ko8Var.N0 = i;
                ko8Var.O0 = i2;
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

    public final void p(ug7 ug7Var) {
        long duration;
        aqb aqbVar = this.d;
        if (aqbVar != null) {
            aqbVar.j = true;
            if (ug7Var != null) {
                int i = ug7Var.K1;
                if (ug7Var.k != null) {
                    TLRPC.Document F02 = ug7Var.F0();
                    if (F02 != null && F02.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F02.id;
                        inputDocument.file_reference = F02.file_reference;
                        inputDocument.access_hash = F02.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(ug7Var.k.attachPath)) {
                        kj4.H(i);
                        File L = kj4.L(F02, null, false, true);
                        if (L == null || !L.exists()) {
                            kj4.H(i);
                            L = kj4.L(F02, null, true, true);
                            if (L == null || !L.exists()) {
                                aqb aqbVar2 = this.d;
                                aqbVar2.y = null;
                                aqbVar2.z = null;
                                aqbVar2.A = null;
                                aqbVar2.B = null;
                                aqbVar2.D = 0L;
                                aqbVar2.C = 0L;
                                aqbVar2.E = 0.0f;
                                aqbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = L.getAbsolutePath();
                        }
                        this.d.y = L.getAbsolutePath();
                    } else {
                        this.d.y = ug7Var.k.attachPath;
                    }
                    aqb aqbVar3 = this.d;
                    aqbVar3.A = null;
                    aqbVar3.B = null;
                    if (F02 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = F02.attributes;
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
                    aqb aqbVar4 = this.d;
                    aqbVar4.D = 0L;
                    if (aqbVar4.K) {
                        aqbVar4.D = (long) (aqbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.I.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            aqb aqbVar5 = ((yo2) obj).n;
                            if (aqbVar5 != null && aqbVar5.K) {
                                duration = this.I.getDuration();
                                break;
                            }
                        }
                    }
                    aqb aqbVar6 = this.d;
                    duration = aqbVar6.K ? getDuration() : aqbVar6.C;
                    fbc fbcVar = this.J;
                    int maxCount = fbcVar == null ? 1 : fbcVar.getMaxCount();
                    aqb aqbVar7 = this.d;
                    aqbVar7.F = aqbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            aqbVar.y = null;
            aqbVar.z = null;
            aqbVar.A = null;
            aqbVar.B = null;
            aqbVar.D = 0L;
            aqbVar.C = 0L;
            aqbVar.E = 0.0f;
            aqbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(aqb aqbVar, boolean z) {
        boolean z2;
        b0d b0dVar = this.H;
        if (b0dVar != null) {
            b0dVar.f0();
            this.H.l0();
            this.H = null;
        }
        if (aqbVar != null) {
            fbc fbcVar = this.J;
            boolean z3 = false;
            if (fbcVar != null) {
                String str = aqbVar.y;
                String str2 = aqbVar.A;
                String str3 = aqbVar.B;
                long j = aqbVar.C;
                long j2 = aqbVar.D;
                float f = aqbVar.E;
                float f2 = aqbVar.F;
                float f3 = aqbVar.G;
                if (!TextUtils.equals(fbcVar.S, str)) {
                    yac yacVar = fbcVar.e0;
                    if (yacVar != null) {
                        yacVar.a();
                        fbcVar.e0 = null;
                        fbcVar.b0 = false;
                    }
                    fbcVar.S = str;
                    fbcVar.p();
                }
                fbcVar.S = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                fbcVar.R = !isEmpty;
                if (isEmpty) {
                    fbcVar.T = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (fbcVar.R) {
                    fbcVar.V = j;
                    fbcVar.U = j2 - ((long) (j * f));
                    fbcVar.W = f;
                    fbcVar.a0 = f2;
                    fbcVar.c0 = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, fbcVar.P0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        fbcVar.Q0 = staticLayout;
                        fbcVar.R0 = staticLayout.getLineCount() > 0 ? fbcVar.Q0.getLineWidth(0) : 0.0f;
                        fbcVar.S0 = fbcVar.Q0.getLineCount() > 0 ? fbcVar.Q0.getLineLeft(0) : 0.0f;
                    } else {
                        fbcVar.R0 = 0.0f;
                        fbcVar.Q0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, fbcVar.T0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        fbcVar.U0 = staticLayout2;
                        fbcVar.V0 = staticLayout2.getLineCount() > 0 ? fbcVar.U0.getLineWidth(0) : 0.0f;
                        fbcVar.W0 = fbcVar.U0.getLineCount() > 0 ? fbcVar.U0.getLineLeft(0) : 0.0f;
                    } else {
                        fbcVar.V0 = 0.0f;
                        fbcVar.U0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    fbcVar.i0.f(fbcVar.R, true);
                }
                fbcVar.invalidate();
            } else {
                z2 = true;
            }
            if (aqbVar.y != null) {
                b0d b0dVar2 = new b0d();
                this.H = b0dVar2;
                b0dVar2.H = z2;
                b0dVar2.N = new br4((Object) this, (byte) 28);
                b0dVar2.i0(Uri.fromFile(new File(aqbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (aqbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.J.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            qtb qtbVar = ((gtb) this).G0;
            vsb vsbVar = qtbVar.z1;
            if (vsbVar != null) {
                aqb aqbVar2 = qtbVar.O1;
                if (aqbVar2 != null && aqbVar2.y != null) {
                    z3 = z2;
                }
                vsbVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : cm.q.y;
        aqb aqbVar = this.d;
        int i = aqbVar.A0;
        Paint paint = this.a0;
        if (i == 0 || aqbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new is0((Object) this, measuredHeight, (byte) 4).a(l5f.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            aqb aqbVar2 = this.d;
            int i2 = aqbVar2.A0;
            this.b0 = i2;
            int i3 = aqbVar2.B0;
            this.c0 = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xxc xxcVar = this.n;
            if (xxcVar != null) {
                int i4 = this.b0;
                int i5 = this.c0;
                gn4 gn4Var = xxcVar.b;
                if (gn4Var == null) {
                    xxcVar.n = i4;
                    xxcVar.r = i5;
                } else {
                    gn4Var.f(i4, i5);
                }
            }
            ko8 ko8Var = this.s;
            if (ko8Var != null) {
                int i6 = this.b0;
                int i7 = this.c0;
                gn4 gn4Var2 = ko8Var.p0;
                if (gn4Var2 != null) {
                    gn4Var2.f(i6, i7);
                } else {
                    ko8Var.N0 = i6;
                    ko8Var.O0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(aqb aqbVar, d6a d6aVar, boolean z) {
        b0d b0dVar;
        if (aqbVar == null || aqbVar.o0 == null) {
            b0d b0dVar2 = this.y;
            if (b0dVar2 != null) {
                b0dVar2.f0();
                this.y.l0();
                this.y = null;
            }
            fbc fbcVar = this.J;
            if (fbcVar != null) {
                fbcVar.setRoundNull(z);
            }
            this.x = null;
            cm.r(this.O);
            return;
        }
        b0d b0dVar3 = this.y;
        if (b0dVar3 != null) {
            b0dVar3.l0();
            this.y = null;
        }
        b0d b0dVar4 = new b0d();
        this.y = b0dVar4;
        b0dVar4.H = true;
        b0dVar4.N = new it8(this, (byte) 2);
        this.y.i0(Uri.fromFile(aqbVar.o0), "other");
        b();
        this.x = d6aVar;
        if (d6aVar != null && (b0dVar = this.y) != null) {
            b0dVar.z0(d6aVar.z0);
        }
        this.J.n(aqbVar.o0.getAbsolutePath(), aqbVar.q0, aqbVar.r0, aqbVar.s0, aqbVar.t0, aqbVar.u0, z);
        y(true);
    }

    public void set(aqb aqbVar) {
        n(aqbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.o0 = z;
    }

    public void setCollageView(zo2 zo2Var) {
        this.I = zo2Var;
    }

    public void setCropEditorDrawing(j73 j73Var) {
        if (this.E0 != j73Var) {
            this.E0 = j73Var;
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

    public void setVideoTimelineView(fbc fbcVar) {
        this.J = fbcVar;
        if (fbcVar != null) {
            fbcVar.setDelegate(new hn4((Object) this, (byte) 28));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(aqb aqbVar, hob hobVar, long j) {
        ArrayList arrayList;
        yn0 yn0Var;
        byte b = 5;
        if (aqbVar == null || aqbVar.v()) {
            b0d b0dVar = this.e;
            if (b0dVar != null) {
                b0dVar.f0();
                this.e.l0();
                this.e = null;
            }
            f20 f20Var = this.L;
            if (f20Var == null || !f20Var.g) {
                xxc xxcVar = this.n;
                if (xxcVar != null) {
                    xxcVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new d29(this, b)).start();
                }
            } else {
                f20Var.a(null);
            }
            fbc fbcVar = this.J;
            if (fbcVar != null) {
                fbcVar.o(false, null, 1L, 0.0f);
            }
            cm.r(this.O);
            if (hobVar != null) {
                cm.f3(hobVar);
                return;
            }
            return;
        }
        b0d b0dVar2 = this.e;
        if (b0dVar2 != null) {
            b0dVar2.l0();
            this.e = null;
        }
        byte b2 = 1;
        byte b3 = 0;
        b0d b0dVar3 = new b0d();
        this.e = b0dVar3;
        b0dVar3.H = true;
        b0dVar3.N = new e29(this, aqbVar, new Runnable[]{hobVar}, b3);
        xxc xxcVar2 = this.n;
        if (xxcVar2 != null) {
            xxcVar2.clearAnimation();
            xxc xxcVar3 = this.n;
            gn4 gn4Var = xxcVar3.b;
            if (gn4Var != null) {
                gn4Var.postRunnable(new en4(gn4Var, b3));
            }
            xxcVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new xxc(this.e, getContext());
        this.K.e();
        xxc xxcVar4 = this.n;
        tn0 tn0Var = aqbVar.u ? null : this.K;
        xxcVar4.s = tn0Var;
        gn4 gn4Var2 = xxcVar4.b;
        if (gn4Var2 != null && (yn0Var = gn4Var2.M) != null) {
            tn0 tn0Var2 = yn0Var.t;
            if (tn0Var2 != null && tn0Var2.m != null) {
                tn0Var2.m = null;
            }
            yn0Var.t = tn0Var;
            if (tn0Var != null && tn0Var.m != yn0Var) {
                tn0Var.m = yn0Var;
                tn0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        f20 f20Var2 = this.L;
        if (f20Var2 == null || !f20Var2.g) {
            this.n.setAlpha(hobVar != null ? 1.0f : 0.0f);
            addView(this.n, zdf.e(-2, -2, 51));
        } else {
            f20Var2.a(this.n);
        }
        hi7 hi7Var = new hi7(this, (byte) 18);
        zpb zpbVar = aqbVar.d1;
        if (zpbVar != null) {
            hi7Var.a(zpbVar);
        } else if (!aqbVar.K || Build.VERSION.SDK_INT < 24) {
            zpb zpbVar2 = new zpb();
            aqbVar.d1 = zpbVar2;
            hi7Var.a(zpbVar2);
        } else {
            Utilities.e.b(new wpb(aqbVar, hi7Var, b2));
        }
        File file = aqbVar.Z0;
        if (file == null) {
            file = aqbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.D0.isEmpty());
        this.e.r0(true);
        long j2 = aqbVar.h ? (long) ((aqbVar.Z * aqbVar.h0) + j) : j;
        if (j2 > 0) {
            this.e.p0(j2, false);
        }
        b();
        w(true);
        boolean z = aqbVar.u && (arrayList = aqbVar.v) != null && arrayList.size() == 1 && ((ug7) aqbVar.v.get(0)).D == 5;
        fbc fbcVar2 = this.J;
        File file2 = aqbVar.Z0;
        if (file2 == null) {
            file2 = aqbVar.L;
        }
        fbcVar2.o(z, file2.getAbsolutePath(), getDuration(), aqbVar.P);
        this.J.setVideoLeft(aqbVar.Z);
        this.J.setVideoRight(aqbVar.a0);
        fbc fbcVar3 = this.J;
        if (fbcVar3 == null || j2 <= 0) {
            return;
        }
        fbcVar3.setProgress(j2);
    }

    public final void u(aqb aqbVar) {
        Drawable drawable = this.W;
        this.V = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (aqbVar == null) {
            this.W = null;
            return;
        }
        long j = aqbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.W = null;
            return;
        }
        Drawable d = d(this.W, aqbVar.a, j, aqbVar.y0);
        aqbVar.x0 = d;
        this.W = d;
        if (this.V != d) {
            this.V = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        tn0 tn0Var = this.K;
        if (tn0Var != null) {
            Drawable drawable2 = this.W;
            if (drawable2 == null) {
                tn0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                tn0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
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
                tn0Var.f(createBitmap, true);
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
                f = cff.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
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
                                cm.Z3(this);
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
                                cm.Z3(this);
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
                        qtb qtbVar = ((gtb) this).G0;
                        qtbVar.s1.a(true, false, qtbVar.m0);
                        qtbVar.s1.b(qtbVar.g1.getText());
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
            aqb aqbVar = this.d;
            if ((U < aqbVar.E || U > aqbVar.F) && System.currentTimeMillis() - this.N > 500) {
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
            b0d b0dVar = this.e;
            if (b0dVar == null) {
                b0dVar = this.y;
            }
            S = b0dVar.S();
            c0 = b0dVar.c0();
        }
        aqb aqbVar2 = this.d;
        float f = aqbVar2.F;
        float f2 = aqbVar2.E;
        float f3 = aqbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = aqbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (aqbVar2.D - ((long) (f2 * f3)));
        if (this.H.c0() != z2) {
            this.H.t0(z2);
            this.H.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.H.S() - j3) > (i() ? v18.W4 : v18.E1)) {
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
        b0d b0dVar = this.e;
        if (b0dVar != null) {
            b0dVar.t0(hashSet.isEmpty());
        }
        zo2 zo2Var = this.I;
        if (zo2Var != null) {
            zo2Var.setPlaying(hashSet.isEmpty());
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
            d6a d6aVar = this.x;
            if (d6aVar != null && !d6aVar.G0) {
                d6aVar.G0 = true;
                d6aVar.H0.f(true, true);
                d6aVar.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            aqb aqbVar = this.d;
            if ((U < aqbVar.s0 || U > aqbVar.t0) && System.currentTimeMillis() - this.N > 500) {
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
        aqb aqbVar2 = this.d;
        float f = aqbVar2.t0;
        float f2 = aqbVar2.s0;
        float f3 = aqbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = aqbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        d6a d6aVar2 = this.x;
        if (d6aVar2 != null && d6aVar2.G0 != z2) {
            d6aVar2.G0 = z2;
            d6aVar2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? v18.W4 : v18.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
