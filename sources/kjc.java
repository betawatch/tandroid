// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kjc implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pjc b;

    public /* synthetic */ kjc(pjc pjcVar, byte b) {
        this.a = b;
        this.b = pjcVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        pjc pjcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                pjcVar.dismiss();
                break;
            default:
                pjcVar.e2 = (String) obj;
                jra jraVar = pjcVar.l2;
                ul.r(jraVar);
                ul.f3(jraVar, 350L);
                break;
        }
    }
}
