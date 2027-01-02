// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class owe implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxe b;

    public /* synthetic */ owe(oxe oxeVar, byte b) {
        this.a = b;
        this.b = oxeVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        oxe oxeVar = this.b;
        switch (b) {
            case 0:
                oxeVar.s1 = ((Float) obj).floatValue();
                oxeVar.C0.invalidate();
                oxeVar.f1();
                break;
            case 1:
                oxeVar.a2 = (usd) obj;
                oxeVar.Z1 = true;
                oxeVar.v1(true);
                oxeVar.Y1 = false;
                break;
            default:
                oxeVar.g1((ph1) obj);
                break;
        }
    }
}
