// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qw7 implements s16 {
    public final s16 a;
    public final ufa b;

    public qw7(s16 s16Var) {
        s16Var.getClass();
        this.a = s16Var;
        this.b = new ufa(s16Var.d());
    }

    @Override // s16
    public final void b(f40 f40Var, Object obj) {
        if (obj != null) {
            f40Var.j(this.a, obj);
        } else {
            f40Var.g();
        }
    }

    @Override // s16
    public final Object c(ktf ktfVar) {
        if (ktfVar.i()) {
            return ktfVar.l(this.a);
        }
        return null;
    }

    @Override // s16
    public final tfa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qw7.class == obj.getClass() && dw5.a(this.a, ((qw7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
