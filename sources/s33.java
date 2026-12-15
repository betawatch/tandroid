// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s33 {
    public String a;
    public String b;

    public s33(String str, String str2, byte b) {
        switch (b) {
            case 1:
                n7f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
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
                ji6.j("userId should not be empty");
                throw null;
        }
    }

    public final q99 a() {
        if ("first_party".equals(this.b)) {
            ji6.j("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            ji6.j("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new q99(this);
        }
        ji6.j("Product type must be provided.");
        return null;
    }
}
