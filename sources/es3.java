// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
