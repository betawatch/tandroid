// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n4a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs8 b;

    public /* synthetic */ n4a(qs8 qs8Var, byte b) {
        this.a = b;
        this.b = qs8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        qs8 qs8Var = this.b;
        switch (b) {
            case 0:
                ((y6a) qs8Var.b).i.post(new n6a(qs8Var, exc, (byte) 0));
                break;
            default:
                ((y6a) qs8Var.b).i.post(new n6a(qs8Var, exc, (byte) 1));
                break;
        }
    }
}
