// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1a implements st7, fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ a1a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        d1a d1aVar = this.b;
        d1aVar.e = H0;
        d1aVar.c.setPadding(H0.a, H0.b, H0.c, H0.d);
        d1aVar.b.requestLayout();
        return t5d.b;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 1:
                ie ieVar2 = d1aVar.d0;
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                    break;
                }
                break;
            default:
                ie ieVar3 = d1aVar.d0;
                if (ieVar3 != null) {
                    ieVar3.dismiss();
                    d1aVar.d0 = null;
                }
                d1aVar.dismiss();
                break;
        }
    }
}
