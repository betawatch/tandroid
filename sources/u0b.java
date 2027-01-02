// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e1b b;

    public /* synthetic */ u0b(e1b e1bVar, byte b) {
        this.a = b;
        this.b = e1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                nue nueVar = e1bVar.W;
                if (nueVar != null) {
                    e1bVar.W = null;
                    e1bVar.removeView(nueVar);
                    break;
                }
                break;
            default:
                c1b c1bVar = e1bVar.d0;
                if (c1bVar != null) {
                    if (c1bVar.r != null) {
                        MediaController.x().c(e1bVar.d0.r);
                        sc4.I(e1bVar.a).b(e1bVar.d0.b, false);
                        e1bVar.d0.getClass();
                    }
                    e1bVar.d0.a();
                    e1bVar.d0 = null;
                }
                e1bVar.h0.a();
                e1bVar.h0 = null;
                break;
        }
    }
}
