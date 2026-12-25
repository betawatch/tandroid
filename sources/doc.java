// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class doc implements ec6, dc6 {
    public final /* synthetic */ yoc a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ u41 c;
    public final /* synthetic */ qt2 d;

    public /* synthetic */ doc(yoc yocVar, qh7 qh7Var, u41 u41Var, qt2 qt2Var) {
        this.a = yocVar;
        this.b = qh7Var;
        this.c = u41Var;
        this.d = qt2Var;
    }

    @Override // ec6
    public final void a(String str) {
        cn.g3(new web(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // dc6
    public final void j(Exception exc) {
        cn.g3(new bab(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
