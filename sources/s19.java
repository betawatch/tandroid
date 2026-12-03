// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class s19 extends ta1 implements d16 {
    public final boolean a;

    public s19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ta1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d16 getReflected() {
        if (this.a) {
            rkc.e("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        a16 compute = compute();
        if (compute != this) {
            return (d16) compute;
        }
        throw new wz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ta1
    public final a16 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s19) {
            s19 s19Var = (s19) obj;
            return getOwner().equals(s19Var.getOwner()) && getName().equals(s19Var.getName()) && getSignature().equals(s19Var.getSignature()) && qv5.a(getBoundReceiver(), s19Var.getBoundReceiver());
        }
        if (obj instanceof d16) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        a16 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
