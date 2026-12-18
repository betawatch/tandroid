// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class tk5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public tk5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(h7d h7dVar) {
        addView(h7dVar);
        this.c.put(h7dVar, new sk5(h7dVar, new ff5(this, (byte) 5)));
    }

    public final void b(boolean z, boolean z2) {
        int min;
        int i;
        ef4 ef4Var;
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
            if (((sk5) it.next()).h) {
                i3++;
            }
        }
        if (i3 == 0) {
            i3 = 1;
        }
        if (z3) {
            min = Math.min(cm.M(50.0f) + Math.max((int) ((measuredHeight - (cm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
            i = (measuredHeight - (i3 * min)) / 2;
        } else {
            int min2 = Math.min(cm.M(50.0f) + Math.max((int) ((measuredWidth2 - (cm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
            min = cm.M(76.0f);
            i = (measuredWidth2 - (i3 * min2)) / 2;
            measuredWidth2 = min2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            sk5 sk5Var = (sk5) ((Map.Entry) it2.next()).getValue();
            boolean z4 = sk5Var.h;
            h7d h7dVar = sk5Var.e;
            ef4 ef4Var2 = sk5Var.b;
            fo0 fo0Var = sk5Var.c;
            ef4 ef4Var3 = sk5Var.a;
            if (z4) {
                if (z3) {
                    measuredWidth = ((measuredWidth2 - h7dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                    i2 = (min * i4) + i;
                } else {
                    measuredWidth = ((measuredWidth2 - h7dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                    i2 = getMeasuredHeight() - cm.M(76.0f);
                }
                if (z2 || !((z || ef4Var3.h) && fo0Var.f)) {
                    ef4Var3.c(measuredWidth);
                } else {
                    ef4Var3.a(measuredWidth);
                }
                if (z2 || !((z || ef4Var2.h) && fo0Var.f)) {
                    ef4Var2.c(i2);
                } else {
                    ef4Var2.a(i2);
                }
                i4++;
            }
            fo0Var.a(sk5Var.h, !z2 && (z || ((ef4Var = fo0Var.h) != null && ef4Var.h)));
        }
        invalidate();
    }

    public final void c(h7d h7dVar, boolean z, boolean z2) {
        sk5 sk5Var = (sk5) this.c.get(h7dVar);
        if (sk5Var == null || sk5Var.h == z) {
            return;
        }
        sk5Var.h = z;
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(76.0f), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cm.M(76.0f), TLObject.FLAG_30);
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
