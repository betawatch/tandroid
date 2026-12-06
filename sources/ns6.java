// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ns6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public ns6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        k97 k97Var = mediaController.v0;
        if (k97Var == null) {
            return;
        }
        df4.H(k97Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
