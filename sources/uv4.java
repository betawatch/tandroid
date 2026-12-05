// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class uv4 extends ta1 implements tv4, l16 {
    private final int arity;
    private final int flags;

    public uv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // ta1
    public j16 computeReflected() {
        hf9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uv4) {
            uv4 uv4Var = (uv4) obj;
            return getName().equals(uv4Var.getName()) && getSignature().equals(uv4Var.getSignature()) && this.flags == uv4Var.flags && this.arity == uv4Var.arity && yv5.a(getBoundReceiver(), uv4Var.getBoundReceiver()) && yv5.a(getOwner(), uv4Var.getOwner());
        }
        if (obj instanceof l16) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // tv4
    public int getArity() {
        return this.arity;
    }

    @Override // ta1
    public l16 getReflected() {
        j16 compute = compute();
        if (compute != this) {
            return (l16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // l16
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // l16
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // l16
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // l16
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // l16
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        j16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
