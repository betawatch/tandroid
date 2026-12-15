// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class q59 extends gb1 implements v36 {
    public final boolean a;

    public q59(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // gb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final v36 getReflected() {
        if (this.a) {
            rfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        s36 compute = compute();
        if (compute != this) {
            return (v36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // gb1
    public final s36 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q59) {
            q59 q59Var = (q59) obj;
            return getOwner().equals(q59Var.getOwner()) && getName().equals(q59Var.getName()) && getSignature().equals(q59Var.getSignature()) && gy5.a(getBoundReceiver(), q59Var.getBoundReceiver());
        }
        if (obj instanceof v36) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        s36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
