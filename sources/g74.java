// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g74 extends h74 {
    public final h0c c;

    public g74(long j, h0c h0cVar) {
        super(j);
        this.c = h0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // h74
    public final String toString() {
        return super.toString() + this.c;
    }
}
