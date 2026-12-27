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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class l52 extends FrameLayout {
    public static final g4b f0 = new g4b(new tz1((byte) 5), new tz1((byte) 6));
    public Runnable H;
    public Runnable I;
    public k52 J;
    public a8b K;
    public int L;
    public f45 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public boolean W;
    public Object a;
    public final float a0;
    public final gk3 b;
    public final boolean b0;
    public boolean c;
    public long c0;
    public boolean d;
    public float d0;
    public float e;
    public float e0;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public a8b w;
    public boolean x;
    public cy0 y;

    public l52(Context context) {
        super(context);
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.M = new tz1((byte) 7);
        this.Q = true;
        this.V = 0.0f;
        this.W = false;
        this.a0 = an.M(60.0f);
        this.b0 = true;
        this.b = new gk3(context, new j52(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = an.q;
        this.L = an.M(point.x > point.y ? 8.0f : 64.0f);
    }

    public final void a(boolean z, boolean z2) {
        this.S = z;
        this.T = z2;
    }

    public final boolean b(boolean z) {
        cy0 cy0Var = this.y;
        if (cy0Var == null || !cy0Var.R) {
            return true;
        }
        return z ? this.S : this.T;
    }

    public final void c() {
        setTranslationY(Math.max(this.e, this.f + this.r));
        byte b = 24;
        an.r(new sq1(this, b));
        an.h3(new sq1(this, b));
        Runnable runnable = this.H;
        if (runnable != null) {
            runnable.run();
        }
        p51 p51Var = p51.x;
        if (p51Var != null) {
            p51Var.l();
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
            RenderNode h = lo0.h(obj);
            h.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = h.beginRecording();
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        Object obj2 = this.a;
        if (obj2 != null) {
            RenderNode h2 = lo0.h(obj2);
            h2.endRecording();
            canvas.drawRenderNode(h2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c || motionEvent.getActionIndex() == 0) {
            if (motionEvent.getAction() == 0) {
                this.c0 = motionEvent.getEventTime();
                this.d0 = motionEvent.getX();
                this.e0 = motionEvent.getY();
                this.W = false;
                this.V = 0.0f;
                if (this.R) {
                    this.S = false;
                    this.T = false;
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
                if (!this.N || this.P) {
                    if (this.x) {
                        this.x = false;
                    } else if (this.Q && (!this.R || (this.r != (-this.f) + this.e && b(false)))) {
                        float f = this.r;
                        int i = this.L;
                        float f2 = -i;
                        boolean z2 = this.b0;
                        if (f <= f2) {
                            if (z2) {
                                d((-this.f) + this.e);
                            }
                        } else if (f <= f2 || f > i) {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float f3 = this.d0;
                            float f4 = this.e0;
                            Typeface typeface = an.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.c0;
                            if (this.J != null && (eventTime > 250 || sqrt > an.M(200.0f))) {
                                this.J.e(!z);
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
        a8b a8bVar;
        if (this.N && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r == f || ((a8bVar = this.K) != null && ((float) a8bVar.m.i) == f)) {
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.I;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        this.n = f;
        a8b a8bVar2 = this.w;
        if (a8bVar2 != null) {
            a8bVar2.d();
        }
        a8b a8bVar3 = this.K;
        if (a8bVar3 != null) {
            a8bVar3.d();
        }
        a8b a8bVar4 = new a8b(this, f0, f);
        a8bVar4.m = wr1.k(f, 1200.0f, 1.0f);
        a8bVar4.a(new r41(this, runnable, (byte) 2));
        this.K = a8bVar4;
        a8bVar4.h();
    }

    public float getOffsetY() {
        return this.f;
    }

    public Object getRenderNode() {
        if (this.a == null && Build.VERSION.SDK_INT >= 31) {
            this.a = sx1.c();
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
        Point point = an.q;
        this.L = an.M(point.x > point.y ? 8.0f : 64.0f);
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
        this.P = z;
    }

    public void setAllowSwipes(boolean z) {
        if (this.Q != z) {
            this.Q = z;
        }
    }

    public void setDelegate(k52 k52Var) {
        this.J = k52Var;
    }

    public void setForceOffsetY(float f) {
        this.f = f;
        c();
    }

    public void setFullSize(boolean z) {
        if (this.N != z) {
            this.N = z;
            if (!z) {
                d(0.0f);
            } else if (this.O) {
                d(getTopActionBarOffsetY() + (-getOffsetY()));
            }
        }
    }

    public void setIsKeyboardVisible(f45 f45Var) {
        this.M = f45Var;
    }

    public void setOffsetY(final float f) {
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        a8b a8bVar = this.w;
        if (a8bVar != null) {
            a8bVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        byte b = 0;
        final boolean z = Math.abs((this.r + f2) - this.e) <= ((float) an.M(1.0f));
        if (this.s) {
            this.f = f;
            if (z) {
                this.r = lzg.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
            }
            c();
            return;
        }
        a8b a8bVar2 = this.w;
        if (a8bVar2 != null) {
            a8bVar2.d();
        }
        a8b a8bVar3 = new a8b(new lt4(f2));
        a8bVar3.m = wr1.k(f, 1400.0f, 1.0f);
        a8bVar3.b(new fz3() { // from class: h52
            @Override // fz3
            public final void a(a8b a8bVar4, float f4, float f5) {
                l52 l52Var = l52.this;
                l52Var.f = f4;
                float f6 = f3;
                float f7 = f2;
                float f8 = f6 == 0.0f ? 1.0f : (f4 - f7) / f6;
                if (z) {
                    l52Var.r = lzg.a(l52Var.r - (Math.max(0.0f, f6) * f8), (-l52Var.f) + l52Var.e, (l52Var.getHeight() - l52Var.f) + l52Var.e);
                }
                a8b a8bVar5 = l52Var.K;
                if (a8bVar5 != null) {
                    b8b b8bVar = a8bVar5.m;
                    if (((float) b8bVar.i) == (-f7) + l52Var.e) {
                        b8bVar.i = (-f) + r1;
                    }
                }
                l52Var.c();
            }
        });
        a8bVar3.a(new i52(this, f, b));
        this.w = a8bVar3;
        a8bVar3.h();
    }

    public void setScrollEndListener(Runnable runnable) {
        this.I = runnable;
    }

    public void setScrollListener(Runnable runnable) {
        this.H = runnable;
    }

    public void setShouldWaitWebViewScroll(boolean z) {
        this.R = z;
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

    public void setWebView(cy0 cy0Var) {
        this.y = cy0Var;
    }
}
