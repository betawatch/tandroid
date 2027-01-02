// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class r0g extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final o0g[] y = new o0g[3];
    public final o0g a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public q0g e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public r0g(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        o0g[] o0gVarArr = y;
        if (o0gVarArr[i] == null) {
            o0gVarArr[i] = new o0g(context.getApplicationContext(), i);
        }
        o0g o0gVar = o0gVarArr[i];
        this.a = o0gVar;
        o0gVar.getClass();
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
            this.e.e = z ? new p0g(this.r, this.s, this.w, this.x) : null;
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
        q0g q0gVar = new q0g(this, new Surface(surfaceTexture), this.d);
        this.e = q0gVar;
        o0g o0gVar = this.a;
        o0gVar.e.add(q0gVar);
        o0gVar.f = (q0g[]) o0gVar.e.toArray(new q0g[0]);
        o0gVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        q0g q0gVar = this.e;
        this.e = null;
        if (q0gVar == null) {
            return true;
        }
        o0g o0gVar = this.a;
        o0gVar.getClass();
        q0gVar.c = false;
        o0gVar.e.remove(q0gVar);
        o0gVar.f = (q0g[]) o0gVar.e.toArray(new q0g[0]);
        o0gVar.b.post(new nsf(o0gVar, q0gVar, (byte) 24));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        q0g q0gVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (q0gVar = this.e) == null || !q0gVar.d) {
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
        q0g q0gVar = this.e;
        if (q0gVar != null) {
            q0gVar.e = null;
            this.a.c();
        }
    }
}
