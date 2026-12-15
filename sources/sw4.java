// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class sw4 extends gb1 implements rw4, s36 {
    private final int arity;
    private final int flags;

    public sw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // gb1
    public q36 computeReflected() {
        sh9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sw4) {
            sw4 sw4Var = (sw4) obj;
            return getName().equals(sw4Var.getName()) && getSignature().equals(sw4Var.getSignature()) && this.flags == sw4Var.flags && this.arity == sw4Var.arity && ey5.a(getBoundReceiver(), sw4Var.getBoundReceiver()) && ey5.a(getOwner(), sw4Var.getOwner());
        }
        if (obj instanceof s36) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // rw4
    public int getArity() {
        return this.arity;
    }

    @Override // gb1
    public s36 getReflected() {
        q36 compute = compute();
        if (compute != this) {
            return (s36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // s36
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // s36
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // s36
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // s36
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // s36
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        q36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
