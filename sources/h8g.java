// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h8g extends rp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h8g(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // sp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !i8g.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = f8g.a;
                if (i8g.b.b()) {
                    return j8g.a.getStatics().isMultiProcessEnabled();
                }
                w7g.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (i8g.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
