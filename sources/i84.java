// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i84 extends j84 {
    public final uqe c;

    public i84(long j, uqe uqeVar) {
        super(j);
        this.c = uqeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // j84
    public final String toString() {
        return super.toString() + this.c;
    }
}
