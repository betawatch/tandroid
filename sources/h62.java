// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h62 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;

    public /* synthetic */ h62(xjf xjfVar, byte b) {
        this.a = b;
        this.b = xjfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(new tj8((String) obj));
                break;
            case 1:
                b4g b4gVar = (b4g) obj;
                if (b4gVar != null) {
                    xjfVar.a(b4gVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                e85.m("disconnect session", str);
                xjfVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                xjfVar.a(Boolean.valueOf(z));
                break;
            case 4:
                xjfVar.a((cwc) obj);
                break;
            default:
                xjfVar.a((Boolean) obj);
                break;
        }
    }
}
