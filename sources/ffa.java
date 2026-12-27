// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ffa implements v68, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfa b;

    public /* synthetic */ ffa(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        jfa jfaVar = this.b;
        jfaVar.e = J0;
        jfaVar.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        jfaVar.b.requestLayout();
        return h8f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 1:
                df dfVar2 = jfaVar.h0;
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    break;
                }
                break;
            default:
                df dfVar3 = jfaVar.h0;
                if (dfVar3 != null) {
                    dfVar3.dismiss();
                    jfaVar.h0 = null;
                }
                jfaVar.dismiss();
                break;
        }
    }
}
