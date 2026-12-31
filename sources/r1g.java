// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1g b;

    public /* synthetic */ r1g(o1g o1gVar, byte b) {
        this.a = b;
        this.b = o1gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o1g o1gVar = this.b;
        switch (b) {
            case 0:
                o1gVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                o1gVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
