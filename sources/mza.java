// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ int c;

    public /* synthetic */ mza(d3b d3bVar, int i, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.P2 = i;
                l1b l1bVar = d3bVar.Q1;
                l1bVar.C(l1bVar.getCurrentPosition() + (i > d3bVar.s1() ? 1 : -1));
                break;
            case 1:
                d3bVar.P2 = i;
                l1b l1bVar2 = d3bVar.Q1;
                l1bVar2.C(l1bVar2.getCurrentPosition() + (i > d3bVar.s1() ? 1 : -1));
                break;
            case 2:
                d3bVar.P2 = i;
                l1b l1bVar3 = d3bVar.Q1;
                l1bVar3.C(l1bVar3.getCurrentPosition() + (i > d3bVar.s1() ? 1 : -1));
                break;
            default:
                d3bVar.P2 = i;
                l1b l1bVar4 = d3bVar.Q1;
                l1bVar4.C(l1bVar4.getCurrentPosition() + (i > d3bVar.s1() ? 1 : -1));
                break;
        }
    }
}
