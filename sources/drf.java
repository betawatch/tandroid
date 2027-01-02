// default package

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class drf extends ViewGroup {
    public static final int[] w0 = {R.attr.layout_gravity};
    public static final wv6 x0 = new wv6((byte) 12);
    public static final zf3 y0 = new zf3(5);
    public static final wv6 z0 = new wv6((byte) 13);
    public int H;
    public int I;
    public float J;
    public float K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public final int S;
    public int T;
    public final int U;
    public float V;
    public float W;
    public int a;
    public float a0;
    public final ArrayList b;
    public float b0;
    public final zqf c;
    public int c0;
    public final Rect d;
    public VelocityTracker d0;
    public iy7 e;
    public final int e0;
    public int f;
    public final int f0;
    public final int g0;
    public int h;
    public final int h0;
    public boolean i0;
    public EdgeEffect j0;
    public EdgeEffect k0;
    public boolean l0;
    public boolean m0;
    public Parcelable n;
    public int n0;
    public ArrayList o0;
    public brf p0;
    public d4b q0;
    public Scroller r;
    public byte r0;
    public boolean s;
    public byte s0;
    public ArrayList t0;
    public final wq9 u0;
    public int v0;
    public a43 w;
    public int x;
    public Drawable y;

    public drf(Context context) {
        super(context);
        this.b = new ArrayList();
        this.c = new zqf();
        this.d = new Rect();
        this.h = -1;
        this.n = null;
        this.J = -3.4028235E38f;
        this.K = Float.MAX_VALUE;
        this.P = 1;
        this.c0 = -1;
        this.l0 = true;
        this.u0 = new wq9(this, (byte) 23);
        this.v0 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.r = new Scroller(context2, y0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.U = viewConfiguration.getScaledPagingTouchSlop();
        this.e0 = (int) (400.0f * f);
        this.f0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.j0 = new EdgeEffect(context2);
        this.k0 = new EdgeEffect(context2);
        this.g0 = (int) (25.0f * f);
        this.h0 = (int) (2.0f * f);
        this.S = (int) (f * 16.0f);
        eqf.l(this, new a99(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        wpf.i(this, new u38(this));
    }

    public static boolean d(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && d(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
                    break;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.N != z) {
            this.N = z;
        }
    }

    public final zqf a(int i, int i2) {
        zqf zqfVar = new zqf();
        zqfVar.b = i;
        zqfVar.a = this.e.e(this, i);
        this.e.getClass();
        zqfVar.d = 1.0f;
        ArrayList arrayList = this.b;
        if (i2 < 0 || i2 >= arrayList.size()) {
            arrayList.add(zqfVar);
            return zqfVar;
        }
        arrayList.add(i2, zqfVar);
        return zqfVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        zqf k;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        zqf k;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        arf arfVar = (arf) layoutParams;
        boolean z = arfVar.a | (view.getClass().getAnnotation(yqf.class) != null);
        arfVar.a = z;
        if (!this.M) {
            super.addView(view, i, layoutParams);
        } else if (z) {
            fce.b("Cannot add pager decor view during layout");
        } else {
            arfVar.d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    public final void b(brf brfVar) {
        ArrayList arrayList = this.o0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.o0 = arrayList;
        }
        arrayList.add(brfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i) {
        View findNextFocus;
        boolean z;
        int i2;
        boolean requestFocus;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder(findFocus.getClass().getSimpleName());
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view ".concat(sb.toString()));
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            boolean z2 = true;
            z = false;
            if (findNextFocus == null && findNextFocus != findFocus) {
                Rect rect = this.d;
                if (i == 17) {
                    int i3 = j(findNextFocus, rect).left;
                    int i4 = j(findFocus, rect).left;
                    if (findFocus == null || i3 < i4) {
                        requestFocus = findNextFocus.requestFocus();
                    } else {
                        int i5 = this.f;
                        if (i5 > 0) {
                            x(i5 - 1, true);
                            z = z2;
                        }
                        z2 = false;
                        z = z2;
                    }
                } else if (i == 66) {
                    requestFocus = (findFocus == null || j(findNextFocus, rect).left > j(findFocus, rect).left) ? findNextFocus.requestFocus() : p();
                }
                z = requestFocus;
            } else if (i != 17 || i == 1) {
                i2 = this.f;
                if (i2 > 0) {
                    x(i2 - 1, true);
                    z = z2;
                }
                z2 = false;
                z = z2;
            } else if (i == 66 || i == 2) {
                z = p();
            }
            if (z) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        boolean z22 = true;
        z = false;
        if (findNextFocus == null) {
        }
        if (i != 17) {
        }
        i2 = this.f;
        if (i2 > 0) {
        }
        z22 = false;
        z = z22;
        if (z) {
        }
        return z;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.J)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.K));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof arf) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.s = true;
        if (this.r.isFinished() || !this.r.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.r.getCurrX();
        int currY = this.r.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!q(currX)) {
                this.r.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = eqf.a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        z = keyEvent.hasModifiers(2) ? p() : c(66);
                    } else if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            z = c(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            z = c(1);
                        }
                    }
                    if (!z) {
                        return false;
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        int i = this.f;
                        if (i > 0) {
                            x(i - 1, true);
                            z = true;
                        }
                    } else {
                        z = c(17);
                    }
                    if (!z) {
                    }
                }
            }
            z = false;
            if (!z) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        zqf k;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        iy7 iy7Var;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (iy7Var = this.e) != null && iy7Var.b() > 1)) {
            if (!this.j0.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.J * width);
                this.j0.setSize(height, width);
                z = this.j0.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.k0.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.K + 1.0f)) * width2);
                this.k0.setSize(height2, width2);
                z |= this.k0.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.j0.finish();
            this.k0.finish();
        }
        if (z) {
            WeakHashMap weakHashMap = eqf.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.y;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e(boolean z) {
        boolean z2 = this.v0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.r.isFinished()) {
                this.r.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.r.getCurrX();
                int currY = this.r.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        q(currX);
                    }
                }
            }
        }
        this.O = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            zqf zqfVar = (zqf) arrayList.get(i);
            if (zqfVar.c) {
                zqfVar.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            wq9 wq9Var = this.u0;
            if (!z) {
                wq9Var.run();
            } else {
                WeakHashMap weakHashMap = eqf.a;
                postOnAnimation(wq9Var);
            }
        }
    }

    public final void f() {
        int b = this.e.b();
        this.a = b;
        ArrayList arrayList = this.b;
        boolean z = arrayList.size() < (this.P << 1) + 1 && arrayList.size() < b;
        int i = this.f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < arrayList.size()) {
            zqf zqfVar = (zqf) arrayList.get(i2);
            int c = this.e.c(zqfVar.a);
            if (c != -1) {
                if (c == -2) {
                    arrayList.remove(i2);
                    i2--;
                    if (!z2) {
                        this.e.getClass();
                        z2 = true;
                    }
                    this.e.a(this, zqfVar.a);
                    int i3 = this.f;
                    if (i3 == zqfVar.b) {
                        i = Math.max(0, Math.min(i3, b - 1));
                    }
                } else {
                    int i4 = zqfVar.b;
                    if (i4 != c) {
                        if (i4 == this.f) {
                            i = c;
                        }
                        zqfVar.b = c;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.e.getClass();
        }
        Collections.sort(arrayList, x0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                arf arfVar = (arf) getChildAt(i5).getLayoutParams();
                if (!arfVar.a) {
                    arfVar.c = 0.0f;
                }
            }
            y(i, 0, false, true);
            requestLayout();
        }
    }

    public final int g(int i, int i2, float f, int i3) {
        if (Math.abs(i3) <= this.g0 || Math.abs(i2) <= this.e0) {
            i += (int) (f + (i >= this.f ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() > 0) {
            return Math.max(((zqf) arrayList.get(0)).b, Math.min(i, ((zqf) b50.g(1, arrayList)).b));
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        arf arfVar = new arf(-1, -1);
        arfVar.c = 0.0f;
        return arfVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        arf arfVar = new arf(context, attributeSet);
        arfVar.c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w0);
        arfVar.b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return arfVar;
    }

    public iy7 getAdapter() {
        return this.e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.s0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((arf) ((View) this.t0.get(i2)).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.P;
    }

    public int getPageMargin() {
        return this.x;
    }

    public final void h(int i) {
        brf brfVar = this.p0;
        if (brfVar != null) {
            brfVar.a(i);
        }
        ArrayList arrayList = this.o0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                brf brfVar2 = (brf) this.o0.get(i2);
                if (brfVar2 != null) {
                    brfVar2.a(i);
                }
            }
        }
    }

    public final void i() {
        if (!this.i0) {
            fce.b("No fake drag in progress. Call beginFakeDrag first.");
            return;
        }
        if (this.e != null) {
            VelocityTracker velocityTracker = this.d0;
            velocityTracker.computeCurrentVelocity(1000, this.f0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.c0);
            this.O = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            zqf l = l();
            y(g(l.b, xVelocity, ((scrollX / clientWidth) - l.e) / l.d, (int) (this.V - this.a0)), xVelocity, true, true);
        }
        this.Q = false;
        this.R = false;
        VelocityTracker velocityTracker2 = this.d0;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.d0 = null;
        }
        this.i0 = false;
    }

    public final Rect j(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final zqf k(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            zqf zqfVar = (zqf) arrayList.get(i);
            if (this.e.f(view, zqfVar.a)) {
                return zqfVar;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zqf l() {
        float f;
        float f2;
        zqf zqfVar;
        int i;
        int clientWidth = getClientWidth();
        float f3 = 0.0f;
        if (clientWidth > 0) {
            f = getScrollX() / clientWidth;
            f2 = this.x / clientWidth;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        int i2 = 0;
        boolean z = true;
        zqf zqfVar2 = null;
        int i3 = -1;
        float f4 = 0.0f;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                break;
            }
            zqf zqfVar3 = (zqf) arrayList.get(i2);
            if (z || zqfVar3.b == (i = i3 + 1)) {
                zqfVar = zqfVar3;
            } else {
                float f5 = f3 + f4 + f2;
                zqf zqfVar4 = this.c;
                zqfVar4.e = f5;
                zqfVar4.b = i;
                this.e.getClass();
                zqfVar4.d = 1.0f;
                i2--;
                zqfVar = zqfVar4;
            }
            f3 = zqfVar.e;
            float f6 = zqfVar.d + f3 + f2;
            if (!z && f < f3) {
                break;
            }
            if (f < f6 || i2 == arrayList.size() - 1) {
                break;
            }
            int i4 = zqfVar.b;
            float f7 = zqfVar.d;
            i2++;
            zqf zqfVar5 = zqfVar;
            i3 = i4;
            f4 = f7;
            zqfVar2 = zqfVar5;
            z = false;
        }
        return zqfVar;
    }

    public final zqf m(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return null;
            }
            zqf zqfVar = (zqf) arrayList.get(i2);
            if (zqfVar.b == i) {
                return zqfVar;
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(float f, int i, int i2) {
        int max;
        int i3;
        int left;
        if (this.n0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                arf arfVar = (arf) childAt.getLayoutParams();
                if (arfVar.a) {
                    int i5 = arfVar.b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            i3 = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            i3 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i3;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = max;
                    i3 = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i3;
                }
            }
        }
        brf brfVar = this.p0;
        if (brfVar != null) {
            brfVar.b(f, i, i2);
        }
        ArrayList arrayList = this.o0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                brf brfVar2 = (brf) this.o0.get(i7);
                if (brfVar2 != null) {
                    brfVar2.b(f, i, i2);
                }
            }
        }
        if (this.q0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                if (!((arf) childAt2.getLayoutParams()).a) {
                    float left2 = (childAt2.getLeft() - scrollX2) / getClientWidth();
                    m9b m9bVar = (m9b) this.q0.b;
                    g4b g4bVar = (g4b) childAt2;
                    if (Math.abs(left2) >= 1.0f) {
                        g4bVar.a(false);
                        pm.i3(new kqa((Object) g4bVar, (byte) 23), 16L);
                    } else {
                        if (!g4bVar.d) {
                            g4bVar.a(true);
                            ArrayList arrayList2 = m9bVar.B0;
                            f98 f98Var = g4bVar.a;
                            long j = g4bVar.b;
                            if (arrayList2 != null) {
                                ArrayList arrayList3 = g4bVar.c;
                                f98Var.f1 = j;
                                f98Var.d1 = arrayList3;
                                f98Var.Y(-1);
                            } else {
                                f98Var.J0(-1, j);
                            }
                        }
                        g4bVar.a.setOffset(left2);
                        childAt2.setCameraDistance(childAt2.getWidth() * 15);
                        childAt2.setPivotX(left2 < 0.0f ? childAt2.getWidth() : 0.0f);
                        childAt2.setPivotY(childAt2.getHeight() * 0.5f);
                        childAt2.setRotationY(left2 * 90.0f);
                    }
                }
            }
        }
        this.m0 = true;
    }

    public final void o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.c0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.V = motionEvent.getX(i);
            this.c0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.u0);
        Scroller scroller = this.r;
        if (scroller != null && !scroller.isFinished()) {
            this.r.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ArrayList arrayList;
        int i2;
        super.onDraw(canvas);
        if (this.x <= 0 || this.y == null) {
            return;
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.size() <= 0 || this.e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f2 = this.x / width;
        int i3 = 0;
        zqf zqfVar = (zqf) arrayList2.get(0);
        float f3 = zqfVar.e;
        int size = arrayList2.size();
        int i4 = zqfVar.b;
        int i5 = ((zqf) arrayList2.get(size - 1)).b;
        while (i4 < i5) {
            while (true) {
                i = zqfVar.b;
                if (i4 <= i || i3 >= size) {
                    break;
                }
                i3++;
                zqfVar = (zqf) arrayList2.get(i3);
            }
            if (i4 == i) {
                float f4 = zqfVar.e;
                float f5 = zqfVar.d;
                f = (f4 + f5) * width;
                f3 = f4 + f5 + f2;
            } else {
                this.e.getClass();
                f = (f3 + 1.0f) * width;
                f3 = 1.0f + f2 + f3;
            }
            if (this.x + f > scrollX) {
                arrayList = arrayList2;
                i2 = scrollX;
                this.y.setBounds(Math.round(f), this.H, Math.round(this.x + f), this.I);
                this.y.draw(canvas);
            } else {
                arrayList = arrayList2;
                i2 = scrollX;
            }
            if (f > i2 + r3) {
                return;
            }
            i4++;
            arrayList2 = arrayList;
            scrollX = i2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & jq7.d4;
        if (action == 3 || action == 1) {
            v();
            return false;
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.a0 = x;
            this.V = x;
            float y = motionEvent.getY();
            this.b0 = y;
            this.W = y;
            this.c0 = motionEvent.getPointerId(0);
            this.R = false;
            this.s = true;
            this.r.computeScrollOffset();
            if (this.v0 != 2 || Math.abs(this.r.getFinalX() - this.r.getCurrX()) <= this.h0) {
                e(false);
                this.Q = false;
            } else {
                this.r.abortAnimation();
                this.O = false;
                s();
                this.Q = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else {
            if (this.Q) {
                return true;
            }
            if (this.R) {
                return false;
            }
            if (action == 2) {
                int i = this.c0;
                if (i != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x2 = motionEvent.getX(findPointerIndex);
                    float f = x2 - this.V;
                    float abs = Math.abs(f);
                    float y2 = motionEvent.getY(findPointerIndex);
                    float abs2 = Math.abs(y2 - this.b0);
                    if (f != 0.0f) {
                        float f2 = this.V;
                        if ((f2 >= this.T || f <= 0.0f) && ((f2 <= getWidth() - this.T || f >= 0.0f) && d((int) f, (int) x2, (int) y2, this, false))) {
                            this.V = x2;
                            this.W = y2;
                            this.R = true;
                            return false;
                        }
                    }
                    int i2 = this.U;
                    float f3 = i2;
                    if (abs > f3 && abs * 0.5f > abs2) {
                        this.Q = true;
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        setScrollState(1);
                        float f4 = this.a0;
                        float f5 = i2;
                        this.V = f > 0.0f ? f4 + f5 : f4 - f5;
                        this.W = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > f3) {
                        this.R = true;
                    }
                    if (this.Q && r(x2)) {
                        WeakHashMap weakHashMap = eqf.a;
                        postInvalidateOnAnimation();
                    }
                }
            } else if (action == 6) {
                o(motionEvent);
            }
        }
        VelocityTracker velocityTracker = this.d0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.d0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        return this.Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        zqf k;
        int max;
        int i5;
        int max2;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                arf arfVar = (arf) childAt.getLayoutParams();
                if (arfVar.a) {
                    int i11 = arfVar.b;
                    int i12 = i11 & 7;
                    int i13 = i11 & jq7.w1;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            i5 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            i5 = paddingLeft;
                        } else {
                            max = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 == 16) {
                            if (i13 == 48) {
                                i6 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                i6 = paddingTop;
                            } else {
                                max2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + paddingTop);
                            i9++;
                            paddingTop = i6;
                            paddingLeft = i5;
                        } else {
                            max2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i6 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, childAt.getMeasuredHeight() + paddingTop);
                        i9++;
                        paddingTop = i6;
                        paddingLeft = i5;
                    } else {
                        max = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i5 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i6 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, childAt.getMeasuredHeight() + paddingTop);
                    i9++;
                    paddingTop = i6;
                    paddingLeft = i5;
                }
            }
        }
        int i17 = (i7 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                arf arfVar2 = (arf) childAt2.getLayoutParams();
                if (!arfVar2.a && (k = k(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (k.e * f)) + paddingLeft;
                    if (arfVar2.d) {
                        arfVar2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * arfVar2.c), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, TLObject.FLAG_30));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.H = paddingTop;
        this.I = i8 - paddingBottom;
        this.n0 = i9;
        if (this.l0) {
            z2 = false;
            w(this.f, 0, false, false);
        } else {
            z2 = false;
        }
        this.l0 = z2;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        arf arfVar;
        arf arfVar2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.T = Math.min(measuredWidth / 10, this.S);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = TLObject.FLAG_30;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (arfVar2 = (arf) childAt.getLayoutParams()) != null && arfVar2.a) {
                int i6 = arfVar2.b;
                int i7 = i6 & 7;
                int i8 = i6 & jq7.w1;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = TLObject.FLAG_31;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) arfVar2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) arfVar2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.L = View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30);
        this.M = true;
        s();
        this.M = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((arfVar = (arf) childAt2.getLayoutParams()) == null || !arfVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * arfVar.c), TLObject.FLAG_30), this.L);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        zqf k;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof crf)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        crf crfVar = (crf) parcelable;
        super.onRestoreInstanceState(crfVar.a);
        if (this.e != null) {
            y(crfVar.c, 0, false, true);
        } else {
            this.h = crfVar.c;
            this.n = crfVar.d;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        crf crfVar = new crf(super.onSaveInstanceState());
        crfVar.c = this.f;
        if (this.e != null) {
            crfVar.d = null;
        }
        return crfVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.x;
            u(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        iy7 iy7Var;
        if (!this.i0) {
            boolean z = false;
            if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (iy7Var = this.e) == null || iy7Var.b() == 0) {
                return false;
            }
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.d0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & jq7.d4;
            if (action == 0) {
                this.r.abortAnimation();
                this.O = false;
                s();
                float x = motionEvent.getX();
                this.a0 = x;
                this.V = x;
                float y = motionEvent.getY();
                this.b0 = y;
                this.W = y;
                this.c0 = motionEvent.getPointerId(0);
            } else if (action != 1) {
                if (action == 2) {
                    if (!this.Q) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.c0);
                        if (findPointerIndex == -1) {
                            z = v();
                        } else {
                            float x2 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x2 - this.V);
                            float y2 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y2 - this.W);
                            int i = this.U;
                            if (abs > i && abs > abs2) {
                                this.Q = true;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                float f = this.a0;
                                this.V = x2 - f > 0.0f ? f + i : f - i;
                                this.W = y2;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.Q) {
                        z = r(motionEvent.getX(motionEvent.findPointerIndex(this.c0)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.V = motionEvent.getX(actionIndex);
                        this.c0 = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        o(motionEvent);
                        this.V = motionEvent.getX(motionEvent.findPointerIndex(this.c0));
                    }
                } else if (this.Q) {
                    w(this.f, 0, true, false);
                    z = v();
                }
            } else if (this.Q) {
                VelocityTracker velocityTracker2 = this.d0;
                velocityTracker2.computeCurrentVelocity(1000, this.f0);
                int xVelocity = (int) velocityTracker2.getXVelocity(this.c0);
                this.O = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                zqf l = l();
                float f2 = clientWidth;
                y(g(l.b, xVelocity, ((scrollX / f2) - l.e) / (l.d + (this.x / f2)), (int) (motionEvent.getX(motionEvent.findPointerIndex(this.c0)) - this.a0)), xVelocity, true, true);
                z = v();
            }
            if (z) {
                WeakHashMap weakHashMap = eqf.a;
                postInvalidateOnAnimation();
            }
        }
        return true;
    }

    public final boolean p() {
        iy7 iy7Var = this.e;
        if (iy7Var == null || this.f >= iy7Var.b() - 1) {
            return false;
        }
        x(this.f + 1, true);
        return true;
    }

    public final boolean q(int i) {
        if (this.b.size() == 0) {
            if (!this.l0) {
                this.m0 = false;
                n(0.0f, 0, 0);
                if (!this.m0) {
                    fce.b("onPageScrolled did not call superclass implementation");
                    return false;
                }
            }
            return false;
        }
        zqf l = l();
        int clientWidth = getClientWidth();
        int i2 = this.x;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = l.b;
        float f2 = ((i / f) - l.e) / (l.d + (i2 / f));
        this.m0 = false;
        n(f2, i4, (int) (i3 * f2));
        if (this.m0) {
            return true;
        }
        fce.b("onPageScrolled did not call superclass implementation");
        return false;
    }

    public final boolean r(float f) {
        boolean z;
        boolean z2;
        float f2 = this.V - f;
        this.V = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.J * clientWidth;
        float f4 = this.K * clientWidth;
        ArrayList arrayList = this.b;
        boolean z3 = false;
        zqf zqfVar = (zqf) arrayList.get(0);
        zqf zqfVar2 = (zqf) b50.g(1, arrayList);
        if (zqfVar.b != 0) {
            f3 = zqfVar.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (zqfVar2.b != this.e.b() - 1) {
            f4 = zqfVar2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.j0.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.k0.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.V = (scrollX - i) + this.V;
        scrollTo(i, getScrollY());
        q(i);
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.M) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s() {
        t(this.f);
    }

    public void setAdapter(iy7 iy7Var) {
        ArrayList arrayList = this.b;
        iy7 iy7Var2 = this.e;
        if (iy7Var2 != null) {
            synchronized (iy7Var2) {
                iy7Var2.b = null;
            }
            this.e.getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                zqf zqfVar = (zqf) arrayList.get(i);
                iy7 iy7Var3 = this.e;
                int i2 = zqfVar.b;
                iy7Var3.a(this, zqfVar.a);
            }
            this.e.getClass();
            arrayList.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((arf) getChildAt(i3).getLayoutParams()).a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.f = 0;
            scrollTo(0, 0);
        }
        this.e = iy7Var;
        this.a = 0;
        if (iy7Var != null) {
            a43 a43Var = this.w;
            if (a43Var == null) {
                a43Var = new a43(this, (byte) 3);
                this.w = a43Var;
            }
            this.e.i(a43Var);
            this.O = false;
            boolean z = this.l0;
            this.l0 = true;
            this.a = this.e.b();
            if (this.h >= 0) {
                this.e.getClass();
                y(this.h, 0, false, true);
                this.h = -1;
                this.n = null;
                return;
            }
            if (z) {
                requestLayout();
            } else {
                s();
            }
        }
    }

    public void setCurrentItem(int i) {
        this.O = false;
        y(i, 0, !this.l0, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.P) {
            this.P = i;
            s();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(brf brfVar) {
        this.p0 = brfVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.x;
        this.x = i;
        int width = getWidth();
        u(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.y = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            if (this.q0 != null) {
                boolean z = i != 0;
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    getChildAt(i2).setLayerType(z ? this.r0 : (byte) 0, null);
                }
            }
            brf brfVar = this.p0;
            if (brfVar != null) {
                brfVar.c(i);
            }
            ArrayList arrayList = this.o0;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    brf brfVar2 = (brf) this.o0.get(i3);
                    if (brfVar2 != null) {
                        brfVar2.c(i);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r10 == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i) {
        zqf zqfVar;
        String hexString;
        ArrayList arrayList;
        zqf zqfVar2;
        float f;
        zqf zqfVar3;
        zqf k;
        int i2;
        int i3;
        zqf zqfVar4;
        zqf zqfVar5;
        zqf zqfVar6;
        int i4 = this.f;
        if (i4 != i) {
            zqfVar = m(i4);
            this.f = i;
        } else {
            zqfVar = null;
        }
        if (this.e == null) {
            z();
            return;
        }
        if (this.O) {
            z();
            return;
        }
        if (getWindowToken() != null) {
            this.e.getClass();
            int i5 = this.P;
            int max = Math.max(0, this.f - i5);
            int b = this.e.b();
            int min = Math.min(b - 1, this.f + i5);
            if (b != this.a) {
                try {
                    hexString = getResources().getResourceName(getId());
                } catch (Resources.NotFoundException unused) {
                    hexString = Integer.toHexString(getId());
                }
                StringBuilder sb = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
                sr2.v(sb, this.a, ", found: ", b, " Pager id: ");
                sb.append(hexString);
                sb.append(" Pager class: ");
                sb.append(getClass());
                sb.append(" Problematic adapter: ");
                o7f.h(sb, this.e.getClass());
                return;
            }
            int i6 = 0;
            while (true) {
                arrayList = this.b;
                if (i6 >= arrayList.size()) {
                    break;
                }
                zqfVar2 = (zqf) arrayList.get(i6);
                int i7 = zqfVar2.b;
                int i8 = this.f;
                if (i7 < i8) {
                    i6++;
                }
            }
            zqfVar2 = null;
            if (zqfVar2 == null && b > 0) {
                zqfVar2 = a(this.f, i6);
            }
            if (zqfVar2 != null) {
                int i9 = i6 - 1;
                zqf zqfVar7 = i9 >= 0 ? (zqf) arrayList.get(i9) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - zqfVar2.d);
                float f2 = 0.0f;
                for (int i10 = this.f - 1; i10 >= 0; i10--) {
                    if (f2 >= paddingLeft && i10 < max) {
                        if (zqfVar7 == null) {
                            break;
                        }
                        if (i10 == zqfVar7.b && !zqfVar7.c) {
                            arrayList.remove(i9);
                            this.e.a(this, zqfVar7.a);
                            i9--;
                            i6--;
                            if (i9 >= 0) {
                                zqfVar6 = (zqf) arrayList.get(i9);
                                zqfVar7 = zqfVar6;
                            }
                            zqfVar6 = null;
                            zqfVar7 = zqfVar6;
                        }
                    } else if (zqfVar7 == null || i10 != zqfVar7.b) {
                        f2 += a(i10, i9 + 1).d;
                        i6++;
                        if (i9 >= 0) {
                            zqfVar6 = (zqf) arrayList.get(i9);
                            zqfVar7 = zqfVar6;
                        }
                        zqfVar6 = null;
                        zqfVar7 = zqfVar6;
                    } else {
                        f2 += zqfVar7.d;
                        i9--;
                        if (i9 >= 0) {
                            zqfVar6 = (zqf) arrayList.get(i9);
                            zqfVar7 = zqfVar6;
                        }
                        zqfVar6 = null;
                        zqfVar7 = zqfVar6;
                    }
                }
                f = 0.0f;
                float f3 = zqfVar2.d;
                int i11 = i6 + 1;
                if (f3 < 2.0f) {
                    zqf zqfVar8 = i11 < arrayList.size() ? (zqf) arrayList.get(i11) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i12 = i11;
                    for (int i13 = this.f + 1; i13 < b; i13++) {
                        if (f3 >= paddingRight && i13 > min) {
                            if (zqfVar8 == null) {
                                break;
                            }
                            if (i13 == zqfVar8.b && !zqfVar8.c) {
                                arrayList.remove(i12);
                                this.e.a(this, zqfVar8.a);
                                if (i12 < arrayList.size()) {
                                    zqfVar8 = (zqf) arrayList.get(i12);
                                }
                                zqfVar8 = null;
                            }
                        } else if (zqfVar8 == null || i13 != zqfVar8.b) {
                            zqf a = a(i13, i12);
                            i12++;
                            f3 += a.d;
                            if (i12 < arrayList.size()) {
                                zqfVar8 = (zqf) arrayList.get(i12);
                            }
                            zqfVar8 = null;
                        } else {
                            f3 += zqfVar8.d;
                            i12++;
                            if (i12 < arrayList.size()) {
                                zqfVar8 = (zqf) arrayList.get(i12);
                            }
                            zqfVar8 = null;
                        }
                    }
                }
                int b2 = this.e.b();
                int clientWidth2 = getClientWidth();
                float f4 = clientWidth2 > 0 ? this.x / clientWidth2 : 0.0f;
                if (zqfVar != null) {
                    int i14 = zqfVar.b;
                    int i15 = zqfVar2.b;
                    if (i14 < i15) {
                        float f5 = zqfVar.e + zqfVar.d + f4;
                        int i16 = i14 + 1;
                        int i17 = 0;
                        while (i16 <= zqfVar2.b && i17 < arrayList.size()) {
                            Object obj = arrayList.get(i17);
                            while (true) {
                                zqfVar5 = (zqf) obj;
                                if (i16 <= zqfVar5.b || i17 >= arrayList.size() - 1) {
                                    break;
                                }
                                i17++;
                                obj = arrayList.get(i17);
                            }
                            while (i16 < zqfVar5.b) {
                                this.e.getClass();
                                f5 += 1.0f + f4;
                                i16++;
                            }
                            zqfVar5.e = f5;
                            f5 += zqfVar5.d + f4;
                            i16++;
                        }
                    } else if (i14 > i15) {
                        int size = arrayList.size() - 1;
                        float f6 = zqfVar.e;
                        while (true) {
                            i14--;
                            if (i14 < zqfVar2.b || size < 0) {
                                break;
                            }
                            Object obj2 = arrayList.get(size);
                            while (true) {
                                zqfVar4 = (zqf) obj2;
                                if (i14 >= zqfVar4.b || size <= 0) {
                                    break;
                                }
                                size--;
                                obj2 = arrayList.get(size);
                            }
                            while (i14 > zqfVar4.b) {
                                this.e.getClass();
                                f6 -= 1.0f + f4;
                                i14--;
                            }
                            f6 -= zqfVar4.d + f4;
                            zqfVar4.e = f6;
                        }
                    }
                }
                int size2 = arrayList.size();
                float f7 = zqfVar2.e;
                int i18 = zqfVar2.b;
                int i19 = i18 - 1;
                this.J = i18 == 0 ? f7 : -3.4028235E38f;
                int i20 = b2 - 1;
                this.K = i18 == i20 ? (zqfVar2.d + f7) - 1.0f : Float.MAX_VALUE;
                int i21 = i6 - 1;
                while (i21 >= 0) {
                    zqf zqfVar9 = (zqf) arrayList.get(i21);
                    while (true) {
                        i3 = zqfVar9.b;
                        if (i19 <= i3) {
                            break;
                        }
                        i19--;
                        this.e.getClass();
                        f7 -= 1.0f + f4;
                    }
                    f7 -= zqfVar9.d + f4;
                    zqfVar9.e = f7;
                    if (i3 == 0) {
                        this.J = f7;
                    }
                    i21--;
                    i19--;
                }
                float f8 = zqfVar2.e + zqfVar2.d + f4;
                int i22 = zqfVar2.b;
                while (true) {
                    i22++;
                    if (i11 >= size2) {
                        break;
                    }
                    zqf zqfVar10 = (zqf) arrayList.get(i11);
                    while (true) {
                        i2 = zqfVar10.b;
                        if (i22 >= i2) {
                            break;
                        }
                        i22++;
                        this.e.getClass();
                        f8 += 1.0f + f4;
                    }
                    if (i2 == i20) {
                        this.K = (zqfVar10.d + f8) - 1.0f;
                    }
                    zqfVar10.e = f8;
                    f8 += zqfVar10.d + f4;
                    i11++;
                }
                this.e.h(this.f);
            } else {
                f = 0.0f;
            }
            this.e.getClass();
            int childCount = getChildCount();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt = getChildAt(i23);
                arf arfVar = (arf) childAt.getLayoutParams();
                arfVar.f = i23;
                if (!arfVar.a && arfVar.c == f && (k = k(childAt)) != null) {
                    arfVar.c = k.d;
                    arfVar.e = k.b;
                }
            }
            z();
            if (hasFocus()) {
                View findFocus = findFocus();
                if (findFocus != null) {
                    while (true) {
                        Object parent = findFocus.getParent();
                        if (parent == this) {
                            zqfVar3 = k(findFocus);
                            break;
                        } else if (parent == null || !(parent instanceof View)) {
                            break;
                        } else {
                            findFocus = (View) parent;
                        }
                    }
                }
                zqfVar3 = null;
                if (zqfVar3 == null || zqfVar3.b != this.f) {
                    for (int i24 = 0; i24 < getChildCount(); i24++) {
                        View childAt2 = getChildAt(i24);
                        zqf k2 = k(childAt2);
                        if (k2 != null && k2.b == this.f && childAt2.requestFocus(2)) {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void u(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.b.isEmpty()) {
            if (!this.r.isFinished()) {
                this.r.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        zqf m = m(this.f);
        int min = (int) ((m != null ? Math.min(m.e, this.K) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            e(false);
            scrollTo(min, getScrollY());
        }
    }

    public final boolean v() {
        this.c0 = -1;
        this.Q = false;
        this.R = false;
        VelocityTracker velocityTracker = this.d0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.d0 = null;
        }
        this.j0.onRelease();
        this.k0.onRelease();
        return this.j0.isFinished() || this.k0.isFinished();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.y;
    }

    public final void w(int i, int i2, boolean z, boolean z2) {
        int scrollX;
        int abs;
        zqf m = m(i);
        int max = m != null ? (int) (Math.max(this.J, Math.min(m.e, this.K)) * getClientWidth()) : 0;
        if (!z) {
            if (z2) {
                h(i);
            }
            e(false);
            scrollTo(max, 0);
            q(max);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.r;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                boolean z3 = this.s;
                Scroller scroller2 = this.r;
                scrollX = z3 ? scroller2.getCurrX() : scroller2.getStartX();
                this.r.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = max - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                e(false);
                s();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i6 = clientWidth / 2;
                float f = clientWidth;
                float f2 = i6;
                float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                int abs2 = Math.abs(i2);
                if (abs2 > 0) {
                    abs = Math.round(Math.abs(sin / abs2) * 1000.0f) << 2;
                } else {
                    this.e.getClass();
                    abs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.x)) + 1.0f) * 100.0f);
                }
                int min = Math.min(abs, 600);
                this.s = false;
                this.r.startScroll(i3, scrollY, i4, i5, min);
                WeakHashMap weakHashMap = eqf.a;
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            h(i);
        }
    }

    public void x(int i, boolean z) {
        this.O = false;
        y(i, 0, z, false);
    }

    public final void y(int i, int i2, boolean z, boolean z2) {
        iy7 iy7Var = this.e;
        if (iy7Var == null || iy7Var.b() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.b;
        if (!z2 && this.f == i && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.e.b()) {
            i = this.e.b() - 1;
        }
        int i3 = this.P;
        int i4 = this.f;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((zqf) arrayList.get(i5)).c = true;
            }
        }
        boolean z3 = this.f != i;
        if (!this.l0) {
            t(i);
            w(i, i2, z, z3);
        } else {
            this.f = i;
            if (z3) {
                h(i);
            }
            requestLayout();
        }
    }

    public final void z() {
        if (this.s0 != 0) {
            ArrayList arrayList = this.t0;
            if (arrayList == null) {
                this.t0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.t0.add(getChildAt(i));
            }
            Collections.sort(this.t0, z0);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getDrawable(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }
}
