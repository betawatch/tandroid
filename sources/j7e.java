// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7e implements zb6, yb6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ jhe c;

    public /* synthetic */ j7e(jhe jheVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = jheVar;
    }

    @Override // zb6
    public final void a(String str) {
        a8e.z0(this.a, str, this.b, this.c);
    }

    @Override // yb6
    public final void n(Exception exc) {
        a8e.z0(this.a, "en", this.b, this.c);
    }
}
