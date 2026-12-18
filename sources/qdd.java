// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qdd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mdd b;

    public /* synthetic */ qdd(mdd mddVar, byte b) {
        this.a = b;
        this.b = mddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mdd mddVar = this.b;
        switch (b) {
            case 0:
                mddVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                mddVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
