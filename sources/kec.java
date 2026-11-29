// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kec {
    public static final kec[] f = new kec[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final jec e = new jec(this);

    public kec(int i) {
        this.a = i;
    }

    public final void a(u99 u99Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < u99Var.getChildCount(); i++) {
            View childAt = u99Var.getChildAt(i);
            long dialogId = childAt instanceof xg3 ? ((xg3) childAt).getDialogId() : childAt instanceof xdc ? ((xdc) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(dialogId));
                if (Y1 != null && !Y1.bot && !Y1.self && !Y1.contact && (userStatus = Y1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-dialogId));
                if (de2.T(N0) && !de2.p0(N0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        jec jecVar = this.e;
        hm.r(jecVar);
        hm.d3(jecVar, 300L);
    }
}
