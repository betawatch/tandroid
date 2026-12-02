// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ue(vhc vhcVar, long j, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(Long.valueOf(j));
                break;
            default:
                vhcVar.a(Long.valueOf(j));
                break;
        }
    }
}
