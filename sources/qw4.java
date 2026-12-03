// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class qw4 extends View {
    public int a;
    public final /* synthetic */ tw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw4(tw4 tw4Var, Context context) {
        super(context);
        this.b = tw4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        tw4 tw4Var = this.b;
        yr0 yr0Var = tw4Var.e;
        ArrayList arrayList = tw4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (tw4Var.f0 == tw4.m0) {
            i3 = arrayList.size();
        } else {
            List list = tw4Var.g0;
            if (list != null) {
                i3 = (tw4Var.e0 ? arrayList.size() : 0) + list.size() + (tw4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (pl.q.y - pl.M(62.0f)) - (((int) (((int) (size / yr0Var.J)) * tw4Var.P)) * ((int) Math.ceil(i3 / yr0Var.J)))));
    }
}
