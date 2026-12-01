// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tdb b;

    public /* synthetic */ ndb(tdb tdbVar, byte b) {
        this.a = b;
        this.b = tdbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tdb tdbVar = this.b;
        switch (b) {
            case 0:
                tdbVar.U0();
                break;
            default:
                tdbVar.X0();
                break;
        }
    }
}
