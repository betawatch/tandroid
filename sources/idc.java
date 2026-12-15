// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class idc implements s56, r56 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ smc c;

    public /* synthetic */ idc(smc smcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = smcVar;
    }

    @Override // s56
    public final void a(String str) {
        zdc.y0(this.a, str, this.b, this.c);
    }

    @Override // r56
    public final void k(Exception exc) {
        zdc.y0(this.a, "en", this.b, this.c);
    }
}
