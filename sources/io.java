// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class io extends szg {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ io(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // szg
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

    @Override // szg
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
