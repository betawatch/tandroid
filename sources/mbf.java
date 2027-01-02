// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mbf implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fcf b;
    public final /* synthetic */ ujf c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ mbf(fcf fcfVar, ujf ujfVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = fcfVar;
        this.c = ujfVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        ujf ujfVar = this.c;
        fcf fcfVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    fcfVar.U(j, false);
                    jq7.e().k(jq7.Y4, 1, md6.M0(bool.booleanValue() ? 2131743298 : 2131743297, null));
                    break;
                } else {
                    h1d h1dVar = new h1d();
                    h1dVar.text = str2;
                    ujfVar.a(Boolean.valueOf(z), Integer.valueOf(i), h1dVar, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    fcfVar.U(j, false);
                    jq7.e().k(jq7.Y4, 1, md6.M0(bool2.booleanValue() ? 2131743298 : 2131743297, null));
                    break;
                } else {
                    h1d h1dVar2 = new h1d();
                    h1dVar2.text = str3;
                    ujfVar.a(Boolean.valueOf(z), Integer.valueOf(i), h1dVar2, str);
                    break;
                }
        }
    }
}
