// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
