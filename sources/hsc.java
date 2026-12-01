// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
