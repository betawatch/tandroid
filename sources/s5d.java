// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class s5d extends po {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s5d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // qo
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !t5d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = q5d.a;
                if (t5d.b.b()) {
                    return u5d.a.getStatics().isMultiProcessEnabled();
                }
                rkc.e("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (t5d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
