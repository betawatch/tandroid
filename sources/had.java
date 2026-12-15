// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class had extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ had(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !iad.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = fad.a;
                if (iad.b.b()) {
                    return jad.a.getStatics().isMultiProcessEnabled();
                }
                rfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (iad.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
