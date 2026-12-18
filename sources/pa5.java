// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pa5 {
    public final /* synthetic */ byte a;
    public String b;
    public String c;

    public pa5(String str, String str2) {
        this.a = (byte) 0;
        mif.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.b = str;
        this.c = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public final lg9 a() {
        if ("first_party".equals(this.c)) {
            nn6.k("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.b == null) {
            nn6.k("Product id must be provided.");
            return null;
        }
        if (this.c != null) {
            return new lg9(this);
        }
        nn6.k("Product type must be provided.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ pa5(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    public /* synthetic */ pa5() {
        this.a = (byte) 2;
    }
}
