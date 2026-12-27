// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv7 b;

    public /* synthetic */ nv7(sv7 sv7Var, byte b) {
        this.a = b;
        this.b = sv7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
                rv7 rv7Var = sv7Var.k2;
                HashSet hashSet = sv7Var.X1;
                if (hashSet.size() != 0 && rv7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : sv7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    rv7Var.a(arrayList);
                    sv7Var.dismiss();
                    break;
                }
                break;
            default:
                sv7Var.X1.clear();
                sv7Var.S1.d.b(true);
                sv7Var.X0(true, false);
                break;
        }
    }
}
