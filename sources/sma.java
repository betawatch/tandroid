// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;
    public final /* synthetic */ int c;

    public /* synthetic */ sma(oqa oqaVar, int i, byte b) {
        this.a = b;
        this.b = oqaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.Y0(i, oqaVar.m1, oqaVar.y1);
                break;
            case 1:
                oqaVar.r1(i, false);
                break;
            case 2:
                oqaVar.s1(i);
                break;
            case 3:
                oqaVar.Z0(i, oqaVar.m1, oqaVar.y1);
                break;
            default:
                oqaVar.s1(i);
                break;
        }
    }
}
