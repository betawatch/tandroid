// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class k4f {
    public static final rj9 a(Throwable th) {
        th.getClass();
        return new rj9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof rj9) {
            throw ((rj9) obj).a;
        }
    }
}
