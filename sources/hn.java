// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
