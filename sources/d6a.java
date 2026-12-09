// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ d6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                if (h6aVar.Z == null) {
                    h6aVar.dismiss();
                    break;
                }
                break;
            default:
                h6aVar.dismiss();
                break;
        }
    }
}
