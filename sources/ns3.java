// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ns3 implements Runnable {
    public final boolean a;
    public final ot5 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ns3(int i, ot5 ot5Var) {
        this.a = i;
        this.b = ot5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
