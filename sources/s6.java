// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class s6 extends LinearLayout {
    public boolean a;
    public final a b;
    public boolean c;
    public boolean d;
    public ArrayList e;
    public Runnable f;

    public s6(Context context, a aVar) {
        super(context);
        this.a = true;
        setOrientation(0);
        this.b = aVar;
    }

    public final t7 a(int i, int i2) {
        boolean z = this.c;
        a aVar = this.b;
        return b(i, i2, null, z ? aVar.u0 : aVar.t0, null, cm.M(48.0f), null, null);
    }

    public final t7 b(int i, int i2, String str, int i3, Drawable drawable, int i4, String str2, f6c f6cVar) {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.e = arrayList;
        }
        arrayList.add(Integer.valueOf(i));
        return e(-1, i, i2, str, i3, drawable, i4, str2, f6cVar);
    }

    public final t7 c(int i, Drawable drawable) {
        boolean z = this.c;
        a aVar = this.b;
        return b(i, 0, null, z ? aVar.u0 : aVar.t0, drawable, cm.M(48.0f), null, null);
    }

    public final t7 d(int i, String str) {
        boolean z = this.c;
        a aVar = this.b;
        return b(i, 0, str, z ? aVar.u0 : aVar.t0, null, 0, str, null);
    }

    public final t7 e(int i, int i2, int i3, String str, int i4, Drawable drawable, int i5, String str2, f6c f6cVar) {
        Context context = getContext();
        boolean z = this.c;
        a aVar = this.b;
        t7 t7Var = new t7(context, this, i4, z ? aVar.w0 : aVar.v0, str != null, f6cVar);
        t7Var.setTag(Integer.valueOf(i2));
        if (str != null) {
            t7Var.I.setText(str);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i5 != 0 ? i5 : -2, -1);
            int M = cm.M(14.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
            addView(t7Var, i, layoutParams);
        } else {
            ei9 ei9Var = t7Var.y;
            if (drawable != null) {
                if (drawable instanceof bi9) {
                    ei9Var.setAnimation((bi9) drawable);
                } else {
                    ei9Var.setImageDrawable(drawable);
                }
            } else if (i3 != 0) {
                ei9Var.setImageResource(i3);
            }
            addView(t7Var, i, new LinearLayout.LayoutParams(i5, -1));
        }
        t7Var.setOnClickListener(new j1(this, (byte) 3));
        if (str2 != null) {
            t7Var.setContentDescription(str2);
        }
        return t7Var;
    }

    public final t7 f(int i, int i2, int i3) {
        boolean z = this.c;
        a aVar = this.b;
        return b(i, i2, null, z ? aVar.u0 : aVar.t0, null, i3, null, null);
    }

    public final t7 g(int i, int i2, int i3, String str) {
        boolean z = this.c;
        a aVar = this.b;
        return b(i, i2, null, z ? aVar.u0 : aVar.t0, null, i3, str, null);
    }

    public int getClosingSearchFieldWidth() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v() && t7Var.w() && !t7Var.x()) {
                    View searchContainer = t7Var.getSearchContainer();
                    while (true) {
                        if (searchContainer == null) {
                            break;
                        }
                        if (searchContainer.getParent() != this) {
                            searchContainer = searchContainer.getParent() instanceof View ? (View) searchContainer.getParent() : null;
                        } else if (searchContainer.getVisibility() != 8) {
                            int measuredWidth = searchContainer.getMeasuredWidth() + i;
                            if (searchContainer.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) searchContainer.getLayoutParams();
                                i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + measuredWidth;
                            } else {
                                i = measuredWidth;
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    public int getItemsWidth() {
        int childCount = getChildCount();
        float f = Float.POSITIVE_INFINITY;
        float f2 = Float.NEGATIVE_INFINITY;
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof t7) && childAt.getVisibility() == 0) {
                float x = childAt.getX();
                f = Math.min(f, x);
                f2 = Math.max(f2, childAt.getWidth() + x);
                z = true;
            }
        }
        if (z) {
            return (int) (f2 - f);
        }
        return 0;
    }

    public int getVisibleItemsMeasuredWidth() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof t7) && childAt.getVisibility() != 8) {
                i = childAt.getMeasuredWidth() + i;
            }
        }
        return i;
    }

    public int getVisibleItemsMeasuredWidthWithAlpha() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof t7) && childAt.getVisibility() == 0) {
                f = (childAt.getAlpha() * childAt.getMeasuredWidth()) + f;
            }
        }
        return (int) f;
    }

    public final void h(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v() && t7Var.w()) {
                    p7 p7Var = t7Var.L;
                    if (p7Var == null || p7Var.b()) {
                        this.b.E(false);
                        t7Var.T(z);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final t7 i(int i) {
        View findViewWithTag = findViewWithTag(Integer.valueOf(i));
        if (findViewWithTag instanceof t7) {
            return (t7) findViewWithTag;
        }
        return null;
    }

    public final int j() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof t7) {
                i = childAt.getMeasuredWidth() + i;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r6 k(int i, int i2, int i3, Drawable drawable, int i4, f6c f6cVar) {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.e = arrayList;
        }
        arrayList.add(Integer.valueOf(i));
        r6 r6Var = new r6();
        r6Var.i = 1.0f;
        r6Var.l = (byte) 8;
        r6Var.a = this;
        r6Var.b = i;
        r6Var.c = i2;
        r6Var.e = i3;
        r6Var.f = drawable;
        r6Var.g = i4;
        r6Var.h = f6cVar;
        return r6Var;
    }

    public final r6 l(f6c f6cVar) {
        boolean z = this.c;
        a aVar = this.b;
        return k(32, R.drawable.call, z ? aVar.u0 : aVar.t0, null, cm.M(48.0f), f6cVar);
    }

    public final r6 m(Drawable drawable, f6c f6cVar) {
        boolean z = this.c;
        a aVar = this.b;
        return k(14, 0, z ? aVar.u0 : aVar.t0, drawable, cm.M(48.0f), f6cVar);
    }

    public final void n(int i) {
        d6 d6Var = this.b.y0;
        if (d6Var != null) {
            d6Var.b(i);
        }
    }

    public final boolean o() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getSearchContainer() != null && t7Var.getSearchContainer().getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Runnable runnable = this.f;
        if (runnable != null) {
            runnable.run();
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.d) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof t7) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.leftMargin = -cm.M(5.0f);
                        marginLayoutParams.rightMargin = -cm.M(5.0f);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final void p(int i, int i2) {
        t7 i3 = i(i);
        if (i3 != null) {
            i3.setVisibility(i2);
        }
    }

    public final void q(float f) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).setTransitionOffset(f);
            }
        }
    }

    public final void r() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                boolean z = this.c;
                a aVar = this.b;
                childAt.setBackgroundDrawable(j6c.c0(z ? aVar.u0 : aVar.t0, 1, -1));
            }
        }
    }

    public final void s() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                boolean z = this.c;
                a aVar = this.b;
                t7Var.setIconColor(z ? aVar.w0 : aVar.v0);
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setEnabled(z);
        }
    }

    public void setFilter(hp4 hp4Var) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.k0.add(hp4Var);
                    if (t7Var.J.getTag() != null) {
                        t7Var.l0 = r4.size() - 1;
                    }
                    t7Var.E();
                    return;
                }
            }
        }
    }

    public void setGlassMode(boolean z) {
        this.d = z;
    }

    public void setOnLayoutListener(Runnable runnable) {
        this.f = runnable;
    }

    public void setPopupItemsSelectorColor(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof t7) {
                ((t7) childAt).setPopupItemsSelectorColor(i);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.getSearchField().setCursorColor(i);
                    return;
                }
            }
        }
    }

    public void setSearchFieldText(String str) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.P(str, false);
                    t7Var.getSearchField().setSelection(str.length());
                }
            }
        }
    }
}
