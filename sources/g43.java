// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class g43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k43 b;
    public final /* synthetic */ o33 c;

    public /* synthetic */ g43(k43 k43Var, o33 o33Var, byte b) {
        this.a = b;
        this.b = k43Var;
        this.c = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        k43 k43Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = k43Var.f;
                if (a53Var != null) {
                    a53Var.M(obj);
                    return;
                } else {
                    by5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = k43Var.f;
                if (a53Var2 == null) {
                    by5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new n33("No provider data returned", (byte) 2);
                }
                a53Var2.M(obj);
                return;
        }
    }
}
