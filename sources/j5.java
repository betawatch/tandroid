// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j5 {
    public final String a;
    public final String b;

    public j5(String str, String str2) {
        g4h.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public /* synthetic */ j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
