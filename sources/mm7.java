// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm7 b;

    public /* synthetic */ mm7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                qm7 qm7Var = rm7Var.h2;
                HashSet hashSet = rm7Var.U1;
                if (hashSet.size() != 0 && qm7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : rm7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    qm7Var.a(arrayList);
                    rm7Var.dismiss();
                    break;
                }
                break;
            default:
                rm7Var.U1.clear();
                rm7Var.P1.d.b(true);
                rm7Var.W0(true, false);
                break;
        }
    }
}
