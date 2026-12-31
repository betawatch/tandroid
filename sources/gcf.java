// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gcf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcf b;
    public final /* synthetic */ String c;

    public /* synthetic */ gcf(hcf hcfVar, String str, byte b) {
        this.a = b;
        this.b = hcfVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hcf hcfVar = this.b;
        switch (b) {
            case 0:
                hcfVar.k0(str);
                break;
            default:
                if (str.equals(hcfVar.f) && !hcfVar.isFinishing()) {
                    hcfVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
