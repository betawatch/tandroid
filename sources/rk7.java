// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rk7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rk7(wp7 wp7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, dv6 dv6Var, int i, long j2) {
        this.b = wp7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = dv6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                wp7 wp7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                ms7 ms7Var = (ms7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                lp7 lp7Var = (lp7) this.r;
                if (!zArr[0]) {
                    an.h3(new lg(wp7Var, zArr, ms7Var.Q(j), r8, j2, i2, lp7Var, (byte) 3));
                    break;
                }
                break;
            default:
                wp7 wp7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                dv6 dv6Var = (dv6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        kbc kbcVar = (kbc) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] g2 = wp7Var2.getMessagesStorage().g2(kbcVar.random_id, -j3, null, kbcVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(kbcVar.id, g2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        an.h3(new nl7(wp7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new sm7(wp7Var2, updates_channeldifference, j3, chat, dv6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ rk7(wp7 wp7Var, boolean[] zArr, ms7 ms7Var, long j, Runnable[] runnableArr, long j2, int i, lp7 lp7Var) {
        this.b = wp7Var;
        this.f = zArr;
        this.h = ms7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = lp7Var;
    }
}
