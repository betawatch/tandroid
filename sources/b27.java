// default package

import android.util.LongSparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b27 extends ih0 {
    public static final b27[] b = new b27[4];
    public final LongSparseArray a;

    public b27(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static b27 a(int i) {
        b27 b27Var;
        b27[] b27VarArr = b;
        b27 b27Var2 = b27VarArr[i];
        if (b27Var2 != null) {
            return b27Var2;
        }
        synchronized (b27.class) {
            b27Var = b27VarArr[i];
            if (b27Var == null) {
                b27Var = new b27(i);
                b27VarArr[i] = b27Var;
            }
        }
        return b27Var;
    }

    public final void b(x5d x5dVar) {
        long j = -n57.G1(x5dVar.peer);
        this.a.put(j, null);
        nlb P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = x5dVar.requests_pending;
            P0.recent_requesters = x5dVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().U1(P0, false);
            jq7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(jq7.V, P0, 0, bool, bool);
        }
    }
}
