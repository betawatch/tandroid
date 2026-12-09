// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4b implements glc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ s5b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ glc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ glc f;

    public /* synthetic */ c4b(s5b s5bVar, int i, glc glcVar, boolean[] zArr, glc glcVar2) {
        this.b = s5bVar;
        this.c = i;
        this.d = glcVar;
        this.e = zArr;
        this.f = glcVar2;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        glc glcVar = this.f;
        boolean[] zArr = this.e;
        glc glcVar2 = this.d;
        int i = this.c;
        s5b s5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    s5bVar.P();
                }
                if (glcVar2 != null) {
                    glcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    s5bVar.P();
                }
                if (glcVar2 != null) {
                    glcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (glcVar != null) {
                    glcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c4b(s5b s5bVar, boolean[] zArr, int i, glc glcVar, glc glcVar2) {
        this.b = s5bVar;
        this.e = zArr;
        this.c = i;
        this.d = glcVar;
        this.f = glcVar2;
    }
}
