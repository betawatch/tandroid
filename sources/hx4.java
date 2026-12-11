// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hx4 extends View {
    public int a;
    public final /* synthetic */ kx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx4(kx4 kx4Var, Context context) {
        super(context);
        this.b = kx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        kx4 kx4Var = this.b;
        js0 js0Var = kx4Var.e;
        ArrayList arrayList = kx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (kx4Var.f0 == kx4.m0) {
            i3 = arrayList.size();
        } else {
            List list = kx4Var.g0;
            if (list != null) {
                i3 = (kx4Var.e0 ? arrayList.size() : 0) + list.size() + (kx4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (am.q.y - am.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * kx4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
    }
}
