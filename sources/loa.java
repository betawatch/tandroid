// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class loa extends LinearLayout {
    public final eoa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final z86 e;
    public boolean f;

    public loa(Context context, eoa eoaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new z86(new ioa(this), r53.h, 380L);
        this.f = true;
        this.a = eoaVar;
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
            return !(view instanceof moa) || ((moa) view).D0;
        }
        return false;
    }

    public final moa a(int i, int i2) {
        return b(i, i2, null, null, hm.L(48.0f), null);
    }

    public final moa b(final int i, int i2, String str, q49 q49Var, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        eoa eoaVar = this.a;
        boolean z = this.b;
        final moa moaVar = new moa(context, this, z ? eoaVar.p0 : eoaVar.o0, z ? eoaVar.n0 : eoaVar.m0, str != null, eoaVar.a);
        moaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            moaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int L = hm.L(6.0f);
            layoutParams.rightMargin = L;
            layoutParams.leftMargin = L;
        } else {
            boolean A = um8.A(q49Var);
            t49 t49Var = moaVar.y;
            if (A) {
                t49Var.setAnimation(q49Var);
            } else if (q49Var != null) {
                t49Var.setImageDrawable(q49Var);
            } else if (i2 != 0) {
                t49Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -hm.L(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(moaVar, -1, layoutParams);
        moaVar.setOnClickListener(new View.OnClickListener() { // from class: joa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eoa eoaVar2 = loa.this.a;
                moa moaVar2 = moaVar;
                if (moaVar2.t()) {
                    d6 d6Var = eoaVar2.f0;
                    if (d6Var == null || d6Var.a()) {
                        moaVar2.U(null, null);
                        return;
                    }
                    return;
                }
                if (moaVar2.B0) {
                    eoaVar2.G(true, true);
                    return;
                }
                d6 d6Var2 = eoaVar2.f0;
                if (d6Var2 != null) {
                    d6Var2.b(i);
                }
            }
        });
        if (str2 != null) {
            moaVar.setContentDescription(str2);
        }
        return moaVar;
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
                ((koa) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        z86 z86Var = this.e;
        float f = z86Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / hm.L(46.0f));
        ArrayList arrayList = z86Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w86 w86Var = (w86) obj;
            koa koaVar = (koa) w86Var.a;
            View view = koaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = w86Var.b();
            koaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            koaVar.c(w86Var.c(), min);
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
        y86 y86Var = this.e.d;
        return (hm.L(8.0f) * y86Var.c.a) + y86Var.f.a;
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
            return f + hm.L(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        eoa eoaVar = this.a;
        boolean z = this.b;
        int i2 = z ? eoaVar.n0 : eoaVar.m0;
        int i3 = z ? eoaVar.p0 : eoaVar.o0;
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
                r7Var.setBackground(brb.f0(i3, i, -1));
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
            koa koaVar = (koa) hashMap.get(childAt);
            if (koaVar != null && g(childAt)) {
                arrayList.add(koaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            koa koaVar2 = (koa) hashMap.get(childAt2);
            if (koaVar2 != null && !koaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof moa) {
                    ((moa) childAt2).X();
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
        this.c.put(view, new koa(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
