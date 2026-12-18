// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class b25 extends View {
    public int a;
    public final /* synthetic */ e25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b25(e25 e25Var, Context context) {
        super(context);
        this.b = e25Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        e25 e25Var = this.b;
        z42 z42Var = e25Var.e;
        ArrayList arrayList = e25Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (e25Var.i0 == e25.p0) {
            i3 = arrayList.size();
        } else {
            List list = e25Var.j0;
            if (list != null) {
                i3 = (e25Var.h0 ? arrayList.size() : 0) + list.size() + (e25Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (cm.q.y - cm.M(62.0f)) - (((int) (((int) (size / z42Var.J)) * e25Var.S)) * ((int) Math.ceil(i3 / z42Var.J)))));
    }
}
