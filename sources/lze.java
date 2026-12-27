// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ize b;

    public /* synthetic */ lze(ize izeVar, byte b) {
        this.a = b;
        this.b = izeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ize izeVar = this.b;
        switch (b) {
            case 0:
                izeVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                izeVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
