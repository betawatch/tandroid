// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3a implements lw7, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 1:
                qd qdVar2 = v3aVar.d0;
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    break;
                }
                break;
            default:
                qd qdVar3 = v3aVar.d0;
                if (qdVar3 != null) {
                    qdVar3.dismiss();
                    v3aVar.d0 = null;
                }
                v3aVar.dismiss();
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        v3a v3aVar = this.b;
        v3aVar.e = I0;
        v3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        v3aVar.b.requestLayout();
        return d9d.b;
    }
}
