// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jx4 extends View {
    public int a;
    public final /* synthetic */ mx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx4(mx4 mx4Var, Context context) {
        super(context);
        this.b = mx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        mx4 mx4Var = this.b;
        is0 is0Var = mx4Var.e;
        ArrayList arrayList = mx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (mx4Var.f0 == mx4.m0) {
            i3 = arrayList.size();
        } else {
            List list = mx4Var.g0;
            if (list != null) {
                i3 = (mx4Var.e0 ? arrayList.size() : 0) + list.size() + (mx4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / is0Var.J)) * mx4Var.P)) * ((int) Math.ceil(i3 / is0Var.J)))));
    }
}
