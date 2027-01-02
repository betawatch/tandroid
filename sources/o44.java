// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o44 extends q44 {
    public final rb1 c;
    public final /* synthetic */ s44 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o44(s44 s44Var, long j, rb1 rb1Var) {
        super(j);
        this.d = s44Var;
        this.c = rb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // q44
    public final String toString() {
        return super.toString() + this.c;
    }
}
