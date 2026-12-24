// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class aw9 extends l86 {
    public final m86 e;

    public aw9(m86 m86Var) {
        this.e = m86Var;
    }

    @Override // l86
    public final boolean k() {
        return false;
    }

    @Override // l86
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ru2;
        m86 m86Var = this.e;
        if (z) {
            m86Var.resumeWith(jmf.a(((ru2) v).a));
        } else {
            m86Var.resumeWith(e3e.a(v));
        }
    }
}
