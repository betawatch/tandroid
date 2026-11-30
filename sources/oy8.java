// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class oy8 extends u91 implements hy5 {
    public final boolean a;

    public oy8(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // u91
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hy5 getReflected() {
        if (this.a) {
            n1d.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        ey5 compute = compute();
        if (compute != this) {
            return (hy5) compute;
        }
        throw new hy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // u91
    public final ey5 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oy8) {
            oy8 oy8Var = (oy8) obj;
            return getOwner().equals(oy8Var.getOwner()) && getName().equals(oy8Var.getName()) && getSignature().equals(oy8Var.getSignature()) && us5.a(getBoundReceiver(), oy8Var.getBoundReceiver());
        }
        if (obj instanceof hy5) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        ey5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
