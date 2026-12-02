// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e4c implements View.OnClickListener {
    public final /* synthetic */ y4c a;

    public e4c(y4c y4cVar) {
        this.a = y4cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y4c y4cVar = this.a;
        if (y4cVar.N) {
            ij.g0(y4cVar, -y4cVar.a, null, y4cVar.f(), null, false, y4cVar.K, new nf1(this, (byte) 7), y4cVar.getResourceProvider());
            return;
        }
        y4cVar.getMessagesController().k(y4cVar.a, y4cVar.getUserConfig().f(), null, y4cVar, false, new oq4(y4cVar, (byte) 3), new z3c(y4cVar));
        or7.e().k(or7.L4, new Object[0]);
        y4cVar.S0(false);
    }
}
