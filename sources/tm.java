// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tm extends jtd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tm(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // jtd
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

    @Override // jtd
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
