// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class joc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;
    public final /* synthetic */ String c;

    public /* synthetic */ joc(dyc dycVar, String str, byte b) {
        this.a = b;
        this.b = dycVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a(str, Boolean.FALSE);
                break;
            case 1:
                dycVar.a(null, str);
                break;
            case 2:
                dycVar.a(null, str);
                break;
            default:
                dycVar.a(null, str);
                break;
        }
    }
}
