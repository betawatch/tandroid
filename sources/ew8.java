// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ew8 extends rw4 {
    public final tac f;

    public ew8(uac uacVar) {
        super(uacVar);
        this.f = new tac();
    }

    @Override // rw4, uac
    public final rac f(int i, rac racVar, boolean z) {
        uac uacVar = this.e;
        rac f = uacVar.f(i, racVar, z);
        if (!uacVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = racVar.a;
        Object obj2 = racVar.b;
        int i2 = racVar.c;
        long j = racVar.d;
        long j2 = racVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
