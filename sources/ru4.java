// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ru4 extends ga1 implements qu4, g06 {
    private final int arity;
    private final int flags;

    public ru4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ga1
    public e06 computeReflected() {
        md9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ru4) {
            ru4 ru4Var = (ru4) obj;
            return getName().equals(ru4Var.getName()) && getSignature().equals(ru4Var.getSignature()) && this.flags == ru4Var.flags && this.arity == ru4Var.arity && uu5.a(getBoundReceiver(), ru4Var.getBoundReceiver()) && uu5.a(getOwner(), ru4Var.getOwner());
        }
        if (obj instanceof g06) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // qu4
    public int getArity() {
        return this.arity;
    }

    @Override // ga1
    public g06 getReflected() {
        e06 compute = compute();
        if (compute != this) {
            return (g06) compute;
        }
        throw new cz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // g06
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // g06
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // g06
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // g06
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // g06
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        e06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
