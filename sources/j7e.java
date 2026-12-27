// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class j7e implements xb6, wb6 {
    public final /* synthetic */ z7e a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ j7e(z7e z7eVar, hh7 hh7Var, long j, int i) {
        this.a = z7eVar;
        this.b = hh7Var;
        this.c = j;
        this.d = i;
    }

    @Override // xb6
    public final void a(String str) {
        an.h3(new f7e(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // wb6
    public final void n(Exception exc) {
        an.h3(new kk7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
