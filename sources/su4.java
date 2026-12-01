// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class su4 extends ga1 implements ru4, h06 {
    private final int arity;
    private final int flags;

    public su4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ga1
    public f06 computeReflected() {
        ld9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof su4) {
            su4 su4Var = (su4) obj;
            return getName().equals(su4Var.getName()) && getSignature().equals(su4Var.getSignature()) && this.flags == su4Var.flags && this.arity == su4Var.arity && vu5.a(getBoundReceiver(), su4Var.getBoundReceiver()) && vu5.a(getOwner(), su4Var.getOwner());
        }
        if (obj instanceof h06) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // ru4
    public int getArity() {
        return this.arity;
    }

    @Override // ga1
    public h06 getReflected() {
        f06 compute = compute();
        if (compute != this) {
            return (h06) compute;
        }
        throw new cz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // h06
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // h06
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // h06
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // h06
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // h06
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        f06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
