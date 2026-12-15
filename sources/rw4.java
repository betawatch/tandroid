// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class rw4 extends gb1 implements qw4, r36 {
    private final int arity;
    private final int flags;

    public rw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // gb1
    public p36 computeReflected() {
        rh9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rw4) {
            rw4 rw4Var = (rw4) obj;
            return getName().equals(rw4Var.getName()) && getSignature().equals(rw4Var.getSignature()) && this.flags == rw4Var.flags && this.arity == rw4Var.arity && dy5.a(getBoundReceiver(), rw4Var.getBoundReceiver()) && dy5.a(getOwner(), rw4Var.getOwner());
        }
        if (obj instanceof r36) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // qw4
    public int getArity() {
        return this.arity;
    }

    @Override // gb1
    public r36 getReflected() {
        p36 compute = compute();
        if (compute != this) {
            return (r36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // r36
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // r36
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // r36
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // r36
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // r36
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        p36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
