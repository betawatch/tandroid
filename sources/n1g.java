// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1g b;

    public /* synthetic */ n1g(k1g k1gVar, byte b) {
        this.a = b;
        this.b = k1gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k1g k1gVar = this.b;
        switch (b) {
            case 0:
                k1gVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                k1gVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
