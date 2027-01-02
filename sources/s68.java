// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s68 extends u0a {
    public final /* synthetic */ v68 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s68(v68 v68Var, wh1 wh1Var) {
        super(wh1Var);
        this.e = v68Var;
    }

    @Override // u0a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
