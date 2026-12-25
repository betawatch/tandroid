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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i99 extends View {
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public RenderNode M;
    public final px5[] N;
    public final io O;
    public final kx P;
    public boolean a;
    public final Object b;
    public final hb9[] c;
    public final hb9[] d;
    public volatile boolean e;
    public final Paint[] f;
    public q99 h;
    public int n;
    public int r;
    public final h99 s;
    public final h99 w;
    public int x;
    public int y;

    public i99(Context context) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 31;
        this.b = new Object();
        this.c = new hb9[3];
        this.d = new hb9[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new h99(this, (byte) 0);
        this.w = new h99(this, (byte) 1);
        this.x = -1;
        this.J = false;
        this.K = false;
        this.L = false;
        this.N = new px5[3];
        io ioVar = new io(this, 0L, 350L, k93.f);
        this.O = ioVar;
        this.P = new kx(this, (byte) 3);
        ioVar.f(true, 1.0f);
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
        imageReceiver.p0(0);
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
        imageReceiver.p0(i);
    }

    private float getBlurRadius() {
        int o = xwa.o();
        if (o != 1) {
            return o != 2 ? 8.0f : 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return cn.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i >= 2 || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, cn.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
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
        cu8 cu8Var;
        px5[] px5VarArr;
        q99 q99Var = this.h;
        boolean z = false;
        if (q99Var != null && ((cu8Var = q99Var.l1) == null || !cu8Var.n)) {
            int measuredWidth = (int) (q99Var.getMeasuredWidth() / 6.0f);
            int i = (int) (this.r / 6.0f);
            if (measuredWidth > 0 && i > 0) {
                this.H = measuredWidth;
                this.I = i;
                boolean z2 = this.K;
                hb9[] hb9VarArr = this.c;
                int length = (!z2 || this.L) ? hb9VarArr.length : 1;
                this.K = false;
                this.L = false;
                int i2 = 0;
                while (true) {
                    px5VarArr = this.N;
                    if (i2 >= length) {
                        break;
                    }
                    px5 px5Var = px5VarArr[i2];
                    if (px5Var != null) {
                        px5Var.a(null);
                    }
                    hb9 hb9Var = hb9VarArr[i2];
                    if (hb9Var != null) {
                        Bitmap bitmap = hb9Var.b;
                        if (!hb9Var.d) {
                            if (bitmap.getWidth() == measuredWidth) {
                            }
                        }
                    }
                    if (hb9Var != null) {
                        hb9Var.a();
                    }
                    hb9 hb9Var2 = new hb9();
                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                    hb9Var2.b = createBitmap;
                    hb9Var2.a = new Canvas(createBitmap);
                    hb9VarArr[i2] = hb9Var2;
                    if (hb9VarArr[i2].e) {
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
                h99 h99Var = this.w;
                if (length == 1) {
                    px5 px5Var2 = px5VarArr[0];
                    if (px5Var2 != null) {
                        px5Var2.a(h99Var);
                    }
                    return !this.K;
                }
                View E2 = this.h.E(this.x + 1);
                f(1, E2);
                if (this.y == 0) {
                    f(2, this.h.E(this.x - 1));
                }
                for (px5 px5Var3 : px5VarArr) {
                    if (px5Var3 != null) {
                        px5Var3.a(h99Var);
                    }
                }
                if ((E != null && px5VarArr[0] == null) || (this.y != 0 && E2 != null && px5VarArr[1] == null)) {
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
        q99 q99Var = this.h;
        if (q99Var != null) {
            kx kxVar = this.P;
            ArrayList arrayList = q99Var.o0;
            if (arrayList != null) {
                arrayList.remove(kxVar);
            }
            this.h = null;
        }
        this.e = false;
        ib9.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.M) != null) {
            renderNode.discardDisplayList();
            this.M = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                hb9 hb9Var = this.c[i];
                if (hb9Var != null) {
                    hb9Var.a();
                    this.c[i] = null;
                }
                hb9 hb9Var2 = this.d[i];
                if (hb9Var2 != null) {
                    hb9Var2.a();
                    this.d[i] = null;
                }
                px5 px5Var = this.N[i];
                if (px5Var != null) {
                    px5Var.a(null);
                    this.N[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, r79 r79Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        Canvas canvas2 = canvas;
        q99 q99Var = this.h;
        if (q99Var == null || !q99Var.isAttachedToWindow() || this.h.getVisibility() == 8) {
            return;
        }
        if (this.a && Build.VERSION.SDK_INT >= 31) {
            if (canvas2.isHardwareAccelerated()) {
                if (r79Var != null || getVisibility() != 0 || getAlpha() <= 0.0f) {
                    if (r79Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f6 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale = getRenderNodeScale() * measuredWidth;
                        h();
                        this.M.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((r6 + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.M.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        rn rnVar = r79Var.e;
                        e(rnVar != null ? rnVar.k : r79Var.a, beginRecording, f6, f2);
                        if (r79Var.e0 && r79Var.c0 > 0.0f) {
                            e(r79Var.b0, beginRecording, f6, f2);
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
                px5[] px5VarArr = this.N;
                px5 px5Var = px5VarArr[0];
                if (px5Var != null) {
                    px5Var.a(null);
                }
                px5 px5Var2 = px5VarArr[1];
                if (px5Var2 != null) {
                    px5Var2.a(null);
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
            if (r79Var != null || cn.n0) {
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
                ov3 ov3Var = ib9.a;
                ov3Var.cancelRunnable(this.s);
                ov3Var.postRunnable(this.s);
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
                this.f[0].setAlpha(v28.d4);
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
                this.f[1].setAlpha(v28.d4);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, View view) {
        hb9 hb9Var = this.c[i];
        if (view != 0 && !hb9Var.e) {
            Canvas canvas = hb9Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            hb9Var.f = true;
        }
        if (i == 0 || (this.y != 0 && i == 1)) {
            boolean z = view instanceof px5;
            px5[] px5VarArr = this.N;
            if (z) {
                px5VarArr[i] = (px5) view;
            } else {
                px5VarArr[i] = null;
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
        boolean z = E instanceof px5;
        px5[] px5VarArr = this.N;
        if (!z) {
            px5VarArr[i] = null;
            return;
        }
        px5 px5Var = (px5) E;
        px5VarArr[i] = px5Var;
        px5Var.a(this.w);
    }

    public final void h() {
        BlendMode blendMode;
        if (this.M == null) {
            float renderNodeScale = getRenderNodeScale();
            this.M = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, cn.O(56.0f) / this.r};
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
            hb9[] hb9VarArr = this.c;
            hb9 hb9Var = hb9VarArr[i];
            hb9VarArr[i] = hb9VarArr[i2];
            hb9VarArr[i2] = hb9Var;
            hb9[] hb9VarArr2 = this.d;
            hb9 hb9Var2 = hb9VarArr2[i];
            hb9VarArr2[i] = hb9VarArr2[i2];
            hb9VarArr2[i2] = hb9Var2;
            if (i != 2) {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            } else if (hb9Var2.f) {
                a(i2, hb9Var2.b);
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                hb9 hb9Var3 = this.c[i3];
                if (hb9Var3 != null && !hb9Var3.e && !hb9Var3.d) {
                    hb9Var3.f = false;
                    hb9Var3.b.eraseColor(0);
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
        this.r = (int) (cn.M(64.0f) * 1.5f);
    }

    public void setView(q99 q99Var) {
        c();
        this.h = q99Var;
        this.x = q99Var.getCurrentItem();
        this.y = 0;
        q99Var.b(this.P);
    }
}
