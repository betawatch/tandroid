// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class nb5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public nb5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(nqc nqcVar) {
        addView(nqcVar);
        this.c.put(nqcVar, new mb5(nqcVar, new qm4(this, (byte) 29)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        e94 e94Var;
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
            if (((mb5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(hl.M(50.0f) + Math.max((int) ((measuredHeight - (hl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(hl.M(50.0f) + Math.max((int) ((measuredWidth2 - (hl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = hl.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            mb5 mb5Var = (mb5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = mb5Var.h;
            nqc nqcVar = mb5Var.e;
            e94 e94Var2 = mb5Var.b;
            fm0 fm0Var = mb5Var.c;
            e94 e94Var3 = mb5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - nqcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - nqcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - hl.M(76.0f);
                }
                if (z2 || !((z || e94Var3.h) && fm0Var.f)) {
                    e94Var3.c(measuredWidth);
                } else {
                    e94Var3.a(measuredWidth);
                }
                if (z2 || !((z || e94Var2.h) && fm0Var.f)) {
                    e94Var2.c(i2);
                } else {
                    e94Var2.a(i2);
                }
                i4++;
            }
            fm0Var.a(mb5Var.h, !z2 && (z || ((e94Var = fm0Var.h) != null && e94Var.h)));
        }
        invalidate();
    }

    public final void c(nqc nqcVar, boolean z, boolean z2) {
        mb5 mb5Var = (mb5) this.c.get(nqcVar);
        if (mb5Var == null || mb5Var.h == z) {
            return;
        }
        mb5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(76.0f), TLObject.FLAG_30);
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
