// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class i2c extends sl0 {
    public static final /* synthetic */ int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final /* synthetic */ k2c n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2c(k2c k2cVar, Context context) {
        super(context, null);
        this.n3 = k2cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = gl.M(200.0f);
    }

    public final void E1(boolean z, xf3 xf3Var) {
        byte b;
        k2c k2cVar = this.n3;
        k2cVar.F = z;
        if (z) {
            k2cVar.G.g1(0, 0);
            b = k2cVar.F ? (byte) 0 : (byte) 2;
            k2cVar.E = b;
            gi3 gi3Var = k2cVar.x;
            if (gi3Var != null) {
                gi3Var.X = b != 0;
            }
            if (xf3Var != null) {
                xf3Var.c0();
                xf3Var.invalidate();
            }
        } else if (xf3Var != null) {
            k2cVar.G.g1(1, 0);
            b = k2cVar.F ? (byte) 0 : (byte) 2;
            k2cVar.E = b;
            gi3 gi3Var2 = k2cVar.x;
            if (gi3Var2 != null) {
                gi3Var2.X = b != 0;
            }
        }
        z1c z1cVar = k2cVar.F0;
        if (z1cVar != null) {
            z1cVar.forceLayout();
        }
    }

    @Override // l99
    public final boolean I0(View view) {
        return !(view instanceof kg5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.m3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // sl0, l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k2c k2cVar = this.n3;
        if (k2cVar.d1 != null) {
            canvas.save();
            canvas.translate(k2cVar.d1.getLeft(), k2cVar.d1.getY());
            k2cVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.n3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        k2c k2cVar = this.n3;
        if (k2cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            k2cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = k2c.s1;
            k2c k2cVar = this.n3;
            if (k2cVar.getParentLayout() == null || !((ActionBarLayout) k2cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) k2cVar).actionBar;
                    aVar.getClass();
                    r99 adapter = getAdapter();
                    if (k2cVar.c != adapter.b()) {
                        this.l3 = true;
                        adapter.f();
                        this.l3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.k3) {
            k2c k2cVar = this.n3;
            if (k2cVar.getMessagesController().R1) {
                if (k2cVar.y > 0) {
                    this.l3 = true;
                    a66 a66Var = (a66) getLayoutManager();
                    aVar = ((e) k2cVar).actionBar;
                    a66Var.g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a66 a66Var;
        int K0;
        byte b = 0;
        if (!this.W1) {
            HashSet hashSet = k2c.s1;
            k2c k2cVar = this.n3;
            if (k2cVar.getParentLayout() == null || !((ActionBarLayout) k2cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    o1c o1cVar = k2cVar.P;
                    if (o1cVar.E != 0 && k2cVar.Q.e && o1cVar.i(null, 4) != 0) {
                        k2cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && k2cVar.E == 2 && k2cVar.y > 0 && (K0 = (a66Var = (a66) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = a66Var.m(K0);
                    int M = (int) (gl.M(kha.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - k2cVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        z0(0, measuredHeight, t43.h);
                        k2cVar.E = (byte) 2;
                    } else if (k2cVar.E != 1) {
                        if (this.m3 == 0.0f) {
                            z0(0, m.getTop() - paddingTop, t43.h);
                        }
                        if (!k2cVar.a0) {
                            k2cVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            gi3 gi3Var = k2cVar.x;
                            if (gi3Var != null) {
                                gi3Var.a(true);
                            }
                        }
                        ((xf3) m).i0();
                        k2cVar.E = (byte) 1;
                    }
                    float f = this.m3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new h2c(this, b));
                        ofFloat.setDuration(Math.max(100L, (long) ck9.x(this.m3, gl.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(t43.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new epb(this, (byte) 5));
                        ofFloat.start();
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // sl0, l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l3) {
            return;
        }
        super.requestLayout();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(r99 r99Var) {
        super.setAdapter(r99Var);
        this.k3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.m3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}
