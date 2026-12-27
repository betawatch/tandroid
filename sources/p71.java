// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r71 b;
    public final /* synthetic */ q71 c;

    public /* synthetic */ p71(r71 r71Var, q71 q71Var, byte b) {
        this.a = b;
        this.b = r71Var;
        this.c = q71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        q71 q71Var = this.c;
        r71 r71Var = this.b;
        switch (b) {
            case 0:
                r71Var.a.post(new p71(r71Var, q71Var, b2));
                break;
            default:
                r71Var.f0 = false;
                zb2 zb2Var = r71Var.a;
                zb2Var.getMessageObject().N0 = true;
                q71Var.f.clear();
                zb2Var.invalidate();
                break;
        }
    }
}
