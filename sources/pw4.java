// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class pw4 extends gb1 implements ow4, p36 {
    private final int arity;
    private final int flags;

    public pw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // gb1
    public n36 computeReflected() {
        oh9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pw4) {
            pw4 pw4Var = (pw4) obj;
            return getName().equals(pw4Var.getName()) && getSignature().equals(pw4Var.getSignature()) && this.flags == pw4Var.flags && this.arity == pw4Var.arity && by5.a(getBoundReceiver(), pw4Var.getBoundReceiver()) && by5.a(getOwner(), pw4Var.getOwner());
        }
        if (obj instanceof p36) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // ow4
    public int getArity() {
        return this.arity;
    }

    @Override // gb1
    public p36 getReflected() {
        n36 compute = compute();
        if (compute != this) {
            return (p36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p36
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p36
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p36
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p36
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p36
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        n36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
