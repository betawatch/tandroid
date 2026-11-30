// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lw3 extends v1f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ lw3(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // v1f
    public final void a() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((pw3) viewGroup).j3 = false;
                break;
            case 1:
                ((f39) viewGroup).w = false;
                break;
            default:
                ((f5a) viewGroup).y1 = false;
                break;
        }
    }

    @Override // v1f
    public final void b() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((pw3) viewGroup).j3 = true;
                break;
            case 2:
                ((f5a) viewGroup).y1 = true;
                break;
        }
    }
}
