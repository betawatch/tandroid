// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class k19 extends ua1 implements s06 {
    public final boolean a;

    public k19(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // ua1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final s06 getReflected() {
        if (this.a) {
            w7g.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        p06 compute = compute();
        if (compute != this) {
            return (s06) compute;
        }
        throw new gy2("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // ua1
    public final p06 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k19) {
            k19 k19Var = (k19) obj;
            return getOwner().equals(k19Var.getOwner()) && getName().equals(k19Var.getName()) && getSignature().equals(k19Var.getSignature()) && lv5.a(getBoundReceiver(), k19Var.getBoundReceiver());
        }
        if (obj instanceof s06) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        p06 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
