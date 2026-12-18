// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jqb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqb b;

    public /* synthetic */ jqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                oqbVar.U0();
                break;
            default:
                oqbVar.X0();
                break;
        }
    }
}
