// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tm extends lwd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tm(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // lwd
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((ln) this.b).start();
                break;
        }
    }

    @Override // lwd
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((ln) this.b).stop();
                break;
        }
    }
}
