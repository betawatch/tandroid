// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j5 {
    public String a;
    public String b;

    public /* synthetic */ j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }

    public final lb9 a() {
        if ("first_party".equals(this.b)) {
            vi6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            vi6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new lb9(this);
        }
        vi6.i("Product type must be provided.");
        return null;
    }
}
