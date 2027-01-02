// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mt4 extends oa1 implements lt4, py5 {
    private final int arity;
    private final int flags;

    public mt4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // oa1
    public ny5 computeReflected() {
        m99.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mt4) {
            mt4 mt4Var = (mt4) obj;
            return getName().equals(mt4Var.getName()) && getSignature().equals(mt4Var.getSignature()) && this.flags == mt4Var.flags && this.arity == mt4Var.arity && mt5.a(getBoundReceiver(), mt4Var.getBoundReceiver()) && mt5.a(getOwner(), mt4Var.getOwner());
        }
        if (obj instanceof py5) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // lt4
    public int getArity() {
        return this.arity;
    }

    @Override // oa1
    public py5 getReflected() {
        ny5 compute = compute();
        if (compute != this) {
            return (py5) compute;
        }
        throw new gx2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // py5
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // py5
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // py5
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // py5
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // py5
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ny5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
