// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class gv4 extends ua1 implements fv4, r06 {
    private final int arity;
    private final int flags;

    public gv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ua1
    public p06 computeReflected() {
        fd9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gv4) {
            gv4 gv4Var = (gv4) obj;
            return getName().equals(gv4Var.getName()) && getSignature().equals(gv4Var.getSignature()) && this.flags == gv4Var.flags && this.arity == gv4Var.arity && lv5.a(getBoundReceiver(), gv4Var.getBoundReceiver()) && lv5.a(getOwner(), gv4Var.getOwner());
        }
        if (obj instanceof r06) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // fv4
    public int getArity() {
        return this.arity;
    }

    @Override // ua1
    public r06 getReflected() {
        p06 compute = compute();
        if (compute != this) {
            return (r06) compute;
        }
        throw new gy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // r06
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // r06
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // r06
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // r06
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // r06
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        p06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
