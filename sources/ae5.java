// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ae5 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;

    public /* synthetic */ ae5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a((re5) obj, (String) obj2);
                break;
            default:
                jheVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
