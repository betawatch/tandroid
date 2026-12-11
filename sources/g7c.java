// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g7c implements View.OnClickListener {
    public final /* synthetic */ z7c a;

    public g7c(z7c z7cVar) {
        this.a = z7cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z7c z7cVar = this.a;
        if (z7cVar.N) {
            ck.g0(z7cVar, -z7cVar.a, null, z7cVar.f(), null, false, z7cVar.K, new ig1(this, (byte) 7), z7cVar.getResourceProvider());
            return;
        }
        z7cVar.getMessagesController().k(z7cVar.a, z7cVar.getUserConfig().f(), null, z7cVar, false, new xr4(z7cVar, (byte) 3), new b7c(z7cVar));
        ru7.e().k(ru7.N4, new Object[0]);
        z7cVar.T0(false);
    }
}
