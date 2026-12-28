// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lie implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ lie(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        qsf qsfVar = (qsf) obj;
        switch (b) {
            case 0:
                if (qsfVar != null && z && aje.vm.add(str)) {
                    zie zieVar = aje.I;
                    yie i = zieVar != null ? zieVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        aje.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (qsfVar != null && z && aje.vm.add(str)) {
                    zie zieVar2 = aje.I;
                    vie vieVar = zieVar2 != null ? zieVar2.m0 : null;
                    if (vieVar != null && str.equals(vieVar.c)) {
                        aje.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
