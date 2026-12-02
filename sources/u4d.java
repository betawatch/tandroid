// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class u4d extends bo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u4d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // co
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !v4d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = s4d.a;
                if (v4d.b.b()) {
                    return w4d.a.getStatics().isMultiProcessEnabled();
                }
                nic.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (v4d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
