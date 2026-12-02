// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class eec implements oy2, py2 {
    public static final eec a = new eec();

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return lje.a(this, py2Var);
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return lje.b(this, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return lje.c(this, qy2Var);
    }

    @Override // oy2
    public final py2 getKey() {
        return this;
    }
}
