// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ int c;

    public /* synthetic */ c1b(v4b v4bVar, int i, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.P2 = i;
                c3b c3bVar = v4bVar.Q1;
                c3bVar.E(c3bVar.getCurrentPosition() + (i > v4bVar.s1() ? 1 : -1));
                break;
            case 1:
                v4bVar.P2 = i;
                c3b c3bVar2 = v4bVar.Q1;
                c3bVar2.E(c3bVar2.getCurrentPosition() + (i > v4bVar.s1() ? 1 : -1));
                break;
            case 2:
                v4bVar.P2 = i;
                c3b c3bVar3 = v4bVar.Q1;
                c3bVar3.E(c3bVar3.getCurrentPosition() + (i > v4bVar.s1() ? 1 : -1));
                break;
            default:
                v4bVar.P2 = i;
                c3b c3bVar4 = v4bVar.Q1;
                c3bVar4.E(c3bVar4.getCurrentPosition() + (i > v4bVar.s1() ? 1 : -1));
                break;
        }
    }
}
