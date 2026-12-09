// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(glc glcVar, long j, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(Long.valueOf(j));
                break;
            default:
                glcVar.a(Long.valueOf(j));
                break;
        }
    }
}
