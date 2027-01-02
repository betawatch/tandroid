// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d8i {
    public static final te9 a(Throwable th) {
        th.getClass();
        return new te9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof te9) {
            throw ((te9) obj).a;
        }
    }
}
