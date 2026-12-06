// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class o7d extends vo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // wo
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !p7d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = m7d.a;
                if (p7d.b.b()) {
                    return q7d.a.getStatics().isMultiProcessEnabled();
                }
                lec.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (p7d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
