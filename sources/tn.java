// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tn extends x1e {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // x1e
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

    @Override // x1e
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
