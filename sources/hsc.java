// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msc b;
    public final /* synthetic */ int c;

    public /* synthetic */ hsc(msc mscVar, int i, byte b) {
        this.a = b;
        this.b = mscVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new hsc(mscVar, i, (byte) 2));
                break;
            case 1:
                gl.d3(new hsc(mscVar, i, (byte) 3));
                break;
            case 2:
                mscVar.c(i);
                break;
            default:
                mscVar.a(i);
                break;
        }
    }
}
