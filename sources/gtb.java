// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gtb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ gtb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        l1d l1dVar = (l1d) obj;
        switch (b) {
            case 0:
                if (l1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar = wtb.I;
                    utb i = vtbVar != null ? vtbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        wtb.s1(true);
                        break;
                    }
                }
                break;
            default:
                if (l1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar2 = wtb.I;
                    qtb qtbVar = vtbVar2 != null ? vtbVar2.j0 : null;
                    if (qtbVar != null && str.equals(qtbVar.c)) {
                        wtb.s1(true);
                        break;
                    }
                }
                break;
        }
    }
}
