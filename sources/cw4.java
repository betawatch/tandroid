// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class cw4 extends db1 implements bw4, t26 {
    private final int arity;
    private final int flags;

    public cw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // db1
    public r26 computeReflected() {
        mg9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cw4) {
            cw4 cw4Var = (cw4) obj;
            return getName().equals(cw4Var.getName()) && getSignature().equals(cw4Var.getSignature()) && this.flags == cw4Var.flags && this.arity == cw4Var.arity && fx5.a(getBoundReceiver(), cw4Var.getBoundReceiver()) && fx5.a(getOwner(), cw4Var.getOwner());
        }
        if (obj instanceof t26) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // bw4
    public int getArity() {
        return this.arity;
    }

    @Override // db1
    public t26 getReflected() {
        r26 compute = compute();
        if (compute != this) {
            return (t26) compute;
        }
        throw new c03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // t26
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // t26
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // t26
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // t26
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // t26
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        r26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
