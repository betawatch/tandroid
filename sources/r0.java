// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r0 extends o6a {
    public final /* synthetic */ s0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, q0 q0Var) {
        super(q0Var);
        this.e = s0Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.Z1 = null;
    }
}
