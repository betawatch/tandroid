// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t5c implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ t5c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        jgd jgdVar = (jgd) obj;
        switch (b) {
            case 0:
                if (jgdVar != null && z && j6c.vm.add(str)) {
                    i6c i6cVar = j6c.I;
                    h6c i = i6cVar != null ? i6cVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        j6c.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (jgdVar != null && z && j6c.vm.add(str)) {
                    i6c i6cVar2 = j6c.I;
                    e6c e6cVar = i6cVar2 != null ? i6cVar2.m0 : null;
                    if (e6cVar != null && str.equals(e6cVar.c)) {
                        j6c.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
