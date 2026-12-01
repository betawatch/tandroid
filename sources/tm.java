// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tm extends kwd {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tm(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // kwd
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

    @Override // kwd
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
