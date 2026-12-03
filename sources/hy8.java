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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hy8 extends View {
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public RenderNode J;
    public final msa[] K;
    public final um L;
    public final yv M;
    public boolean a;
    public final Object b;
    public final c09[] c;
    public final c09[] d;
    public volatile boolean e;
    public final Paint[] f;
    public py8 h;
    public int n;
    public int r;
    public final gy8 s;
    public final gy8 w;
    public int x;
    public int y;

    public hy8(Context context) {
        super(context);
        byte b = 1;
        byte b2 = 0;
        this.a = Build.VERSION.SDK_INT >= 31;
        this.b = new Object();
        this.c = new c09[3];
        this.d = new c09[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new gy8(this, b2);
        this.w = new gy8(this, b);
        this.x = -1;
        this.G = false;
        this.H = false;
        this.I = false;
        this.K = new msa[3];
        um umVar = new um(this, 0L, 350L, k63.f);
        this.L = umVar;
        this.M = new yv(this, (byte) 3);
        umVar.e(true, 1.0f);
        boolean z = this.a & mka.W;
        this.a = z;
        if (z) {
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
        int i = imageReceiver.X0[0];
        imageReceiver.q0(0);
        canvas.save();
        canvas.translate(0.0f, f - f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        canvas.save();
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, (-f2) - f);
        canvas.scale(1.0f, 2.0f, 0.0f, f2);
        imageReceiver.h(canvas, null);
        canvas.restore();
        imageReceiver.q0(i);
    }

    private float getBlurRadius() {
        int o = mka.o();
        if (o != 1) {
            return o != 2 ? 8.0f : 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return pl.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i >= 2 || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, pl.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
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
        ij8 ij8Var;
        msa[] msaVarArr;
        py8 py8Var = this.h;
        boolean z = false;
        if (py8Var != null && ((ij8Var = py8Var.i1) == null || !ij8Var.n)) {
            int measuredWidth = (int) (py8Var.getMeasuredWidth() / 6.0f);
            int i = (int) (this.r / 6.0f);
            if (measuredWidth > 0 && i > 0) {
                this.E = measuredWidth;
                this.F = i;
                boolean z2 = this.H;
                c09[] c09VarArr = this.c;
                int length = (!z2 || this.I) ? c09VarArr.length : 1;
                this.H = false;
                this.I = false;
                int i2 = 0;
                while (true) {
                    msaVarArr = this.K;
                    if (i2 >= length) {
                        break;
                    }
                    msa msaVar = msaVarArr[i2];
                    if (msaVar != null) {
                        msaVar.d(null);
                    }
                    c09 c09Var = c09VarArr[i2];
                    if (c09Var != null) {
                        Bitmap bitmap = c09Var.b;
                        if (!c09Var.d) {
                            if (bitmap.getWidth() == measuredWidth) {
                            }
                        }
                    }
                    if (c09Var != null) {
                        c09Var.a();
                    }
                    c09 c09Var2 = new c09();
                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                    c09Var2.b = createBitmap;
                    c09Var2.a = new Canvas(createBitmap);
                    c09VarArr[i2] = c09Var2;
                    if (c09VarArr[i2].e) {
                        if (length == 1) {
                            this.H = true;
                        } else {
                            this.I = true;
                        }
                    }
                    i2++;
                }
                View E = this.h.E(this.x);
                f(0, E);
                gy8 gy8Var = this.w;
                if (length == 1) {
                    msa msaVar2 = msaVarArr[0];
                    if (msaVar2 != null) {
                        msaVar2.d(gy8Var);
                    }
                    return !this.H;
                }
                View E2 = this.h.E(this.x + 1);
                f(1, E2);
                if (this.y == 0) {
                    f(2, this.h.E(this.x - 1));
                }
                for (msa msaVar3 : msaVarArr) {
                    if (msaVar3 != null) {
                        msaVar3.d(gy8Var);
                    }
                }
                if ((E != null && msaVarArr[0] == null) || (this.y != 0 && E2 != null && msaVarArr[1] == null)) {
                    z = true;
                }
                this.G = z;
                return true;
            }
        }
        return false;
    }

    public final void c() {
        RenderNode renderNode;
        py8 py8Var = this.h;
        if (py8Var != null) {
            yv yvVar = this.M;
            ArrayList arrayList = py8Var.l0;
            if (arrayList != null) {
                arrayList.remove(yvVar);
            }
            this.h = null;
        }
        this.e = false;
        d09.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.J) != null) {
            renderNode.discardDisplayList();
            this.J = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                c09 c09Var = this.c[i];
                if (c09Var != null) {
                    c09Var.a();
                    this.c[i] = null;
                }
                c09 c09Var2 = this.d[i];
                if (c09Var2 != null) {
                    c09Var2.a();
                    this.d[i] = null;
                }
                msa msaVar = this.K[i];
                if (msaVar != null) {
                    msaVar.d(null);
                    this.K[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, rw8 rw8Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        Canvas canvas2 = canvas;
        py8 py8Var = this.h;
        if (py8Var == null || !py8Var.isAttachedToWindow() || this.h.getVisibility() == 8) {
            return;
        }
        if (this.a && Build.VERSION.SDK_INT >= 31) {
            if (canvas2.isHardwareAccelerated()) {
                if (rw8Var != null || getVisibility() != 0 || getAlpha() <= 0.0f) {
                    if (rw8Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f6 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale = getRenderNodeScale() * measuredWidth;
                        h();
                        this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((r6 + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.J.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        em emVar = rw8Var.e;
                        e(emVar != null ? emVar.k : rw8Var.a, beginRecording, f6, f2);
                        if (rw8Var.b0 && rw8Var.W > 0.0f) {
                            e(rw8Var.V, beginRecording, f6, f2);
                        }
                        this.J.endRecording();
                        this.J.setAlpha(f4);
                        canvas2.translate(0.0f, -f6);
                        canvas2.scale(renderNodeScale, renderNodeScale);
                        canvas2.drawRenderNode(this.J);
                        return;
                    }
                    return;
                }
                h();
                msa[] msaVarArr = this.K;
                msa msaVar = msaVarArr[0];
                if (msaVar != null) {
                    msaVar.d(null);
                }
                msa msaVar2 = msaVarArr[1];
                if (msaVar2 != null) {
                    msaVar2.d(null);
                }
                float renderNodeScale2 = getRenderNodeScale();
                this.J.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale2), (int) Math.ceil((this.r + this.n) / renderNodeScale2));
                RecordingCanvas beginRecording2 = this.J.beginRecording();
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
                this.J.endRecording();
                this.J.setAlpha(this.L.e(false, 1.0f));
                canvas2.save();
                canvas2.scale(renderNodeScale2, renderNodeScale2);
                canvas2.drawRenderNode(this.J);
                canvas2.restore();
                return;
            }
            if (rw8Var != null || pl.n0) {
                return;
            }
            this.a = false;
            setLayerType(1, this.f[0]);
            setLayerType(1, this.f[1]);
        }
        if (this.I || this.H || this.G || (this.f[0].getShader() == null && this.f[1].getShader() == null && !this.e)) {
            boolean b = b();
            if (!this.e && b) {
                this.e = true;
                wq3 wq3Var = d09.a;
                wq3Var.cancelRunnable(this.s);
                wq3Var.postRunnable(this.s);
            }
        }
        if (this.f[0].getShader() == null && this.f[1].getShader() == null) {
            return;
        }
        synchronized (this.b) {
            float f9 = f / this.E;
            if (z) {
                canvas2.translate(0.0f, (-f9) * this.F);
            }
            canvas2.scale(f9, f9);
            float f10 = this.n / f9;
            if (this.f[0].getShader() != null) {
                canvas2.save();
                canvas2.translate((-this.y) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, 2.0f, 0.0f, this.F);
                float f11 = this.F;
                f5 = 2.0f;
                canvas2.drawRect(0.0f, f11, this.E, f11 + f10, this.f[0]);
                canvas.restore();
                this.f[0].setAlpha((int) (f4 * 255.0f));
                float f12 = this.F;
                canvas2 = canvas;
                canvas2.drawRect(0.0f, f12 * f3, this.E, f12, this.f[0]);
                this.f[0].setAlpha(es7.d4);
                canvas2.restore();
            } else {
                f5 = 2.0f;
            }
            if (this.y != 0 && this.f[1].getShader() != null) {
                canvas2.save();
                canvas2.translate(((-this.y) + f) / f9, 0.0f);
                canvas2.save();
                canvas2.scale(1.0f, f5, 0.0f, this.F);
                float f13 = this.F;
                canvas2.drawRect(0.0f, f13, this.E, f13 + f10, this.f[1]);
                canvas.restore();
                this.f[1].setAlpha((int) (f4 * 255.0f));
                float f14 = this.F;
                canvas.drawRect(0.0f, f14 * f3, this.E, f14, this.f[1]);
                this.f[1].setAlpha(es7.d4);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, View view) {
        c09 c09Var = this.c[i];
        if (view != 0 && !c09Var.e) {
            Canvas canvas = c09Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            c09Var.f = true;
        }
        if (i == 0 || (this.y != 0 && i == 1)) {
            boolean z = view instanceof msa;
            msa[] msaVarArr = this.K;
            if (z) {
                msaVarArr[i] = (msa) view;
            } else {
                msaVarArr[i] = null;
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
        boolean z = E instanceof msa;
        msa[] msaVarArr = this.K;
        if (!z) {
            msaVarArr[i] = null;
            return;
        }
        msa msaVar = (msa) E;
        msaVarArr[i] = msaVar;
        msaVar.d(this.w);
    }

    public final void h() {
        BlendMode blendMode;
        if (this.J == null) {
            float renderNodeScale = getRenderNodeScale();
            this.J = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, pl.O(56.0f) / this.r};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / renderNodeScale, new int[]{0, -1}, fArr, tileMode);
            float blurRadius = getBlurRadius();
            RenderNode renderNode = this.J;
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode);
            RenderEffect createShaderEffect = RenderEffect.createShaderEffect(linearGradient);
            blendMode = BlendMode.DST_IN;
            renderNode.setRenderEffect(RenderEffect.createBlendModeEffect(createBlurEffect, createShaderEffect, blendMode));
        }
    }

    public final void i(int i, int i2, int i3) {
        synchronized (this.b) {
            c09[] c09VarArr = this.c;
            c09 c09Var = c09VarArr[i];
            c09VarArr[i] = c09VarArr[i2];
            c09VarArr[i2] = c09Var;
            c09[] c09VarArr2 = this.d;
            c09 c09Var2 = c09VarArr2[i];
            c09VarArr2[i] = c09VarArr2[i2];
            c09VarArr2[i2] = c09Var2;
            if (i != 2) {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            } else if (c09Var2.f) {
                a(i2, c09Var2.b);
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                c09 c09Var3 = this.c[i3];
                if (c09Var3 != null && !c09Var3.e && !c09Var3.d) {
                    c09Var3.f = false;
                    c09Var3.b.eraseColor(0);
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
        this.r = (int) (pl.M(64.0f) * 1.5f);
    }

    public void setView(py8 py8Var) {
        c();
        this.h = py8Var;
        this.x = py8Var.getCurrentItem();
        this.y = 0;
        py8Var.b(this.M);
    }
}
