// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i2d extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !j2d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = g2d.a;
                if (j2d.b.b()) {
                    return k2d.a.getStatics().isMultiProcessEnabled();
                }
                xjc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (j2d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
