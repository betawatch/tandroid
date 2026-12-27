// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ega implements s78, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iga b;

    public /* synthetic */ ega(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        iga igaVar = this.b;
        igaVar.e = J0;
        igaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        igaVar.b.requestLayout();
        return w9f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 1:
                df dfVar2 = igaVar.h0;
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    break;
                }
                break;
            default:
                df dfVar3 = igaVar.h0;
                if (dfVar3 != null) {
                    dfVar3.dismiss();
                    igaVar.h0 = null;
                }
                igaVar.dismiss();
                break;
        }
    }
}
