// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ed1 extends jd1 {
    public final /* synthetic */ fd1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed1(fd1 fd1Var, int i) {
        super(i);
        this.l0 = fd1Var;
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
