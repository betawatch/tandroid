// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gb1 extends lb1 {
    public final /* synthetic */ hb1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb1(hb1 hb1Var, int i) {
        super(i);
        this.i0 = hb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.i0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.i0.dismiss();
    }
}
