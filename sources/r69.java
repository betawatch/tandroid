// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class r69 extends jb1 implements d46 {
    public final boolean a;

    public r69(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // jb1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d46 getReflected() {
        if (this.a) {
            xwf.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        a46 compute = compute();
        if (compute != this) {
            return (d46) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // jb1
    public final a46 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r69) {
            r69 r69Var = (r69) obj;
            return getOwner().equals(r69Var.getOwner()) && getName().equals(r69Var.getName()) && getSignature().equals(r69Var.getSignature()) && vy5.a(getBoundReceiver(), r69Var.getBoundReceiver());
        }
        if (obj instanceof d46) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        a46 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
