// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class d9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ e5d c;
    public final /* synthetic */ long d;

    public /* synthetic */ d9a(hba hbaVar, e5d e5dVar, long j, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = e5dVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        e5d e5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(e5dVar.message.id));
                hbaVar.getMessagesStorage().k2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(e5dVar.message.id));
                hbaVar.getMessagesStorage().k2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
