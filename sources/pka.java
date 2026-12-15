// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ala b;

    public /* synthetic */ pka(ala alaVar, byte b) {
        this.a = b;
        this.b = alaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ala alaVar = this.b;
        switch (b) {
            case 0:
                alaVar.d0();
                break;
            case 1:
                v11.u(alaVar.getParentActivity(), ii6.M0(2131752113, null));
                break;
            default:
                alaVar.c.h3.O(true);
                break;
        }
    }
}
