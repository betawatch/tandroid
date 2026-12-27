// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ixe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxe b;

    public /* synthetic */ ixe(jxe jxeVar, byte b) {
        this.a = b;
        this.b = jxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxe jxeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new ixe(jxeVar, (byte) 1));
                break;
            default:
                jxeVar.a();
                break;
        }
    }
}
