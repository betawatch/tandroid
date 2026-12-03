// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class kv4 extends sa1 implements jv4, a16 {
    private final int arity;
    private final int flags;

    public kv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // sa1
    public y06 computeReflected() {
        be9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kv4) {
            kv4 kv4Var = (kv4) obj;
            return getName().equals(kv4Var.getName()) && getSignature().equals(kv4Var.getSignature()) && this.flags == kv4Var.flags && this.arity == kv4Var.arity && ov5.a(getBoundReceiver(), kv4Var.getBoundReceiver()) && ov5.a(getOwner(), kv4Var.getOwner());
        }
        if (obj instanceof a16) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // jv4
    public int getArity() {
        return this.arity;
    }

    @Override // sa1
    public a16 getReflected() {
        y06 compute = compute();
        if (compute != this) {
            return (a16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // a16
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // a16
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // a16
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // a16
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // a16
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        y06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
