// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ja5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public ja5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(dpc dpcVar) {
        addView(dpcVar);
        this.c.put(dpcVar, new ia5(dpcVar, new lm4(this, (byte) 27)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        c94 c94Var;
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
            if (((ia5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(gl.M(50.0f) + Math.max((int) ((measuredHeight - (gl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(gl.M(50.0f) + Math.max((int) ((measuredWidth2 - (gl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = gl.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            ia5 ia5Var = (ia5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = ia5Var.h;
            dpc dpcVar = ia5Var.e;
            c94 c94Var2 = ia5Var.b;
            fm0 fm0Var = ia5Var.c;
            c94 c94Var3 = ia5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - dpcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - dpcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - gl.M(76.0f);
                }
                if (z2 || !((z || c94Var3.h) && fm0Var.f)) {
                    c94Var3.c(measuredWidth);
                } else {
                    c94Var3.a(measuredWidth);
                }
                if (z2 || !((z || c94Var2.h) && fm0Var.f)) {
                    c94Var2.c(i2);
                } else {
                    c94Var2.a(i2);
                }
                i4++;
            }
            fm0Var.a(ia5Var.h, !z2 && (z || ((c94Var = fm0Var.h) != null && c94Var.h)));
        }
        invalidate();
    }

    public final void c(dpc dpcVar, boolean z, boolean z2) {
        ia5 ia5Var = (ia5) this.c.get(dpcVar);
        if (ia5Var == null || ia5Var.h == z) {
            return;
        }
        ia5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(76.0f), TLObject.FLAG_30);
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
