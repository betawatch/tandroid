// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bge implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gge b;

    public /* synthetic */ bge(gge ggeVar, byte b) {
        this.a = b;
        this.b = ggeVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        gge ggeVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ggeVar.dismiss();
                break;
            default:
                ggeVar.h2 = (String) obj;
                d3b d3bVar = ggeVar.o2;
                an.r(d3bVar);
                an.i3(d3bVar, 350L);
                break;
        }
    }
}
