// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class e1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ int c;

    public /* synthetic */ e1b(v4b v4bVar, int i, byte b) {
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
                v4bVar.T2 = i;
                d3b d3bVar = v4bVar.T1;
                d3bVar.E(d3bVar.getCurrentPosition() + (i > v4bVar.v1() ? 1 : -1));
                break;
            case 1:
                v4bVar.T2 = i;
                d3b d3bVar2 = v4bVar.T1;
                d3bVar2.E(d3bVar2.getCurrentPosition() + (i > v4bVar.v1() ? 1 : -1));
                break;
            case 2:
                v4bVar.T2 = i;
                d3b d3bVar3 = v4bVar.T1;
                d3bVar3.E(d3bVar3.getCurrentPosition() + (i > v4bVar.v1() ? 1 : -1));
                break;
            default:
                v4bVar.T2 = i;
                d3b d3bVar4 = v4bVar.T1;
                d3bVar4.E(d3bVar4.getCurrentPosition() + (i > v4bVar.v1() ? 1 : -1));
                break;
        }
    }
}
