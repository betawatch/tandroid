// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tn extends xzd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // xzd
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

    @Override // xzd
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
