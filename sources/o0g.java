// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o0g extends pp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0g(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // qp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !p0g.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = m0g.a;
                if (p0g.b.b()) {
                    return q0g.a.getStatics().isMultiProcessEnabled();
                }
                xwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (p0g.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
