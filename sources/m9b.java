// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ int c;

    public /* synthetic */ m9b(hdb hdbVar, int i, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.T2 = i;
                mbb mbbVar = hdbVar.T1;
                mbbVar.E(mbbVar.getCurrentPosition() + (i > hdbVar.v1() ? 1 : -1));
                break;
            case 1:
                hdbVar.T2 = i;
                mbb mbbVar2 = hdbVar.T1;
                mbbVar2.E(mbbVar2.getCurrentPosition() + (i > hdbVar.v1() ? 1 : -1));
                break;
            case 2:
                hdbVar.T2 = i;
                mbb mbbVar3 = hdbVar.T1;
                mbbVar3.E(mbbVar3.getCurrentPosition() + (i > hdbVar.v1() ? 1 : -1));
                break;
            default:
                hdbVar.T2 = i;
                mbb mbbVar4 = hdbVar.T1;
                mbbVar4.E(mbbVar4.getCurrentPosition() + (i > hdbVar.v1() ? 1 : -1));
                break;
        }
    }
}
