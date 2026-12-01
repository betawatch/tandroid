// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mdb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rdb b;

    public /* synthetic */ mdb(rdb rdbVar, byte b) {
        this.a = b;
        this.b = rdbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rdb rdbVar = this.b;
        switch (b) {
            case 0:
                rdbVar.U0();
                break;
            default:
                rdbVar.X0();
                break;
        }
    }
}
