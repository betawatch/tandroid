// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b33 {
    public String a;
    public String b;

    public b33(String str, String str2, byte b) {
        switch (b) {
            case 1:
                r4f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            case 2:
                this.a = str;
                this.b = str2;
                return;
            default:
                this.a = str;
                this.b = str2;
                if (str.length() > 0) {
                    return;
                }
                eg6.i("userId should not be empty");
                throw null;
        }
    }

    public final m79 a() {
        if ("first_party".equals(this.b)) {
            eg6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            eg6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new m79(this);
        }
        eg6.i("Product type must be provided.");
        return null;
    }
}
