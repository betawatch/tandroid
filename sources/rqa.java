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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rqa extends LinearLayout {
    public final lqa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final fa6 e;
    public boolean f;

    public rqa(Context context, lqa lqaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new fa6(new pqa(this), q53.h, 380L);
        this.f = true;
        this.a = lqaVar;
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
            return !(view instanceof sqa) || ((sqa) view).F0;
        }
        return false;
    }

    public final sqa a(int i, int i2) {
        return b(i, i2, null, null, gl.M(48.0f), null);
    }

    public final sqa b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        lqa lqaVar = this.a;
        boolean z = this.b;
        sqa sqaVar = new sqa(context, this, z ? lqaVar.u0 : lqaVar.t0, z ? lqaVar.s0 : lqaVar.r0, str != null, lqaVar.a);
        sqaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            sqaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = gl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof t69;
            w69 w69Var = sqaVar.y;
            if (z2) {
                w69Var.setAnimation((t69) drawable);
            } else if (drawable != null) {
                w69Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                w69Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -gl.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(sqaVar, -1, layoutParams);
        sqaVar.setOnClickListener(new zd((Object) this, (Object) sqaVar, i, (byte) 17));
        if (str2 != null) {
            sqaVar.setContentDescription(str2);
        }
        return sqaVar;
    }

    public final void c(int i, int i2, int i3, String str) {
        b(i, i2, null, null, i3, str);
    }

    public final void d() {
        int i;
        Iterator it = this.c.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            } else {
                ((qqa) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        fa6 fa6Var = this.e;
        float f = fa6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / gl.M(46.0f));
        ArrayList arrayList = fa6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ca6 ca6Var = (ca6) obj;
            qqa qqaVar = (qqa) ca6Var.a;
            View view = qqaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = ca6Var.b();
            qqaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            qqaVar.c(ca6Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof r7) {
                ((r7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        ea6 ea6Var = this.e.d;
        return (gl.M(8.0f) * ea6Var.c.a) + ea6Var.f.a;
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
            return f + gl.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        lqa lqaVar = this.a;
        boolean z = this.b;
        int i2 = z ? lqaVar.s0 : lqaVar.r0;
        int i3 = z ? lqaVar.u0 : lqaVar.t0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                TextView textView = r7Var.F;
                r7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                r7Var.setBackground(etb.f0(i3, i, -1));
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
            qqa qqaVar = (qqa) hashMap.get(childAt);
            if (qqaVar != null && g(childAt)) {
                arrayList.add(qqaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            qqa qqaVar2 = (qqa) hashMap.get(childAt2);
            if (qqaVar2 != null && !qqaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof sqa) {
                    ((sqa) childAt2).X();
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
        this.c.put(view, new qqa(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
