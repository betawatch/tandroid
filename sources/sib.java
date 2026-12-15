// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xib b;

    public /* synthetic */ sib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xibVar.U0();
                break;
            default:
                xibVar.X0();
                break;
        }
    }
}
