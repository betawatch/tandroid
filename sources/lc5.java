// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class lc5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public lc5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(src srcVar) {
        addView(srcVar);
        this.c.put(srcVar, new kc5(srcVar, new tb5(this, (byte) 2)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        z94 z94Var;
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
            if (((kc5) it.next()).h) {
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
            kc5 kc5Var = (kc5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = kc5Var.h;
            src srcVar = kc5Var.e;
            z94 z94Var2 = kc5Var.b;
            qm0 qm0Var = kc5Var.c;
            z94 z94Var3 = kc5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - srcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - srcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - gl.M(76.0f);
                }
                if (z2 || !((z || z94Var3.h) && qm0Var.f)) {
                    z94Var3.c(measuredWidth);
                } else {
                    z94Var3.a(measuredWidth);
                }
                if (z2 || !((z || z94Var2.h) && qm0Var.f)) {
                    z94Var2.c(i2);
                } else {
                    z94Var2.a(i2);
                }
                i4++;
            }
            qm0Var.a(kc5Var.h, !z2 && (z || ((z94Var = qm0Var.h) != null && z94Var.h)));
        }
        invalidate();
    }

    public final void c(src srcVar, boolean z, boolean z2) {
        kc5 kc5Var = (kc5) this.c.get(srcVar);
        if (kc5Var == null || kc5Var.h == z) {
            return;
        }
        kc5Var.h = z;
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
