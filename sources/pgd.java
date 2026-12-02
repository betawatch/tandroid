// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pgd implements shd {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public pgd(int i) {
        this.a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return shd.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shd)) {
            return false;
        }
        shd shdVar = (shd) obj;
        return this.a == shdVar.zza() && khd.a.equals(shdVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (khd.a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + khd.a + ')';
    }

    @Override // shd
    public final int zza() {
        return this.a;
    }

    @Override // shd
    public final khd zzb() {
        return khd.a;
    }
}
