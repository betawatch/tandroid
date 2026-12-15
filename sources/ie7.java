// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ie7(ij7 ij7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, ro6 ro6Var, int i, long j2) {
        this.b = ij7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = ro6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ij7 ij7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                wl7 wl7Var = (wl7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                wi7 wi7Var = (wi7) this.r;
                if (!zArr[0]) {
                    bm.f3(new lf(ij7Var, zArr, wl7Var.P(j), r8, j2, i2, wi7Var, (byte) 3));
                    break;
                }
                break;
            default:
                ij7 ij7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                ro6 ro6Var = (ro6) this.r;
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
                        long[] e2 = ij7Var2.getMessagesStorage().e2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (e2 != null) {
                            sparseArray.put(tL_updateMessageID.id, e2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        bm.f3(new xf7(ij7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new rg7(ij7Var2, updates_channeldifference, j3, chat, ro6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ ie7(ij7 ij7Var, boolean[] zArr, wl7 wl7Var, long j, Runnable[] runnableArr, long j2, int i, wi7 wi7Var) {
        this.b = ij7Var;
        this.f = zArr;
        this.h = wl7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = wi7Var;
    }
}
