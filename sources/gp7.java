// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getCommonChats;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gp7 {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public int f;
    public int g;

    public gp7(int i, long j) {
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
        TLMethod_messages_getCommonChats tLMethod_messages_getCommonChats = new TLMethod_messages_getCommonChats();
        tLMethod_messages_getCommonChats.user_id = cq7.w1(i).s1(j);
        tLMethod_messages_getCommonChats.max_id = arrayList.isEmpty() ? 0L : ((TLRPC.Chat) y50.g(1, arrayList)).id;
        tLMethod_messages_getCommonChats.limit = isEmpty ? 15 : 30;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getCommonChats, new am1((Object) this, (Object) r7, isEmpty, (byte) 10));
        this.f = sendRequest;
        int[] iArr = {sendRequest};
    }
}
