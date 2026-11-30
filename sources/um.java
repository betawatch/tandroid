// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class um extends hvd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ um(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // hvd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((mn) this.b).start();
                break;
        }
    }

    @Override // hvd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((mn) this.b).stop();
                break;
        }
    }
}
