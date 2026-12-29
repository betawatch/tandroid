// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rtf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otf b;

    public /* synthetic */ rtf(otf otfVar, byte b) {
        this.a = b;
        this.b = otfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        otf otfVar = this.b;
        switch (b) {
            case 0:
                otfVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                otfVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
