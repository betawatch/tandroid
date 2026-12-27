// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvb b;

    public /* synthetic */ te1(cvb cvbVar, byte b) {
        this.a = b;
        this.b = cvbVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        cvb cvbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                cvbVar.setPeriod(num.intValue());
                qhe qheVar = cvbVar.E1;
                if (qheVar != null) {
                    qheVar.a(num);
                    break;
                }
                break;
            default:
                qhe qheVar2 = cvbVar.F1;
                if (qheVar2 != null) {
                    qheVar2.a(num);
                    break;
                }
                break;
        }
    }
}
