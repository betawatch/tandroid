// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class eq3 implements Runnable {
    public final boolean a;
    public final so5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public eq3(int i, so5 so5Var) {
        this.a = i;
        this.b = so5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
