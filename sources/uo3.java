// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ yjf c;

    public /* synthetic */ uo3(yjf yjfVar, String str) {
        this.c = yjfVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yjfVar.a(str);
                break;
            default:
                pm.h3(new e49(yjfVar, r39.c(str, pm.M(240.0f), x54.c, 0.75f, null), (byte) 9));
                break;
        }
    }

    public /* synthetic */ uo3(String str, yjf yjfVar) {
        this.b = str;
        this.c = yjfVar;
    }
}
