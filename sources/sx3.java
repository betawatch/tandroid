// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ sx3(cxc cxcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(arrayList);
                break;
            default:
                if (cxcVar != null) {
                    cxcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
