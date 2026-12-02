// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dxc implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;

    public /* synthetic */ dxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.c.setScaleX(f);
                jxcVar.c.setScaleY(f);
                break;
            default:
                jxcVar.Q = f2;
                break;
        }
    }
}
