// default package

import android.location.Location;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s42 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ s42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.S((p25) obj);
                break;
            default:
                x42Var.a0((Location) obj);
                break;
        }
    }
}
