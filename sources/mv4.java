// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class mv4 extends ta1 implements lv4, c16 {
    private final int arity;
    private final int flags;

    public mv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ta1
    public a16 computeReflected() {
        ce9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mv4) {
            mv4 mv4Var = (mv4) obj;
            return getName().equals(mv4Var.getName()) && getSignature().equals(mv4Var.getSignature()) && this.flags == mv4Var.flags && this.arity == mv4Var.arity && qv5.a(getBoundReceiver(), mv4Var.getBoundReceiver()) && qv5.a(getOwner(), mv4Var.getOwner());
        }
        if (obj instanceof c16) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // lv4
    public int getArity() {
        return this.arity;
    }

    @Override // ta1
    public c16 getReflected() {
        a16 compute = compute();
        if (compute != this) {
            return (c16) compute;
        }
        throw new wz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // c16
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // c16
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // c16
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // c16
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // c16
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        a16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
