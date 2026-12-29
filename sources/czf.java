// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class czf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzf b;

    public /* synthetic */ czf(dzf dzfVar, byte b) {
        this.a = b;
        this.b = dzfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        dzf dzfVar = this.b;
        fzf fzfVar = (fzf) obj;
        switch (b) {
            case 0:
                dzfVar.l = null;
                dzfVar.i = true;
                e5d e5dVar = dzfVar.j;
                if (e5dVar != null) {
                    fzf.o(e5dVar);
                }
                dzfVar.j = fzfVar.c;
                dzfVar.c();
                break;
            default:
                dzfVar.l = null;
                dzfVar.i = true;
                e5d e5dVar2 = dzfVar.j;
                if (e5dVar2 != null) {
                    fzf.o(e5dVar2);
                }
                dzfVar.j = fzfVar.c;
                dzfVar.c();
                break;
        }
    }
}
