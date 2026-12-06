// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mn extends ezd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ mn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // ezd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((fo) this.b).start();
                break;
        }
    }

    @Override // ezd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((fo) this.b).stop();
                break;
        }
    }
}
