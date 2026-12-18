// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class un extends dce {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ un(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // dce
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((oo) this.b).start();
                break;
        }
    }

    @Override // dce
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((oo) this.b).stop();
                break;
        }
    }
}
