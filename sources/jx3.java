// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jx3 extends z2f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ jx3(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // z2f
    public final void a() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((nx3) viewGroup).j3 = false;
                break;
            case 1:
                ((h49) viewGroup).w = false;
                break;
            default:
                ((h6a) viewGroup).y1 = false;
                break;
        }
    }

    @Override // z2f
    public final void b() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((nx3) viewGroup).j3 = true;
                break;
            case 2:
                ((h6a) viewGroup).y1 = true;
                break;
        }
    }
}
