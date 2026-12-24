// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class k79 extends db1 implements g46 {
    public final boolean a;

    public k79(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // db1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g46 getReflected() {
        if (this.a) {
            xhc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        d46 compute = compute();
        if (compute != this) {
            return (g46) compute;
        }
        throw new m03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // db1
    public final d46 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k79) {
            k79 k79Var = (k79) obj;
            return getOwner().equals(k79Var.getOwner()) && getName().equals(k79Var.getName()) && getSignature().equals(k79Var.getSignature()) && ry5.a(getBoundReceiver(), k79Var.getBoundReceiver());
        }
        if (obj instanceof g46) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        d46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
