// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class a19 extends ga1 implements i06 {
    public final boolean a;

    public a19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ga1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i06 getReflected() {
        if (this.a) {
            kic.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        f06 compute = compute();
        if (compute != this) {
            return (i06) compute;
        }
        throw new cz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ga1
    public final f06 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a19) {
            a19 a19Var = (a19) obj;
            return getOwner().equals(a19Var.getOwner()) && getName().equals(a19Var.getName()) && getSignature().equals(a19Var.getSignature()) && vu5.a(getBoundReceiver(), a19Var.getBoundReceiver());
        }
        if (obj instanceof i06) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        f06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
