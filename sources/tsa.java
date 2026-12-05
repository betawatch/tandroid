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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tsa extends LinearLayout {
    public final nsa a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final kb6 e;
    public boolean f;

    public tsa(Context context, nsa nsaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new kb6(new rsa(this), j63.h, 380L);
        this.f = true;
        this.a = nsaVar;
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
            return !(view instanceof usa) || ((usa) view).F0;
        }
        return false;
    }

    public final usa a(int i, int i2) {
        return b(i, i2, null, null, pl.M(48.0f), null);
    }

    public final usa b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        nsa nsaVar = this.a;
        boolean z = this.b;
        usa usaVar = new usa(context, this, z ? nsaVar.u0 : nsaVar.t0, z ? nsaVar.s0 : nsaVar.r0, str != null, nsaVar.a);
        usaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            usaVar.F.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = pl.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof u89;
            x89 x89Var = usaVar.y;
            if (z2) {
                x89Var.setAnimation((u89) drawable);
            } else if (drawable != null) {
                x89Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                x89Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -pl.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(usaVar, -1, layoutParams);
        usaVar.setOnClickListener(new ie((Object) this, (Object) usaVar, i, (byte) 17));
        if (str2 != null) {
            usaVar.setContentDescription(str2);
        }
        return usaVar;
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
                ((ssa) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        kb6 kb6Var = this.e;
        float f = kb6Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / pl.M(46.0f));
        ArrayList arrayList = kb6Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hb6 hb6Var = (hb6) obj;
            ssa ssaVar = (ssa) hb6Var.a;
            View view = ssaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = hb6Var.b();
            ssaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            ssaVar.c(hb6Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof s7) {
                ((s7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        jb6 jb6Var = this.e.d;
        return (pl.M(8.0f) * jb6Var.c.a) + jb6Var.f.a;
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
            return f + pl.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        nsa nsaVar = this.a;
        boolean z = this.b;
        int i2 = z ? nsaVar.s0 : nsaVar.r0;
        int i3 = z ? nsaVar.u0 : nsaVar.t0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof s7) {
                s7 s7Var = (s7) childAt;
                TextView textView = s7Var.F;
                s7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                s7Var.setBackground(lvb.f0(i3, i, -1));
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
            ssa ssaVar = (ssa) hashMap.get(childAt);
            if (ssaVar != null && g(childAt)) {
                arrayList.add(ssaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            ssa ssaVar2 = (ssa) hashMap.get(childAt2);
            if (ssaVar2 != null && !ssaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof usa) {
                    ((usa) childAt2).X();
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
        this.c.put(view, new ssa(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
