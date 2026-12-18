// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class m15 extends TextureView implements TextureView.SurfaceTextureListener, c6c {
    public volatile int H;
    public int I;
    public int J;
    public volatile boolean K;
    public volatile boolean L;
    public boolean M;
    public volatile l15 N;
    public final int O;
    public final short P;
    public boolean Q;
    public final byte R;
    public int S;
    public final ArrayList T;
    public boolean U;
    public wcb V;
    public final byte W;
    public boolean a;
    public volatile boolean a0;
    public b15 b;
    public final int[] b0;
    public SurfaceTexture c;
    public final int[] c0;
    public final Object d;
    public volatile boolean d0;
    public b15 e;
    public volatile Runnable e0;
    public EGLDisplay f;
    public final GestureDetector f0;
    public ValueAnimator g0;
    public EGLSurface h;
    public AnimatorSet h0;
    public final i15 i0;
    public final d15 j0;
    public final d15 k0;
    public final d15 l0;
    public EGLContext n;
    public EGL10 r;
    public EGLConfig s;
    public GL10 w;
    public long x;
    public volatile int y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v5, types: [d15] */
    /* JADX WARN: Type inference failed for: r2v6, types: [d15] */
    /* JADX WARN: Type inference failed for: r2v7, types: [d15] */
    public m15(Context context, int i, int i2) {
        super(context);
        this.d = new Object();
        this.K = true;
        int i3 = 0;
        this.L = false;
        this.M = false;
        this.Q = true;
        this.T = new ArrayList();
        this.b0 = new int[1];
        this.c0 = new int[1];
        this.h0 = new AnimatorSet();
        final byte b = 0;
        this.i0 = new i15(this, (byte) 0);
        this.j0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: d15
            public final /* synthetic */ m15 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = b;
                m15 m15Var = this.b;
                switch (b2) {
                    case 0:
                        m15Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    case 1:
                        m15Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    default:
                        m15Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.k0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: d15
            public final /* synthetic */ m15 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                m15 m15Var = this.b;
                switch (b22) {
                    case 0:
                        m15Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    case 1:
                        m15Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    default:
                        m15Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l0 = new ValueAnimator.AnimatorUpdateListener(this) { // from class: d15
            public final /* synthetic */ m15 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b3;
                m15 m15Var = this.b;
                switch (b22) {
                    case 0:
                        m15Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    case 1:
                        m15Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                    default:
                        m15Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        break;
                }
            }
        };
        this.W = i2;
        this.R = (i2 == 1 || i2 == 4 || i2 == 3) ? (byte) 1 : (byte) 5;
        this.P = (int) (i2 == 4 ? 0L : 2000L);
        setOpaque(false);
        setRenderer(new b15(context, i, i2));
        this.O = (int) cm.r;
        setSurfaceTextureListener(this);
        GestureDetector gestureDetector = new GestureDetector(context, new h15(this, i2));
        this.f0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        while (true) {
            byte b4 = this.R;
            ArrayList arrayList = this.T;
            if (i3 >= b4) {
                Collections.shuffle(arrayList);
                return;
            }
            i3 = ny6.e(i3, i3, 1, arrayList);
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.g0.cancel();
            this.g0 = null;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
            this.h0 = null;
        }
    }

    public final void b() {
        if (this.n.equals(this.r.eglGetCurrentContext()) && this.h.equals(this.r.eglGetCurrentSurface(12377))) {
            return;
        }
        c();
        EGL10 egl10 = this.r;
        EGLDisplay eGLDisplay = this.f;
        EGLSurface eGLSurface = this.h;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.n)) {
            c();
        } else {
            nhc.q(GLUtils.getEGLErrorString(this.r.eglGetError()), "eglMakeCurrent failed ");
        }
    }

    public final void c() {
        if (this.r.eglGetError() != 12288) {
            pj4.d("cannot swap buffers!");
        }
    }

    public final void d() {
        int glGetError = this.w.glGetError();
        if (glGetError == 0 || this.W != 4) {
            return;
        }
        wd5.q(Integer.toHexString(glGetError), "Diamond GL error: 0x");
    }

    public final synchronized void e(float f) {
        int i;
        b();
        if (this.b != null) {
            int i2 = this.H;
            int i3 = this.y;
            if (this.a0) {
                this.r.eglQuerySurface(this.f, this.h, 12375, this.b0);
                this.r.eglQuerySurface(this.f, this.h, 12374, this.c0);
                int i4 = this.b0[0];
                if (i4 > 0 && (i = this.c0[0]) > 0 && (i4 != i2 || i != i3)) {
                    this.c.setDefaultBufferSize(i2, i3);
                    i2 = this.b0[0];
                    i3 = this.c0[0];
                }
            }
            if (i2 != this.I || i3 != this.J) {
                this.I = i2;
                this.J = i3;
                this.b.onSurfaceChanged(this.w, i2, i3);
            }
            b15 b15Var = this.b;
            b15Var.G = f;
            b15Var.onDrawFrame(this.w);
        }
        d();
        if (!this.r.eglSwapBuffers(this.f, this.h) && this.W == 4) {
            throw new IllegalStateException("Diamond buffer swap failed: " + this.r.eglGetError());
        }
    }

    public final synchronized void f(b15 b15Var) {
        if (b15Var != null) {
            this.e = b15Var;
            b15Var.onSurfaceCreated(this.w, this.s);
            this.I = this.H;
            int i = this.y;
            this.J = i;
            b15Var.onSurfaceChanged(this.w, this.I, i);
        }
    }

    public int getMaxFrameRate() {
        return this.W == 4 ? hwa.o() == 2 ? 60 : 30 : this.O;
    }

    public int getMsaaSamples() {
        return 4;
    }

    public float getRenderScale() {
        return 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        r6.e = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r2 = r6.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r3 = r6.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r3 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r3 == javax.microedition.khronos.egl.EGL10.EGL_NO_DISPLAY) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        r4 = javax.microedition.khronos.egl.EGL10.EGL_NO_SURFACE;
        r5 = javax.microedition.khronos.egl.EGL10.EGL_NO_CONTEXT;
        r2.eglMakeCurrent(r3, r4, r4, r5);
        r2 = r6.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r2 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        if (r2 == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        r6.r.eglDestroySurface(r6.f, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004a, code lost:
    
        r2 = r6.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r2 == r5) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r6.r.eglDestroyContext(r6.f, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        r6.h = null;
        r6.n = null;
        r6.f = null;
        r6.w = null;
        r6.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0072, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0058, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0059, code lost:
    
        pj4.g(r2, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0026, code lost:
    
        r2.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0024, code lost:
    
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        b15 b15Var;
        sw5 sw5Var;
        try {
            try {
                b15 b15Var2 = this.e;
                if (b15Var2 != null && (sw5Var = b15Var2.c) != null) {
                    br3 br3Var = sw5Var.a;
                    if (br3Var != null) {
                        br3Var.b();
                        sw5Var.a = null;
                    } else {
                        GLES20.glDeleteProgram(sw5Var.f);
                    }
                }
                b15Var = this.e;
            } catch (Exception e) {
                pj4.g(e, true);
                b15Var = this.e;
            }
        } catch (Throwable th) {
            b15 b15Var3 = this.e;
            if (b15Var3 != null) {
                b15Var3.c = null;
            }
            this.e = null;
            throw th;
        }
    }

    public final void j(long j) {
        i15 i15Var = this.i0;
        cm.r(i15Var);
        if (this.M || !this.Q) {
            return;
        }
        cm.g3(i15Var, j);
    }

    public final void k(SurfaceTexture surfaceTexture, int i, int i2) {
        float renderScale = getRenderScale();
        this.a0 = renderScale < 1.0f;
        if (renderScale < 1.0f && i > 0 && i2 > 0) {
            i = Math.max(1, Math.round(i * renderScale));
            i2 = Math.max(1, Math.round(i2 * renderScale));
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        this.H = i;
        this.y = i2;
    }

    public final void l() {
        a();
        b15 b15Var = this.b;
        float f = b15Var.d;
        float f2 = b15Var.i;
        float f3 = b15Var.e;
        float f4 = f + f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new e15(this, f, f3, f2, (byte) 0));
        this.g0.setDuration(600L);
        this.g0.setInterpolator(new OvershootInterpolator());
        this.g0.start();
        wcb wcbVar = this.V;
        if (wcbVar != null) {
            wcbVar.b(Math.abs(f4));
        }
        j(this.P);
    }

    public final void m(long j) {
        b15 b15Var = this.b;
        if (b15Var != null) {
            b15Var.d = -180.0f;
            cm.g3(new i15(this, (byte) 1), j);
        }
    }

    public void n() {
        if (this.U && this.Q) {
            int i = this.S;
            ArrayList arrayList = this.T;
            int intValue = ((Integer) arrayList.get(i)).intValue();
            int i2 = this.S + 1;
            this.S = i2;
            if (i2 >= arrayList.size()) {
                Collections.shuffle(arrayList);
                this.S = 0;
            }
            d15 d15Var = this.l0;
            d15 d15Var2 = this.k0;
            if (intValue == 0) {
                int abs = Math.abs(Utilities.b.nextInt() % 4);
                this.h0 = new AnimatorSet();
                byte b = this.W;
                if (b == 4) {
                    float f = this.b.d;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 360.0f + f);
                    ofFloat.addUpdateListener(d15Var2);
                    ofFloat.setDuration(12000L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    this.h0.playTogether(ofFloat);
                } else if (abs != 0 || b == 1 || b == 3) {
                    int i3 = (b == 1 || b == 3) ? 360 : 485;
                    if (abs == 2) {
                        i3 = -i3;
                    }
                    float f2 = i3;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b.i, f2);
                    ofFloat2.addUpdateListener(d15Var2);
                    ofFloat2.setDuration(3000L);
                    ofFloat2.setInterpolator(i83.h);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat3.addUpdateListener(d15Var2);
                    ofFloat3.setDuration(1000L);
                    ofFloat3.setStartDelay(3000L);
                    ofFloat3.setInterpolator(cm.H);
                    this.h0.playTogether(ofFloat2, ofFloat3);
                } else {
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.b.i, 48.0f);
                    ofFloat4.addUpdateListener(d15Var);
                    ofFloat4.setDuration(2300L);
                    ofFloat4.setInterpolator(i83.h);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(48.0f, 0.0f);
                    ofFloat5.addUpdateListener(d15Var);
                    ofFloat5.setDuration(500L);
                    ofFloat5.setStartDelay(2300L);
                    ofFloat5.setInterpolator(cm.H);
                    this.h0.playTogether(ofFloat4, ofFloat5);
                }
                this.h0.addListener(new j15(this, (byte) 1));
                this.h0.start();
                return;
            }
            if (intValue == 1) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.b.d, 360.0f);
                ofFloat6.addUpdateListener(d15Var2);
                ofFloat6.setDuration(8000L);
                ofFloat6.setInterpolator(i83.f);
                this.h0.playTogether(ofFloat6);
                this.h0.addListener(new j15(this, (byte) 0));
                this.h0.start();
                return;
            }
            if (intValue != 2) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.b.d, 180.0f);
                ofFloat7.addUpdateListener(d15Var2);
                ofFloat7.setDuration(600L);
                i83 i83Var = i83.f;
                ofFloat7.setInterpolator(i83Var);
                ValueAnimator ofFloat8 = ValueAnimator.ofFloat(180.0f, 360.0f);
                ofFloat8.addUpdateListener(d15Var2);
                ofFloat8.setDuration(600L);
                ofFloat8.setStartDelay(2000L);
                ofFloat8.setInterpolator(i83Var);
                this.h0.playTogether(ofFloat7, ofFloat8);
                this.h0.addListener(new j15(this, (byte) 2));
                this.h0.start();
                return;
            }
            this.h0 = new AnimatorSet();
            ValueAnimator ofFloat9 = ValueAnimator.ofFloat(this.b.d, 184.0f);
            ofFloat9.addUpdateListener(d15Var2);
            ofFloat9.setDuration(600L);
            i83 i83Var2 = i83.g;
            ofFloat9.setInterpolator(i83Var2);
            ValueAnimator ofFloat10 = ValueAnimator.ofFloat(this.b.i, 50.0f);
            ofFloat10.addUpdateListener(d15Var);
            ofFloat10.setDuration(600L);
            ofFloat10.setInterpolator(i83Var2);
            ValueAnimator ofFloat11 = ValueAnimator.ofFloat(180.0f, 0.0f);
            ofFloat11.addUpdateListener(d15Var2);
            ofFloat11.setDuration(800L);
            ofFloat11.setStartDelay(10000L);
            OvershootInterpolator overshootInterpolator = cm.H;
            ofFloat11.setInterpolator(overshootInterpolator);
            ValueAnimator ofFloat12 = ValueAnimator.ofFloat(60.0f, 0.0f);
            ofFloat12.addUpdateListener(d15Var);
            ofFloat12.setDuration(800L);
            ofFloat12.setStartDelay(10000L);
            ofFloat12.setInterpolator(overshootInterpolator);
            ValueAnimator ofFloat13 = ValueAnimator.ofFloat(0.0f, 2.0f, -3.0f, 2.0f, -1.0f, 2.0f, -3.0f, 2.0f, -1.0f, 0.0f);
            ofFloat13.addUpdateListener(this.j0);
            ofFloat13.setDuration(10000L);
            ofFloat13.setInterpolator(new LinearInterpolator());
            this.h0.playTogether(ofFloat9, ofFloat10, ofFloat11, ofFloat12, ofFloat13);
            this.h0.addListener(new j15(this, (byte) 3));
            this.h0.start();
        }
    }

    public final void o() {
        l15 l15Var = this.N;
        this.N = null;
        this.d0 = false;
        if (l15Var != null) {
            l15Var.b = true;
            l15Var.interrupt();
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.L = true;
        j(this.P);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        b15 b15Var = this.b;
        if (b15Var != null) {
            b15Var.d = 0.0f;
            b15Var.i = 0.0f;
            b15Var.e = 0.0f;
        }
        this.U = false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o();
        this.d0 = false;
        this.N = new l15(this, surfaceTexture);
        k(surfaceTexture, i, i2);
        this.x = 1000000000 / Math.max(1, Math.min(this.O, getMaxFrameRate()));
        this.N.start();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.d0 = false;
        o();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        k(surfaceTexture, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.a = false;
            l();
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return this.f0.onTouchEvent(motionEvent);
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        b15 b15Var = this.b;
        sw5 sw5Var = b15Var.c;
        if (sw5Var != null && sw5Var.a == null) {
            sw5Var.Z = bitmap;
        }
        b15Var.r = bitmap;
    }

    public void setDialogVisible(boolean z) {
        this.M = z;
        if (!z) {
            j(this.P);
        } else {
            cm.r(this.i0);
            l();
        }
    }

    public void setIdleAnimationEnabled(boolean z) {
        this.Q = z;
        if (z) {
            j(this.P);
        } else {
            cm.r(this.i0);
            a();
        }
    }

    public void setPaused(boolean z) {
        boolean z2 = this.K;
        this.K = z;
        if (!z2 || z || this.N == null) {
            return;
        }
        this.N.interrupt();
    }

    public synchronized void setRenderer(b15 b15Var) {
        this.b = b15Var;
        this.L = true;
    }

    public void setStarParticlesView(wcb wcbVar) {
        this.V = wcbVar;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            b15 b15Var = this.b;
            if (b15Var != null) {
                b15Var.b();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void g() {
    }

    public void h() {
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
