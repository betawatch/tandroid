// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kf7 {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public int f;
    public int g;

    public kf7(int i, long j) {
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
        r9e r9eVar = new r9e();
        r9eVar.user_id = gg7.w1(i).s1(j);
        r9eVar.max_id = arrayList.isEmpty() ? 0L : ((iqb) c50.g(1, arrayList)).id;
        r9eVar.limit = isEmpty ? 15 : 30;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(r9eVar, new vj1((Object) this, (Object) r7, isEmpty, (byte) 10));
        this.f = sendRequest;
        int[] iArr = {sendRequest};
    }
}
