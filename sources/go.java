// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class go extends rog {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ go(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // rog
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((zo) this.b).start();
                break;
        }
    }

    @Override // rog
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((zo) this.b).stop();
                break;
        }
    }
}
