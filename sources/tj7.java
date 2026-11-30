// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj7 b;

    public /* synthetic */ tj7(zj7 zj7Var, byte b) {
        this.a = b;
        this.b = zj7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zj7 zj7Var = this.b;
        switch (b) {
            case 0:
                yj7 yj7Var = zj7Var.l2;
                HashSet hashSet = zj7Var.Y1;
                if (hashSet.size() != 0 && yj7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : zj7Var.d2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    yj7Var.a(arrayList);
                    zj7Var.dismiss();
                    break;
                }
                break;
            default:
                zj7Var.Y1.clear();
                zj7Var.T1.d.b(true);
                zj7Var.c1(true, false);
                break;
        }
    }
}
