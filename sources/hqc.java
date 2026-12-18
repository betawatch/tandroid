// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ hqc(mqc mqcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.t0(bArr);
                break;
            default:
                mqcVar.E0();
                mqcVar.Y = bArr;
                mqcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                mqc mqcVar2 = new mqc(9, mqcVar.X);
                mqcVar2.N = mqcVar.N;
                mqcVar2.M = mqcVar.M;
                mqcVar.presentFragment(mqcVar2, true);
                break;
        }
    }
}
