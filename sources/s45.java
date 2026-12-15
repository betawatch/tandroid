// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class s45 {
    public static final s45 b = new s45(-1);
    public final int a;

    public s45(int i) {
        if (i == -1 || i > 0) {
            this.a = i;
        } else {
            gi6.j("height must be positive or -1");
            throw null;
        }
    }
}
