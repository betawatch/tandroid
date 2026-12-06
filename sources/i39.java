// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class i39 extends ya1 implements r16 {
    public final boolean a;

    public i39(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ya1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final r16 getReflected() {
        if (this.a) {
            lec.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        o16 compute = compute();
        if (compute != this) {
            return (r16) compute;
        }
        throw new a03("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ya1
    public final o16 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i39) {
            i39 i39Var = (i39) obj;
            return getOwner().equals(i39Var.getOwner()) && getName().equals(i39Var.getName()) && getSignature().equals(i39Var.getSignature()) && dw5.a(getBoundReceiver(), i39Var.getBoundReceiver());
        }
        if (obj instanceof r16) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        o16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
