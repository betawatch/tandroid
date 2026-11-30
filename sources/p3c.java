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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class p3c extends sl0 {
    public static final /* synthetic */ int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final /* synthetic */ r3c n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3c(r3c r3cVar, Context context) {
        super(context, null);
        this.n3 = r3cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = hl.M(200.0f);
    }

    public final void E1(boolean z, ag3 ag3Var) {
        byte b;
        r3c r3cVar = this.n3;
        r3cVar.F = z;
        if (z) {
            r3cVar.G.g1(0, 0);
            b = r3cVar.F ? (byte) 0 : (byte) 2;
            r3cVar.E = b;
            ji3 ji3Var = r3cVar.x;
            if (ji3Var != null) {
                ji3Var.X = b != 0;
            }
            if (ag3Var != null) {
                ag3Var.d0();
                ag3Var.invalidate();
            }
        } else if (ag3Var != null) {
            r3cVar.G.g1(1, 0);
            b = r3cVar.F ? (byte) 0 : (byte) 2;
            r3cVar.E = b;
            ji3 ji3Var2 = r3cVar.x;
            if (ji3Var2 != null) {
                ji3Var2.X = b != 0;
            }
        }
        g3c g3cVar = r3cVar.F0;
        if (g3cVar != null) {
            g3cVar.forceLayout();
        }
    }

    @Override // ra9
    public final boolean I0(View view) {
        return !(view instanceof oh5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.m3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // sl0, ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r3c r3cVar = this.n3;
        if (r3cVar.d1 != null) {
            canvas.save();
            canvas.translate(r3cVar.d1.getLeft(), r3cVar.d1.getY());
            r3cVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        r3c r3cVar = this.n3;
        if (r3cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            r3cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = r3c.s1;
            r3c r3cVar = this.n3;
            if (r3cVar.getParentLayout() == null || !((ActionBarLayout) r3cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) r3cVar).actionBar;
                    aVar.getClass();
                    xa9 adapter = getAdapter();
                    if (r3cVar.c != adapter.b()) {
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

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.k3) {
            r3c r3cVar = this.n3;
            if (r3cVar.getMessagesController().R1) {
                if (r3cVar.y > 0) {
                    this.l3 = true;
                    e76 e76Var = (e76) getLayoutManager();
                    aVar = ((e) r3cVar).actionBar;
                    e76Var.g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e76 e76Var;
        int K0;
        byte b = 0;
        if (!this.W1) {
            HashSet hashSet = r3c.s1;
            r3c r3cVar = this.n3;
            if (r3cVar.getParentLayout() == null || !((ActionBarLayout) r3cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    v2c v2cVar = r3cVar.P;
                    if (v2cVar.E != 0 && r3cVar.Q.e && v2cVar.i(null, 4) != 0) {
                        r3cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && r3cVar.E == 2 && r3cVar.y > 0 && (K0 = (e76Var = (e76) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = e76Var.m(K0);
                    int M = (int) (hl.M(qia.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - r3cVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        z0(0, measuredHeight, v43.h);
                        r3cVar.E = (byte) 2;
                    } else if (r3cVar.E != 1) {
                        if (this.m3 == 0.0f) {
                            z0(0, m.getTop() - paddingTop, v43.h);
                        }
                        if (!r3cVar.a0) {
                            r3cVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            ji3 ji3Var = r3cVar.x;
                            if (ji3Var != null) {
                                ji3Var.a(true);
                            }
                        }
                        ((ag3) m).j0();
                        r3cVar.E = (byte) 1;
                    }
                    float f = this.m3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new o3c(this, b));
                        ofFloat.setDuration(Math.max(100L, (long) jl9.x(this.m3, hl.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(v43.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new mqb(this, (byte) 5));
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

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(xa9 xa9Var) {
        super.setAdapter(xa9Var);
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
