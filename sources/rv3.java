// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rv3 implements Runnable {
    public final boolean a;
    public final hz5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public rv3(int i, hz5 hz5Var) {
        this.a = i;
        this.b = hz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
