// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f33 {
    public String a;
    public String b;

    public f33(String str, String str2, byte b) {
        switch (b) {
            case 1:
                f5f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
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
                ih6.i("userId should not be empty");
                throw null;
        }
    }

    public final j89 a() {
        if ("first_party".equals(this.b)) {
            ih6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            ih6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new j89(this);
        }
        ih6.i("Product type must be provided.");
        return null;
    }
}
