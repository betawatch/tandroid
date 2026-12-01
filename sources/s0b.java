// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s0b implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ j2b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vhc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ vhc f;

    public /* synthetic */ s0b(j2b j2bVar, int i, vhc vhcVar, boolean[] zArr, vhc vhcVar2) {
        this.b = j2bVar;
        this.c = i;
        this.d = vhcVar;
        this.e = zArr;
        this.f = vhcVar2;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        vhc vhcVar = this.f;
        boolean[] zArr = this.e;
        vhc vhcVar2 = this.d;
        int i = this.c;
        j2b j2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    j2bVar.P();
                }
                if (vhcVar2 != null) {
                    vhcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    j2bVar.P();
                }
                if (vhcVar2 != null) {
                    vhcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (vhcVar != null) {
                    vhcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s0b(j2b j2bVar, boolean[] zArr, int i, vhc vhcVar, vhc vhcVar2) {
        this.b = j2bVar;
        this.e = zArr;
        this.c = i;
        this.d = vhcVar;
        this.f = vhcVar2;
    }
}
