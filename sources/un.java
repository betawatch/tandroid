// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class un extends xtd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ un(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // xtd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((no) this.b).start();
                break;
        }
    }

    @Override // xtd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((no) this.b).stop();
                break;
        }
    }
}
