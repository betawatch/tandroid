// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ sua(zxa zxaVar, int i, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.T2 = i;
                tr1 tr1Var = zxaVar.T1;
                tr1Var.C(tr1Var.getCurrentPosition() + (i > zxaVar.w1() ? 1 : -1));
                break;
            case 1:
                zxaVar.T2 = i;
                tr1 tr1Var2 = zxaVar.T1;
                tr1Var2.C(tr1Var2.getCurrentPosition() + (i > zxaVar.w1() ? 1 : -1));
                break;
            case 2:
                zxaVar.T2 = i;
                tr1 tr1Var3 = zxaVar.T1;
                tr1Var3.C(tr1Var3.getCurrentPosition() + (i > zxaVar.w1() ? 1 : -1));
                break;
            default:
                zxaVar.T2 = i;
                tr1 tr1Var4 = zxaVar.T1;
                tr1Var4.C(tr1Var4.getCurrentPosition() + (i > zxaVar.w1() ? 1 : -1));
                break;
        }
    }
}
