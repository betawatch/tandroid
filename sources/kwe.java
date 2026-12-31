// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwe implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxe b;

    public /* synthetic */ kwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.s1 = ((Float) obj).floatValue();
                kxeVar.C0.invalidate();
                kxeVar.f1();
                break;
            case 1:
                kxeVar.a2 = (osd) obj;
                kxeVar.Z1 = true;
                kxeVar.v1(true);
                kxeVar.Y1 = false;
                break;
            default:
                kxeVar.g1((vh1) obj);
                break;
        }
    }
}
