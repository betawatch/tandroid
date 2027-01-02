// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k76 extends qe5 {
    public k76(m76 m76Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, bvb bvbVar) {
        int i = 0;
        if (!(tLObject instanceof k8d)) {
            if (!(tLObject instanceof hsd)) {
                if (bvbVar != null) {
                    m76.d().f0(bvbVar, false);
                    return;
                }
                return;
            }
            hsd hsdVar = (hsd) tLObject;
            rd7.w1(this.currentAccount).o4(hsdVar.users, false);
            rd7.w1(this.currentAccount).h4(hsdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                k0c k0cVar = new k0c();
                lwb lwbVar = hsdVar.call;
                k0cVar.id = lwbVar.id;
                k0cVar.access_hash = lwbVar.access_hash;
                efi.g(LaunchActivity.N1, this.currentAccount, k0cVar, false, lwbVar, hashSet);
                return;
            }
            return;
        }
        k8d k8dVar = (k8d) tLObject;
        rd7.w1(this.currentAccount).o4(k8dVar.users, false);
        rd7.w1(this.currentAccount).h4(k8dVar.chats, false);
        ArrayList A0 = rd7.A0(k8dVar, m4d.class);
        int size = A0.size();
        lwb lwbVar2 = null;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            lwbVar2 = ((m4d) obj).call;
        }
        if (LaunchActivity.N1 == null || lwbVar2 == null) {
            return;
        }
        k0c k0cVar2 = new k0c();
        k0cVar2.id = lwbVar2.id;
        k0cVar2.access_hash = lwbVar2.access_hash;
        efi.g(LaunchActivity.N1, this.currentAccount, k0cVar2, false, lwbVar2, hashSet);
    }

    @Override // qe5
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            w8d b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            x8d c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                tne tneVar = new tne();
                tneVar.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(tneVar, new fx3(this, b2, (byte) 18));
                return;
            }
            efi.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            tje tjeVar = new tje();
            tjeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tjeVar, new fx3(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
