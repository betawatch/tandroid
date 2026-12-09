// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class t49 extends db1 implements w26 {
    public final boolean a;

    public t49(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // db1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final w26 getReflected() {
        if (this.a) {
            ffc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        t26 compute = compute();
        if (compute != this) {
            return (w26) compute;
        }
        throw new f03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // db1
    public final t26 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t49) {
            t49 t49Var = (t49) obj;
            return getOwner().equals(t49Var.getOwner()) && getName().equals(t49Var.getName()) && getSignature().equals(t49Var.getSignature()) && hx5.a(getBoundReceiver(), t49Var.getBoundReceiver());
        }
        if (obj instanceof w26) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        t26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
