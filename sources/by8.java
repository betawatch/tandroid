// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class by8 extends oa1 implements qy5 {
    public final boolean a;

    public by8(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // oa1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final qy5 getReflected() {
        if (this.a) {
            o4g.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        ny5 compute = compute();
        if (compute != this) {
            return (qy5) compute;
        }
        throw new gx2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // oa1
    public final ny5 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof by8) {
            by8 by8Var = (by8) obj;
            return getOwner().equals(by8Var.getOwner()) && getName().equals(by8Var.getName()) && getSignature().equals(by8Var.getSignature()) && mt5.a(getBoundReceiver(), by8Var.getBoundReceiver());
        }
        if (obj instanceof qy5) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        ny5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
