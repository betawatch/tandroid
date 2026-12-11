// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sn extends qzd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ sn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // qzd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((mo) this.b).start();
                break;
        }
    }

    @Override // qzd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((mo) this.b).stop();
                break;
        }
    }
}
