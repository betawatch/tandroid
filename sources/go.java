// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class go extends hsg {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ go(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // hsg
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

    @Override // hsg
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
