// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pcc extends qcc {
    @Override // qcc
    /* renamed from: B */
    public final qcc s() {
        super.s();
        this.m = new uz();
        return this;
    }

    @Override // qcc, b66
    public final /* bridge */ /* synthetic */ b66 s() {
        s();
        return this;
    }

    @Override // b66
    public final String toString() {
        uz uzVar = this.m;
        if (uzVar == null || uzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
