// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ rxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        b6d b6dVar = (b6d) obj;
        switch (b) {
            case 0:
                if (b6dVar != null && z && gyb.vm.add(str)) {
                    fyb fybVar = gyb.I;
                    eyb i = fybVar != null ? fybVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        gyb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (b6dVar != null && z && gyb.vm.add(str)) {
                    fyb fybVar2 = gyb.I;
                    byb bybVar = fybVar2 != null ? fybVar2.j0 : null;
                    if (bybVar != null && str.equals(bybVar.c)) {
                        gyb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
