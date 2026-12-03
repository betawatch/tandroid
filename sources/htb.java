// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class htb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ htb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        m1d m1dVar = (m1d) obj;
        switch (b) {
            case 0:
                if (m1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar = wtb.I;
                    utb i = vtbVar != null ? vtbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        wtb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (m1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar2 = wtb.I;
                    rtb rtbVar = vtbVar2 != null ? vtbVar2.j0 : null;
                    if (rtbVar != null && str.equals(rtbVar.c)) {
                        wtb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
