// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko b;

    public /* synthetic */ ao(ko koVar, byte b) {
        this.a = b;
        this.b = koVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko koVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = koVar.f;
                if (charSequence != null) {
                    koVar.c(charSequence, koVar.h, true);
                    koVar.f = null;
                    koVar.h = false;
                    break;
                }
                break;
            default:
                koVar.requestLayout();
                break;
        }
    }
}
