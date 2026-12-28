// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i6a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6a b;

    public /* synthetic */ i6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                if (n6aVar.d0 == null) {
                    n6aVar.dismiss();
                    break;
                }
                break;
            default:
                n6aVar.dismiss();
                break;
        }
    }
}
