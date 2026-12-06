// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ex4 extends View {
    public int a;
    public final /* synthetic */ hx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex4(hx4 hx4Var, Context context) {
        super(context);
        this.b = hx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        hx4 hx4Var = this.b;
        ds0 ds0Var = hx4Var.e;
        ArrayList arrayList = hx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (hx4Var.f0 == hx4.m0) {
            i3 = arrayList.size();
        } else {
            List list = hx4Var.g0;
            if (list != null) {
                i3 = (hx4Var.e0 ? arrayList.size() : 0) + list.size() + (hx4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (ul.q.y - ul.M(62.0f)) - (((int) (((int) (size / ds0Var.J)) * hx4Var.P)) * ((int) Math.ceil(i3 / ds0Var.J)))));
    }
}
