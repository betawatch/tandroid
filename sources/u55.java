// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u55 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;

    public /* synthetic */ u55(jic jicVar, byte b) {
        this.a = b;
        this.b = jicVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a((n65) obj, (String) obj2);
                break;
            default:
                jicVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
