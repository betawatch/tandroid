// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class axe extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final xwe[] y = new xwe[3];
    public final xwe a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public zwe e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public axe(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        xwe[] xweVarArr = y;
        if (xweVarArr[i] == null) {
            xweVarArr[i] = new xwe(context.getApplicationContext(), i);
        }
        xwe xweVar = xweVarArr[i];
        this.a = xweVar;
        xweVar.getClass();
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
            this.e.e = z ? new ywe(this.r, this.s, this.w, this.x) : null;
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
        zwe zweVar = new zwe(this, new Surface(surfaceTexture), this.d);
        this.e = zweVar;
        xwe xweVar = this.a;
        xweVar.e.add(zweVar);
        xweVar.f = (zwe[]) xweVar.e.toArray(new zwe[0]);
        xweVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        zwe zweVar = this.e;
        this.e = null;
        if (zweVar == null) {
            return true;
        }
        xwe xweVar = this.a;
        xweVar.getClass();
        zweVar.c = false;
        xweVar.e.remove(zweVar);
        xweVar.f = (zwe[]) xweVar.e.toArray(new zwe[0]);
        xweVar.b.post(new pse(xweVar, zweVar, (byte) 15));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        zwe zweVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (zweVar = this.e) == null || !zweVar.d) {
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
        zwe zweVar = this.e;
        if (zweVar != null) {
            zweVar.e = null;
            this.a.c();
        }
    }
}
