// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po7 b;

    public /* synthetic */ jo7(po7 po7Var, byte b) {
        this.a = b;
        this.b = po7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        po7 po7Var = this.b;
        switch (b) {
            case 0:
                oo7 oo7Var = po7Var.h2;
                HashSet hashSet = po7Var.U1;
                if (hashSet.size() != 0 && oo7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : po7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    oo7Var.a(arrayList);
                    po7Var.dismiss();
                    break;
                }
                break;
            default:
                po7Var.U1.clear();
                po7Var.P1.d.b(true);
                po7Var.W0(true, false);
                break;
        }
    }
}
