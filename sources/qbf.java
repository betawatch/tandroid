// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qbf implements p06, o06 {
    public final /* synthetic */ fcf a;
    public final /* synthetic */ i0d b;
    public final /* synthetic */ kci c;

    public /* synthetic */ qbf(fcf fcfVar, i0d i0dVar, kci kciVar) {
        this.a = fcfVar;
        this.b = i0dVar;
        this.c = kciVar;
    }

    @Override // p06
    public final void a(String str) {
        pm.h3(new fqa((Object) this.a, (Object) this.b, str, (Object) this.c, (byte) 20));
    }

    @Override // o06
    public final void k(Exception exc) {
        pm.h3(new r2b((Object) this.a, (Object) this.b, (Object) this.c, (byte) 22));
    }
}
