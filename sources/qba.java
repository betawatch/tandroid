// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ qba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                ubaVar.V1.clear();
                ubaVar.P1.d.b(true);
                ubaVar.d1(true, false);
                break;
            default:
                ubaVar.Y0(false);
                break;
        }
    }
}
