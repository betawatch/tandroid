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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eva extends LinearLayout {
    public final yua a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final pd6 e;
    public boolean f;

    public eva(Context context, yua yuaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new pd6(new cva(this), f73.h, 380L);
        this.f = true;
        this.a = yuaVar;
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
            return !(view instanceof fva) || ((fva) view).F0;
        }
        return false;
    }

    public final fva a(int i, int i2) {
        return b(i, i2, null, null, bm.M(48.0f), null);
    }

    public final fva b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        yua yuaVar = this.a;
        boolean z = this.b;
        fva fvaVar = new fva(context, this, z ? yuaVar.u0 : yuaVar.t0, z ? yuaVar.s0 : yuaVar.r0, str != null, yuaVar.a);
        fvaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            fvaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = bm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof ab9;
            db9 db9Var = fvaVar.y;
            if (z2) {
                db9Var.setAnimation((ab9) drawable);
            } else if (drawable != null) {
                db9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                db9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -bm.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(fvaVar, -1, layoutParams);
        fvaVar.setOnClickListener(new ue((Object) this, (Object) fvaVar, i, (byte) 17));
        if (str2 != null) {
            fvaVar.setContentDescription(str2);
        }
        return fvaVar;
    }

    public final fva c(int i, int i2, int i3, String str) {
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
                ((dva) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        pd6 pd6Var = this.e;
        float f = pd6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / bm.M(46.0f));
        ArrayList arrayList = pd6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            md6 md6Var = (md6) obj;
            dva dvaVar = (dva) md6Var.a;
            View view = dvaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = md6Var.b();
            dvaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            dvaVar.c(md6Var.c(), min);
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
        od6 od6Var = this.e.d;
        return (bm.M(8.0f) * od6Var.c.a) + od6Var.f.a;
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
        yua yuaVar = this.a;
        boolean z = this.b;
        int i2 = z ? yuaVar.s0 : yuaVar.r0;
        int i3 = z ? yuaVar.u0 : yuaVar.t0;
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
                t7Var.setBackground(vxb.c0(i3, i, -1));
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
            dva dvaVar = (dva) hashMap.get(childAt);
            if (dvaVar != null && g(childAt)) {
                arrayList.add(dvaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            dva dvaVar2 = (dva) hashMap.get(childAt2);
            if (dvaVar2 != null && !dvaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof fva) {
                    ((fva) childAt2).X();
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
        this.c.put(view, new dva(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
