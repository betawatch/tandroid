// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ int c;

    public /* synthetic */ cva(sya syaVar, int i, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.P2 = i;
                bxa bxaVar = syaVar.U1;
                bxaVar.F(bxaVar.getCurrentPosition() + (i > syaVar.x1() ? 1 : -1));
                break;
            case 1:
                syaVar.P2 = i;
                bxa bxaVar2 = syaVar.U1;
                bxaVar2.F(bxaVar2.getCurrentPosition() + (i > syaVar.x1() ? 1 : -1));
                break;
            case 2:
                syaVar.P2 = i;
                bxa bxaVar3 = syaVar.U1;
                bxaVar3.F(bxaVar3.getCurrentPosition() + (i > syaVar.x1() ? 1 : -1));
                break;
            default:
                syaVar.P2 = i;
                bxa bxaVar4 = syaVar.U1;
                bxaVar4.F(bxaVar4.getCurrentPosition() + (i > syaVar.x1() ? 1 : -1));
                break;
        }
    }
}
