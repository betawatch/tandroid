// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class i0a extends kf3 {
    @Override // kf3
    public final void a(Context context, int i, g50 g50Var, Handler handler, j94 j94Var, ArrayList arrayList) {
        arrayList.add(new h0a(context, this.b, handler, j94Var, g50Var));
    }

    @Override // kf3
    public final void c(Context context, int i, Handler handler, j94 j94Var, ArrayList arrayList) {
        pt6 pt6Var = new pt6(context);
        pt6Var.c = this.b;
        pt6Var.d = (short) 5000;
        pt6Var.e = handler;
        pt6Var.f = j94Var;
        pt6Var.g = (byte) 50;
        arrayList.add(new j0a(pt6Var));
    }
}
