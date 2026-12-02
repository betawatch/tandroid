// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class jw9 extends ud3 {
    @Override // ud3
    public final void a(Context context, int i, h40 h40Var, Handler handler, t74 t74Var, ArrayList arrayList) {
        arrayList.add(new iw9(context, this.b, handler, t74Var, h40Var));
    }

    @Override // ud3
    public final void c(Context context, int i, Handler handler, t74 t74Var, ArrayList arrayList) {
        eq6 eq6Var = new eq6(context);
        eq6Var.c = this.b;
        eq6Var.d = (short) 5000;
        eq6Var.e = handler;
        eq6Var.f = t74Var;
        eq6Var.g = (byte) 50;
        arrayList.add(new kw9(eq6Var));
    }
}
