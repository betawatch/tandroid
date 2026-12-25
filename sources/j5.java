// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j5 {
    public final String a;
    public final String b;

    public j5(String str, String str2) {
        rjf.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public /* synthetic */ j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
