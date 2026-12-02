// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ua1 extends za1 {
    public final /* synthetic */ va1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua1(va1 va1Var, int i) {
        super(i);
        this.i0 = va1Var;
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
