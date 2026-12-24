// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rwc {
    public static final rwc[] f = new rwc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final qwc e = new qwc(this);

    public rwc(int i) {
        this.a = i;
    }

    public final void a(uo9 uo9Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < uo9Var.getChildCount(); i++) {
            View childAt = uo9Var.getChildAt(i);
            long dialogId = childAt instanceof cm3 ? ((cm3) childAt).getDialogId() : childAt instanceof ewc ? ((ewc) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(dialogId));
                if (a2 != null && !a2.bot && !a2.self && !a2.contact && (userStatus = a2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-dialogId));
                if (hh2.T(N0) && !hh2.p0(N0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        qwc qwcVar = this.e;
        cn.r(qwcVar);
        cn.h3(qwcVar, 300L);
    }
}
