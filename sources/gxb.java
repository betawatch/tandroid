// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxb implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ gxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        n5d n5dVar = (n5d) obj;
        switch (b) {
            case 0:
                if (n5dVar != null && z && vxb.vm.add(str)) {
                    uxb uxbVar = vxb.I;
                    txb i = uxbVar != null ? uxbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        vxb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (n5dVar != null && z && vxb.vm.add(str)) {
                    uxb uxbVar2 = vxb.I;
                    qxb qxbVar = uxbVar2 != null ? uxbVar2.j0 : null;
                    if (qxbVar != null && str.equals(qxbVar.c)) {
                        vxb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
