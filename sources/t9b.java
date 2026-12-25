// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class t9b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ int c;

    public /* synthetic */ t9b(ndb ndbVar, int i, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.T2 = i;
                ubb ubbVar = ndbVar.T1;
                ubbVar.E(ubbVar.getCurrentPosition() + (i > ndbVar.v1() ? 1 : -1));
                break;
            case 1:
                ndbVar.T2 = i;
                ubb ubbVar2 = ndbVar.T1;
                ubbVar2.E(ubbVar2.getCurrentPosition() + (i > ndbVar.v1() ? 1 : -1));
                break;
            case 2:
                ndbVar.T2 = i;
                ubb ubbVar3 = ndbVar.T1;
                ubbVar3.E(ubbVar3.getCurrentPosition() + (i > ndbVar.v1() ? 1 : -1));
                break;
            default:
                ndbVar.T2 = i;
                ubb ubbVar4 = ndbVar.T1;
                ubbVar4.E(ubbVar4.getCurrentPosition() + (i > ndbVar.v1() ? 1 : -1));
                break;
        }
    }
}
