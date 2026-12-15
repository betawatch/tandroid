// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ pxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        z5d z5dVar = (z5d) obj;
        switch (b) {
            case 0:
                if (z5dVar != null && z && eyb.vm.add(str)) {
                    dyb dybVar = eyb.I;
                    cyb i = dybVar != null ? dybVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        eyb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (z5dVar != null && z && eyb.vm.add(str)) {
                    dyb dybVar2 = eyb.I;
                    zxb zxbVar = dybVar2 != null ? dybVar2.j0 : null;
                    if (zxbVar != null && str.equals(zxbVar.c)) {
                        eyb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
