// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;

    public /* synthetic */ lfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                if (qfaVar.d0 == null) {
                    qfaVar.dismiss();
                    break;
                }
                break;
            default:
                qfaVar.dismiss();
                break;
        }
    }
}
