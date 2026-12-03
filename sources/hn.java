// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hn extends kxd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ hn(Animatable animatable, byte b) {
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
                ((zn) this.b).start();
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
                ((zn) this.b).stop();
                break;
        }
    }
}
