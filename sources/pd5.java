// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class pd5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public pd5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(cuc cucVar) {
        addView(cucVar);
        this.c.put(cucVar, new od5(cucVar, new xc5(this, (byte) 2)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        ta4 ta4Var;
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
            if (((od5) it.next()).h) {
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
            od5 od5Var = (od5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = od5Var.h;
            cuc cucVar = od5Var.e;
            ta4 ta4Var2 = od5Var.b;
            dn0 dn0Var = od5Var.c;
            ta4 ta4Var3 = od5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - cucVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - cucVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - pl.M(76.0f);
                }
                if (z2 || !((z || ta4Var3.h) && dn0Var.f)) {
                    ta4Var3.c(measuredWidth);
                } else {
                    ta4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ta4Var2.h) && dn0Var.f)) {
                    ta4Var2.c(i2);
                } else {
                    ta4Var2.a(i2);
                }
                i4++;
            }
            dn0Var.a(od5Var.h, !z2 && (z || ((ta4Var = dn0Var.h) != null && ta4Var.h)));
        }
        invalidate();
    }

    public final void c(cuc cucVar, boolean z, boolean z2) {
        od5 od5Var = (od5) this.c.get(cucVar);
        if (od5Var == null || od5Var.h == z) {
            return;
        }
        od5Var.h = z;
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
