// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n96 extends mg5 {
    public n96(p96 p96Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, jxb jxbVar) {
        int i = 0;
        if (!(tLObject instanceof g8d)) {
            if (!(tLObject instanceof csd)) {
                if (jxbVar != null) {
                    p96.d().f0(jxbVar, false);
                    return;
                }
                return;
            }
            csd csdVar = (csd) tLObject;
            gg7.w1(this.currentAccount).o4(csdVar.users, false);
            gg7.w1(this.currentAccount).h4(csdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                d2c d2cVar = new d2c();
                tyb tybVar = csdVar.call;
                d2cVar.id = tybVar.id;
                d2cVar.access_hash = tybVar.access_hash;
                pei.g(LaunchActivity.N1, this.currentAccount, d2cVar, false, tybVar, hashSet);
                return;
            }
            return;
        }
        g8d g8dVar = (g8d) tLObject;
        gg7.w1(this.currentAccount).o4(g8dVar.users, false);
        gg7.w1(this.currentAccount).h4(g8dVar.chats, false);
        ArrayList A0 = gg7.A0(g8dVar, i4d.class);
        int size = A0.size();
        tyb tybVar2 = null;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            tybVar2 = ((i4d) obj).call;
        }
        if (LaunchActivity.N1 == null || tybVar2 == null) {
            return;
        }
        d2c d2cVar2 = new d2c();
        d2cVar2.id = tybVar2.id;
        d2cVar2.access_hash = tybVar2.access_hash;
        pei.g(LaunchActivity.N1, this.currentAccount, d2cVar2, false, tybVar2, hashSet);
    }

    @Override // mg5
    public final void y0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            s8d b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            t8d c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                lne lneVar = new lne();
                lneVar.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(lneVar, new sy3(this, b2, (byte) 18));
                return;
            }
            pei.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            lje ljeVar = new lje();
            ljeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ljeVar, new sy3(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
