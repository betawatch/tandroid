// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6c implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ o6c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        ohd ohdVar = (ohd) obj;
        switch (b) {
            case 0:
                if (ohdVar != null && z && d7c.vm.add(str)) {
                    c7c c7cVar = d7c.I;
                    b7c i = c7cVar != null ? c7cVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        d7c.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (ohdVar != null && z && d7c.vm.add(str)) {
                    c7c c7cVar2 = d7c.I;
                    y6c y6cVar = c7cVar2 != null ? c7cVar2.m0 : null;
                    if (y6cVar != null && str.equals(y6cVar.c)) {
                        d7c.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
