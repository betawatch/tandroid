// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sma implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqa b;

    public /* synthetic */ sma(bqa bqaVar, byte b) {
        this.a = b;
        this.b = bqaVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        r3a r3aVar;
        byte b = this.a;
        bqa bqaVar = this.b;
        gdb gdbVar = (gdb) obj;
        switch (b) {
            case 0:
                bqaVar.getClass();
                r3aVar = new r3a(bqaVar, gdbVar, (byte) 20);
                break;
            default:
                int[] iArr = bqa.v2;
                r3aVar = new r3a(bqaVar, gdbVar, (byte) 20);
                break;
        }
        pl.f3(r3aVar, 100L);
    }
}
