// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class op7 {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public int f;
    public int g;

    public op7(int i, long j) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = -1;
        this.a = i;
        this.b = j;
        if (this.c || this.d) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.c = true;
        t5d t5dVar = new t5d();
        t5dVar.user_id = kq7.w1(i).s1(j);
        t5dVar.max_id = arrayList.isEmpty() ? 0L : ((TLRPC.Chat) w50.g(1, arrayList)).id;
        t5dVar.limit = isEmpty ? 15 : 30;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(t5dVar, new wl1((Object) this, (Object) r7, isEmpty, (byte) 10));
        this.f = sendRequest;
        int[] iArr = {sendRequest};
    }
}
