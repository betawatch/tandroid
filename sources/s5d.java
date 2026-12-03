// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class s5d extends qo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s5d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // ro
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
