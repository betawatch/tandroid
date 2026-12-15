// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dad extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dad(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !ead.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = bad.a;
                if (ead.b.b()) {
                    return fad.a.getStatics().isMultiProcessEnabled();
                }
                nfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (ead.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
