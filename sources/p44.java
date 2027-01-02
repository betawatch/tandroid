// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p44 extends q44 {
    public final vze c;

    public p44(long j, vze vzeVar) {
        super(j);
        this.c = vzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // q44
    public final String toString() {
        return super.toString() + this.c;
    }
}
