// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ osb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        r0d r0dVar = (r0d) obj;
        switch (b) {
            case 0:
                if (r0dVar != null && z && etb.Dm.add(str)) {
                    dtb dtbVar = etb.I;
                    ctb i = dtbVar != null ? dtbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        etb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (r0dVar != null && z && etb.Dm.add(str)) {
                    dtb dtbVar2 = etb.I;
                    zsb zsbVar = dtbVar2 != null ? dtbVar2.j0 : null;
                    if (zsbVar != null && str.equals(zsbVar.c)) {
                        etb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
