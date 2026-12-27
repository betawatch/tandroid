// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ bdc c;
    public final /* synthetic */ long d;

    public /* synthetic */ qna(wpa wpaVar, bdc bdcVar, long j, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = bdcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bdc bdcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(bdcVar.message.id));
                wpaVar.getMessagesStorage().j2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(bdcVar.message.id));
                wpaVar.getMessagesStorage().j2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
