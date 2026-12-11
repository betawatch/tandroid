// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class i49 extends db1 implements u26 {
    public final boolean a;

    public i49(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // db1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final u26 getReflected() {
        if (this.a) {
            odc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        r26 compute = compute();
        if (compute != this) {
            return (u26) compute;
        }
        throw new c03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // db1
    public final r26 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i49) {
            i49 i49Var = (i49) obj;
            return getOwner().equals(i49Var.getOwner()) && getName().equals(i49Var.getName()) && getSignature().equals(i49Var.getSignature()) && fx5.a(getBoundReceiver(), i49Var.getBoundReceiver());
        }
        if (obj instanceof u26) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        r26 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
