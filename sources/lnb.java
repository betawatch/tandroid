// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lnb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ onb b;

    public /* synthetic */ lnb(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 0:
                onbVar.u = false;
                onbVar.w = true;
                v18.f(onbVar.c).k(v18.C5, onbVar, Boolean.FALSE);
                break;
            case 1:
                onbVar.z = false;
                break;
            case 2:
                onbVar.k.clear();
                onbVar.d(true);
                break;
            default:
                v18.f(onbVar.c).k(v18.C5, onbVar);
                break;
        }
    }
}
