// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ay4 extends View {
    public int a;
    public final /* synthetic */ dy4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay4(dy4 dy4Var, Context context) {
        super(context);
        this.b = dy4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        dy4 dy4Var = this.b;
        js0 js0Var = dy4Var.e;
        ArrayList arrayList = dy4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (dy4Var.f0 == dy4.m0) {
            i3 = arrayList.size();
        } else {
            List list = dy4Var.g0;
            if (list != null) {
                i3 = (dy4Var.e0 ? arrayList.size() : 0) + list.size() + (dy4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * dy4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
    }
}
