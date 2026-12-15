// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oba b;

    public /* synthetic */ kba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                obaVar.V1.clear();
                obaVar.P1.d.b(true);
                obaVar.d1(true, false);
                break;
            default:
                obaVar.Y0(false);
                break;
        }
    }
}
