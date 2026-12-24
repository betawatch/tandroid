// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class b25 extends wc1 implements a25, ga6 {
    private final int arity;
    private final int flags;

    public b25(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // wc1
    public ea6 computeReflected() {
        iq9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b25) {
            b25 b25Var = (b25) obj;
            return getName().equals(b25Var.getName()) && getSignature().equals(b25Var.getSignature()) && this.flags == b25Var.flags && this.arity == b25Var.arity && q46.a(getBoundReceiver(), b25Var.getBoundReceiver()) && q46.a(getOwner(), b25Var.getOwner());
        }
        if (obj instanceof ga6) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // a25
    public int getArity() {
        return this.arity;
    }

    @Override // wc1
    public ga6 getReflected() {
        ea6 compute = compute();
        if (compute != this) {
            return (ga6) compute;
        }
        throw new w23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // ga6
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // ga6
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // ga6
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // ga6
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // ga6
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ea6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
