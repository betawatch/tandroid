// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ glc c;

    public /* synthetic */ gj9(s5b s5bVar, boolean[] zArr, glc glcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = glcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        glc glcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && glcVar != null) {
                    zArr[0] = true;
                    glcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && glcVar != null) {
                    zArr[0] = true;
                    glcVar.a(Boolean.TRUE);
                }
                bm.g3(new lm6((byte) 20), 220L);
                break;
            default:
                if (!zArr[0] && glcVar != null) {
                    glcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gj9(byte b, glc glcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = glcVar;
    }
}
