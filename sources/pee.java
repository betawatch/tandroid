// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pee implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uee b;

    public /* synthetic */ pee(uee ueeVar, byte b) {
        this.a = b;
        this.b = ueeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        uee ueeVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ueeVar.dismiss();
                break;
            default:
                ueeVar.h2 = (String) obj;
                e2b e2bVar = ueeVar.o2;
                an.r(e2bVar);
                an.i3(e2bVar, 350L);
                break;
        }
    }
}
