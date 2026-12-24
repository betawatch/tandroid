// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ql7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ql7(pq7 pq7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, mv6 mv6Var, int i, long j2) {
        this.b = pq7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = mv6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                et7 et7Var = (et7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                eq7 eq7Var = (eq7) this.r;
                if (!zArr[0]) {
                    cn.g3(new mg(pq7Var, zArr, et7Var.P(j), r8, j2, i2, eq7Var, (byte) 3));
                    break;
                }
                break;
            default:
                pq7 pq7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                mv6 mv6Var = (mv6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] f2 = pq7Var2.getMessagesStorage().f2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        cn.g3(new nm7(pq7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new wn7(pq7Var2, updates_channeldifference, j3, chat, mv6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ ql7(pq7 pq7Var, boolean[] zArr, et7 et7Var, long j, Runnable[] runnableArr, long j2, int i, eq7 eq7Var) {
        this.b = pq7Var;
        this.f = zArr;
        this.h = et7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = eq7Var;
    }
}
