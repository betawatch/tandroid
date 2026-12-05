// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c74 extends d74 {
    public final a0c c;

    public c74(long j, a0c a0cVar) {
        super(j);
        this.c = a0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // d74
    public final String toString() {
        return super.toString() + this.c;
    }
}
