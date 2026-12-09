// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ int c;

    public /* synthetic */ sza(h3b h3bVar, int i, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.M2 = i;
                q1b q1bVar = h3bVar.Q1;
                q1bVar.E(q1bVar.getCurrentPosition() + (i > h3bVar.r1() ? 1 : -1));
                break;
            case 1:
                h3bVar.M2 = i;
                q1b q1bVar2 = h3bVar.Q1;
                q1bVar2.E(q1bVar2.getCurrentPosition() + (i > h3bVar.r1() ? 1 : -1));
                break;
            case 2:
                h3bVar.M2 = i;
                q1b q1bVar3 = h3bVar.Q1;
                q1bVar3.E(q1bVar3.getCurrentPosition() + (i > h3bVar.r1() ? 1 : -1));
                break;
            default:
                h3bVar.M2 = i;
                q1b q1bVar4 = h3bVar.Q1;
                q1bVar4.E(q1bVar4.getCurrentPosition() + (i > h3bVar.r1() ? 1 : -1));
                break;
        }
    }
}
