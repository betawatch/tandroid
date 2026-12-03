// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
