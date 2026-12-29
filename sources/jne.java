// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jne implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ooe b;

    public /* synthetic */ jne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.s1 = ((Float) obj).floatValue();
                ooeVar.C0.invalidate();
                ooeVar.f1();
                break;
            case 1:
                ooeVar.a2 = (ujd) obj;
                ooeVar.Z1 = true;
                ooeVar.v1(true);
                ooeVar.Y1 = false;
                break;
            default:
                ooeVar.g1((ki1) obj);
                break;
        }
    }
}
