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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class f2e extends oo0 {
    public static final /* synthetic */ int r3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final /* synthetic */ h2e q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2e(h2e h2eVar, Context context) {
        super(context, null);
        this.q3 = h2eVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = an.M(200.0f);
    }

    public final void K1(boolean z, ul3 ul3Var) {
        byte b;
        h2e h2eVar = this.q3;
        h2eVar.I = z;
        if (z) {
            h2eVar.J.g1(0, 0);
            b = h2eVar.I ? (byte) 0 : (byte) 2;
            h2eVar.H = b;
            co3 co3Var = h2eVar.x;
            if (co3Var != null) {
                co3Var.X = b != 0;
            }
            if (ul3Var != null) {
                ul3Var.Z();
                ul3Var.invalidate();
            }
        } else if (ul3Var != null) {
            h2eVar.J.g1(1, 0);
            b = h2eVar.I ? (byte) 0 : (byte) 2;
            h2eVar.H = b;
            co3 co3Var2 = h2eVar.x;
            if (co3Var2 != null) {
                co3Var2.X = b != 0;
            }
        }
        y1e y1eVar = h2eVar.I0;
        if (y1eVar != null) {
            y1eVar.forceLayout();
        }
    }

    @Override // pn9
    public final boolean M0(View view) {
        return !(view instanceof mr5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.p3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // oo0, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h2e h2eVar = this.q3;
        if (h2eVar.g1 != null) {
            canvas.save();
            canvas.translate(h2eVar.g1.getLeft(), h2eVar.g1.getY());
            h2eVar.g1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.q3.g1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        h2e h2eVar = this.q3;
        if (h2eVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            h2eVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.Z1) {
            HashSet hashSet = h2e.v1;
            h2e h2eVar = this.q3;
            if (h2eVar.getParentLayout() == null || !((ActionBarLayout) h2eVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) h2eVar).actionBar;
                    aVar.getClass();
                    un9 adapter = getAdapter();
                    if (h2eVar.c != adapter.b()) {
                        this.o3 = true;
                        adapter.f();
                        this.o3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.n3) {
            h2e h2eVar = this.q3;
            if (h2eVar.getMessagesController().W1) {
                if (h2eVar.y > 0) {
                    this.o3 = true;
                    vh6 vh6Var = (vh6) getLayoutManager();
                    aVar = ((e) h2eVar).actionBar;
                    vh6Var.g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vh6 vh6Var;
        int K0;
        if (!this.Z1) {
            HashSet hashSet = h2e.v1;
            h2e h2eVar = this.q3;
            if (h2eVar.getParentLayout() == null || !((ActionBarLayout) h2eVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    n1e n1eVar = h2eVar.S;
                    if (n1eVar.H != 0 && h2eVar.T.e && n1eVar.i(null, 4) != 0) {
                        h2eVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && h2eVar.H == 2 && h2eVar.y > 0 && (K0 = (vh6Var = (vh6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = vh6Var.m(K0);
                    int M = (int) (an.M(pwa.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - h2eVar.c0;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        C0(0, measuredHeight, c93.h);
                        h2eVar.H = (byte) 2;
                    } else if (h2eVar.H != 1) {
                        if (this.p3 == 0.0f) {
                            C0(0, m.getTop() - paddingTop, c93.h);
                        }
                        if (!h2eVar.d0) {
                            h2eVar.d0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            co3 co3Var = h2eVar.x;
                            if (co3Var != null) {
                                co3Var.a(true);
                            }
                        }
                        ((ul3) m).h0();
                        h2eVar.H = (byte) 1;
                    }
                    float f = this.p3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new zqb(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, (long) uwb.x(this.p3, an.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(c93.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new xbb(this, (byte) 18));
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

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o3) {
            return;
        }
        super.requestLayout();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(un9 un9Var) {
        super.setAdapter(un9Var);
        this.n3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.p3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(left, top, right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}
