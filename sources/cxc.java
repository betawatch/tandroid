// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class cxc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final zwc[] y = new zwc[3];
    public final zwc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public bxc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public cxc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        zwc[] zwcVarArr = y;
        if (zwcVarArr[i] == null) {
            zwcVarArr[i] = new zwc(context.getApplicationContext(), i);
        }
        zwc zwcVar = zwcVarArr[i];
        this.a = zwcVar;
        zwcVar.getClass();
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
            this.e.e = z ? new axc(this.r, this.s, this.w, this.x) : null;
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
        bxc bxcVar = new bxc(this, new Surface(surfaceTexture), this.d);
        this.e = bxcVar;
        zwc zwcVar = this.a;
        zwcVar.e.add(bxcVar);
        zwcVar.f = (bxc[]) zwcVar.e.toArray(new bxc[0]);
        zwcVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        bxc bxcVar = this.e;
        this.e = null;
        if (bxcVar == null) {
            return true;
        }
        zwc zwcVar = this.a;
        zwcVar.getClass();
        bxcVar.c = false;
        zwcVar.e.remove(bxcVar);
        zwcVar.f = (bxc[]) zwcVar.e.toArray(new bxc[0]);
        zwcVar.b.post(new olc(zwcVar, bxcVar, (byte) 24));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        bxc bxcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (bxcVar = this.e) == null || !bxcVar.d) {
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
        bxc bxcVar = this.e;
        if (bxcVar != null) {
            bxcVar.e = null;
            this.a.c();
        }
    }
}
