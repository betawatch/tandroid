// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pw6 {
    public final Object a;
    public final byte b;

    public pw6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof qx6) {
            this.b = (byte) 2;
        } else {
            r28.d();
            throw null;
        }
    }
}
