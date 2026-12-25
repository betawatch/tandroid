// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class d35 extends View {
    public int a;
    public final /* synthetic */ g35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(g35 g35Var, Context context) {
        super(context);
        this.b = g35Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        g35 g35Var = this.b;
        u52 u52Var = g35Var.e;
        ArrayList arrayList = g35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (g35Var.i0 == g35.p0) {
            i3 = arrayList.size();
        } else {
            List list = g35Var.j0;
            if (list != null) {
                i3 = (g35Var.h0 ? arrayList.size() : 0) + list.size() + (g35Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (cn.q.y - cn.M(62.0f)) - (((int) (((int) (size / u52Var.J)) * g35Var.S)) * ((int) Math.ceil(i3 / u52Var.J)))));
    }
}
