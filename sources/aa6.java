// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class aa6 extends ng5 {
    public aa6(da6 da6Var, Bundle bundle) {
        super(bundle);
    }

    @Override // ng5
    public final void r0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User X1 = getMessagesController().X1((Long) hashSet.iterator().next());
            TLRPC.UserFull Y1 = getMessagesController().Y1(X1.id);
            if (Y1 == null) {
                TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                tL_users_getFullUser.id = getMessagesController().o1(X1.id);
                getConnectionsManager().sendRequest(tL_users_getFullUser, new qy3(this, X1, (byte) 17));
                return;
            }
            brc.m(X1, false, Y1.video_calls_available, getParentActivity(), Y1, getAccountInstance());
        } else {
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(createconferencecall, new qy3(this, hashSet, (byte) 18));
        }
        finishFragment();
    }

    public final void z0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (!(tLObject instanceof TL_phone.groupCall)) {
                if (tL_error != null) {
                    da6.d().g0(tL_error, false);
                    return;
                }
                return;
            }
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ah7.s1(this.currentAccount).k4(groupcall.users, false);
            ah7.s1(this.currentAccount).d4(groupcall.chats, false);
            if (LaunchActivity.H1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall = groupcall.call;
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                brc.g(LaunchActivity.H1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
                return;
            }
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        ah7.s1(this.currentAccount).k4(updates.users, false);
        ah7.s1(this.currentAccount).d4(updates.chats, false);
        ArrayList z0 = ah7.z0(updates, TL_update.TL_updateGroupCall.class);
        int size = z0.size();
        TLRPC.GroupCall groupCall2 = null;
        while (i < size) {
            Object obj = z0.get(i);
            i++;
            groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
        }
        if (LaunchActivity.H1 == null || groupCall2 == null) {
            return;
        }
        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
        tL_inputGroupCall2.id = groupCall2.id;
        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
        brc.g(LaunchActivity.H1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
    }
}
