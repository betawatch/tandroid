// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class f35 extends View {
    public int a;
    public final /* synthetic */ i35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f35(i35 i35Var, Context context) {
        super(context);
        this.b = i35Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        i35 i35Var = this.b;
        w52 w52Var = i35Var.e;
        ArrayList arrayList = i35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (i35Var.i0 == i35.p0) {
            i3 = arrayList.size();
        } else {
            List list = i35Var.j0;
            if (list != null) {
                i3 = (i35Var.h0 ? arrayList.size() : 0) + list.size() + (i35Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (cn.q.y - cn.M(62.0f)) - (((int) (((int) (size / w52Var.J)) * i35Var.S)) * ((int) Math.ceil(i3 / w52Var.J)))));
    }
}
