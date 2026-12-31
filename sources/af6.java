// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class af6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public /* synthetic */ af6(byte b, long j, String str) {
        this.a = b;
        this.b = str;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                long[] jArr = (long[]) cf6.j.get(str);
                if (jArr != null) {
                    jArr[1] = j;
                    break;
                }
                break;
            default:
                long[] jArr2 = (long[]) cf6.j.get(str);
                if (jArr2 != null) {
                    jArr2[0] = j;
                }
                cf6.n();
                break;
        }
    }
}
