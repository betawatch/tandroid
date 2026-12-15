// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class k59 extends gb1 implements q36 {
    public final boolean a;

    public k59(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // gb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q36 getReflected() {
        if (this.a) {
            gfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        n36 compute = compute();
        if (compute != this) {
            return (q36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // gb1
    public final n36 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k59) {
            k59 k59Var = (k59) obj;
            return getOwner().equals(k59Var.getOwner()) && getName().equals(k59Var.getName()) && getSignature().equals(k59Var.getSignature()) && by5.a(getBoundReceiver(), k59Var.getBoundReceiver());
        }
        if (obj instanceof q36) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        n36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
