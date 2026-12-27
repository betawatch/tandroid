// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lab implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ int c;

    public /* synthetic */ lab(geb gebVar, int i, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.T2 = i;
                lcb lcbVar = gebVar.T1;
                lcbVar.E(lcbVar.getCurrentPosition() + (i > gebVar.v1() ? 1 : -1));
                break;
            case 1:
                gebVar.T2 = i;
                lcb lcbVar2 = gebVar.T1;
                lcbVar2.E(lcbVar2.getCurrentPosition() + (i > gebVar.v1() ? 1 : -1));
                break;
            case 2:
                gebVar.T2 = i;
                lcb lcbVar3 = gebVar.T1;
                lcbVar3.E(lcbVar3.getCurrentPosition() + (i > gebVar.v1() ? 1 : -1));
                break;
            default:
                gebVar.T2 = i;
                lcb lcbVar4 = gebVar.T1;
                lcbVar4.E(lcbVar4.getCurrentPosition() + (i > gebVar.v1() ? 1 : -1));
                break;
        }
    }
}
