// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo b;

    public /* synthetic */ oo(xo xoVar, byte b) {
        this.a = b;
        this.b = xoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xo xoVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = xoVar.f;
                if (charSequence != null) {
                    xoVar.c(charSequence, xoVar.h, true);
                    xoVar.f = null;
                    xoVar.h = false;
                    break;
                }
                break;
            default:
                xoVar.requestLayout();
                break;
        }
    }
}
