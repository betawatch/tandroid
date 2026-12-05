// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ int c;

    public /* synthetic */ oya(d2b d2bVar, int i, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.L2 = i;
                m0b m0bVar = d2bVar.Q1;
                m0bVar.D(m0bVar.getCurrentPosition() + (i > d2bVar.r1() ? 1 : -1));
                break;
            case 1:
                d2bVar.L2 = i;
                m0b m0bVar2 = d2bVar.Q1;
                m0bVar2.D(m0bVar2.getCurrentPosition() + (i > d2bVar.r1() ? 1 : -1));
                break;
            case 2:
                d2bVar.L2 = i;
                m0b m0bVar3 = d2bVar.Q1;
                m0bVar3.D(m0bVar3.getCurrentPosition() + (i > d2bVar.r1() ? 1 : -1));
                break;
            default:
                d2bVar.L2 = i;
                m0b m0bVar4 = d2bVar.Q1;
                m0bVar4.D(m0bVar4.getCurrentPosition() + (i > d2bVar.r1() ? 1 : -1));
                break;
        }
    }
}
