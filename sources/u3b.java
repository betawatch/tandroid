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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u3b extends LinearLayout {
    public final o3b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final zj6 e;
    public boolean f;

    public u3b(Context context, o3b o3bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new zj6(new s3b(this), c93.h, 380L);
        this.f = true;
        this.a = o3bVar;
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
            return !(view instanceof v3b) || ((v3b) view).I0;
        }
        return false;
    }

    public final v3b a(int i, int i2) {
        return b(i, i2, null, null, an.M(48.0f), null);
    }

    public final v3b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        o3b o3bVar = this.a;
        boolean z = this.b;
        v3b v3bVar = new v3b(context, this, z ? o3bVar.x0 : o3bVar.w0, z ? o3bVar.v0 : o3bVar.u0, str != null, o3bVar.a);
        v3bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            v3bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = an.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof qi9;
            ti9 ti9Var = v3bVar.y;
            if (z2) {
                ti9Var.setAnimation((qi9) drawable);
            } else if (drawable != null) {
                ti9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                ti9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -an.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(v3bVar, -1, layoutParams);
        v3bVar.setOnClickListener(new vf((Object) this, (Object) v3bVar, i, (byte) 17));
        if (str2 != null) {
            v3bVar.setContentDescription(str2);
        }
        return v3bVar;
    }

    public final v3b c(int i, int i2, int i3, String str) {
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
                ((t3b) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        zj6 zj6Var = this.e;
        float f = zj6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / an.M(46.0f));
        ArrayList arrayList = zj6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wj6 wj6Var = (wj6) obj;
            t3b t3bVar = (t3b) wj6Var.a;
            View view = t3bVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = wj6Var.b();
            t3bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            t3bVar.c(wj6Var.c(), min);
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
        yj6 yj6Var = this.e.d;
        return (an.M(8.0f) * yj6Var.c.a) + yj6Var.f.a;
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
            return f + an.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        o3b o3bVar = this.a;
        boolean z = this.b;
        int i2 = z ? o3bVar.v0 : o3bVar.u0;
        int i3 = z ? o3bVar.x0 : o3bVar.w0;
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
                t7Var.setBackground(fqd.d0(i3, i, -1));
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
            t3b t3bVar = (t3b) hashMap.get(childAt);
            if (t3bVar != null && g(childAt)) {
                arrayList.add(t3bVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            t3b t3bVar2 = (t3b) hashMap.get(childAt2);
            if (t3bVar2 != null && !t3bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof v3b) {
                    ((v3b) childAt2).X();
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
        this.c.put(view, new t3b(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
