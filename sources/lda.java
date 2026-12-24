// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lda implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ lda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                pdaVar.V1.clear();
                pdaVar.P1.d.b(true);
                pdaVar.e1(true, false);
                break;
            default:
                pdaVar.Z0(false);
                break;
        }
    }
}
