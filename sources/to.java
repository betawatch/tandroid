// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class to extends rwf {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ to(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // rwf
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

    @Override // rwf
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
