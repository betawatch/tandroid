// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ int c;

    public /* synthetic */ kza(c3b c3bVar, int i, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.T2 = i;
                k1b k1bVar = c3bVar.T1;
                k1bVar.E(k1bVar.getCurrentPosition() + (i > c3bVar.v1() ? 1 : -1));
                break;
            case 1:
                c3bVar.T2 = i;
                k1b k1bVar2 = c3bVar.T1;
                k1bVar2.E(k1bVar2.getCurrentPosition() + (i > c3bVar.v1() ? 1 : -1));
                break;
            case 2:
                c3bVar.T2 = i;
                k1b k1bVar3 = c3bVar.T1;
                k1bVar3.E(k1bVar3.getCurrentPosition() + (i > c3bVar.v1() ? 1 : -1));
                break;
            default:
                c3bVar.T2 = i;
                k1b k1bVar4 = c3bVar.T1;
                k1bVar4.E(k1bVar4.getCurrentPosition() + (i > c3bVar.v1() ? 1 : -1));
                break;
        }
    }
}
