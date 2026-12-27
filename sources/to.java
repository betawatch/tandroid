// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class to extends fyf {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ to(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // fyf
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((mp) this.b).start();
                break;
        }
    }

    @Override // fyf
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((mp) this.b).stop();
                break;
        }
    }
}
