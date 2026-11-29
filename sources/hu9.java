// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hu9 extends wd3 {
    @Override // wd3
    public final void a(Context context, int i, x40 x40Var, Handler handler, q74 q74Var, ArrayList arrayList) {
        arrayList.add(new gu9(context, this.b, handler, q74Var, x40Var));
    }

    @Override // wd3
    public final void c(Context context, int i, Handler handler, q74 q74Var, ArrayList arrayList) {
        yo6 yo6Var = new yo6(context);
        yo6Var.c = this.b;
        yo6Var.d = (short) 5000;
        yo6Var.e = handler;
        yo6Var.f = q74Var;
        yo6Var.g = (byte) 50;
        arrayList.add(new iu9(yo6Var));
    }
}
