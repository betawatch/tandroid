// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ int c;

    public /* synthetic */ sab(meb mebVar, int i, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.T2 = i;
                scb scbVar = mebVar.T1;
                scbVar.E(scbVar.getCurrentPosition() + (i > mebVar.v1() ? 1 : -1));
                break;
            case 1:
                mebVar.T2 = i;
                scb scbVar2 = mebVar.T1;
                scbVar2.E(scbVar2.getCurrentPosition() + (i > mebVar.v1() ? 1 : -1));
                break;
            case 2:
                mebVar.T2 = i;
                scb scbVar3 = mebVar.T1;
                scbVar3.E(scbVar3.getCurrentPosition() + (i > mebVar.v1() ? 1 : -1));
                break;
            default:
                mebVar.T2 = i;
                scb scbVar4 = mebVar.T1;
                scbVar4.E(scbVar4.getCurrentPosition() + (i > mebVar.v1() ? 1 : -1));
                break;
        }
    }
}
