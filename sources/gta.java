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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gta extends LinearLayout {
    public final ata a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final pb6 e;
    public boolean f;

    public gta(Context context, ata ataVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new pb6(new eta(this), n63.h, 380L);
        this.f = true;
        this.a = ataVar;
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
            return !(view instanceof hta) || ((hta) view).F0;
        }
        return false;
    }

    public final hta a(int i, int i2) {
        return b(i, i2, null, null, ul.M(48.0f), null);
    }

    public final hta b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        ata ataVar = this.a;
        boolean z = this.b;
        hta htaVar = new hta(context, this, z ? ataVar.u0 : ataVar.t0, z ? ataVar.s0 : ataVar.r0, str != null, ataVar.a);
        htaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            htaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = ul.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof d99;
            g99 g99Var = htaVar.y;
            if (z2) {
                g99Var.setAnimation((d99) drawable);
            } else if (drawable != null) {
                g99Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                g99Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -ul.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(htaVar, -1, layoutParams);
        htaVar.setOnClickListener(new oe((Object) this, (Object) htaVar, i, (byte) 17));
        if (str2 != null) {
            htaVar.setContentDescription(str2);
        }
        return htaVar;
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
                ((fta) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        pb6 pb6Var = this.e;
        float f = pb6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / ul.M(46.0f));
        ArrayList arrayList = pb6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb6 mb6Var = (mb6) obj;
            fta ftaVar = (fta) mb6Var.a;
            View view = ftaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = mb6Var.b();
            ftaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            ftaVar.c(mb6Var.c(), min);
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
        ob6 ob6Var = this.e.d;
        return (ul.M(8.0f) * ob6Var.c.a) + ob6Var.f.a;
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
            return f + ul.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        ata ataVar = this.a;
        boolean z = this.b;
        int i2 = z ? ataVar.s0 : ataVar.r0;
        int i3 = z ? ataVar.u0 : ataVar.t0;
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
                t7Var.setBackground(svb.f0(i3, i, -1));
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
            fta ftaVar = (fta) hashMap.get(childAt);
            if (ftaVar != null && g(childAt)) {
                arrayList.add(ftaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            fta ftaVar2 = (fta) hashMap.get(childAt2);
            if (ftaVar2 != null && !ftaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof hta) {
                    ((hta) childAt2).X();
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
        this.c.put(view, new fta(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
