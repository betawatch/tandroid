// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
