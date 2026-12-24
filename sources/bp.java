// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp b;

    public /* synthetic */ bp(kp kpVar, byte b) {
        this.a = b;
        this.b = kpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp kpVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = kpVar.f;
                if (charSequence != null) {
                    kpVar.c(charSequence, kpVar.h, true);
                    kpVar.f = null;
                    kpVar.h = false;
                    break;
                }
                break;
            default:
                kpVar.requestLayout();
                break;
        }
    }
}
