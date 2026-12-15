// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo7 b;

    public /* synthetic */ so7(yo7 yo7Var, byte b) {
        this.a = b;
        this.b = yo7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yo7 yo7Var = this.b;
        switch (b) {
            case 0:
                xo7 xo7Var = yo7Var.h2;
                HashSet hashSet = yo7Var.U1;
                if (hashSet.size() != 0 && xo7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : yo7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    xo7Var.a(arrayList);
                    yo7Var.dismiss();
                    break;
                }
                break;
            default:
                yo7Var.U1.clear();
                yo7Var.P1.d.b(true);
                yo7Var.W0(true, false);
                break;
        }
    }
}
