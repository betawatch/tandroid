// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                if (m1dVar != null && z && xtb.Dm.add(str)) {
                    wtb wtbVar = xtb.I;
                    vtb i = wtbVar != null ? wtbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        xtb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (m1dVar != null && z && xtb.Dm.add(str)) {
                    wtb wtbVar2 = xtb.I;
                    rtb rtbVar = wtbVar2 != null ? wtbVar2.j0 : null;
                    if (rtbVar != null && str.equals(rtbVar.c)) {
                        xtb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
