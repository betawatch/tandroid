// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ int c;

    public /* synthetic */ hwa(xza xzaVar, int i, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.L2 = i;
                gya gyaVar = xzaVar.Q1;
                gyaVar.E(gyaVar.getCurrentPosition() + (i > xzaVar.r1() ? 1 : -1));
                break;
            case 1:
                xzaVar.L2 = i;
                gya gyaVar2 = xzaVar.Q1;
                gyaVar2.E(gyaVar2.getCurrentPosition() + (i > xzaVar.r1() ? 1 : -1));
                break;
            case 2:
                xzaVar.L2 = i;
                gya gyaVar3 = xzaVar.Q1;
                gyaVar3.E(gyaVar3.getCurrentPosition() + (i > xzaVar.r1() ? 1 : -1));
                break;
            default:
                xzaVar.L2 = i;
                gya gyaVar4 = xzaVar.Q1;
                gyaVar4.E(gyaVar4.getCurrentPosition() + (i > xzaVar.r1() ? 1 : -1));
                break;
        }
    }
}
