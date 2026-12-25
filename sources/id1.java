// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class id1 extends nd1 {
    public final /* synthetic */ jd1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id1(jd1 jd1Var, int i) {
        super(i);
        this.l0 = jd1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.l0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.l0.dismiss();
    }
}
