// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw7 b;

    public /* synthetic */ fw7(kw7 kw7Var, byte b) {
        this.a = b;
        this.b = kw7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kw7 kw7Var = this.b;
        switch (b) {
            case 0:
                jw7 jw7Var = kw7Var.k2;
                HashSet hashSet = kw7Var.X1;
                if (hashSet.size() != 0 && jw7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : kw7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    jw7Var.a(arrayList);
                    kw7Var.dismiss();
                    break;
                }
                break;
            default:
                kw7Var.X1.clear();
                kw7Var.S1.d.b(true);
                kw7Var.X0(true, false);
                break;
        }
    }
}
