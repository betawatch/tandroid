// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ dwc c;
    public final /* synthetic */ long d;

    public /* synthetic */ pda(vfa vfaVar, dwc dwcVar, long j, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = dwcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        dwc dwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(dwcVar.message.id));
                vfaVar.getMessagesStorage().j2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(dwcVar.message.id));
                vfaVar.getMessagesStorage().j2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
