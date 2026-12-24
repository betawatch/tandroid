// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ooc implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toc b;

    public /* synthetic */ ooc(toc tocVar, byte b) {
        this.a = b;
        this.b = tocVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        toc tocVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                tocVar.dismiss();
                break;
            default:
                tocVar.e2 = (String) obj;
                uva uvaVar = tocVar.l2;
                bm.r(uvaVar);
                bm.h3(uvaVar, 350L);
                break;
        }
    }
}
