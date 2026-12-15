// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxb implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ nxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        x5d x5dVar = (x5d) obj;
        switch (b) {
            case 0:
                if (x5dVar != null && z && cyb.vm.add(str)) {
                    byb bybVar = cyb.I;
                    ayb i = bybVar != null ? bybVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        cyb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (x5dVar != null && z && cyb.vm.add(str)) {
                    byb bybVar2 = cyb.I;
                    xxb xxbVar = bybVar2 != null ? bybVar2.j0 : null;
                    if (xxbVar != null && str.equals(xxbVar.c)) {
                        cyb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
