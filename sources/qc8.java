// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qc8 extends eaa {
    public final /* synthetic */ tc8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc8(tc8 tc8Var, pc8 pc8Var) {
        super(pc8Var);
        this.e = tc8Var;
    }

    @Override // eaa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
