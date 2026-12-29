// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gna implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ax7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ gna(ax7 ax7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ((noa) ax7Var).G0((qoa) view, iArr, f / 1000.0f);
                break;
            default:
                ((vna) ax7Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
