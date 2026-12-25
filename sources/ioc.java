// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ioc implements ec6, dc6 {
    public final /* synthetic */ yoc a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ioc(yoc yocVar, qh7 qh7Var, long j, int i) {
        this.a = yocVar;
        this.b = qh7Var;
        this.c = j;
        this.d = i;
    }

    @Override // ec6
    public final void a(String str) {
        cn.g3(new eoc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // dc6
    public final void j(Exception exc) {
        cn.g3(new vk7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
