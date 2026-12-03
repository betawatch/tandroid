// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
