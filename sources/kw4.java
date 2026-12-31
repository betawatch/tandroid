// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kw4 extends View {
    public int a;
    public final /* synthetic */ nw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw4(nw4 nw4Var, Context context) {
        super(context);
        this.b = nw4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        nw4 nw4Var = this.b;
        o22 o22Var = nw4Var.e;
        ArrayList arrayList = nw4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (nw4Var.i0 == nw4.p0) {
            i3 = arrayList.size();
        } else {
            List list = nw4Var.j0;
            if (list != null) {
                i3 = (nw4Var.h0 ? arrayList.size() : 0) + list.size() + (nw4Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (pm.q.y - pm.M(62.0f)) - (((int) (((int) (size / o22Var.J)) * nw4Var.S)) * ((int) Math.ceil(i3 / o22Var.J)))));
    }
}
