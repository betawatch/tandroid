// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tn extends j1e {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // j1e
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

    @Override // j1e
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
