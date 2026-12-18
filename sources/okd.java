// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class okd extends ep {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ okd(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // fp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !pkd.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = mkd.a;
                if (pkd.b.b()) {
                    return qkd.a.getStatics().isMultiProcessEnabled();
                }
                nhc.i("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (pkd.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
