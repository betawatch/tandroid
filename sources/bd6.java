// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bd6 extends lj5 {
    public bd6(dd6 dd6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (!(tLObject instanceof y1d)) {
            if (!(tLObject instanceof ijd)) {
                if (tL_error != null) {
                    dd6.d().g0(tL_error, false);
                    return;
                }
                return;
            }
            ijd ijdVar = (ijd) tLObject;
            mk7.w1(this.currentAccount).o4(ijdVar.users, false);
            mk7.w1(this.currentAccount).h4(ijdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                z6c z6cVar = new z6c();
                r3c r3cVar = ijdVar.call;
                z6cVar.id = r3cVar.id;
                z6cVar.access_hash = r3cVar.access_hash;
                ulf.g(LaunchActivity.N1, this.currentAccount, z6cVar, false, r3cVar, hashSet);
                return;
            }
            return;
        }
        y1d y1dVar = (y1d) tLObject;
        mk7.w1(this.currentAccount).o4(y1dVar.users, false);
        mk7.w1(this.currentAccount).h4(y1dVar.chats, false);
        ArrayList A0 = mk7.A0(y1dVar, ayc.class);
        int size = A0.size();
        r3c r3cVar2 = null;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            r3cVar2 = ((ayc) obj).call;
        }
        if (LaunchActivity.N1 == null || r3cVar2 == null) {
            return;
        }
        z6c z6cVar2 = new z6c();
        z6cVar2.id = r3cVar2.id;
        z6cVar2.access_hash = r3cVar2.access_hash;
        ulf.g(LaunchActivity.N1, this.currentAccount, z6cVar2, false, r3cVar2, hashSet);
    }

    @Override // lj5
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            k2d b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            l2d c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                kee keeVar = new kee();
                keeVar.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(keeVar, new j04(this, b2, (byte) 18));
                return;
            }
            ulf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            kae kaeVar = new kae();
            kaeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(kaeVar, new j04(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
