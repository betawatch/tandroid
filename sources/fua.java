// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rua b;

    public /* synthetic */ fua(rua ruaVar, byte b) {
        this.a = b;
        this.b = ruaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.j0();
                break;
            case 1:
                m31.u(ruaVar.getParentActivity(), xo6.M0(2131752077, null));
                break;
            default:
                ruaVar.c.j3.O(true);
                break;
        }
    }
}
