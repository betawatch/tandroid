// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am0 implements yl0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atb b;

    public /* synthetic */ am0(atb atbVar, byte b) {
        this.a = b;
        this.b = atbVar;
    }

    @Override // yl0
    public final int m(atb atbVar, boolean z) {
        byte b = this.a;
        atb atbVar2 = this.b;
        switch (b) {
            case 0:
                if (izd.d(dgc.t0, atbVar2)) {
                    return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.Je, atbVar));
                }
                return yn2.o(etb.v0(etb.Je, atbVar), or7.d4);
            case 1:
                if (izd.d(dgc.t0, atbVar2)) {
                    return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.Te, atbVar));
                }
                return yn2.o(etb.v0(z ? etb.s8 : etb.Te, atbVar), or7.d4);
            default:
                if (izd.d(dgc.t0, atbVar2)) {
                    return etb.p1(mb6.e(262144) ? 0.85f : 0.76f, etb.v0(etb.Te, atbVar));
                }
                return yn2.o(etb.v0(z ? etb.s8 : etb.Te, atbVar), or7.d4);
        }
    }
}
