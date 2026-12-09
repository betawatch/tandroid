// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class naa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ raa b;

    public /* synthetic */ naa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                raaVar.V1.clear();
                raaVar.P1.d.b(true);
                raaVar.d1(true, false);
                break;
            default:
                raaVar.Y0(false);
                break;
        }
    }
}
