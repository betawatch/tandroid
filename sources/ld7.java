// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ld7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ld7(li7 li7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, vn6 vn6Var, int i, long j2) {
        this.b = li7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = vn6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                li7 li7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                zk7 zk7Var = (zk7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                zh7 zh7Var = (zh7) this.r;
                if (!zArr[0]) {
                    am.f3(new kf(li7Var, zArr, zk7Var.P(j), r8, j2, i2, zh7Var, (byte) 3));
                    break;
                }
                break;
            default:
                li7 li7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                vn6 vn6Var = (vn6) this.r;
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
                        long[] d2 = li7Var2.getMessagesStorage().d2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (d2 != null) {
                            sparseArray.put(tL_updateMessageID.id, d2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        am.f3(new af7(li7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new uf7(li7Var2, updates_channeldifference, j3, chat, vn6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ ld7(li7 li7Var, boolean[] zArr, zk7 zk7Var, long j, Runnable[] runnableArr, long j2, int i, zh7 zh7Var) {
        this.b = li7Var;
        this.f = zArr;
        this.h = zk7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = zh7Var;
    }
}
