// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cpf implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hpf b;

    public /* synthetic */ cpf(hpf hpfVar, byte b) {
        this.a = b;
        this.b = hpfVar;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        hpf hpfVar = this.b;
        switch (b) {
            case 0:
                hpfVar.c.setScaleX(f);
                hpfVar.c.setScaleY(f);
                break;
            default:
                hpfVar.T = f2;
                break;
        }
    }
}
