// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s0g implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0g b;

    public /* synthetic */ s0g(x0g x0gVar, byte b) {
        this.a = b;
        this.b = x0gVar;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        x0g x0gVar = this.b;
        switch (b) {
            case 0:
                x0gVar.c.setScaleX(f);
                x0gVar.c.setScaleY(f);
                break;
            default:
                x0gVar.T = f2;
                break;
        }
    }
}
