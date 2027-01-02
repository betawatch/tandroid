// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b8g extends rp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b8g(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // sp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !c8g.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = z7g.a;
                if (c8g.b.b()) {
                    return d8g.a.getStatics().isMultiProcessEnabled();
                }
                o4g.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (c8g.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
