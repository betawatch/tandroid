// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tvb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ tvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        u3d u3dVar = (u3d) obj;
        switch (b) {
            case 0:
                if (u3dVar != null && z && jwb.Bm.add(str)) {
                    iwb iwbVar = jwb.I;
                    hwb i = iwbVar != null ? iwbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        jwb.u1(true);
                        break;
                    }
                }
                break;
            default:
                if (u3dVar != null && z && jwb.Bm.add(str)) {
                    iwb iwbVar2 = jwb.I;
                    dwb dwbVar = iwbVar2 != null ? iwbVar2.j0 : null;
                    if (dwbVar != null && str.equals(dwbVar.c)) {
                        jwb.u1(true);
                        break;
                    }
                }
                break;
        }
    }
}
