// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class b74 extends d74 {
    public final vb1 c;
    public final /* synthetic */ f74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b74(f74 f74Var, long j, vb1 vb1Var) {
        super(j);
        this.d = f74Var;
        this.c = vb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // d74
    public final String toString() {
        return super.toString() + this.c;
    }
}
