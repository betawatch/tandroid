// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ y1d c;

    public /* synthetic */ jfa(oha ohaVar, y1d y1dVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = y1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y1d y1dVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().d4(y1dVar, false);
                break;
            default:
                ohaVar.getMessagesController().d4(y1dVar, false);
                break;
        }
    }
}
