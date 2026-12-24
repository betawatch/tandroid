// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eoc implements hc6, gc6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ dyc c;

    public /* synthetic */ eoc(dyc dycVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = dycVar;
    }

    @Override // hc6
    public final void a(String str) {
        voc.z0(this.a, str, this.b, this.c);
    }

    @Override // gc6
    public final void j(Exception exc) {
        voc.z0(this.a, "en", this.b, this.c);
    }
}
