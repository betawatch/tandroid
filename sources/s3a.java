// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3a implements lw7, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ s3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 1:
                pd pdVar2 = v3aVar.d0;
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    break;
                }
                break;
            default:
                pd pdVar3 = v3aVar.d0;
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    v3aVar.d0 = null;
                }
                v3aVar.dismiss();
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        v3a v3aVar = this.b;
        v3aVar.e = I0;
        v3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        v3aVar.b.requestLayout();
        return e9d.b;
    }
}
