// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class az4 extends View {
    public int a;
    public final /* synthetic */ dz4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az4(dz4 dz4Var, Context context) {
        super(context);
        this.b = dz4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        dz4 dz4Var = this.b;
        s32 s32Var = dz4Var.e;
        ArrayList arrayList = dz4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (dz4Var.i0 == dz4.p0) {
            i3 = arrayList.size();
        } else {
            List list = dz4Var.j0;
            if (list != null) {
                i3 = (dz4Var.h0 ? arrayList.size() : 0) + list.size() + (dz4Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (nm.q.y - nm.M(62.0f)) - (((int) (((int) (size / s32Var.J)) * dz4Var.S)) * ((int) Math.ceil(i3 / s32Var.J)))));
    }
}
