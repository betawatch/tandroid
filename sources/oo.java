// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
