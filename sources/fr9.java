// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fr9 extends mc3 {
    @Override // mc3
    public final void c(Context context, int i, u50 u50Var, Handler handler, g64 g64Var, ArrayList arrayList) {
        arrayList.add(new er9(context, this.b, handler, g64Var, u50Var));
    }

    @Override // mc3
    public final void e(Context context, int i, Handler handler, g64 g64Var, ArrayList arrayList) {
        yo6 yo6Var = new yo6(context);
        yo6Var.c = this.b;
        yo6Var.d = (short) 5000;
        yo6Var.e = handler;
        yo6Var.f = g64Var;
        yo6Var.g = (byte) 50;
        arrayList.add(new gr9(yo6Var));
    }
}
