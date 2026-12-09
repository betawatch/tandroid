// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i8d extends cp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i8d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // dp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !j8d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = g8d.a;
                if (j8d.b.b()) {
                    return k8d.a.getStatics().isMultiProcessEnabled();
                }
                ffc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (j8d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
