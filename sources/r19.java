// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class r19 extends sa1 implements b16 {
    public final boolean a;

    public r19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // sa1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b16 getReflected() {
        if (this.a) {
            qkc.e("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        y06 compute = compute();
        if (compute != this) {
            return (b16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // sa1
    public final y06 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r19) {
            r19 r19Var = (r19) obj;
            return getOwner().equals(r19Var.getOwner()) && getName().equals(r19Var.getName()) && getSignature().equals(r19Var.getSignature()) && ov5.a(getBoundReceiver(), r19Var.getBoundReceiver());
        }
        if (obj instanceof b16) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        y06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
