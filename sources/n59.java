// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class n59 extends gb1 implements s36 {
    public final boolean a;

    public n59(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // gb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final s36 getReflected() {
        if (this.a) {
            nfc.g("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        p36 compute = compute();
        if (compute != this) {
            return (s36) compute;
        }
        throw new p03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // gb1
    public final p36 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n59) {
            n59 n59Var = (n59) obj;
            return getOwner().equals(n59Var.getOwner()) && getName().equals(n59Var.getName()) && getSignature().equals(n59Var.getSignature()) && dy5.a(getBoundReceiver(), n59Var.getBoundReceiver());
        }
        if (obj instanceof s36) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        p36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
