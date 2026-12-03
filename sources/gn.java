// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gn extends kxd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ gn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // kxd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((yn) this.b).start();
                break;
        }
    }

    @Override // kxd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((yn) this.b).stop();
                break;
        }
    }
}
