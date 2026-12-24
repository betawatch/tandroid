// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cpb implements hh3 {
    @Override // hh3
    public final void a(exb exbVar, exb exbVar2, int i) {
        bpb bpbVar = new bpb();
        jq6 jq6Var = (jq6) exbVar.f;
        while (jq6Var != null && jq6Var != exbVar2) {
            jq6 jq6Var2 = (jq6) jq6Var.f;
            bpbVar.b(jq6Var);
            jq6Var = jq6Var2;
        }
        bpbVar.g();
        jq6 jq6Var3 = (jq6) exbVar.f;
        bpbVar.f = jq6Var3;
        if (jq6Var3 != null) {
            jq6Var3.e = bpbVar;
        }
        bpbVar.e = exbVar;
        exbVar.f = bpbVar;
        jq6 jq6Var4 = (jq6) exbVar.b;
        bpbVar.b = jq6Var4;
        if (((jq6) bpbVar.f) == null) {
            jq6Var4.d = bpbVar;
        }
    }

    @Override // hh3
    public final char b() {
        return '~';
    }

    @Override // hh3
    public final int c() {
        return 2;
    }

    @Override // hh3
    public final int d(gh3 gh3Var, gh3 gh3Var2) {
        return (gh3Var.g < 2 || gh3Var2.g < 2) ? 0 : 2;
    }

    @Override // hh3
    public final char e() {
        return '~';
    }
}
