// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o1e implements View.OnClickListener {
    public final /* synthetic */ h2e a;

    public o1e(h2e h2eVar) {
        this.a = h2eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h2e h2eVar = this.a;
        if (h2eVar.Q) {
            dl.g0(h2eVar, -h2eVar.a, null, h2eVar.e(), null, false, h2eVar.N, new xh1(this, (byte) 7), h2eVar.getResourceProvider());
            return;
        }
        h2eVar.getMessagesController().k(h2eVar.a, h2eVar.getUserConfig().f(), null, h2eVar, false, new gx4(h2eVar, (byte) 3), new j1e(h2eVar));
        q28.e().k(q28.R4, new Object[0]);
        h2eVar.a1(false);
    }
}
