// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mdd extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mdd(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !ndd.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = kdd.a;
                if (ndd.b.b()) {
                    return odd.a.getStatics().isMultiProcessEnabled();
                }
                xhc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (ndd.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
