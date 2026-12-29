// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ifa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ wyc c;
    public final /* synthetic */ long d;

    public /* synthetic */ ifa(oha ohaVar, wyc wycVar, long j, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = wycVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wyc wycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(wycVar.message.id));
                ohaVar.getMessagesStorage().k2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(wycVar.message.id));
                ohaVar.getMessagesStorage().k2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
