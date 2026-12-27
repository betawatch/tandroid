// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u4f extends cq {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4f(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // dq
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !v4f.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = s4f.a;
                if (v4f.b.b()) {
                    return w4f.a.getStatics().isMultiProcessEnabled();
                }
                j4f.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (v4f.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
