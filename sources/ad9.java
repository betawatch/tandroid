// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ad9 extends uc1 implements ea6 {
    public final boolean a;

    public ad9(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // uc1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ea6 getReflected() {
        if (this.a) {
            bid.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        ba6 compute = compute();
        if (compute != this) {
            return (ea6) compute;
        }
        throw new u23("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // uc1
    public final ba6 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad9) {
            ad9 ad9Var = (ad9) obj;
            return getOwner().equals(ad9Var.getOwner()) && getName().equals(ad9Var.getName()) && getSignature().equals(ad9Var.getSignature()) && n46.a(getBoundReceiver(), ad9Var.getBoundReceiver());
        }
        if (obj instanceof ea6) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        ba6 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
