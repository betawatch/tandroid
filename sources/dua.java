// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ dua(sxa sxaVar, int i, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.P2 = i;
                awa awaVar = sxaVar.U1;
                awaVar.F(awaVar.getCurrentPosition() + (i > sxaVar.x1() ? 1 : -1));
                break;
            case 1:
                sxaVar.P2 = i;
                awa awaVar2 = sxaVar.U1;
                awaVar2.F(awaVar2.getCurrentPosition() + (i > sxaVar.x1() ? 1 : -1));
                break;
            case 2:
                sxaVar.P2 = i;
                awa awaVar3 = sxaVar.U1;
                awaVar3.F(awaVar3.getCurrentPosition() + (i > sxaVar.x1() ? 1 : -1));
                break;
            default:
                sxaVar.P2 = i;
                awa awaVar4 = sxaVar.U1;
                awaVar4.F(awaVar4.getCurrentPosition() + (i > sxaVar.x1() ? 1 : -1));
                break;
        }
    }
}
