// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qt4 extends u91 implements pt4, gy5 {
    private final int arity;
    private final int flags;

    public qt4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // u91
    public ey5 computeReflected() {
        ab9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qt4) {
            qt4 qt4Var = (qt4) obj;
            return getName().equals(qt4Var.getName()) && getSignature().equals(qt4Var.getSignature()) && this.flags == qt4Var.flags && this.arity == qt4Var.arity && us5.a(getBoundReceiver(), qt4Var.getBoundReceiver()) && us5.a(getOwner(), qt4Var.getOwner());
        }
        if (obj instanceof gy5) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // pt4
    public int getArity() {
        return this.arity;
    }

    @Override // u91
    public gy5 getReflected() {
        ey5 compute = compute();
        if (compute != this) {
            return (gy5) compute;
        }
        throw new hy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // gy5
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // gy5
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // gy5
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // gy5
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // gy5
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ey5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
