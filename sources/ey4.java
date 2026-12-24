// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ey4 extends View {
    public int a;
    public final /* synthetic */ hy4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey4(hy4 hy4Var, Context context) {
        super(context);
        this.b = hy4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        hy4 hy4Var = this.b;
        r32 r32Var = hy4Var.e;
        ArrayList arrayList = hy4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (hy4Var.f0 == hy4.m0) {
            i3 = arrayList.size();
        } else {
            List list = hy4Var.g0;
            if (list != null) {
                i3 = (hy4Var.e0 ? arrayList.size() : 0) + list.size() + (hy4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / r32Var.J)) * hy4Var.P)) * ((int) Math.ceil(i3 / r32Var.J)))));
    }
}
