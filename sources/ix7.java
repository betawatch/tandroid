// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ix7 implements v26 {
    public final v26 a;
    public final hga b;

    public ix7(v26 v26Var) {
        v26Var.getClass();
        this.a = v26Var;
        this.b = new hga(v26Var.d());
    }

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        if (obj != null) {
            k40Var.j(this.a, obj);
        } else {
            k40Var.g();
        }
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        if (vtfVar.i()) {
            return vtfVar.l(this.a);
        }
        return null;
    }

    @Override // v26
    public final gga d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ix7.class == obj.getClass() && fx5.a(this.a, ((ix7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
