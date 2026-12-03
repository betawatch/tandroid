// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t55 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;

    public /* synthetic */ t55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a((m65) obj, (String) obj2);
                break;
            default:
                jicVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
