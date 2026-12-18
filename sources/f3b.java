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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f3b extends LinearLayout {
    public final z2b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final yi6 e;
    public boolean f;

    public f3b(Context context, z2b z2bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new yi6(new d3b(this), i83.h, 380L);
        this.f = true;
        this.a = z2bVar;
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
            return !(view instanceof g3b) || ((g3b) view).I0;
        }
        return false;
    }

    public final g3b a(int i, int i2) {
        return b(i, i2, null, null, cm.M(48.0f), null);
    }

    public final g3b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        z2b z2bVar = this.a;
        boolean z = this.b;
        g3b g3bVar = new g3b(context, this, z ? z2bVar.x0 : z2bVar.w0, z ? z2bVar.v0 : z2bVar.u0, str != null, z2bVar.a);
        g3bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            g3bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = cm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof bi9;
            ei9 ei9Var = g3bVar.y;
            if (z2) {
                ei9Var.setAnimation((bi9) drawable);
            } else if (drawable != null) {
                ei9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                ei9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -cm.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(g3bVar, -1, layoutParams);
        g3bVar.setOnClickListener(new ve((Object) this, (Object) g3bVar, i, (byte) 17));
        if (str2 != null) {
            g3bVar.setContentDescription(str2);
        }
        return g3bVar;
    }

    public final g3b c(int i, int i2, int i3, String str) {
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
                ((e3b) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        yi6 yi6Var = this.e;
        float f = yi6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / cm.M(46.0f));
        ArrayList arrayList = yi6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vi6 vi6Var = (vi6) obj;
            e3b e3bVar = (e3b) vi6Var.a;
            View view = e3bVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = vi6Var.b();
            e3bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            e3bVar.c(vi6Var.c(), min);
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
        xi6 xi6Var = this.e.d;
        return (cm.M(8.0f) * xi6Var.c.a) + xi6Var.f.a;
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
            return f + cm.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        z2b z2bVar = this.a;
        boolean z = this.b;
        int i2 = z ? z2bVar.v0 : z2bVar.u0;
        int i3 = z ? z2bVar.x0 : z2bVar.w0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                TextView textView = t7Var.I;
                t7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                t7Var.setBackground(j6c.c0(i3, i, -1));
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
            e3b e3bVar = (e3b) hashMap.get(childAt);
            if (e3bVar != null && g(childAt)) {
                arrayList.add(e3bVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            e3b e3bVar2 = (e3b) hashMap.get(childAt2);
            if (e3bVar2 != null && !e3bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof g3b) {
                    ((g3b) childAt2).X();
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
        this.c.put(view, new e3b(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
