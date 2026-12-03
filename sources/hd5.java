// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class hd5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public hd5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(nsc nscVar) {
        addView(nscVar);
        this.c.put(nscVar, new gd5(nscVar, new sc5(this, (byte) 1)));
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
            if (((gd5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(pl.M(50.0f) + Math.max((int) ((measuredHeight - (pl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(pl.M(50.0f) + Math.max((int) ((measuredWidth2 - (pl.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = pl.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            gd5 gd5Var = (gd5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = gd5Var.h;
            nsc nscVar = gd5Var.e;
            ua4 ua4Var2 = gd5Var.b;
            dn0 dn0Var = gd5Var.c;
            ua4 ua4Var3 = gd5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - nscVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - nscVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - pl.M(76.0f);
                }
                if (z2 || !((z || ua4Var3.h) && dn0Var.f)) {
                    ua4Var3.c(measuredWidth);
                } else {
                    ua4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ua4Var2.h) && dn0Var.f)) {
                    ua4Var2.c(i2);
                } else {
                    ua4Var2.a(i2);
                }
                i4++;
            }
            dn0Var.a(gd5Var.h, !z2 && (z || ((ua4Var = dn0Var.h) != null && ua4Var.h)));
        }
        invalidate();
    }

    public final void c(nsc nscVar, boolean z, boolean z2) {
        gd5 gd5Var = (gd5) this.c.get(nscVar);
        if (gd5Var == null || gd5Var.h == z) {
            return;
        }
        gd5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.M(76.0f), TLObject.FLAG_30);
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
