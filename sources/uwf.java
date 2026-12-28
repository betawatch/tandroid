// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uwf extends pp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uwf(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // qp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !vwf.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = swf.a;
                if (vwf.b.b()) {
                    return wwf.a.getStatics().isMultiProcessEnabled();
                }
                qwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (vwf.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
