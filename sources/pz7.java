// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pz7 extends o9a {
    public final /* synthetic */ uz7 d;

    public pz7(uz7 uz7Var) {
        this.d = uz7Var;
    }

    @Override // o9a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // o9a
    public final CharSequence d() {
        uz7 uz7Var = this.d;
        dqc dqcVar = uz7Var.v0;
        int i = uz7Var.I;
        return dqcVar != null ? (CharSequence) dqcVar.a(Integer.valueOf(i)) : uz7Var.d(i);
    }
}
