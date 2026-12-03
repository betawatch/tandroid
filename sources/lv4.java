// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class lv4 extends sa1 implements kv4, b16 {
    private final int arity;
    private final int flags;

    public lv4(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // sa1
    public z06 computeReflected() {
        ce9.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lv4) {
            lv4 lv4Var = (lv4) obj;
            return getName().equals(lv4Var.getName()) && getSignature().equals(lv4Var.getSignature()) && this.flags == lv4Var.flags && this.arity == lv4Var.arity && pv5.a(getBoundReceiver(), lv4Var.getBoundReceiver()) && pv5.a(getOwner(), lv4Var.getOwner());
        }
        if (obj instanceof b16) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kv4
    public int getArity() {
        return this.arity;
    }

    @Override // sa1
    public b16 getReflected() {
        z06 compute = compute();
        if (compute != this) {
            return (b16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // b16
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // b16
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // b16
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // b16
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // b16
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        z06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
