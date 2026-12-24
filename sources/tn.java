// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tn extends c5e {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ tn(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // c5e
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

    @Override // c5e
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
