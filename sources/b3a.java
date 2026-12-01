// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b3a implements uv7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3a b;

    public /* synthetic */ b3a(e3a e3aVar, byte b) {
        this.a = b;
        this.b = e3aVar;
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        e3a e3aVar = this.b;
        e3aVar.e = I0;
        e3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        e3aVar.b.requestLayout();
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        e3a e3aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = e3aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    break;
                }
                break;
            default:
                hd hdVar3 = e3aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    e3aVar.d0 = null;
                }
                e3aVar.dismiss();
                break;
        }
    }
}
