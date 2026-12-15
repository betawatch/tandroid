// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fad extends dp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fad(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ep
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !gad.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = dad.a;
                if (gad.b.b()) {
                    return had.a.getStatics().isMultiProcessEnabled();
                }
                pfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (gad.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
