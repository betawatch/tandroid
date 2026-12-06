// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sac implements q36, p36 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ fkc c;

    public /* synthetic */ sac(fkc fkcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = fkcVar;
    }

    @Override // q36
    public final void a(String str) {
        jbc.y0(this.a, str, this.b, this.c);
    }

    @Override // p36
    public final void n(Exception exc) {
        jbc.y0(this.a, "en", this.b, this.c);
    }
}
