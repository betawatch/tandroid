// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
