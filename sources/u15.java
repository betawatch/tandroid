// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class u15 extends pc1 implements t15, w96 {
    private final int arity;
    private final int flags;

    public u15(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // pc1
    public u96 computeReflected() {
        dp9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u15) {
            u15 u15Var = (u15) obj;
            return getName().equals(u15Var.getName()) && getSignature().equals(u15Var.getSignature()) && this.flags == u15Var.flags && this.arity == u15Var.arity && g46.a(getBoundReceiver(), u15Var.getBoundReceiver()) && g46.a(getOwner(), u15Var.getOwner());
        }
        if (obj instanceof w96) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // t15
    public int getArity() {
        return this.arity;
    }

    @Override // pc1
    public w96 getReflected() {
        u96 compute = compute();
        if (compute != this) {
            return (w96) compute;
        }
        throw new n23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // w96
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // w96
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // w96
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // w96
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // w96
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        u96 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
