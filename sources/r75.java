// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r75 {
    public String a;
    public String b;

    public r75(String str, String str2, byte b) {
        switch (b) {
            case 1:
                this.a = str;
                this.b = str2;
                break;
            default:
                ryh.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                break;
        }
    }

    public final ta9 a() {
        if ("first_party".equals(this.b)) {
            ej6.j("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            ej6.j("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new ta9(this);
        }
        ej6.j("Product type must be provided.");
        return null;
    }
}
