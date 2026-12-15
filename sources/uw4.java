// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class uw4 extends gb1 implements tw4, u36 {
    private final int arity;
    private final int flags;

    public uw4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // gb1
    public s36 computeReflected() {
        uh9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uw4) {
            uw4 uw4Var = (uw4) obj;
            return getName().equals(uw4Var.getName()) && getSignature().equals(uw4Var.getSignature()) && this.flags == uw4Var.flags && this.arity == uw4Var.arity && gy5.a(getBoundReceiver(), uw4Var.getBoundReceiver()) && gy5.a(getOwner(), uw4Var.getOwner());
        }
        if (obj instanceof u36) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // tw4
    public int getArity() {
        return this.arity;
    }

    @Override // gb1
    public u36 getReflected() {
        s36 compute = compute();
        if (compute != this) {
            return (u36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // u36
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // u36
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // u36
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // u36
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // u36
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        s36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
