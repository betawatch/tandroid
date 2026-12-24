// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ae9 extends wc1 implements ha6 {
    public final boolean a;

    public ae9(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // wc1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ha6 getReflected() {
        if (this.a) {
            yid.d("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        ea6 compute = compute();
        if (compute != this) {
            return (ha6) compute;
        }
        throw new w23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // wc1
    public final ea6 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ae9) {
            ae9 ae9Var = (ae9) obj;
            return getOwner().equals(ae9Var.getOwner()) && getName().equals(ae9Var.getName()) && getSignature().equals(ae9Var.getSignature()) && q46.a(getBoundReceiver(), ae9Var.getBoundReceiver());
        }
        if (obj instanceof ha6) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        ea6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
