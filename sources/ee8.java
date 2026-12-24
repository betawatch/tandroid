// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ee8 extends zba {
    public final /* synthetic */ he8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee8(he8 he8Var, de8 de8Var) {
        super(de8Var);
        this.e = he8Var;
    }

    @Override // zba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
