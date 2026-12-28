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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sta extends LinearLayout {
    public final mta a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final wd6 e;
    public boolean f;

    public sta(Context context, mta mtaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new wd6(new qta(this), h63.h, 380L);
        this.f = true;
        this.a = mtaVar;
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
            return !(view instanceof tta) || ((tta) view).I0;
        }
        return false;
    }

    public final tta a(int i, int i2) {
        return b(i, i2, null, null, nm.M(48.0f), null);
    }

    public final tta b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        mta mtaVar = this.a;
        boolean z = this.b;
        tta ttaVar = new tta(context, this, z ? mtaVar.x0 : mtaVar.w0, z ? mtaVar.v0 : mtaVar.u0, str != null, mtaVar.a);
        ttaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            ttaVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = nm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof pa9;
            sa9 sa9Var = ttaVar.y;
            if (z2) {
                sa9Var.setAnimation((pa9) drawable);
            } else if (drawable != null) {
                sa9Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                sa9Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -nm.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(ttaVar, -1, layoutParams);
        ttaVar.setOnClickListener(new yf((Object) this, (Object) ttaVar, i, (byte) 17));
        if (str2 != null) {
            ttaVar.setContentDescription(str2);
        }
        return ttaVar;
    }

    public final tta c(int i, int i2, int i3, String str) {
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
                ((rta) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        wd6 wd6Var = this.e;
        float f = wd6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / nm.M(46.0f));
        ArrayList arrayList = wd6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            td6 td6Var = (td6) obj;
            rta rtaVar = (rta) td6Var.a;
            View view = rtaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = td6Var.b();
            rtaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            rtaVar.c(td6Var.c(), min);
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
        vd6 vd6Var = this.e.d;
        return (nm.M(8.0f) * vd6Var.c.a) + vd6Var.f.a;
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
            return f + nm.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        mta mtaVar = this.a;
        boolean z = this.b;
        int i2 = z ? mtaVar.v0 : mtaVar.u0;
        int i3 = z ? mtaVar.x0 : mtaVar.w0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                TextView textView = r7Var.I;
                r7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                r7Var.setBackground(aje.d0(i3, i, -1));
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
            rta rtaVar = (rta) hashMap.get(childAt);
            if (rtaVar != null && g(childAt)) {
                arrayList.add(rtaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            rta rtaVar2 = (rta) hashMap.get(childAt2);
            if (rtaVar2 != null && !rtaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof tta) {
                    ((tta) childAt2).X();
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
        this.c.put(view, new rta(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
