// default package

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jd7 extends ii0 {
    public static final jd7[] b = new jd7[4];
    public final LongSparseArray a;

    public jd7(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static jd7 a(int i) {
        jd7 jd7Var;
        jd7[] jd7VarArr = b;
        jd7 jd7Var2 = jd7VarArr[i];
        if (jd7Var2 != null) {
            return jd7Var2;
        }
        synchronized (jd7.class) {
            jd7Var = jd7VarArr[i];
            if (jd7Var == null) {
                jd7Var = new jd7(i);
                jd7VarArr[i] = jd7Var;
            }
        }
        return jd7Var;
    }

    public final void b(icc iccVar) {
        long j = -hh7.F1(iccVar.peer);
        this.a.put(j, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = iccVar.requests_pending;
            P0.recent_requesters = iccVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().T1(P0, false);
            q28 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(q28.V, P0, 0, bool, bool);
        }
    }
}
