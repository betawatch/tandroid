// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class haf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ naf b;

    public /* synthetic */ haf(naf nafVar, byte b) {
        this.a = b;
        this.b = nafVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        naf nafVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                nafVar.dismiss();
                break;
            default:
                nafVar.h2 = (String) obj;
                oca ocaVar = nafVar.o2;
                nm.r(ocaVar);
                nm.i3(ocaVar, 350L);
                break;
        }
    }
}
