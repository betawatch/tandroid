// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r5d extends po {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r5d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // qo
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !s5d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = p5d.a;
                if (s5d.b.b()) {
                    return t5d.a.getStatics().isMultiProcessEnabled();
                }
                qkc.e("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (s5d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
