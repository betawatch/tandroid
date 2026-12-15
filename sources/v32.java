// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class v32 extends FrameLayout {
    public static final vva c0 = new vva(new p32((byte) 2), new p32((byte) 3));
    public Runnable E;
    public Runnable F;
    public u32 G;
    public pza H;
    public int I;
    public gz4 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public float S;
    public boolean T;
    public final float U;
    public final boolean V;
    public long W;
    public Object a;
    public float a0;
    public final xl4 b;
    public float b0;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public pza w;
    public boolean x;
    public uw0 y;

    public v32(Context context) {
        super(context);
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.J = new p32((byte) 4);
        this.N = true;
        this.S = 0.0f;
        this.T = false;
        this.U = bm.M(60.0f);
        this.V = true;
        this.b = new xl4(context, new t32(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = bm.q;
        this.I = bm.M(point.x > point.y ? 8.0f : 64.0f);
    }

    public final void a(boolean z, boolean z2) {
        this.P = z;
        this.Q = z2;
    }

    public final boolean b(boolean z) {
        uw0 uw0Var = this.y;
        if (uw0Var == null || !uw0Var.O) {
            return true;
        }
        return z ? this.P : this.Q;
    }

    public final void c() {
        setTranslationY(Math.max(this.e, this.f + this.r));
        byte b = 22;
        bm.r(new hp1(this, b));
        bm.f3(new hp1(this, b));
        Runnable runnable = this.E;
        if (runnable != null) {
            runnable.run();
        }
        e41 e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
    }

    public final void d(float f) {
        e(f, false, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (!canvas.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        Object obj = this.a;
        if (obj != null) {
            RenderNode f = ao0.f(obj);
            f.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = f.beginRecording();
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        Object obj2 = this.a;
        if (obj2 != null) {
            RenderNode f2 = ao0.f(obj2);
            f2.endRecording();
            canvas.drawRenderNode(f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c || motionEvent.getActionIndex() == 0) {
            if (motionEvent.getAction() == 0) {
                this.W = motionEvent.getEventTime();
                this.a0 = motionEvent.getX();
                this.b0 = motionEvent.getY();
                this.T = false;
                this.S = 0.0f;
                if (this.O) {
                    this.P = false;
                    this.Q = false;
                }
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            int actionIndex = motionEvent.getActionIndex();
            if (Build.VERSION.SDK_INT >= 29) {
                obtain.setLocation(motionEvent.getRawX(actionIndex), motionEvent.getRawY(actionIndex));
            } else {
                obtain.setLocation(motionEvent.getX(actionIndex) + (motionEvent.getRawX() - motionEvent.getX()), motionEvent.getY(actionIndex) + (motionEvent.getRawY() - motionEvent.getY()));
            }
            boolean onTouchEvent = ((GestureDetector) this.b.b).onTouchEvent(obtain);
            obtain.recycle();
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                boolean z = this.c;
                this.d = false;
                this.c = false;
                if (!this.K || this.M) {
                    if (this.x) {
                        this.x = false;
                    } else if (this.N && (!this.O || (this.r != (-this.f) + this.e && b(false)))) {
                        float f = this.r;
                        int i = this.I;
                        float f2 = -i;
                        boolean z2 = this.V;
                        if (f <= f2) {
                            if (z2) {
                                d((-this.f) + this.e);
                            }
                        } else if (f <= f2 || f > i) {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float f3 = this.a0;
                            float f4 = this.b0;
                            Typeface typeface = bm.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.W;
                            if (this.G != null && (eventTime > 250 || sqrt > bm.M(200.0f))) {
                                this.G.c(!z);
                            } else if (z2) {
                                d((-this.f) + this.e);
                            }
                        } else if (z2) {
                            d(0.0f);
                        }
                    }
                }
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if ((!dispatchTouchEvent && !onTouchEvent && motionEvent.getAction() == 0) || dispatchTouchEvent || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    public final void e(float f, boolean z, Runnable runnable) {
        pza pzaVar;
        if (this.K && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r == f || ((pzaVar = this.H) != null && ((float) pzaVar.m.i) == f)) {
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.F;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        this.n = f;
        pza pzaVar2 = this.w;
        if (pzaVar2 != null) {
            pzaVar2.d();
        }
        pza pzaVar3 = this.H;
        if (pzaVar3 != null) {
            pzaVar3.d();
        }
        pza pzaVar4 = new pza(this, c0, f);
        pzaVar4.m = ds1.n(f, 1200.0f, 1.0f);
        pzaVar4.a(new g31(this, runnable, (byte) 2));
        this.H = pzaVar4;
        pzaVar4.h();
    }

    public float getOffsetY() {
        return this.f;
    }

    public Object getRenderNode() {
        if (this.a == null && Build.VERSION.SDK_INT >= 31) {
            this.a = iw1.c();
        }
        return this.a;
    }

    public float getSwipeOffsetY() {
        return this.r;
    }

    public float getTopActionBarOffsetY() {
        return this.e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Point point = bm.q;
        this.I = bm.M(point.x > point.y ? 8.0f : 64.0f);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            this.d = true;
            this.c = false;
        }
    }

    public void setAllowFullSizeSwipe(boolean z) {
        this.M = z;
    }

    public void setAllowSwipes(boolean z) {
        if (this.N != z) {
            this.N = z;
        }
    }

    public void setDelegate(u32 u32Var) {
        this.G = u32Var;
    }

    public void setForceOffsetY(float f) {
        this.f = f;
        c();
    }

    public void setFullSize(boolean z) {
        if (this.K != z) {
            this.K = z;
            if (!z) {
                d(0.0f);
            } else if (this.L) {
                d(getTopActionBarOffsetY() + (-getOffsetY()));
            }
        }
    }

    public void setIsKeyboardVisible(gz4 gz4Var) {
        this.J = gz4Var;
    }

    public void setOffsetY(final float f) {
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        pza pzaVar = this.w;
        if (pzaVar != null) {
            pzaVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        byte b = 0;
        final boolean z = Math.abs((this.r + f2) - this.e) <= ((float) bm.M(1.0f));
        if (this.s) {
            this.f = f;
            if (z) {
                this.r = q4f.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
            }
            c();
            return;
        }
        pza pzaVar2 = this.w;
        if (pzaVar2 != null) {
            pzaVar2.d();
        }
        pza pzaVar3 = new pza(new vo4(f2));
        pzaVar3.m = ds1.n(f, 1400.0f, 1.0f);
        pzaVar3.b(new rv3() { // from class: r32
            @Override // rv3
            public final void a(pza pzaVar4, float f4, float f5) {
                v32 v32Var = v32.this;
                v32Var.f = f4;
                float f6 = f3;
                float f7 = f2;
                float f8 = f6 == 0.0f ? 1.0f : (f4 - f7) / f6;
                if (z) {
                    v32Var.r = q4f.a(v32Var.r - (Math.max(0.0f, f6) * f8), (-v32Var.f) + v32Var.e, (v32Var.getHeight() - v32Var.f) + v32Var.e);
                }
                pza pzaVar5 = v32Var.H;
                if (pzaVar5 != null) {
                    qza qzaVar = pzaVar5.m;
                    if (((float) qzaVar.i) == (-f7) + v32Var.e) {
                        qzaVar.i = (-f) + r1;
                    }
                }
                v32Var.c();
            }
        });
        pzaVar3.a(new s32(this, f, b));
        this.w = pzaVar3;
        pzaVar3.h();
    }

    public void setScrollEndListener(Runnable runnable) {
        this.F = runnable;
    }

    public void setScrollListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setShouldWaitWebViewScroll(boolean z) {
        this.O = z;
    }

    public void setSwipeOffsetAnimationDisallowed(boolean z) {
        this.s = z;
    }

    public void setSwipeOffsetY(float f) {
        this.r = f;
        c();
    }

    public void setTopActionBarOffsetY(float f) {
        this.e = f;
        c();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    public void setWebView(uw0 uw0Var) {
        this.y = uw0Var;
    }
}
