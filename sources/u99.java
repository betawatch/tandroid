// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class u99 extends o6a {
    public final /* synthetic */ w99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u99(w99 w99Var, t99 t99Var) {
        super(t99Var);
        this.e = w99Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
