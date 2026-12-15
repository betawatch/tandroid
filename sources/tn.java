// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tn extends t1e {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // t1e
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

    @Override // t1e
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
