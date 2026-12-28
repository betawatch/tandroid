// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j19 extends View {
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public RenderNode M;
    public final vr5[] N;
    public final sn O;
    public final uw P;
    public boolean a;
    public final Object b;
    public final h39[] c;
    public final h39[] d;
    public volatile boolean e;
    public final Paint[] f;
    public s19 h;
    public int n;
    public int r;
    public final i19 s;
    public final i19 w;
    public int x;
    public int y;

    public j19(Context context) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 31;
        this.b = new Object();
        this.c = new h39[3];
        this.d = new h39[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new i19(this, (byte) 0);
        this.w = new i19(this, (byte) 1);
        this.x = -1;
        this.J = false;
        this.K = false;
        this.L = false;
        this.N = new vr5[3];
        sn snVar = new sn(this, 0L, 350L, h63.f);
        this.O = snVar;
        this.P = new uw(this, (byte) 5);
        snVar.f(true, 1.0f);
        if (this.a) {
            setLayerType(2, null);
        } else {
            setLayerType(1, paintArr[0]);
            setLayerType(1, paintArr[1]);
        }
    }

    public static void e(ImageReceiver imageReceiver, Canvas canvas, float f, float f2) {
        if (imageReceiver == null) {
            return;
        }
        int i = imageReceiver.a1[0];
        imageReceiver.o0(0);
        canvas.save();
        canvas.translate(0.0f, f - f2);
        imageReceiver.g(canvas);
        canvas.restore();
        canvas.save();
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, (-f2) - f);
        canvas.scale(1.0f, 2.0f, 0.0f, f2);
        imageReceiver.g(canvas);
        canvas.restore();
        imageReceiver.o0(i);
    }

    private float getBlurRadius() {
        int o = fna.o();
        if (o != 1) {
            return o != 2 ? 8.0f : 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return nm.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i >= 2 || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, nm.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
        Shader.TileMode tileMode = Shader.TileMode.MIRROR;
        this.f[i].setShader(new ComposeShader(new BitmapShader(bitmap, tileMode, tileMode), linearGradient, PorterDuff.Mode.DST_IN));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r8.getHeight() == r2) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        om8 om8Var;
        vr5[] vr5VarArr;
        s19 s19Var = this.h;
        boolean z = false;
        if (s19Var != null && ((om8Var = s19Var.l1) == null || !om8Var.n)) {
            int measuredWidth = (int) (s19Var.getMeasuredWidth() / 6.0f);
            int i = (int) (this.r / 6.0f);
            if (measuredWidth > 0 && i > 0) {
                this.H = measuredWidth;
                this.I = i;
                boolean z2 = this.K;
                h39[] h39VarArr = this.c;
                int length = (!z2 || this.L) ? h39VarArr.length : 1;
                this.K = false;
                this.L = false;
                int i2 = 0;
                while (true) {
                    vr5VarArr = this.N;
                    if (i2 >= length) {
                        break;
                    }
                    vr5 vr5Var = vr5VarArr[i2];
                    if (vr5Var != null) {
                        vr5Var.a(null);
                    }
                    h39 h39Var = h39VarArr[i2];
                    if (h39Var != null) {
                        Bitmap bitmap = h39Var.b;
                        if (!h39Var.d) {
                            if (bitmap.getWidth() == measuredWidth) {
                            }
                        }
                    }
                    if (h39Var != null) {
                        h39Var.a();
                    }
                    h39 h39Var2 = new h39();
                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                    h39Var2.b = createBitmap;
                    h39Var2.a = new Canvas(createBitmap);
                    h39VarArr[i2] = h39Var2;
                    if (h39VarArr[i2].e) {
                        if (length == 1) {
                            this.K = true;
                        } else {
                            this.L = true;
                        }
                    }
                    i2++;
                }
                View E = this.h.E(this.x);
                f(0, E);
                i19 i19Var = this.w;
                if (length == 1) {
                    vr5 vr5Var2 = vr5VarArr[0];
                    if (vr5Var2 != null) {
                        vr5Var2.a(i19Var);
                    }
                    return !this.K;
                }
                View E2 = this.h.E(this.x + 1);
                f(1, E2);
                if (this.y == 0) {
                    f(2, this.h.E(this.x - 1));
                }
                for (vr5 vr5Var3 : vr5VarArr) {
                    if (vr5Var3 != null) {
                        vr5Var3.a(i19Var);
                    }
                }
                if ((E != null && vr5VarArr[0] == null) || (this.y != 0 && E2 != null && vr5VarArr[1] == null)) {
                    z = true;
                }
                this.J = z;
                return true;
            }
        }
        return false;
    }

    public final void c() {
        RenderNode renderNode;
        s19 s19Var = this.h;
        if (s19Var != null) {
            uw uwVar = this.P;
            ArrayList arrayList = s19Var.o0;
            if (arrayList != null) {
                arrayList.remove(uwVar);
            }
            this.h = null;
        }
        this.e = false;
        i39.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.M) != null) {
            renderNode.discardDisplayList();
            this.M = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                h39 h39Var = this.c[i];
                if (h39Var != null) {
                    h39Var.a();
                    this.c[i] = null;
                }
                h39 h39Var2 = this.d[i];
                if (h39Var2 != null) {
                    h39Var2.a();
                    this.d[i] = null;
                }
                vr5 vr5Var = this.N[i];
                if (vr5Var != null) {
                    vr5Var.a(null);
                    this.N[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, tz8 tz8Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        Canvas canvas2 = canvas;
        s19 s19Var = this.h;
        if (s19Var == null || !s19Var.isAttachedToWindow() || this.h.getVisibility() == 8) {
            return;
        }
        if (this.a && Build.VERSION.SDK_INT >= 31) {
            if (canvas2.isHardwareAccelerated()) {
                if (tz8Var != null || getVisibility() != 0 || getAlpha() <= 0.0f) {
                    if (tz8Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f6 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale = getRenderNodeScale() * measuredWidth;
                        h();
                        this.M.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((r6 + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.M.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        cn cnVar = tz8Var.e;
                        e(cnVar != null ? cnVar.k : tz8Var.a, beginRecording, f6, f2);
                        if (tz8Var.e0 && tz8Var.c0 > 0.0f) {
                            e(tz8Var.b0, beginRecording, f6, f2);
                        }
                        this.M.endRecording();
                        this.M.setAlpha(f4);
                        canvas2.translate(0.0f, -f6);
                        canvas2.scale(renderNodeScale, renderNodeScale);
                        canvas2.drawRenderNode(this.M);
                        return;
                    }
                    return;
                }
                h();
                vr5[] vr5VarArr = this.N;
                vr5 vr5Var = vr5VarArr[0];
                if (vr5Var != null) {
                    vr5Var.a(null);
                }
                vr5 vr5Var2 = vr5VarArr[1];
                if (vr5Var2 != null) {
                    vr5Var2.a(null);
                }
                float renderNodeScale2 = getRenderNodeScale();
                this.M.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale2), (int) Math.ceil((this.r + this.n) / renderNodeScale2));
                RecordingCanvas beginRecording2 = this.M.beginRecording();
                float f8 = 1.0f / renderNodeScale2;
                beginRecording2.scale(f8, f8);
                beginRecording2.save();
                beginRecording2.translate(-this.y, 0.0f);
                g(beginRecording2, 0);
                beginRecording2.restore();
                if (this.y != 0) {
                    beginRecording2.save();
                    beginRecording2.translate((-this.y) + f, 0.0f);
                    g(beginRecording2, 1);
                    beginRecording2.restore();
                }
                this.M.endRecording();
                this.M.setAlpha(this.O.f(false, 1.0f));
                canvas2.save();
                canvas2.scale(renderNodeScale2, renderNodeScale2);
                canvas2.drawRenderNode(this.M);
                canvas2.restore();
                return;
            }
            if (tz8Var != null || nm.n0) {
                return;
            }
            this.a = false;
            setLayerType(1, this.f[0]);
            setLayerType(1, this.f[1]);
        }
        if (this.L || this.K || this.J || (this.f[0].getShader() == null && this.f[1].getShader() == null && !this.e)) {
            boolean b = b();
            if (!this.e && b) {
                this.e = true;
                js3 js3Var = i39.a;
                js3Var.cancelRunnable(this.s);
                js3Var.postRunnable(this.s);
            }
        }
        if (this.f[0].getShader() == null && this.f[1].getShader() == null) {
            return;
        }
        synchronized (this.b) {
            float f9 = f / this.H;
            if (z) {
                canvas2.translate(0.0f, (-f9) * this.I);
            }
            canvas2.scale(f9, f9);
            float f10 = this.n / f9;
            if (this.f[0].getShader() != null) {
                canvas2.save();
                canvas2.translate((-this.y) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, 2.0f, 0.0f, this.I);
                float f11 = this.I;
                f5 = 2.0f;
                canvas2.drawRect(0.0f, f11, this.H, f11 + f10, this.f[0]);
                canvas.restore();
                this.f[0].setAlpha((int) (f4 * 255.0f));
                float f12 = this.I;
                canvas2 = canvas;
                canvas2.drawRect(0.0f, f12 * f3, this.H, f12, this.f[0]);
                this.f[0].setAlpha(yv7.d4);
                canvas2.restore();
            } else {
                f5 = 2.0f;
            }
            if (this.y != 0 && this.f[1].getShader() != null) {
                canvas2.save();
                canvas2.translate(((-this.y) + f) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, f5, 0.0f, this.I);
                float f13 = this.I;
                canvas2.drawRect(0.0f, f13, this.H, f13 + f10, this.f[1]);
                canvas.restore();
                this.f[1].setAlpha((int) (f4 * 255.0f));
                float f14 = this.I;
                canvas.drawRect(0.0f, f14 * f3, this.H, f14, this.f[1]);
                this.f[1].setAlpha(yv7.d4);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, View view) {
        h39 h39Var = this.c[i];
        if (view != 0 && !h39Var.e) {
            Canvas canvas = h39Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            h39Var.f = true;
        }
        if (i == 0 || (this.y != 0 && i == 1)) {
            boolean z = view instanceof vr5;
            vr5[] vr5VarArr = this.N;
            if (z) {
                vr5VarArr[i] = (vr5) view;
            } else {
                vr5VarArr[i] = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(Canvas canvas, int i) {
        View E = this.h.E(this.x + i);
        if (E != 0) {
            int measuredHeight = E.getMeasuredHeight();
            canvas.save();
            canvas.translate(0.0f, this.r - measuredHeight);
            E.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(1.0f, -1.0f);
            canvas.translate(0.0f, (-measuredHeight) - this.r);
            canvas.scale(1.0f, 2.0f, 0.0f, measuredHeight);
            E.draw(canvas);
            canvas.restore();
        }
        boolean z = E instanceof vr5;
        vr5[] vr5VarArr = this.N;
        if (!z) {
            vr5VarArr[i] = null;
            return;
        }
        vr5 vr5Var = (vr5) E;
        vr5VarArr[i] = vr5Var;
        vr5Var.a(this.w);
    }

    public final void h() {
        BlendMode blendMode;
        if (this.M == null) {
            float renderNodeScale = getRenderNodeScale();
            this.M = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, nm.O(56.0f) / this.r};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / renderNodeScale, new int[]{0, -1}, fArr, tileMode);
            float blurRadius = getBlurRadius();
            RenderNode renderNode = this.M;
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode);
            RenderEffect createShaderEffect = RenderEffect.createShaderEffect(linearGradient);
            blendMode = BlendMode.DST_IN;
            renderNode.setRenderEffect(RenderEffect.createBlendModeEffect(createBlurEffect, createShaderEffect, blendMode));
        }
    }

    public final void i(int i, int i2, int i3) {
        synchronized (this.b) {
            h39[] h39VarArr = this.c;
            h39 h39Var = h39VarArr[i];
            h39VarArr[i] = h39VarArr[i2];
            h39VarArr[i2] = h39Var;
            h39[] h39VarArr2 = this.d;
            h39 h39Var2 = h39VarArr2[i];
            h39VarArr2[i] = h39VarArr2[i2];
            h39VarArr2[i2] = h39Var2;
            if (i != 2) {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            } else if (h39Var2.f) {
                a(i2, h39Var2.b);
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                h39 h39Var3 = this.c[i3];
                if (h39Var3 != null && !h39Var3.e && !h39Var3.d) {
                    h39Var3.f = false;
                    h39Var3.b.eraseColor(0);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d(canvas, null, this.h.getMeasuredWidth(), this.h.getMeasuredHeight(), false, 0.0f, 1.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.r + this.n);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f == 0.0f || !this.a) {
            return;
        }
        invalidate();
    }

    public void setSize(int i) {
        if (this.n != i) {
            invalidate();
        }
        this.n = i;
        this.r = (int) (nm.M(64.0f) * 1.5f);
    }

    public void setView(s19 s19Var) {
        c();
        this.h = s19Var;
        this.x = s19Var.getCurrentItem();
        this.y = 0;
        s19Var.b(this.P);
    }
}
