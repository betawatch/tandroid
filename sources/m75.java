// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m75 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;

    public /* synthetic */ m75(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.a((g85) obj, (String) obj2);
                break;
            default:
                qkcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
