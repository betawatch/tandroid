// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class iw9 extends ud3 {
    @Override // ud3
    public final void a(Context context, int i, h40 h40Var, Handler handler, u74 u74Var, ArrayList arrayList) {
        arrayList.add(new hw9(context, this.b, handler, u74Var, h40Var));
    }

    @Override // ud3
    public final void c(Context context, int i, Handler handler, u74 u74Var, ArrayList arrayList) {
        fq6 fq6Var = new fq6(context);
        fq6Var.c = this.b;
        fq6Var.d = (short) 5000;
        fq6Var.e = handler;
        fq6Var.f = u74Var;
        fq6Var.g = (byte) 50;
        arrayList.add(new jw9(fq6Var));
    }
}
