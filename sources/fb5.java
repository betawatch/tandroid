// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class fb5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public fb5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(npc npcVar) {
        addView(npcVar);
        this.c.put(npcVar, new eb5(npcVar, new na5(this, (byte) 2)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        w94 w94Var;
        int measuredWidth;
        int i2;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z3 = measuredWidth2 <= measuredHeight;
        if (measuredWidth2 <= 0 || measuredHeight <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        Iterator it = linkedHashMap.values().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((eb5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(hm.L(50.0f) + Math.max((int) ((measuredHeight - (hm.L(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(hm.L(50.0f) + Math.max((int) ((measuredWidth2 - (hm.L(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = hm.L(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            eb5 eb5Var = (eb5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = eb5Var.h;
            npc npcVar = eb5Var.e;
            w94 w94Var2 = eb5Var.b;
            fn0 fn0Var = eb5Var.c;
            w94 w94Var3 = eb5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - npcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - npcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - hm.L(76.0f);
                }
                if (z2 || !((z || w94Var3.h) && fn0Var.f)) {
                    w94Var3.c(measuredWidth);
                } else {
                    w94Var3.a(measuredWidth);
                }
                if (z2 || !((z || w94Var2.h) && fn0Var.f)) {
                    w94Var2.c(i2);
                } else {
                    w94Var2.a(i2);
                }
                i4++;
            }
            fn0Var.a(eb5Var.h, !z2 && (z || ((w94Var = fn0Var.h) != null && w94Var.h)));
        }
        invalidate();
    }

    public final void c(npc npcVar, boolean z, boolean z2) {
        eb5 eb5Var = (eb5) this.c.get(npcVar);
        if (eb5Var == null || eb5Var.h == z) {
            return;
        }
        eb5Var.h = z;
        b(z2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.L(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(76.0f), TLObject.FLAG_30);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(makeMeasureSpec, makeMeasureSpec2);
        }
        if (this.a == size && this.b == size2) {
            b(true, false);
            return;
        }
        b(false, true);
        this.a = size;
        this.b = size2;
    }
}
