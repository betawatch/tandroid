// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ew4 extends db1 implements dw4, v26 {
    private final int arity;
    private final int flags;

    public ew4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // db1
    public t26 computeReflected() {
        vg9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ew4) {
            ew4 ew4Var = (ew4) obj;
            return getName().equals(ew4Var.getName()) && getSignature().equals(ew4Var.getSignature()) && this.flags == ew4Var.flags && this.arity == ew4Var.arity && hx5.a(getBoundReceiver(), ew4Var.getBoundReceiver()) && hx5.a(getOwner(), ew4Var.getOwner());
        }
        if (obj instanceof v26) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // dw4
    public int getArity() {
        return this.arity;
    }

    @Override // db1
    public v26 getReflected() {
        t26 compute = compute();
        if (compute != this) {
            return (v26) compute;
        }
        throw new f03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // v26
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // v26
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // v26
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // v26
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // v26
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        t26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
