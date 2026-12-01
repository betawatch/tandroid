// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
