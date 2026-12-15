// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rba b;

    public /* synthetic */ nba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                rbaVar.V1.clear();
                rbaVar.P1.d.b(true);
                rbaVar.d1(true, false);
                break;
            default:
                rbaVar.Y0(false);
                break;
        }
    }
}
