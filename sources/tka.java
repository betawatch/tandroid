// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tka extends UndoView {
    public final /* synthetic */ SessionsActivity n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tka(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            isb isbVar = (isb) getCurrentInfoObject();
            pod podVar = new pod();
            podVar.hash = isbVar.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(podVar, new se7(this, isbVar, (byte) 24));
        }
        super.d(i, z);
    }
}
