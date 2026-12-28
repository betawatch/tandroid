// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qaa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ waa b;

    public /* synthetic */ qaa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                waaVar.Y1.clear();
                waaVar.S1.d.b(true);
                waaVar.e1(true, false);
                break;
            default:
                waaVar.Z0(false);
                break;
        }
    }
}
