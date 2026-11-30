// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kp3 implements Runnable {
    public final boolean a;
    public final ap5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public kp3(int i, ap5 ap5Var) {
        this.a = i;
        this.b = ap5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
