// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hb1 extends mb1 {
    public final /* synthetic */ ib1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb1(ib1 ib1Var, int i) {
        super(i);
        this.i0 = ib1Var;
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
