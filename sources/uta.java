// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ uta(kxa kxaVar, int i, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.P2 = i;
                tva tvaVar = kxaVar.U1;
                tvaVar.F(tvaVar.getCurrentPosition() + (i > kxaVar.x1() ? 1 : -1));
                break;
            case 1:
                kxaVar.P2 = i;
                tva tvaVar2 = kxaVar.U1;
                tvaVar2.F(tvaVar2.getCurrentPosition() + (i > kxaVar.x1() ? 1 : -1));
                break;
            case 2:
                kxaVar.P2 = i;
                tva tvaVar3 = kxaVar.U1;
                tvaVar3.F(tvaVar3.getCurrentPosition() + (i > kxaVar.x1() ? 1 : -1));
                break;
            default:
                kxaVar.P2 = i;
                tva tvaVar4 = kxaVar.U1;
                tvaVar4.F(tvaVar4.getCurrentPosition() + (i > kxaVar.x1() ? 1 : -1));
                break;
        }
    }
}
