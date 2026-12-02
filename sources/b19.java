// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class b19 extends ga1 implements h06 {
    public final boolean a;

    public b19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ga1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h06 getReflected() {
        if (this.a) {
            nic.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        e06 compute = compute();
        if (compute != this) {
            return (h06) compute;
        }
        throw new cz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ga1
    public final e06 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b19) {
            b19 b19Var = (b19) obj;
            return getOwner().equals(b19Var.getOwner()) && getName().equals(b19Var.getName()) && getSignature().equals(b19Var.getSignature()) && uu5.a(getBoundReceiver(), b19Var.getBoundReceiver());
        }
        if (obj instanceof h06) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        e06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
