// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ es3(vhc vhcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(arrayList);
                break;
            default:
                if (vhcVar != null) {
                    vhcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
