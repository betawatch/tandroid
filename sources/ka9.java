// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ka9 extends wn4 {
    public final /* synthetic */ pa9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka9(pa9 pa9Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.V = pa9Var;
    }

    @Override // wn4
    public final int getAdditionalHeight() {
        f87 f87Var;
        pa9 pa9Var = this.V;
        if (pa9Var.I.isEmpty() || (f87Var = pa9Var.K) == null) {
            return 0;
        }
        return ul.M(8.0f) + f87Var.getMeasuredHeight();
    }
}
