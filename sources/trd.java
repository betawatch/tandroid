// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class trd implements ai1 {
    public final kod a;

    public trd(kod kodVar) {
        this.a = kodVar;
    }

    @Override // ai1
    public final void a(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override // ai1
    public final void b(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override // ai1
    public final void c(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override // ai1
    public final void d(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && trd.class == obj.getClass() && this.a == ((trd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
