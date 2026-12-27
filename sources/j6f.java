// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j6f extends cq {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j6f(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // dq
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !k6f.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = h6f.a;
                if (k6f.b.b()) {
                    return l6f.a.getStatics().isMultiProcessEnabled();
                }
                y5f.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (k6f.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
