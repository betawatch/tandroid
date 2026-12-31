// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class io extends zzg {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ io(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // zzg
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((bp) this.b).start();
                break;
        }
    }

    @Override // zzg
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((bp) this.b).stop();
                break;
        }
    }
}
