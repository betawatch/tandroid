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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b4b extends LinearLayout {
    public final v3b a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final fk6 e;
    public boolean f;

    public b4b(Context context, v3b v3bVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new fk6(new z3b(this), k93.h, 380L);
        this.f = true;
        this.a = v3bVar;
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
            return !(view instanceof c4b) || ((c4b) view).I0;
        }
        return false;
    }

    public final c4b a(int i, int i2) {
        return b(i, i2, null, null, cn.M(48.0f), null);
    }

    public final c4b b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        v3b v3bVar = this.a;
        boolean z = this.b;
        c4b c4bVar = new c4b(context, this, z ? v3bVar.x0 : v3bVar.w0, z ? v3bVar.v0 : v3bVar.u0, str != null, v3bVar.a);
        c4bVar.setTag(Integer.valueOf(i));
        if (str != null) {
            c4bVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = cn.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof vi9;
            yi9 yi9Var = c4bVar.y;
            if (z2) {
                yi9Var.setAnimation((vi9) drawable);
            } else if (drawable != null) {
                yi9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                yi9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -cn.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(c4bVar, -1, layoutParams);
        c4bVar.setOnClickListener(new wf((Object) this, (Object) c4bVar, i, (byte) 17));
        if (str2 != null) {
            c4bVar.setContentDescription(str2);
        }
        return c4bVar;
    }

    public final c4b c(int i, int i2, int i3, String str) {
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
                ((a4b) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        fk6 fk6Var = this.e;
        float f = fk6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / cn.M(46.0f));
        ArrayList arrayList = fk6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ck6 ck6Var = (ck6) obj;
            a4b a4bVar = (a4b) ck6Var.a;
            View view = a4bVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = ck6Var.b();
            a4bVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            a4bVar.c(ck6Var.c(), min);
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
        ek6 ek6Var = this.e.d;
        return (cn.M(8.0f) * ek6Var.c.a) + ek6Var.f.a;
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
            return f + cn.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        v3b v3bVar = this.a;
        boolean z = this.b;
        int i2 = z ? v3bVar.v0 : v3bVar.u0;
        int i3 = z ? v3bVar.x0 : v3bVar.w0;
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
                t7Var.setBackground(d7c.d0(i3, i, -1));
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
            a4b a4bVar = (a4b) hashMap.get(childAt);
            if (a4bVar != null && g(childAt)) {
                arrayList.add(a4bVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            a4b a4bVar2 = (a4b) hashMap.get(childAt2);
            if (a4bVar2 != null && !a4bVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof c4b) {
                    ((c4b) childAt2).X();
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
        this.c.put(view, new a4b(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
