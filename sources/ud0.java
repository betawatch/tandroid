// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ud0 implements rb1 {
    public final td0[] a;

    public ud0(td0[] td0VarArr) {
        this.a = td0VarArr;
    }

    @Override // rb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (td0 td0Var : this.a) {
            fr3 fr3Var = td0Var.f;
            if (fr3Var == null) {
                pv5.e("handle");
                throw null;
            }
            fr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
