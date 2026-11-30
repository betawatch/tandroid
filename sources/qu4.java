// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        ar0 ar0Var = tu4Var.e;
        ArrayList arrayList = tu4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (tu4Var.f0 == tu4.k0) {
            i3 = arrayList.size();
        } else {
            ArrayList arrayList2 = tu4Var.g0;
            if (arrayList2 != null) {
                i3 = (tu4Var.e0 ? arrayList.size() : 0) + arrayList2.size() + (tu4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (gl.q.y - gl.M(62.0f)) - (((int) (((int) (size / ar0Var.J)) * tu4Var.P)) * ((int) Math.ceil(i3 / ar0Var.J)))));
    }
}
