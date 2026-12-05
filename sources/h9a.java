// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h9a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9a b;

    public /* synthetic */ h9a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                l9aVar.V1.clear();
                l9aVar.P1.d.b(true);
                l9aVar.d1(true, false);
                break;
            default:
                l9aVar.Y0(false);
                break;
        }
    }
}
