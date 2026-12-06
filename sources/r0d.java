// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class r0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o0d b;

    public /* synthetic */ r0d(o0d o0dVar, byte b) {
        this.a = b;
        this.b = o0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o0d o0dVar = this.b;
        switch (b) {
            case 0:
                o0dVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                o0dVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
