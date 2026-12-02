// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class pw4 extends View {
    public int a;
    public final /* synthetic */ sw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw4(sw4 sw4Var, Context context) {
        super(context);
        this.b = sw4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        sw4 sw4Var = this.b;
        xr0 xr0Var = sw4Var.e;
        ArrayList arrayList = sw4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (sw4Var.f0 == sw4.m0) {
            i3 = arrayList.size();
        } else {
            List list = sw4Var.g0;
            if (list != null) {
                i3 = (sw4Var.e0 ? arrayList.size() : 0) + list.size() + (sw4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (ol.q.y - ol.M(62.0f)) - (((int) (((int) (size / xr0Var.J)) * sw4Var.P)) * ((int) Math.ceil(i3 / xr0Var.J)))));
    }
}
