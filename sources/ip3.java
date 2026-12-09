// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ glc c;

    public /* synthetic */ ip3(glc glcVar, String str) {
        this.c = glcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                glcVar.a(str);
                break;
            default:
                bm.f3(new rz8(glcVar, b79.c(str, bm.M(240.0f), b74.c, 0.75f, null), (byte) 19));
                break;
        }
    }

    public /* synthetic */ ip3(String str, glc glcVar) {
        this.b = str;
        this.c = glcVar;
    }
}
