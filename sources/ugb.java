// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ugb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zgb b;

    public /* synthetic */ ugb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                zgbVar.V0();
                break;
            default:
                zgbVar.Y0();
                break;
        }
    }
}
