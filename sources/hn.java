// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hn extends azd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ hn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // azd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((zn) this.b).start();
                break;
        }
    }

    @Override // azd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((zn) this.b).stop();
                break;
        }
    }
}
