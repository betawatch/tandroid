// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class t1f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;
    public final /* synthetic */ String c;

    public /* synthetic */ t1f(nbf nbfVar, String str, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a(str, Boolean.FALSE);
                break;
            case 1:
                nbfVar.a(null, str);
                break;
            case 2:
                nbfVar.a(null, str);
                break;
            default:
                nbfVar.a(null, str);
                break;
        }
    }
}
