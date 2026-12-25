// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ivc {
    public static final ivc[] f = new ivc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final hvc e = new hvc(this);

    public ivc(int i) {
        this.a = i;
    }

    public final void a(un9 un9Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < un9Var.getChildCount(); i++) {
            View childAt = un9Var.getChildAt(i);
            long dialogId = childAt instanceof am3 ? ((am3) childAt).getDialogId() : childAt instanceof vuc ? ((vuc) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (userStatus = b2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-dialogId));
                if (fh2.T(O0) && !fh2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        hvc hvcVar = this.e;
        cn.r(hvcVar);
        cn.h3(hvcVar, 300L);
    }
}
