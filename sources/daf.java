// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class daf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;
    public final /* synthetic */ String c;

    public /* synthetic */ daf(rjf rjfVar, String str, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a(str, Boolean.FALSE);
                break;
            case 1:
                rjfVar.a(null, str);
                break;
            case 2:
                rjfVar.a(null, str);
                break;
            default:
                rjfVar.a(null, str);
                break;
        }
    }
}
