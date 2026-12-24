// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ k25 c;

    public /* synthetic */ m3b(o6b o6bVar, k25 k25Var, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = k25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k25 k25Var = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                break;
            default:
                if (k25Var != null) {
                    k25Var.dismiss();
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                break;
        }
    }
}
