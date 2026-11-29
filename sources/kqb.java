// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqb implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ kqb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        fyc fycVar = (fyc) obj;
        switch (b) {
            case 0:
                if (fycVar != null && z && brb.Dm.add(str)) {
                    arb arbVar = brb.I;
                    zqb i = arbVar != null ? arbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        brb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (fycVar != null && z && brb.Dm.add(str)) {
                    arb arbVar2 = brb.I;
                    vqb vqbVar = arbVar2 != null ? arbVar2.j0 : null;
                    if (vqbVar != null && str.equals(vqbVar.c)) {
                        brb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
