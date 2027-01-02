// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9b b;

    public /* synthetic */ p88(v9b v9bVar, byte b) {
        this.a = b;
        this.b = v9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        v9b v9bVar = this.b;
        switch (b) {
            case 0:
                v9bVar.U();
                break;
            case 1:
                v9bVar.g0 = true;
                v9bVar.k(true);
                break;
            case 2:
                if (v9bVar.J != null) {
                    l9b l9bVar = v9bVar.w;
                    if (l9bVar != null) {
                        fk5.c = true;
                        l9bVar.setLayerType(2, null);
                    }
                    v9bVar.J.addListener(new g9b(v9bVar, b2));
                    v9bVar.J.setDuration(320L);
                    v9bVar.J.setInterpolator(q33.h);
                    v9bVar.J.start();
                    break;
                }
                break;
            case 3:
                v9bVar.z0 = null;
                v9bVar.U();
                break;
            case 4:
                v9bVar.P(true);
                break;
            case 5:
                v9bVar.W();
                s9b s9bVar = v9bVar.w0;
                ImageReceiver imageReceiver = s9bVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(false, true);
                }
                ImageReceiver imageReceiver2 = s9bVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.t0(false, true);
                    break;
                }
                break;
            default:
                v9bVar.f();
                break;
        }
    }
}
