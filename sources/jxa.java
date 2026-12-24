// default package

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jxa extends LinearLayout {
    public final dxa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final ge6 e;
    public boolean f;

    public jxa(Context context, dxa dxaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new ge6(new hxa(this), a73.h, 380L);
        this.f = true;
        this.a = dxaVar;
        this.b = z;
        setOrientation(0);
        setGravity(21);
    }

    public static int e(View view) {
        int measuredWidth;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (view.getMeasuredWidth() > 0 || (measuredWidth = layoutParams.width) <= 0) {
            measuredWidth = view.getMeasuredWidth();
        }
        return measuredWidth + layoutParams.leftMargin + layoutParams.rightMargin;
    }

    public static boolean g(View view) {
        if (view.getVisibility() != 8) {
            return !(view instanceof kxa) || ((kxa) view).F0;
        }
        return false;
    }

    public final kxa a(int i, int i2) {
        return b(i, i2, null, null, bm.M(48.0f), null);
    }

    public final kxa b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        dxa dxaVar = this.a;
        boolean z = this.b;
        kxa kxaVar = new kxa(context, this, z ? dxaVar.u0 : dxaVar.t0, z ? dxaVar.s0 : dxaVar.r0, str != null, dxaVar.a);
        kxaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            kxaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = bm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof cd9;
            fd9 fd9Var = kxaVar.y;
            if (z2) {
                fd9Var.setAnimation((cd9) drawable);
            } else if (drawable != null) {
                fd9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                fd9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -bm.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(kxaVar, -1, layoutParams);
        kxaVar.setOnClickListener(new ue((Object) this, (Object) kxaVar, i, (byte) 17));
        if (str2 != null) {
            kxaVar.setContentDescription(str2);
        }
        return kxaVar;
    }

    public final kxa c(int i, int i2, int i3, String str) {
        return b(i, i2, null, null, i3, str);
    }

    public final void d() {
        int i;
        Iterator it = this.c.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            } else {
                ((ixa) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        ge6 ge6Var = this.e;
        float f = ge6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / bm.M(46.0f));
        ArrayList arrayList = ge6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            de6 de6Var = (de6) obj;
            ixa ixaVar = (ixa) de6Var.a;
            View view = ixaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = de6Var.b();
            ixaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            ixaVar.c(de6Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        fe6 fe6Var = this.e.d;
        return (bm.M(8.0f) * fe6Var.c.a) + fe6Var.f.a;
    }

    public float getTargetPillWidth() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            if (g(getChildAt(i))) {
                f += e(r4);
            }
        }
        if (f > 0.0f) {
            return f + bm.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        dxa dxaVar = this.a;
        boolean z = this.b;
        int i2 = z ? dxaVar.s0 : dxaVar.r0;
        int i3 = z ? dxaVar.u0 : dxaVar.t0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                TextView textView = t7Var.F;
                t7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                t7Var.setBackground(p0c.d0(i3, i, -1));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        HashMap hashMap;
        super.onLayout(z, i, i2, i3, i4);
        ArrayList arrayList = this.d;
        arrayList.clear();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            hashMap = this.c;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            ixa ixaVar = (ixa) hashMap.get(childAt);
            if (ixaVar != null && g(childAt)) {
                arrayList.add(ixaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            ixa ixaVar2 = (ixa) hashMap.get(childAt2);
            if (ixaVar2 != null && !ixaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof kxa) {
                    ((kxa) childAt2).X();
                } else {
                    childAt2.setVisibility(8);
                }
            }
        }
        this.a.invalidate();
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.c.put(view, new ixa(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
