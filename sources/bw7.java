// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw7 b;

    public /* synthetic */ bw7(gw7 gw7Var, byte b) {
        this.a = b;
        this.b = gw7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gw7 gw7Var = this.b;
        switch (b) {
            case 0:
                fw7 fw7Var = gw7Var.k2;
                HashSet hashSet = gw7Var.X1;
                if (hashSet.size() != 0 && fw7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : gw7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    fw7Var.a(arrayList);
                    gw7Var.dismiss();
                    break;
                }
                break;
            default:
                gw7Var.X1.clear();
                gw7Var.S1.d.b(true);
                gw7Var.X0(true, false);
                break;
        }
    }
}
