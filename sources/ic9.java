// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ic9 extends xb1 implements z86 {
    public final boolean a;

    public ic9(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // xb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z86 getReflected() {
        if (this.a) {
            nhc.i("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        w86 compute = compute();
        if (compute != this) {
            return (z86) compute;
        }
        throw new u13("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // xb1
    public final w86 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ic9) {
            ic9 ic9Var = (ic9) obj;
            return getOwner().equals(ic9Var.getOwner()) && getName().equals(ic9Var.getName()) && getSignature().equals(ic9Var.getSignature()) && j36.a(getBoundReceiver(), ic9Var.getBoundReceiver());
        }
        if (obj instanceof z86) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        w86 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
