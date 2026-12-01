// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s4d extends bo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // co
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !t4d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = q4d.a;
                if (t4d.b.b()) {
                    return u4d.a.getStatics().isMultiProcessEnabled();
                }
                kic.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (t4d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
