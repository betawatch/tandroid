// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nic implements View.OnClickListener {
    public final /* synthetic */ gjc a;

    public nic(gjc gjcVar) {
        this.a = gjcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gjc gjcVar = this.a;
        if (gjcVar.Q) {
            el.g0(gjcVar, -gjcVar.a, null, gjcVar.e(), null, false, gjcVar.N, new ci1(this, (byte) 7), gjcVar.getResourceProvider());
            return;
        }
        gjcVar.getMessagesController().k(gjcVar.a, gjcVar.getUserConfig().f(), null, gjcVar, false, new lx4(gjcVar, (byte) 3), new iic(gjcVar));
        v28.e().k(v28.R4, new Object[0]);
        gjcVar.a1(false);
    }
}
