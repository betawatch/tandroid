// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k74 extends l74 {
    public final b1c c;

    public k74(long j, b1c b1cVar) {
        super(j);
        this.c = b1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // l74
    public final String toString() {
        return super.toString() + this.c;
    }
}
