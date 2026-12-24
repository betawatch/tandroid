// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class am5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public am5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(u9d u9dVar) {
        addView(u9dVar);
        this.c.put(u9dVar, new zl5(u9dVar, new rb5(this, (byte) 11)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        ig4 ig4Var;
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
            if (((zl5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(cn.M(50.0f) + Math.max((int) ((measuredHeight - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(cn.M(50.0f) + Math.max((int) ((measuredWidth2 - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = cn.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            zl5 zl5Var = (zl5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = zl5Var.h;
            u9d u9dVar = zl5Var.e;
            ig4 ig4Var2 = zl5Var.b;
            fp0 fp0Var = zl5Var.c;
            ig4 ig4Var3 = zl5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - u9dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - u9dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - cn.M(76.0f);
                }
                if (z2 || !((z || ig4Var3.h) && fp0Var.f)) {
                    ig4Var3.c(measuredWidth);
                } else {
                    ig4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ig4Var2.h) && fp0Var.f)) {
                    ig4Var2.c(i2);
                } else {
                    ig4Var2.a(i2);
                }
                i4++;
            }
            fp0Var.a(zl5Var.h, !z2 && (z || ((ig4Var = fp0Var.h) != null && ig4Var.h)));
        }
        invalidate();
    }

    public final void c(u9d u9dVar, boolean z, boolean z2) {
        zl5 zl5Var = (zl5) this.c.get(u9dVar);
        if (zl5Var == null || zl5Var.h == z) {
            return;
        }
        zl5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), TLObject.FLAG_30);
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
