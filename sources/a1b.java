// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ int c;

    public /* synthetic */ a1b(t4b t4bVar, int i, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.P2 = i;
                a3b a3bVar = t4bVar.Q1;
                a3bVar.E(a3bVar.getCurrentPosition() + (i > t4bVar.s1() ? 1 : -1));
                break;
            case 1:
                t4bVar.P2 = i;
                a3b a3bVar2 = t4bVar.Q1;
                a3bVar2.E(a3bVar2.getCurrentPosition() + (i > t4bVar.s1() ? 1 : -1));
                break;
            case 2:
                t4bVar.P2 = i;
                a3b a3bVar3 = t4bVar.Q1;
                a3bVar3.E(a3bVar3.getCurrentPosition() + (i > t4bVar.s1() ? 1 : -1));
                break;
            default:
                t4bVar.P2 = i;
                a3b a3bVar4 = t4bVar.Q1;
                a3bVar4.E(a3bVar4.getCurrentPosition() + (i > t4bVar.s1() ? 1 : -1));
                break;
        }
    }
}
