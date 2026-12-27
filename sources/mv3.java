// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mv3 implements Runnable {
    public final boolean a;
    public final az5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public mv3(int i, az5 az5Var) {
        this.a = i;
        this.b = az5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
