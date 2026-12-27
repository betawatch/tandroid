// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j5 {
    public final String a;
    public final String b;

    public j5(String str, String str2) {
        t2h.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public /* synthetic */ j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
