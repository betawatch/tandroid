// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gn extends lxd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ gn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // lxd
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

    @Override // lxd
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
