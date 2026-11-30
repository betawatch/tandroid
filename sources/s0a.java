// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s0a implements it7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v0a b;

    public /* synthetic */ s0a(v0a v0aVar, byte b) {
        this.a = b;
        this.b = v0aVar;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        v0a v0aVar = this.b;
        v0aVar.e = I0;
        v0aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        v0aVar.b.requestLayout();
        return i5d.b;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        v0a v0aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = v0aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    break;
                }
                break;
            default:
                hd hdVar3 = v0aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    v0aVar.d0 = null;
                }
                v0aVar.dismiss();
                break;
        }
    }
}
