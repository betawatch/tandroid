// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bue implements View.OnClickListener {
    public final /* synthetic */ uue a;

    public bue(uue uueVar) {
        this.a = uueVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uue uueVar = this.a;
        if (uueVar.Q) {
            qk.g0(uueVar, -uueVar.a, null, uueVar.e(), null, false, uueVar.N, new qg1(this, (byte) 7), uueVar.getResourceProvider());
            return;
        }
        uueVar.getMessagesController().k(uueVar.a, uueVar.getUserConfig().f(), null, uueVar, false, new it4(uueVar, (byte) 3), new vte(uueVar));
        yv7.e().k(yv7.R4, new Object[0]);
        uueVar.a1(false);
    }
}
