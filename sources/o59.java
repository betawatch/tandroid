// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class o59 extends gb1 implements t36 {
    public final boolean a;

    public o59(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // gb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final t36 getReflected() {
        if (this.a) {
            pfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        q36 compute = compute();
        if (compute != this) {
            return (t36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // gb1
    public final q36 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o59) {
            o59 o59Var = (o59) obj;
            return getOwner().equals(o59Var.getOwner()) && getName().equals(o59Var.getName()) && getSignature().equals(o59Var.getSignature()) && ey5.a(getBoundReceiver(), o59Var.getBoundReceiver());
        }
        if (obj instanceof t36) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        q36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
