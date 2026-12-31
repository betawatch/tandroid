// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yjf c;

    public /* synthetic */ sf9(l0b l0bVar, boolean[] zArr, yjf yjfVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = yjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && yjfVar != null) {
                    zArr[0] = true;
                    yjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && yjfVar != null) {
                    zArr[0] = true;
                    yjfVar.a(Boolean.TRUE);
                }
                pm.i3(new uj6((byte) 21), 220L);
                break;
            default:
                if (!zArr[0] && yjfVar != null) {
                    yjfVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sf9(byte b, yjf yjfVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = yjfVar;
    }
}
