// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f26 b;
    public final /* synthetic */ ah8 c;

    public /* synthetic */ d26(f26 f26Var, ah8 ah8Var, byte b) {
        this.a = b;
        this.b = f26Var;
        this.c = ah8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah8 ah8Var = this.c;
        f26 f26Var = this.b;
        switch (b) {
            case 0:
                an.h3(new d26(f26Var, ah8Var, (byte) 1));
                break;
            default:
                f26Var.i = ah8Var.a;
                break;
        }
    }
}
