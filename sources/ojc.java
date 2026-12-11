// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ojc {
    public static final ojc[] f = new ojc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final njc e = new njc(this);

    public ojc(int i) {
        this.a = i;
    }

    public final void a(ye9 ye9Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < ye9Var.getChildCount(); i++) {
            View childAt = ye9Var.getChildAt(i);
            long dialogId = childAt instanceof xh3 ? ((xh3) childAt).getDialogId() : childAt instanceof ajc ? ((ajc) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(dialogId));
                if (X1 != null && !X1.bot && !X1.self && !X1.contact && (userStatus = X1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-dialogId));
                if (ve2.T(M0) && !ve2.p0(M0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        njc njcVar = this.e;
        am.r(njcVar);
        am.g3(njcVar, 300L);
    }
}
