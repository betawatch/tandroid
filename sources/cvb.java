// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cvb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ cvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        j3d j3dVar = (j3d) obj;
        switch (b) {
            case 0:
                if (j3dVar != null && z && svb.Bm.add(str)) {
                    rvb rvbVar = svb.I;
                    qvb i = rvbVar != null ? rvbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        svb.u1(true);
                        break;
                    }
                }
                break;
            default:
                if (j3dVar != null && z && svb.Bm.add(str)) {
                    rvb rvbVar2 = svb.I;
                    mvb mvbVar = rvbVar2 != null ? rvbVar2.j0 : null;
                    if (mvbVar != null && str.equals(mvbVar.c)) {
                        svb.u1(true);
                        break;
                    }
                }
                break;
        }
    }
}
