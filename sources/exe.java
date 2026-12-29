// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class exe implements View.OnClickListener {
    public final /* synthetic */ xxe a;

    public exe(xxe xxeVar) {
        this.a = xxeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xxe xxeVar = this.a;
        if (xxeVar.Q) {
            qk.g0(xxeVar, -xxeVar.a, null, xxeVar.e(), null, false, xxeVar.N, new rg1(this, (byte) 7), xxeVar.getResourceProvider());
            return;
        }
        xxeVar.getMessagesController().k(xxeVar.a, xxeVar.getUserConfig().f(), null, xxeVar, false, new jt4(xxeVar, (byte) 3), new ywe(xxeVar));
        ex7.e().k(ex7.R4, new Object[0]);
        xxeVar.a1(false);
    }
}
