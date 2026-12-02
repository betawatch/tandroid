// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
