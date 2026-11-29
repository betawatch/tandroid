// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bcc implements qy2, ry2 {
    public static final bcc a = new bcc();

    @Override // sy2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override // sy2
    public final qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override // sy2
    public final sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    @Override // sy2
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }

    @Override // qy2
    public final ry2 getKey() {
        return this;
    }
}
