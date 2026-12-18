// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n48 extends kfa {
    public final /* synthetic */ s48 d;

    public n48(s48 s48Var) {
        this.d = s48Var;
    }

    @Override // kfa
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // kfa
    public final CharSequence d() {
        s48 s48Var = this.d;
        zvc zvcVar = s48Var.y0;
        int i = s48Var.L;
        return zvcVar != null ? (CharSequence) zvcVar.a(Integer.valueOf(i)) : s48Var.d(i);
    }
}
