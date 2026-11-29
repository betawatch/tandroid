// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a2c implements View.OnClickListener {
    public final /* synthetic */ u2c a;

    public a2c(u2c u2cVar) {
        this.a = u2cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u2c u2cVar = this.a;
        if (u2cVar.N) {
            jk.g0(u2cVar, -u2cVar.a, null, u2cVar.e(), null, false, u2cVar.K, new zf1(this, (byte) 7), u2cVar.getResourceProvider());
            return;
        }
        u2cVar.getMessagesController().k(u2cVar.a, u2cVar.getUserConfig().f(), null, u2cVar, false, new sp4(u2cVar, (byte) 3), new u1c(u2cVar));
        op7.e().k(op7.L4, new Object[0]);
        u2cVar.S0(false);
    }
}
