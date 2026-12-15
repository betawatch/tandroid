// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u9d extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u9d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !v9d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = s9d.a;
                if (v9d.b.b()) {
                    return w9d.a.getStatics().isMultiProcessEnabled();
                }
                gfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (v9d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
