// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in7 b;

    public /* synthetic */ dn7(in7 in7Var, byte b) {
        this.a = b;
        this.b = in7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        in7 in7Var = this.b;
        switch (b) {
            case 0:
                hn7 hn7Var = in7Var.h2;
                HashSet hashSet = in7Var.U1;
                if (hashSet.size() != 0 && hn7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : in7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    hn7Var.a(arrayList);
                    in7Var.dismiss();
                    break;
                }
                break;
            default:
                in7Var.U1.clear();
                in7Var.P1.d.b(true);
                in7Var.W0(true, false);
                break;
        }
    }
}
