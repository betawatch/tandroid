// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class mc5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public mc5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(qrc qrcVar) {
        addView(qrcVar);
        this.c.put(qrcVar, new lc5(qrcVar, new kc5(this, (byte) 0)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        aa4 aa4Var;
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
            if (((lc5) it.next()).h) {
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
            lc5 lc5Var = (lc5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = lc5Var.h;
            qrc qrcVar = lc5Var.e;
            aa4 aa4Var2 = lc5Var.b;
            qm0 qm0Var = lc5Var.c;
            aa4 aa4Var3 = lc5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - qrcVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - qrcVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - gl.M(76.0f);
                }
                if (z2 || !((z || aa4Var3.h) && qm0Var.f)) {
                    aa4Var3.c(measuredWidth);
                } else {
                    aa4Var3.a(measuredWidth);
                }
                if (z2 || !((z || aa4Var2.h) && qm0Var.f)) {
                    aa4Var2.c(i2);
                } else {
                    aa4Var2.a(i2);
                }
                i4++;
            }
            qm0Var.a(lc5Var.h, !z2 && (z || ((aa4Var = qm0Var.h) != null && aa4Var.h)));
        }
        invalidate();
    }

    public final void c(qrc qrcVar, boolean z, boolean z2) {
        lc5 lc5Var = (lc5) this.c.get(qrcVar);
        if (lc5Var == null || lc5Var.h == z) {
            return;
        }
        lc5Var.h = z;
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
