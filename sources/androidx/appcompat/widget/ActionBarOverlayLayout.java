package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements cz7, dz7 {
    public static final int[] V = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final Rect H;
    public final Rect I;
    public final Rect J;
    public w9f K;
    public w9f L;
    public w9f M;
    public w9f N;
    public e8 O;
    public OverScroller P;
    public ViewPropertyAnimator Q;
    public final g0 R;
    public final d8 S;
    public final d8 T;
    public final ai9 U;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public af3 e;
    public Drawable f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.H = new Rect();
        this.I = new Rect();
        this.J = new Rect();
        w9f w9fVar = w9f.b;
        this.K = w9fVar;
        this.L = w9fVar;
        this.M = w9fVar;
        this.N = w9fVar;
        this.R = new g0(this, (byte) 2);
        this.S = new d8(this, (byte) 0);
        this.T = new d8(this, (byte) 1);
        c(context);
        this.U = new ai9((byte) 3);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        f8 f8Var = (f8) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) f8Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) f8Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) f8Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) f8Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) f8Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) f8Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) f8Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) f8Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    public final void b() {
        removeCallbacks(this.S);
        removeCallbacks(this.T);
        ViewPropertyAnimator viewPropertyAnimator = this.Q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(V);
        this.a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.h = context.getApplicationInfo().targetSdkVersion < 19;
        this.P = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f8;
    }

    public final void d(int i) {
        e();
        if (i == 2) {
            ((m1e) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((m1e) this.e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f == null || this.h) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            i = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
        } else {
            i = 0;
        }
        this.f.setBounds(0, i, getWidth(), this.f.getIntrinsicHeight() + i);
        this.f.draw(canvas);
    }

    public final void e() {
        af3 wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof af3) {
                wrapper = (af3) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    dld.b("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.e = wrapper;
        }
    }

    public final void f(hf7 hf7Var, ag7 ag7Var) {
        e();
        m1e m1eVar = (m1e) this.e;
        Toolbar toolbar = m1eVar.a;
        e9 e9Var = m1eVar.m;
        if (e9Var == null) {
            e9Var = new e9(toolbar.getContext());
            m1eVar.m = e9Var;
        }
        e9Var.e = ag7Var;
        if (hf7Var == null && toolbar.a == null) {
            return;
        }
        toolbar.f();
        hf7 hf7Var2 = toolbar.a.J;
        if (hf7Var2 == hf7Var) {
            return;
        }
        if (hf7Var2 != null) {
            hf7Var2.r(toolbar.h0);
            hf7Var2.r(toolbar.i0);
        }
        if (toolbar.i0 == null) {
            toolbar.i0 = new h1e(toolbar);
        }
        e9Var.K = true;
        Context context = toolbar.s;
        if (hf7Var != null) {
            hf7Var.b(e9Var, context);
            hf7Var.b(toolbar.i0, toolbar.s);
        } else {
            e9Var.k(context, null);
            toolbar.i0.k(toolbar.s, null);
            e9Var.j();
            toolbar.i0.j();
        }
        toolbar.a.setPopupTheme(toolbar.w);
        toolbar.a.setPresenter(e9Var);
        toolbar.h0 = e9Var;
        toolbar.t();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f8(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f8(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.U.b();
    }

    public CharSequence getTitle() {
        e();
        return ((m1e) this.e).a.getTitle();
    }

    @Override // cz7
    public final void k(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // dz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        m(view, i, i2, i3, i4, i5);
    }

    @Override // cz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // cz7
    public final boolean n(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        w9f h = w9f.h(this, windowInsets);
        boolean a = a(this.d, new Rect(h.b(), h.d(), h.c(), h.a()), false);
        WeakHashMap weakHashMap = sne.a;
        Rect rect = this.H;
        kne.b(this, h, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        t9f t9fVar = h.a;
        w9f m = t9fVar.m(i, i2, i3, i4);
        this.K = m;
        boolean z = true;
        if (!this.L.equals(m)) {
            this.L = this.K;
            a = true;
        }
        Rect rect2 = this.I;
        if (rect2.equals(rect)) {
            z = a;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return t9fVar.a().a.c().a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = sne.a;
        ine.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f8 f8Var = (f8) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) f8Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) f8Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        e();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        f8 f8Var = (f8) this.d.getLayoutParams();
        int max = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) f8Var).leftMargin + ((ViewGroup.MarginLayoutParams) f8Var).rightMargin);
        int max2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) f8Var).topMargin + ((ViewGroup.MarginLayoutParams) f8Var).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap weakHashMap = sne.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.r && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.H;
        Rect rect2 = this.J;
        rect2.set(rect);
        w9f w9fVar = this.K;
        this.M = w9fVar;
        if (this.n || z) {
            t26 b = t26.b(w9fVar.b(), this.M.d() + measuredHeight, this.M.c(), this.M.a());
            w9f w9fVar2 = this.M;
            int i3 = Build.VERSION.SDK_INT;
            m9f l9fVar = i3 >= 34 ? new l9f(w9fVar2) : i3 >= 30 ? new k9f(w9fVar2) : i3 >= 29 ? new j9f(w9fVar2) : new i9f(w9fVar2);
            l9fVar.h(b);
            this.M = l9fVar.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.M = w9fVar.a.m(0, measuredHeight, 0, 0);
        }
        a(this.c, rect2, true);
        if (!this.N.equals(this.M)) {
            w9f w9fVar3 = this.M;
            this.N = w9fVar3;
            sne.b(this.c, w9fVar3);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        f8 f8Var2 = (f8) this.c.getLayoutParams();
        int max3 = Math.max(max, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) f8Var2).leftMargin + ((ViewGroup.MarginLayoutParams) f8Var2).rightMargin);
        int max4 = Math.max(max2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) f8Var2).topMargin + ((ViewGroup.MarginLayoutParams) f8Var2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.s || !z) {
            return false;
        }
        this.P.fling(0, 0, 0, (int) f2, 0, 0, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
        if (this.P.getFinalY() > this.d.getHeight()) {
            b();
            this.T.run();
        } else {
            b();
            this.S.run();
        }
        this.w = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.x + i2;
        this.x = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a9f a9fVar;
        lpe lpeVar;
        this.U.b = i;
        this.x = getActionBarHideOffset();
        b();
        e8 e8Var = this.O;
        if (e8Var == null || (lpeVar = (a9fVar = (a9f) e8Var).s) == null) {
            return;
        }
        lpeVar.a();
        a9fVar.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.s || this.w) {
            return;
        }
        if (this.x <= this.d.getHeight()) {
            b();
            postDelayed(this.S, 600L);
        } else {
            b();
            postDelayed(this.T, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        e();
        int i2 = this.y ^ i;
        this.y = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        e8 e8Var = this.O;
        if (e8Var != null) {
            a9f a9fVar = (a9f) e8Var;
            a9fVar.o = !z2;
            if (z || !z2) {
                if (a9fVar.p) {
                    a9fVar.p = false;
                    a9fVar.d(true);
                }
            } else if (!a9fVar.p) {
                a9fVar.p = true;
                a9fVar.d(true);
            }
        }
        if ((i2 & 256) == 0 || this.O == null) {
            return;
        }
        WeakHashMap weakHashMap = sne.a;
        ine.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        e8 e8Var = this.O;
        if (e8Var != null) {
            ((a9f) e8Var).n = i;
        }
    }

    @Override // cz7
    public final void q(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(e8 e8Var) {
        this.O = e8Var;
        if (getWindowToken() != null) {
            ((a9f) this.O).n = this.b;
            int i = this.y;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = sne.a;
                ine.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.r = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.s) {
            this.s = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        e();
        m1e m1eVar = (m1e) this.e;
        m1eVar.d = i != 0 ? uyf.a(m1eVar.a.getContext(), i) : null;
        m1eVar.c();
    }

    public void setLogo(int i) {
        e();
        m1e m1eVar = (m1e) this.e;
        m1eVar.e = i != 0 ? uyf.a(m1eVar.a.getContext(), i) : null;
        m1eVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.n = z;
        this.h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setWindowCallback(Window.Callback callback) {
        e();
        ((m1e) this.e).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        e();
        m1e m1eVar = (m1e) this.e;
        if (m1eVar.g) {
            return;
        }
        Toolbar toolbar = m1eVar.a;
        m1eVar.h = charSequence;
        if ((m1eVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (m1eVar.g) {
                sne.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new f8(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        e();
        m1e m1eVar = (m1e) this.e;
        m1eVar.d = drawable;
        m1eVar.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // cz7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
    }
}
