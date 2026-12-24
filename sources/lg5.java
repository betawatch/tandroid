// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class lg5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public lg5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(f0d f0dVar) {
        addView(f0dVar);
        this.c.put(f0dVar, new kg5(f0dVar, new ya5(this, (byte) 5)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        ob4 ob4Var;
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
            if (((kg5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(bm.M(50.0f) + Math.max((int) ((measuredHeight - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(bm.M(50.0f) + Math.max((int) ((measuredWidth2 - (bm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = bm.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            kg5 kg5Var = (kg5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = kg5Var.h;
            f0d f0dVar = kg5Var.e;
            ob4 ob4Var2 = kg5Var.b;
            mn0 mn0Var = kg5Var.c;
            ob4 ob4Var3 = kg5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - f0dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - f0dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - bm.M(76.0f);
                }
                if (z2 || !((z || ob4Var3.h) && mn0Var.f)) {
                    ob4Var3.c(measuredWidth);
                } else {
                    ob4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ob4Var2.h) && mn0Var.f)) {
                    ob4Var2.c(i2);
                } else {
                    ob4Var2.a(i2);
                }
                i4++;
            }
            mn0Var.a(kg5Var.h, !z2 && (z || ((ob4Var = mn0Var.h) != null && ob4Var.h)));
        }
        invalidate();
    }

    public final void c(f0d f0dVar, boolean z, boolean z2) {
        kg5 kg5Var = (kg5) this.c.get(f0dVar);
        if (kg5Var == null || kg5Var.h == z) {
            return;
        }
        kg5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(76.0f), TLObject.FLAG_30);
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
