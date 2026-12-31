// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jz4 extends View {
    public final /* synthetic */ nz4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz4(nz4 nz4Var, Context context) {
        super(context);
        this.a = nz4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = nz4.U1;
        nz4 nz4Var = this.a;
        ArrayList arrayList = nz4Var.m1;
        pv pvVar = nz4Var.q1;
        int measuredHeight = pvVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = pm.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + nz4Var.C1) - pvVar.getPaddingTop()) - M) - pvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
