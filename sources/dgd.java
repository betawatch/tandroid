// default package

import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dgd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ agd b;

    public /* synthetic */ dgd(agd agdVar, byte b) {
        this.a = b;
        this.b = agdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        agd agdVar = this.b;
        switch (b) {
            case 0:
                agdVar.animate().rotation(0.0f).setDuration(120L).start();
                break;
            default:
                agdVar.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                break;
        }
    }
}
