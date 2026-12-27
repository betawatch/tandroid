// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class v15 extends qc1 implements u15, y96 {
    private final int arity;
    private final int flags;

    public v15(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // qc1
    public w96 computeReflected() {
        cq9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v15) {
            v15 v15Var = (v15) obj;
            return getName().equals(v15Var.getName()) && getSignature().equals(v15Var.getSignature()) && this.flags == v15Var.flags && this.arity == v15Var.arity && i46.a(getBoundReceiver(), v15Var.getBoundReceiver()) && i46.a(getOwner(), v15Var.getOwner());
        }
        if (obj instanceof y96) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // u15
    public int getArity() {
        return this.arity;
    }

    @Override // qc1
    public y96 getReflected() {
        w96 compute = compute();
        if (compute != this) {
            return (y96) compute;
        }
        throw new o23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // y96
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // y96
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // y96
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // y96
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // y96
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        w96 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
