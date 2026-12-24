// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tv3 implements Runnable {
    public final boolean a;
    public final lz5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public tv3(int i, lz5 lz5Var) {
        this.a = i;
        this.b = lz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
