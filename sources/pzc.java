// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class pzc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final mzc[] y = new mzc[3];
    public final mzc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public ozc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public pzc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        mzc[] mzcVarArr = y;
        if (mzcVarArr[i] == null) {
            mzcVarArr[i] = new mzc(context.getApplicationContext(), i);
        }
        mzc mzcVar = mzcVarArr[i];
        this.a = mzcVar;
        mzcVar.getClass();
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
            this.e.e = z ? new nzc(this.r, this.s, this.w, this.x) : null;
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
        ozc ozcVar = new ozc(this, new Surface(surfaceTexture), this.d);
        this.e = ozcVar;
        mzc mzcVar = this.a;
        mzcVar.e.add(ozcVar);
        mzcVar.f = (ozc[]) mzcVar.e.toArray(new ozc[0]);
        mzcVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        ozc ozcVar = this.e;
        this.e = null;
        if (ozcVar == null) {
            return true;
        }
        mzc mzcVar = this.a;
        mzcVar.getClass();
        ozcVar.c = false;
        mzcVar.e.remove(ozcVar);
        mzcVar.f = (ozc[]) mzcVar.e.toArray(new ozc[0]);
        mzcVar.b.post(new ixc(mzcVar, ozcVar, (byte) 5));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ozc ozcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (ozcVar = this.e) == null || !ozcVar.d) {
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
        ozc ozcVar = this.e;
        if (ozcVar != null) {
            ozcVar.e = null;
            this.a.c();
        }
    }
}
