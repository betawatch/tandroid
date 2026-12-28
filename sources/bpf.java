// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bpf extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final yof[] y = new yof[3];
    public final yof a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public apf e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public bpf(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        yof[] yofVarArr = y;
        if (yofVarArr[i] == null) {
            yofVarArr[i] = new yof(context.getApplicationContext(), i);
        }
        yof yofVar = yofVarArr[i];
        this.a = yofVar;
        yofVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (!this.f || this.h) {
            return;
        }
        this.c.run();
        if (this.e != null) {
            boolean z = isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b);
            this.e.e = z ? new zof(this.r, this.s, this.w, this.x) : null;
            this.a.c();
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        setPaused(this.h);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.n = false;
        this.f = false;
        Choreographer.getInstance().removeFrameCallback(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.n = false;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        apf apfVar = new apf(this, new Surface(surfaceTexture), this.d);
        this.e = apfVar;
        yof yofVar = this.a;
        yofVar.e.add(apfVar);
        yofVar.f = (apf[]) yofVar.e.toArray(new apf[0]);
        yofVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        apf apfVar = this.e;
        this.e = null;
        if (apfVar == null) {
            return true;
        }
        yof yofVar = this.a;
        yofVar.getClass();
        apfVar.c = false;
        yofVar.e.remove(apfVar);
        yofVar.f = (apf[]) yofVar.e.toArray(new apf[0]);
        yofVar.b.post(new qkf(yofVar, apfVar, (byte) 15));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        apf apfVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (apfVar = this.e) == null || !apfVar.d) {
            return;
        }
        this.n = true;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setPaused(boolean z) {
        this.h = z;
        Choreographer.getInstance().removeFrameCallback(this);
        if (this.f && !z) {
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        apf apfVar = this.e;
        if (apfVar != null) {
            apfVar.e = null;
            this.a.c();
        }
    }
}
