// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gfc {
    public static final gfc[] f = new gfc[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ffc e = new ffc(this);

    public gfc(int i) {
        this.a = i;
    }

    public final void a(ra9 ra9Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < ra9Var.getChildCount(); i++) {
            View childAt = ra9Var.getChildAt(i);
            long dialogId = childAt instanceof ag3 ? ((ag3) childAt).getDialogId() : childAt instanceof tec ? ((tec) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(dialogId));
                if (X1 != null && !X1.bot && !X1.self && !X1.contact && (userStatus = X1.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-dialogId));
                if (gd2.T(M0) && !gd2.p0(M0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        ffc ffcVar = this.e;
        hl.r(ffcVar);
        hl.e3(ffcVar, 300L);
    }
}
