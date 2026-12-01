// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c3a implements vv7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f3a b;

    public /* synthetic */ c3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        f3a f3aVar = this.b;
        f3aVar.e = I0;
        f3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        f3aVar.b.requestLayout();
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = f3aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    break;
                }
                break;
            default:
                hd hdVar3 = f3aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    f3aVar.d0 = null;
                }
                f3aVar.dismiss();
                break;
        }
    }
}
