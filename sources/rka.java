// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cla b;

    public /* synthetic */ rka(cla claVar, byte b) {
        this.a = b;
        this.b = claVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cla claVar = this.b;
        switch (b) {
            case 0:
                claVar.d0();
                break;
            case 1:
                v11.u(claVar.getParentActivity(), ki6.M0(2131752113, null));
                break;
            default:
                claVar.c.h3.O(true);
                break;
        }
    }
}
