// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo b;

    public /* synthetic */ mo(vo voVar, byte b) {
        this.a = b;
        this.b = voVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo voVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = voVar.f;
                if (charSequence != null) {
                    voVar.c(charSequence, voVar.h, true);
                    voVar.f = null;
                    voVar.h = false;
                    break;
                }
                break;
            default:
                voVar.requestLayout();
                break;
        }
    }
}
