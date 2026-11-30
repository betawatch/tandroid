// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hrb implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ hrb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        nzc nzcVar = (nzc) obj;
        switch (b) {
            case 0:
                if (nzcVar != null && z && xrb.Dm.add(str)) {
                    wrb wrbVar = xrb.I;
                    vrb i = wrbVar != null ? wrbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        xrb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (nzcVar != null && z && xrb.Dm.add(str)) {
                    wrb wrbVar2 = xrb.I;
                    srb srbVar = wrbVar2 != null ? wrbVar2.j0 : null;
                    if (srbVar != null && str.equals(srbVar.c)) {
                        xrb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
