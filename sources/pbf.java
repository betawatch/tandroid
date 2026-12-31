// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pbf implements s26, r26 {
    public final /* synthetic */ ecf a;
    public final /* synthetic */ e0d b;
    public final /* synthetic */ qci c;

    public /* synthetic */ pbf(ecf ecfVar, e0d e0dVar, qci qciVar) {
        this.a = ecfVar;
        this.b = e0dVar;
        this.c = qciVar;
    }

    @Override // s26
    public final void a(String str) {
        pm.h3(new cva((Object) this.a, (Object) this.b, str, (Object) this.c, (byte) 20));
    }

    @Override // r26
    public final void m(Exception exc) {
        pm.h3(new w7b((Object) this.a, (Object) this.b, (Object) this.c, (byte) 22));
    }
}
