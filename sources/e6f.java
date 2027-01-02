// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e6f extends jn0 {
    public static final /* synthetic */ int s3 = 0;
    public boolean n3;
    public boolean o3;
    public float p3;
    public final /* synthetic */ n6f q3;
    public final /* synthetic */ n6f r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6f(n6f n6fVar, Context context) {
        super(context, null);
        this.r3 = n6fVar;
        this.q3 = n6fVar;
        this.n3 = true;
        this.j1 = true;
        this.l3 = pm.M(200.0f);
    }

    public final void K1(boolean z, fg3 fg3Var) {
        byte b;
        n6f n6fVar = this.q3;
        n6fVar.I = z;
        if (z) {
            n6fVar.J.g1(0, 0);
            b = n6fVar.I ? (byte) 0 : (byte) 2;
            n6fVar.H = b;
            mi3 mi3Var = n6fVar.x;
            if (mi3Var != null) {
                mi3Var.X = b != 0;
            }
            if (fg3Var != null) {
                fg3Var.X();
                fg3Var.invalidate();
            }
        } else if (fg3Var != null) {
            n6fVar.J.g1(1, 0);
            b = n6fVar.I ? (byte) 0 : (byte) 2;
            n6fVar.H = b;
            mi3 mi3Var2 = n6fVar.x;
            if (mi3Var2 != null) {
                mi3Var2.X = b != 0;
            }
        }
        c91 c91Var = n6fVar.I0;
        if (c91Var != null) {
            c91Var.forceLayout();
        }
    }

    @Override // a89
    public final boolean M0(View view) {
        return !(view instanceof bh5) || view.isClickable();
    }

    @Override // a89
    public final boolean Z0() {
        ArrayList arrayList = this.r3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((i6f) arrayList.get(0)).c == null || ((i6f) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.p3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // jn0, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        n6f n6fVar = this.q3;
        if (n6fVar.g1 != null) {
            canvas.save();
            canvas.translate(n6fVar.g1.getLeft(), n6fVar.g1.getY());
            n6fVar.g1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        n6f n6fVar = this.q3;
        if (n6fVar.x != null && this.p3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            n6fVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.Z1) {
            n6f n6fVar = this.q3;
            if (n6fVar.getParentLayout() == null || !((ActionBarLayout) n6fVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) n6fVar).actionBar;
                    aVar.getClass();
                    d89 adapter = getAdapter();
                    if (n6fVar.c != adapter.b()) {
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3.H0();
    }

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.n3) {
            n6f n6fVar = this.q3;
            if (n6fVar.getMessagesController().W1) {
                if (n6fVar.y > 0) {
                    this.o3 = true;
                    h66 h66Var = (h66) getLayoutManager();
                    aVar = ((e) n6fVar).actionBar;
                    h66Var.g1(1, (int) aVar.getTranslationY());
                    this.o3 = false;
                }
                this.n3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h66 h66Var;
        int K0;
        if (!this.Z1) {
            n6f n6fVar = this.q3;
            if (n6fVar.getParentLayout() == null || !((ActionBarLayout) n6fVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    z5f z5fVar = n6fVar.S;
                    if (z5fVar.H != 0 && n6fVar.T.e && z5fVar.i(null, 4) != 0) {
                        n6fVar.T.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && n6fVar.H == 2 && n6fVar.y > 0 && (K0 = (h66Var = (h66) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = h66Var.m(K0);
                    int M = (int) (pm.M(yda.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - n6fVar.c0;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        C0(0, measuredHeight, q33.h);
                        n6fVar.H = (byte) 2;
                    } else if (n6fVar.H != 1) {
                        if (this.p3 == 0.0f) {
                            C0(0, m.getTop() - paddingTop, q33.h);
                        }
                        if (!n6fVar.d0) {
                            n6fVar.d0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            mi3 mi3Var = n6fVar.x;
                            if (mi3Var != null) {
                                mi3Var.a(true);
                            }
                        }
                        ((fg3) m).g0();
                        n6fVar.H = (byte) 1;
                    }
                    float f = this.p3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new w5b(this, (byte) 15));
                        ofFloat.setDuration(Math.max(100L, (long) dja.w(this.p3, pm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(q33.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new qna(this, (byte) 19));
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

    @Override // jn0, a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o3) {
            return;
        }
        super.requestLayout();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(d89 d89Var) {
        super.setAdapter(d89Var);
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
