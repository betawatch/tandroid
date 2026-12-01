// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msb implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ msb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        q0d q0dVar = (q0d) obj;
        switch (b) {
            case 0:
                if (q0dVar != null && z && ctb.Dm.add(str)) {
                    btb btbVar = ctb.I;
                    atb i = btbVar != null ? btbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        ctb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (q0dVar != null && z && ctb.Dm.add(str)) {
                    btb btbVar2 = ctb.I;
                    xsb xsbVar = btbVar2 != null ? btbVar2.j0 : null;
                    if (xsbVar != null && str.equals(xsbVar.c)) {
                        ctb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
