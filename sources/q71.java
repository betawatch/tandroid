// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s71 b;
    public final /* synthetic */ r71 c;

    public /* synthetic */ q71(s71 s71Var, r71 r71Var, byte b) {
        this.a = b;
        this.b = s71Var;
        this.c = r71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        r71 r71Var = this.c;
        s71 s71Var = this.b;
        switch (b) {
            case 0:
                s71Var.a.post(new q71(s71Var, r71Var, b2));
                break;
            default:
                s71Var.f0 = false;
                ac2 ac2Var = s71Var.a;
                ac2Var.getMessageObject().N0 = true;
                r71Var.f.clear();
                ac2Var.invalidate();
                break;
        }
    }
}
