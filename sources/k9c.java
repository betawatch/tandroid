// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k9c implements View.OnClickListener {
    public final /* synthetic */ dac a;

    public k9c(dac dacVar) {
        this.a = dacVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dac dacVar = this.a;
        if (dacVar.N) {
            dk.g0(dacVar, -dacVar.a, null, dacVar.f(), null, false, dacVar.K, new mg1(this, (byte) 7), dacVar.getResourceProvider());
            return;
        }
        dacVar.getMessagesController().k(dacVar.a, dacVar.getUserConfig().f(), null, dacVar, false, new ns4(dacVar, (byte) 3), new f9c(dacVar));
        uv7.e().k(uv7.N4, new Object[0]);
        dacVar.T0(false);
    }
}
