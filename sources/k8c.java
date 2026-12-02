// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;
    public final /* synthetic */ String c;

    public /* synthetic */ k8c(ohc ohcVar, String str, byte b) {
        this.a = b;
        this.b = ohcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                ohcVar.a(null, str);
                break;
            case 2:
                ohcVar.a(null, str);
                break;
            default:
                ohcVar.a(null, str);
                break;
        }
    }
}
