// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qu4 extends View {
    public int a;
    public final /* synthetic */ tu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(tu4 tu4Var, Context context) {
        super(context);
        this.b = tu4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        tu4 tu4Var = this.b;
        b22 b22Var = tu4Var.e;
        ArrayList arrayList = tu4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (tu4Var.i0 == tu4.p0) {
            i3 = arrayList.size();
        } else {
            List list = tu4Var.j0;
            if (list != null) {
                i3 = (tu4Var.h0 ? arrayList.size() : 0) + list.size() + (tu4Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (pm.q.y - pm.M(62.0f)) - (((int) (((int) (size / b22Var.J)) * tu4Var.S)) * ((int) Math.ceil(i3 / b22Var.J)))));
    }
}
