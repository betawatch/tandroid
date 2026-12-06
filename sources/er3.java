// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class er3 implements Runnable {
    public final boolean a;
    public final gr5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public er3(int i, gr5 gr5Var) {
        this.a = i;
        this.b = gr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
