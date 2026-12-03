// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class s19 extends sa1 implements c16 {
    public final boolean a;

    public s19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // sa1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c16 getReflected() {
        if (this.a) {
            rkc.e("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        z06 compute = compute();
        if (compute != this) {
            return (c16) compute;
        }
        throw new vz2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // sa1
    public final z06 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s19) {
            s19 s19Var = (s19) obj;
            return getOwner().equals(s19Var.getOwner()) && getName().equals(s19Var.getName()) && getSignature().equals(s19Var.getSignature()) && pv5.a(getBoundReceiver(), s19Var.getBoundReceiver());
        }
        if (obj instanceof c16) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        z06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
