// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
