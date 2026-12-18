// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ouc implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tuc b;

    public /* synthetic */ ouc(tuc tucVar, byte b) {
        this.a = b;
        this.b = tucVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        tuc tucVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                tucVar.dismiss();
                break;
            default:
                tucVar.h2 = (String) obj;
                x1b x1bVar = tucVar.o2;
                cm.r(x1bVar);
                cm.g3(x1bVar, 350L);
                break;
        }
    }
}
