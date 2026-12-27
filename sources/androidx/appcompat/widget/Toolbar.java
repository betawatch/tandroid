package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final int H;
    public final int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public z6a N;
    public int O;
    public int P;
    public final int Q;
    public CharSequence R;
    public CharSequence S;
    public ColorStateList T;
    public ColorStateList U;
    public boolean V;
    public boolean W;
    public ActionMenuView a;
    public final ArrayList a0;
    public rs b;
    public final ArrayList b0;
    public rs c;
    public final int[] c0;
    public ir d;
    public final s63 d0;
    public kr e;
    public ArrayList e0;
    public final Drawable f;
    public final d79 f0;
    public a0e g0;
    public final CharSequence h;
    public e9 h0;
    public vzd i0;
    public boolean j0;
    public OnBackInvokedCallback k0;
    public OnBackInvokedDispatcher l0;
    public boolean m0;
    public ir n;
    public final e2b n0;
    public View r;
    public Context s;
    public int w;
    public int x;
    public int y;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.Q = 8388627;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new int[2];
        this.d0 = new s63(new tzd(this, (byte) 1));
        this.e0 = new ArrayList();
        this.f0 = new d79(this, (byte) 24);
        this.n0 = new e2b((Object) this, (byte) 11);
        Context context2 = getContext();
        int[] iArr = li9.x;
        sg8 T = sg8.T(context2, attributeSet, iArr, R.attr.toolbarStyle);
        dme.k(this, context, iArr, attributeSet, (TypedArray) T.c, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) T.c;
        this.x = typedArray.getResourceId(28, 0);
        this.y = typedArray.getResourceId(19, 0);
        this.Q = typedArray.getInteger(0, 8388627);
        this.H = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.M = dimensionPixelOffset;
        this.L = dimensionPixelOffset;
        this.K = dimensionPixelOffset;
        this.J = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.J = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.K = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.L = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.M = dimensionPixelOffset5;
        }
        this.I = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, TLObject.FLAG_31);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, TLObject.FLAG_31);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        z6a z6aVar = this.N;
        z6aVar.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            z6aVar.e = dimensionPixelSize;
            z6aVar.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            z6aVar.f = dimensionPixelSize2;
            z6aVar.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            z6aVar.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.O = typedArray.getDimensionPixelOffset(10, TLObject.FLAG_31);
        this.P = typedArray.getDimensionPixelOffset(6, TLObject.FLAG_31);
        this.f = T.J(4);
        this.h = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.s = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable J = T.J(16);
        if (J != null) {
            setNavigationIcon(J);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable J2 = T.J(11);
        if (J2 != null) {
            setLogo(J2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(T.H(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(T.H(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        T.X();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new oyb(getContext());
    }

    public static wzd h() {
        wzd wzdVar = new wzd(-2, -2);
        wzdVar.b = (byte) 0;
        wzdVar.a = 8388627;
        return wzdVar;
    }

    public static wzd i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof wzd;
        if (z) {
            wzd wzdVar = (wzd) layoutParams;
            wzd wzdVar2 = new wzd(wzdVar);
            wzdVar2.b = (byte) 0;
            wzdVar2.b = wzdVar.b;
            return wzdVar2;
        }
        if (z) {
            wzd wzdVar3 = new wzd((wzd) layoutParams);
            wzdVar3.b = (byte) 0;
            return wzdVar3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            wzd wzdVar4 = new wzd(layoutParams);
            wzdVar4.b = (byte) 0;
            return wzdVar4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        wzd wzdVar5 = new wzd(marginLayoutParams);
        wzdVar5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) wzdVar5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) wzdVar5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) wzdVar5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) wzdVar5).bottomMargin = marginLayoutParams.bottomMargin;
        return wzdVar5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        WeakHashMap weakHashMap = dme.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                wzd wzdVar = (wzd) childAt.getLayoutParams();
                if (wzdVar.b == 0 && s(childAt)) {
                    int i3 = wzdVar.a;
                    WeakHashMap weakHashMap2 = dme.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            wzd wzdVar2 = (wzd) childAt2.getLayoutParams();
            if (wzdVar2.b == 0 && s(childAt2)) {
                int i5 = wzdVar2.a;
                WeakHashMap weakHashMap3 = dme.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        wzd h = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (wzd) layoutParams;
        h.b = (byte) 1;
        if (!z || this.r == null) {
            addView(view, h);
        } else {
            view.setLayoutParams(h);
            this.b0.add(view);
        }
    }

    public final void c() {
        if (this.n == null) {
            ir irVar = new ir(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.n = irVar;
            irVar.setImageDrawable(this.f);
            this.n.setContentDescription(this.h);
            wzd h = h();
            h.a = (this.H & q28.w1) | 8388611;
            h.b = (byte) 2;
            this.n.setLayoutParams(h);
            this.n.setOnClickListener(new h6(this, (byte) 16));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof wzd);
    }

    public final void d() {
        if (this.N == null) {
            z6a z6aVar = new z6a();
            z6aVar.a = 0;
            z6aVar.b = 0;
            z6aVar.c = TLObject.FLAG_31;
            z6aVar.d = TLObject.FLAG_31;
            z6aVar.e = 0;
            z6aVar.f = 0;
            z6aVar.g = false;
            z6aVar.h = false;
            this.N = z6aVar;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView.J == null) {
            te7 te7Var = (te7) actionMenuView.getMenu();
            if (this.i0 == null) {
                this.i0 = new vzd(this);
            }
            this.a.setExpandedActionViewsExclusive(true);
            te7Var.b(this.i0, this.s);
            t();
        }
    }

    public final void f() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.w);
            this.a.setOnMenuItemClickListener(this.f0);
            ActionMenuView actionMenuView2 = this.a;
            h8a h8aVar = new h8a((Object) this, (byte) 13);
            actionMenuView2.getClass();
            actionMenuView2.O = h8aVar;
            wzd h = h();
            h.a = (this.H & q28.w1) | 8388613;
            this.a.setLayoutParams(h);
            b(this.a, false);
        }
    }

    public final void g() {
        if (this.d == null) {
            this.d = new ir(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            wzd h = h();
            h.a = (this.H & q28.w1) | 8388611;
            this.d.setLayoutParams(h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        wzd wzdVar = new wzd(context, attributeSet);
        wzdVar.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, li9.b);
        wzdVar.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        wzdVar.b = (byte) 0;
        return wzdVar;
    }

    public CharSequence getCollapseContentDescription() {
        ir irVar = this.n;
        if (irVar != null) {
            return irVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ir irVar = this.n;
        if (irVar != null) {
            return irVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        z6a z6aVar = this.N;
        if (z6aVar != null) {
            return z6aVar.g ? z6aVar.a : z6aVar.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.P;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        z6a z6aVar = this.N;
        if (z6aVar != null) {
            return z6aVar.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        z6a z6aVar = this.N;
        if (z6aVar != null) {
            return z6aVar.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        z6a z6aVar = this.N;
        if (z6aVar != null) {
            return z6aVar.g ? z6aVar.b : z6aVar.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.O;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        te7 te7Var;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (te7Var = actionMenuView.J) == null || !te7Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.P, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = dme.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = dme.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.O, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        kr krVar = this.e;
        if (krVar != null) {
            return krVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        kr krVar = this.e;
        if (krVar != null) {
            return krVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.a.getMenu();
    }

    public View getNavButtonView() {
        return this.d;
    }

    public CharSequence getNavigationContentDescription() {
        ir irVar = this.d;
        if (irVar != null) {
            return irVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ir irVar = this.d;
        if (irVar != null) {
            return irVar.getDrawable();
        }
        return null;
    }

    public e9 getOuterActionMenuPresenter() {
        return this.h0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.s;
    }

    public int getPopupTheme() {
        return this.w;
    }

    public CharSequence getSubtitle() {
        return this.S;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.R;
    }

    public int getTitleMarginBottom() {
        return this.M;
    }

    public int getTitleMarginEnd() {
        return this.K;
    }

    public int getTitleMarginStart() {
        return this.J;
    }

    public int getTitleMarginTop() {
        return this.L;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public ze3 getWrapper() {
        Drawable drawable;
        a0e a0eVar = this.g0;
        if (a0eVar == null) {
            a0eVar = new a0e();
            a0eVar.n = 0;
            a0eVar.a = this;
            a0eVar.h = getTitle();
            a0eVar.i = getSubtitle();
            a0eVar.g = a0eVar.h != null;
            a0eVar.f = getNavigationIcon();
            sg8 T = sg8.T(getContext(), null, li9.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) T.c;
            a0eVar.o = T.J(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                a0eVar.g = true;
                a0eVar.h = text;
                if ((a0eVar.b & 8) != 0) {
                    setTitle(text);
                    if (a0eVar.g) {
                        dme.m(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                a0eVar.i = text2;
                if ((a0eVar.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable J = T.J(20);
            if (J != null) {
                a0eVar.e = J;
                a0eVar.c();
            }
            Drawable J2 = T.J(17);
            if (J2 != null) {
                a0eVar.d = J2;
                a0eVar.c();
            }
            if (a0eVar.f == null && (drawable = a0eVar.o) != null) {
                a0eVar.f = drawable;
                if ((a0eVar.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            a0eVar.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = a0eVar.c;
                if (view != null && (a0eVar.b & 16) != 0) {
                    removeView(view);
                }
                a0eVar.c = inflate;
                if (inflate != null && (a0eVar.b & 16) != 0) {
                    addView(inflate);
                }
                a0eVar.a(a0eVar.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.N.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.x = resourceId2;
                rs rsVar = this.b;
                if (rsVar != null) {
                    rsVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.y = resourceId3;
                rs rsVar2 = this.c;
                if (rsVar2 != null) {
                    rsVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            T.X();
            if (R.string.abc_action_bar_up_description != a0eVar.n) {
                a0eVar.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = a0eVar.n;
                    a0eVar.j = i != 0 ? getContext().getString(i) : null;
                    a0eVar.b();
                }
            }
            a0eVar.j = getNavigationContentDescription();
            setNavigationOnClickListener(new mi3(a0eVar));
            this.g0 = a0eVar;
        }
        return a0eVar;
    }

    public final int j(int i, View view) {
        wzd wzdVar = (wzd) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = wzdVar.a & q28.w1;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.Q & q28.w1;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) wzdVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) wzdVar).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) wzdVar).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public final void m() {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.d0.c).iterator();
        while (it.hasNext()) {
            ((ty4) it.next()).a.k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.e0 = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.b0.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        wzd wzdVar = (wzd) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) wzdVar).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int j = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j, max + measuredWidth, view.getMeasuredHeight() + j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) wzdVar).rightMargin + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.W = false;
        }
        if (!this.W) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.W = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.W = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0298 A[LOOP:1: B:101:0x0296->B:102:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b8 A[LOOP:2: B:105:0x02b6->B:106:0x02b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x030a A[LOOP:3: B:114:0x0308->B:115:0x030a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0280 A[LOOP:0: B:97:0x027e->B:98:0x0280, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean s;
        boolean s2;
        boolean z2;
        int i7;
        rs rsVar;
        int size;
        int i8;
        int i9;
        int size2;
        int i10;
        int size3;
        int i11;
        int i12;
        int i13;
        int size4;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        WeakHashMap weakHashMap = dme.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i19 = width - paddingRight;
        int[] iArr = this.c0;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.d)) {
            ir irVar = this.d;
            if (z3) {
                i6 = p(irVar, i19, min, iArr);
                i5 = paddingLeft;
                if (s(this.n)) {
                    ir irVar2 = this.n;
                    if (z3) {
                        i6 = p(irVar2, i6, min, iArr);
                    } else {
                        i5 = o(irVar2, i5, min, iArr);
                    }
                }
                if (s(this.a)) {
                    ActionMenuView actionMenuView = this.a;
                    if (z3) {
                        i5 = o(actionMenuView, i5, min, iArr);
                    } else {
                        i6 = p(actionMenuView, i6, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i5);
                iArr[1] = Math.max(0, currentContentInsetRight - (i19 - i6));
                int max = Math.max(i5, currentContentInsetLeft);
                int min2 = Math.min(i6, i19 - currentContentInsetRight);
                if (s(this.r)) {
                    View view = this.r;
                    if (z3) {
                        min2 = p(view, min2, min, iArr);
                    } else {
                        max = o(view, max, min, iArr);
                    }
                }
                if (s(this.e)) {
                    kr krVar = this.e;
                    if (z3) {
                        min2 = p(krVar, min2, min, iArr);
                    } else {
                        max = o(krVar, max, min, iArr);
                    }
                }
                s = s(this.b);
                s2 = s(this.c);
                if (s) {
                    z2 = z3;
                    i7 = 0;
                } else {
                    wzd wzdVar = (wzd) this.b.getLayoutParams();
                    z2 = z3;
                    i7 = this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) wzdVar).topMargin + ((ViewGroup.MarginLayoutParams) wzdVar).bottomMargin;
                }
                if (s2) {
                    wzd wzdVar2 = (wzd) this.c.getLayoutParams();
                    i7 = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) wzdVar2).topMargin + ((ViewGroup.MarginLayoutParams) wzdVar2).bottomMargin + i7;
                }
                if (s) {
                    if (s2) {
                        rsVar = this.c;
                    }
                    ArrayList arrayList = this.a0;
                    a(3, arrayList);
                    size = arrayList.size();
                    i8 = max;
                    for (i9 = 0; i9 < size; i9++) {
                        i8 = o((View) arrayList.get(i9), i8, min, iArr);
                    }
                    a(5, arrayList);
                    size2 = arrayList.size();
                    for (i10 = 0; i10 < size2; i10++) {
                        min2 = p((View) arrayList.get(i10), min2, min, iArr);
                    }
                    a(1, arrayList);
                    int i20 = iArr[0];
                    int i21 = iArr[1];
                    size3 = arrayList.size();
                    int i22 = i20;
                    i11 = 0;
                    int i23 = 0;
                    while (i11 < size3) {
                        View view2 = (View) arrayList.get(i11);
                        wzd wzdVar3 = (wzd) view2.getLayoutParams();
                        int i24 = i21;
                        int i25 = ((ViewGroup.MarginLayoutParams) wzdVar3).leftMargin - i22;
                        int i26 = ((ViewGroup.MarginLayoutParams) wzdVar3).rightMargin - i24;
                        int max2 = Math.max(0, i25);
                        int max3 = Math.max(0, i26);
                        int max4 = Math.max(0, -i25);
                        int max5 = Math.max(0, -i26);
                        i23 += view2.getMeasuredWidth() + max2 + max3;
                        i11++;
                        i22 = max4;
                        i21 = max5;
                    }
                    i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i23 / 2);
                    int i27 = i23 + i13;
                    if (i13 >= i8) {
                        i8 = i27 > min2 ? i13 - (i27 - min2) : i13;
                    }
                    size4 = arrayList.size();
                    for (i12 = 0; i12 < size4; i12++) {
                        i8 = o((View) arrayList.get(i12), i8, min, iArr);
                    }
                    arrayList.clear();
                }
                rsVar = this.b;
                rs rsVar2 = !s2 ? this.c : this.b;
                wzd wzdVar4 = (wzd) rsVar.getLayoutParams();
                wzd wzdVar5 = (wzd) rsVar2.getLayoutParams();
                int i28 = i7;
                boolean z4 = (!s && this.b.getMeasuredWidth() > 0) || (s2 && this.c.getMeasuredWidth() > 0);
                i14 = this.Q & q28.w1;
                int i29 = max;
                if (i14 != 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) wzdVar4).topMargin + this.L;
                } else if (i14 != 80) {
                    int i30 = (((height - paddingTop2) - paddingBottom) - i28) / 2;
                    int i31 = ((ViewGroup.MarginLayoutParams) wzdVar4).topMargin + this.L;
                    if (i30 < i31) {
                        i30 = i31;
                    } else {
                        int i32 = (((height - paddingBottom) - i28) - i30) - paddingTop2;
                        int i33 = ((ViewGroup.MarginLayoutParams) wzdVar4).bottomMargin;
                        int i34 = this.M;
                        if (i32 < i33 + i34) {
                            i30 = Math.max(0, i30 - ((((ViewGroup.MarginLayoutParams) wzdVar5).bottomMargin + i34) - i32));
                        }
                    }
                    paddingTop = paddingTop2 + i30;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) wzdVar5).bottomMargin) - this.M) - i28;
                }
                if (z2) {
                    int i35 = (z4 ? this.J : 0) - iArr[0];
                    max = Math.max(0, i35) + i29;
                    iArr[0] = Math.max(0, -i35);
                    if (s) {
                        wzd wzdVar6 = (wzd) this.b.getLayoutParams();
                        int measuredWidth = this.b.getMeasuredWidth() + max;
                        int measuredHeight = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(max, paddingTop, measuredWidth, measuredHeight);
                        i15 = measuredWidth + this.K;
                        paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) wzdVar6).bottomMargin;
                    } else {
                        i15 = max;
                    }
                    if (s2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((wzd) this.c.getLayoutParams())).topMargin;
                        int measuredWidth2 = this.c.getMeasuredWidth() + max;
                        this.c.layout(max, i36, measuredWidth2, this.c.getMeasuredHeight() + i36);
                        i16 = measuredWidth2 + this.K;
                    } else {
                        i16 = max;
                    }
                    if (z4) {
                        max = Math.max(i15, i16);
                    }
                } else {
                    int i37 = (z4 ? this.J : 0) - iArr[1];
                    min2 -= Math.max(0, i37);
                    iArr[1] = Math.max(0, -i37);
                    if (s) {
                        wzd wzdVar7 = (wzd) this.b.getLayoutParams();
                        int measuredWidth3 = min2 - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                        i17 = measuredWidth3 - this.K;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) wzdVar7).bottomMargin;
                    } else {
                        i17 = min2;
                    }
                    if (s2) {
                        int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((wzd) this.c.getLayoutParams())).topMargin;
                        this.c.layout(min2 - this.c.getMeasuredWidth(), i38, min2, this.c.getMeasuredHeight() + i38);
                        i18 = min2 - this.K;
                    } else {
                        i18 = min2;
                    }
                    if (z4) {
                        min2 = Math.min(i17, i18);
                    }
                    max = i29;
                }
                ArrayList arrayList2 = this.a0;
                a(3, arrayList2);
                size = arrayList2.size();
                i8 = max;
                while (i9 < size) {
                }
                a(5, arrayList2);
                size2 = arrayList2.size();
                while (i10 < size2) {
                }
                a(1, arrayList2);
                int i202 = iArr[0];
                int i212 = iArr[1];
                size3 = arrayList2.size();
                int i222 = i202;
                i11 = 0;
                int i232 = 0;
                while (i11 < size3) {
                }
                i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i232 / 2);
                int i272 = i232 + i13;
                if (i13 >= i8) {
                }
                size4 = arrayList2.size();
                while (i12 < size4) {
                }
                arrayList2.clear();
            }
            i5 = o(irVar, paddingLeft, min, iArr);
        } else {
            i5 = paddingLeft;
        }
        i6 = i19;
        if (s(this.n)) {
        }
        if (s(this.a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i19 - i6));
        int max6 = Math.max(i5, currentContentInsetLeft2);
        int min22 = Math.min(i6, i19 - currentContentInsetRight2);
        if (s(this.r)) {
        }
        if (s(this.e)) {
        }
        s = s(this.b);
        s2 = s(this.c);
        if (s) {
        }
        if (s2) {
        }
        if (s) {
        }
        if (!s2) {
        }
        wzd wzdVar42 = (wzd) rsVar.getLayoutParams();
        wzd wzdVar52 = (wzd) rsVar2.getLayoutParams();
        int i282 = i7;
        if (s) {
        }
        i14 = this.Q & q28.w1;
        int i292 = max6;
        if (i14 != 48) {
        }
        if (z2) {
        }
        ArrayList arrayList22 = this.a0;
        a(3, arrayList22);
        size = arrayList22.size();
        i8 = max6;
        while (i9 < size) {
        }
        a(5, arrayList22);
        size2 = arrayList22.size();
        while (i10 < size2) {
        }
        a(1, arrayList22);
        int i2022 = iArr[0];
        int i2122 = iArr[1];
        size3 = arrayList22.size();
        int i2222 = i2022;
        i11 = 0;
        int i2322 = 0;
        while (i11 < size3) {
        }
        i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i2322 / 2);
        int i2722 = i2322 + i13;
        if (i13 >= i8) {
        }
        size4 = arrayList22.size();
        while (i12 < size4) {
        }
        arrayList22.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean a = aoe.a(this);
        int i10 = !a ? 1 : 0;
        int i11 = 0;
        if (s(this.d)) {
            r(this.d, i, 0, i2, this.I);
            i3 = k(this.d) + this.d.getMeasuredWidth();
            i4 = Math.max(0, l(this.d) + this.d.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (s(this.n)) {
            r(this.n, i, 0, i2, this.I);
            i3 = k(this.n) + this.n.getMeasuredWidth();
            i4 = Math.max(i4, l(this.n) + this.n.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.n.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        int[] iArr = this.c0;
        iArr[a ? 1 : 0] = max2;
        if (s(this.a)) {
            r(this.a, i, max, i2, this.I);
            i6 = k(this.a) + this.a.getMeasuredWidth();
            i4 = Math.max(i4, l(this.a) + this.a.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i6);
        iArr[i10] = Math.max(0, currentContentInsetEnd - i6);
        if (s(this.r)) {
            max3 += q(this.r, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.r) + this.r.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.r.getMeasuredState());
        }
        if (s(this.e)) {
            max3 += q(this.e, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.e) + this.e.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((wzd) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                max3 += q(childAt, i, max3, i2, 0, iArr);
                int max4 = Math.max(i4, l(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
                i4 = max4;
            } else {
                max3 = max3;
            }
        }
        int i13 = max3;
        int i14 = this.L + this.M;
        int i15 = this.J + this.K;
        if (s(this.b)) {
            q(this.b, i, i13 + i15, i2, i14, iArr);
            int k = k(this.b) + this.b.getMeasuredWidth();
            i7 = l(this.b) + this.b.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.b.getMeasuredState());
            i9 = k;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (s(this.c)) {
            i9 = Math.max(i9, q(this.c, i, i13 + i15, i2, i14 + i7, iArr));
            i7 += l(this.c) + this.c.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.c.getMeasuredState());
        }
        int max5 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i13 + i9;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.j0) {
            int childCount2 = getChildCount();
            for (int i16 = 0; i16 < childCount2; i16++) {
                View childAt2 = getChildAt(i16);
                if (!s(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i11);
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof yzd)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        yzd yzdVar = (yzd) parcelable;
        super.onRestoreInstanceState(yzdVar.a);
        ActionMenuView actionMenuView = this.a;
        te7 te7Var = actionMenuView != null ? actionMenuView.J : null;
        int i = yzdVar.c;
        if (i != 0 && this.i0 != null && te7Var != null && (findItem = te7Var.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (yzdVar.d) {
            e2b e2bVar = this.n0;
            removeCallbacks(e2bVar);
            post(e2bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        z6a z6aVar = this.N;
        boolean z = i == 1;
        if (z == z6aVar.g) {
            return;
        }
        z6aVar.g = z;
        if (!z6aVar.h) {
            z6aVar.a = z6aVar.e;
            z6aVar.b = z6aVar.f;
            return;
        }
        if (z) {
            int i2 = z6aVar.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = z6aVar.e;
            }
            z6aVar.a = i2;
            int i3 = z6aVar.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = z6aVar.f;
            }
            z6aVar.b = i3;
            return;
        }
        int i4 = z6aVar.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = z6aVar.e;
        }
        z6aVar.a = i4;
        int i5 = z6aVar.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = z6aVar.f;
        }
        z6aVar.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        e9 e9Var;
        xe7 xe7Var;
        yzd yzdVar = new yzd(super.onSaveInstanceState());
        vzd vzdVar = this.i0;
        if (vzdVar != null && (xe7Var = vzdVar.b) != null) {
            yzdVar.c = xe7Var.a;
        }
        ActionMenuView actionMenuView = this.a;
        yzdVar.d = (actionMenuView == null || (e9Var = actionMenuView.N) == null || !e9Var.f()) ? false : true;
        return yzdVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.V = false;
        }
        if (!this.V) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.V = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.V = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        wzd wzdVar = (wzd) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) wzdVar).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int j = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j, max, view.getMeasuredHeight() + j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) wzdVar).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ir irVar = this.n;
        if (irVar != null) {
            irVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.n.setImageDrawable(drawable);
        } else {
            ir irVar = this.n;
            if (irVar != null) {
                irVar.setImageDrawable(this.f);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.j0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = TLObject.FLAG_31;
        }
        if (i != this.P) {
            this.P = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = TLObject.FLAG_31;
        }
        if (i != this.O) {
            this.O = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        kr krVar = this.e;
        if (drawable != null) {
            if (krVar == null) {
                krVar = new kr(getContext(), null, 0);
                this.e = krVar;
            }
            if (!n(krVar)) {
                b(this.e, true);
            }
        } else if (krVar != null && n(krVar)) {
            removeView(this.e);
            this.b0.remove(this.e);
        }
        kr krVar2 = this.e;
        if (krVar2 != null) {
            krVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.e == null) {
            this.e = new kr(getContext(), null, 0);
        }
        kr krVar = this.e;
        if (krVar != null) {
            krVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ir irVar = this.d;
        if (irVar != null) {
            irVar.setContentDescription(charSequence);
            f8h.a(this.d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.d)) {
                b(this.d, true);
            }
        } else {
            ir irVar = this.d;
            if (irVar != null && n(irVar)) {
                removeView(this.d);
                this.b0.remove(this.d);
            }
        }
        ir irVar2 = this.d;
        if (irVar2 != null) {
            irVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.w != i) {
            this.w = i;
            if (i == 0) {
                this.s = getContext();
            } else {
                this.s = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        rs rsVar = this.c;
        if (!isEmpty) {
            if (rsVar == null) {
                Context context = getContext();
                rs rsVar2 = new rs(context, null);
                this.c = rsVar2;
                rsVar2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.y;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.U;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!n(this.c)) {
                b(this.c, true);
            }
        } else if (rsVar != null && n(rsVar)) {
            removeView(this.c);
            this.b0.remove(this.c);
        }
        rs rsVar3 = this.c;
        if (rsVar3 != null) {
            rsVar3.setText(charSequence);
        }
        this.S = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.U = colorStateList;
        rs rsVar = this.c;
        if (rsVar != null) {
            rsVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        rs rsVar = this.b;
        if (!isEmpty) {
            if (rsVar == null) {
                Context context = getContext();
                rs rsVar2 = new rs(context, null);
                this.b = rsVar2;
                rsVar2.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.x;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.T;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!n(this.b)) {
                b(this.b, true);
            }
        } else if (rsVar != null && n(rsVar)) {
            removeView(this.b);
            this.b0.remove(this.b);
        }
        rs rsVar3 = this.b;
        if (rsVar3 != null) {
            rsVar3.setText(charSequence);
        }
        this.R = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.M = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.K = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.J = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.L = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.T = colorStateList;
        rs rsVar = this.b;
        if (rsVar != null) {
            rsVar.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        boolean z;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        OnBackInvokedDispatcher a = uzd.a(this);
        vzd vzdVar = this.i0;
        byte b = 0;
        if (vzdVar != null && vzdVar.b != null && a != null) {
            WeakHashMap weakHashMap = dme.a;
            if (isAttachedToWindow() && this.m0) {
                z = true;
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.l0;
                if (z) {
                    if (onBackInvokedDispatcher != null) {
                        uzd.d(onBackInvokedDispatcher, this.k0);
                        this.l0 = null;
                        return;
                    }
                    return;
                }
                if (onBackInvokedDispatcher == null) {
                    OnBackInvokedCallback onBackInvokedCallback = this.k0;
                    if (onBackInvokedCallback == null) {
                        onBackInvokedCallback = uzd.b(new tzd(this, b));
                        this.k0 = onBackInvokedCallback;
                    }
                    uzd.c(a, onBackInvokedCallback);
                    this.l0 = a;
                    return;
                }
                return;
            }
        }
        z = false;
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.l0;
        if (z) {
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(gxf.a(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setOnMenuItemClickListener(xzd xzdVar) {
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(gxf.a(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(gxf.a(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
