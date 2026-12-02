// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gi1 extends o6a {
    public final /* synthetic */ xi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(xi1 xi1Var, fi1 fi1Var) {
        super(fi1Var);
        this.e = xi1Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
