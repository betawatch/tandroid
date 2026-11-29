// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fx3 extends m0f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ fx3(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // m0f
    public final void a() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((jx3) viewGroup).j3 = false;
                break;
            case 1:
                ((g29) viewGroup).w = false;
                break;
            default:
                ((g4a) viewGroup).y1 = false;
                break;
        }
    }

    @Override // m0f
    public final void b() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((jx3) viewGroup).j3 = true;
                break;
            case 2:
                ((g4a) viewGroup).y1 = true;
                break;
        }
    }
}
