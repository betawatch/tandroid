// default package

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p8a extends ii3 {
    @Override // ii3
    public final void c(Context context, int i, r60 r60Var, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        arrayList.add(new o8a(context, this.b, handler, sd4Var, r60Var));
    }

    @Override // ii3
    public final void e(Context context, int i, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        l07 l07Var = new l07(context);
        l07Var.c = this.b;
        l07Var.d = (short) 5000;
        l07Var.e = handler;
        l07Var.f = sd4Var;
        l07Var.g = (byte) 50;
        arrayList.add(new q8a(l07Var));
    }
}
