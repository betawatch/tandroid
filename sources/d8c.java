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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class d8c extends an0 {
    public static final /* synthetic */ int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final /* synthetic */ f8c o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8c(f8c f8cVar, Context context) {
        super(context, null);
        this.o3 = f8cVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, yh3 yh3Var) {
        byte b;
        f8c f8cVar = this.o3;
        f8cVar.F = z;
        if (z) {
            f8cVar.G.g1(0, 0);
            b = f8cVar.F ? (byte) 0 : (byte) 2;
            f8cVar.E = b;
            fk3 fk3Var = f8cVar.x;
            if (fk3Var != null) {
                fk3Var.X = b != 0;
            }
            if (yh3Var != null) {
                yh3Var.b0();
                yh3Var.invalidate();
            }
        } else if (yh3Var != null) {
            f8cVar.G.g1(1, 0);
            b = f8cVar.F ? (byte) 0 : (byte) 2;
            f8cVar.E = b;
            fk3 fk3Var2 = f8cVar.x;
            if (fk3Var2 != null) {
                fk3Var2.X = b != 0;
            }
        }
        w7c w7cVar = f8cVar.F0;
        if (w7cVar != null) {
            w7cVar.forceLayout();
        }
    }

    @Override // hf9
    public final boolean K0(View view) {
        return !(view instanceof zk5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.n3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // an0, hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        f8c f8cVar = this.o3;
        if (f8cVar.d1 != null) {
            canvas.save();
            canvas.translate(f8cVar.d1.getLeft(), f8cVar.d1.getY());
            f8cVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.o3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        f8c f8cVar = this.o3;
        if (f8cVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            f8cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = f8c.s1;
            f8c f8cVar = this.o3;
            if (f8cVar.getParentLayout() == null || !((ActionBarLayout) f8cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) f8cVar).actionBar;
                    aVar.getClass();
                    mf9 adapter = getAdapter();
                    if (f8cVar.c != adapter.b()) {
                        this.m3 = true;
                        adapter.f();
                        this.m3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.l3) {
            f8c f8cVar = this.o3;
            if (f8cVar.getMessagesController().T1) {
                if (f8cVar.y > 0) {
                    this.m3 = true;
                    ra6 ra6Var = (ra6) getLayoutManager();
                    aVar = ((e) f8cVar).actionBar;
                    ra6Var.g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ra6 ra6Var;
        int K0;
        if (!this.W1) {
            HashSet hashSet = f8c.s1;
            f8c f8cVar = this.o3;
            if (f8cVar.getParentLayout() == null || !((ActionBarLayout) f8cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    l7c l7cVar = f8cVar.P;
                    if (l7cVar.E != 0 && f8cVar.Q.e && l7cVar.i(null, 4) != 0) {
                        f8cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && f8cVar.E == 2 && f8cVar.y > 0 && (K0 = (ra6Var = (ra6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = ra6Var.m(K0);
                    int M = (int) (bm.M(bna.k1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - f8cVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        A0(0, measuredHeight, t63.h);
                        f8cVar.E = (byte) 2;
                    } else if (f8cVar.E != 1) {
                        if (this.n3 == 0.0f) {
                            A0(0, m.getTop() - paddingTop, t63.h);
                        }
                        if (!f8cVar.a0) {
                            f8cVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            fk3 fk3Var = f8cVar.x;
                            if (fk3Var != null) {
                                fk3Var.a(true);
                            }
                        }
                        ((yh3) m).h0();
                        f8cVar.E = (byte) 1;
                    }
                    float f = this.n3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new whb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, (long) op9.x(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(t63.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new tcb(this, (byte) 13));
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

    @Override // an0, hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(mf9 mf9Var) {
        super.setAdapter(mf9Var);
        this.l3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.n3 = f;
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
