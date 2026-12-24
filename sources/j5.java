// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j5 {
    public final String a;
    public final String b;

    public j5(String str, String str2) {
        zkf.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public /* synthetic */ j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
