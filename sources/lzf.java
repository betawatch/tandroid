// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lzf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzf b;

    public /* synthetic */ lzf(mzf mzfVar, byte b) {
        this.a = b;
        this.b = mzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mzf mzfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new lzf(mzfVar, (byte) 1));
                break;
            default:
                mzfVar.a();
                break;
        }
    }
}
