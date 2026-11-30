// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class iw3 extends a0f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ iw3(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // a0f
    public final void a() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((mw3) viewGroup).j3 = false;
                break;
            case 1:
                ((x19) viewGroup).w = false;
                break;
            default:
                ((y3a) viewGroup).y1 = false;
                break;
        }
    }

    @Override // a0f
    public final void b() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((mw3) viewGroup).j3 = true;
                break;
            case 2:
                ((y3a) viewGroup).y1 = true;
                break;
        }
    }
}
