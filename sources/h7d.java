// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class h7d extends qo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ro
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !i7d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = f7d.a;
                if (i7d.b.b()) {
                    return j7d.a.getStatics().isMultiProcessEnabled();
                }
                ucc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (i7d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
