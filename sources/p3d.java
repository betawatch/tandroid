// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p3d extends co {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // eo
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !q3d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = n3d.a;
                if (q3d.b.b()) {
                    return r3d.a.getStatics().isMultiProcessEnabled();
                }
                fhc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (q3d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
