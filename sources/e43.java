// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class e43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k43 b;

    public /* synthetic */ e43(k43 k43Var, byte b) {
        this.a = b;
        this.b = k43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k43 k43Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = k43Var.f;
                if (a53Var != null) {
                    a53Var.M(new n33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    by5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = k43Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(new n33("No provider data returned.", (byte) 2));
                    return;
                } else {
                    by5.e("callback");
                    throw null;
                }
        }
    }
}
