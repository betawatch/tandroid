// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class s73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a73 b;
    public final /* synthetic */ r45 c;

    public /* synthetic */ s73(a73 a73Var, r45 r45Var, byte b) {
        this.a = b;
        this.b = a73Var;
        this.c = r45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a73 a73Var = this.b;
        switch (b) {
            case 0:
                a73Var.v(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new q45("No provider data returned", (byte) 2);
                }
                a73Var.v(obj);
                break;
            default:
                a73Var.v(obj);
                break;
        }
    }
}
