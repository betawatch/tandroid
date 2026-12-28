// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q75 {
    public String a;
    public String b;

    public q75(String str, String str2, byte b) {
        switch (b) {
            case 1:
                this.a = str;
                this.b = str2;
                break;
            default:
                dvh.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                break;
        }
    }

    public final a99 a() {
        if ("first_party".equals(this.b)) {
            ji6.l("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            ji6.l("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new a99(this);
        }
        ji6.l("Product type must be provided.");
        return null;
    }
}
