// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ted implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qed b;

    public /* synthetic */ ted(qed qedVar, byte b) {
        this.a = b;
        this.b = qedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qed qedVar = this.b;
        switch (b) {
            case 0:
                qedVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                qedVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
