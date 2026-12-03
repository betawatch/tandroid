// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ow4 extends View {
    public int a;
    public final /* synthetic */ rw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow4(rw4 rw4Var, Context context) {
        super(context);
        this.b = rw4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        rw4 rw4Var = this.b;
        xr0 xr0Var = rw4Var.e;
        ArrayList arrayList = rw4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (rw4Var.f0 == rw4.m0) {
            i3 = arrayList.size();
        } else {
            List list = rw4Var.g0;
            if (list != null) {
                i3 = (rw4Var.e0 ? arrayList.size() : 0) + list.size() + (rw4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (ol.q.y - ol.M(62.0f)) - (((int) (((int) (size / xr0Var.J)) * rw4Var.P)) * ((int) Math.ceil(i3 / xr0Var.J)))));
    }
}
