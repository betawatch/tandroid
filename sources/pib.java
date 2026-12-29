// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class pib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uib b;

    public /* synthetic */ pib(uib uibVar, byte b) {
        this.a = b;
        this.b = uibVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uib uibVar = this.b;
        switch (b) {
            case 0:
                uibVar.V0();
                break;
            default:
                uibVar.Y0();
                break;
        }
    }
}
