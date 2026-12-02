// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class gd5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public gd5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(nsc nscVar) {
        addView(nscVar);
        this.c.put(nscVar, new fd5(nscVar, new rc5(this, (byte) 1)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        ua4 ua4Var;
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
            if (((fd5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(ol.M(50.0f) + Math.max((int) ((measuredHeight - (ol.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(ol.M(50.0f) + Math.max((int) ((measuredWidth2 - (ol.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = ol.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            fd5 fd5Var = (fd5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = fd5Var.h;
            nsc nscVar = fd5Var.e;
            ua4 ua4Var2 = fd5Var.b;
            cn0 cn0Var = fd5Var.c;
            ua4 ua4Var3 = fd5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - nscVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - nscVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - ol.M(76.0f);
                }
                if (z2 || !((z || ua4Var3.h) && cn0Var.f)) {
                    ua4Var3.c(measuredWidth);
                } else {
                    ua4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ua4Var2.h) && cn0Var.f)) {
                    ua4Var2.c(i2);
                } else {
                    ua4Var2.a(i2);
                }
                i4++;
            }
            cn0Var.a(fd5Var.h, !z2 && (z || ((ua4Var = cn0Var.h) != null && ua4Var.h)));
        }
        invalidate();
    }

    public final void c(nsc nscVar, boolean z, boolean z2) {
        fd5 fd5Var = (fd5) this.c.get(nscVar);
        if (fd5Var == null || fd5Var.h == z) {
            return;
        }
        fd5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.M(76.0f), TLObject.FLAG_30);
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
