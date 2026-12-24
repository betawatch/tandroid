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
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gd6 extends pj5 {
    public gd6(jd6 jd6Var, Bundle bundle) {
        super(bundle);
    }

    public final void A0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (!(tLObject instanceof TL_phone.groupCall)) {
                if (tL_error != null) {
                    jd6.d().g0(tL_error, false);
                    return;
                }
                return;
            }
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pk7.u1(this.currentAccount).m4(groupcall.users, false);
            pk7.u1(this.currentAccount).f4(groupcall.chats, false);
            if (LaunchActivity.L1 != null) {
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                TLRPC.GroupCall groupCall = groupcall.call;
                tL_inputGroupCall.id = groupCall.id;
                tL_inputGroupCall.access_hash = groupCall.access_hash;
                syc.g(LaunchActivity.L1, this.currentAccount, tL_inputGroupCall, false, groupCall, hashSet);
                return;
            }
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        pk7.u1(this.currentAccount).m4(updates.users, false);
        pk7.u1(this.currentAccount).f4(updates.chats, false);
        ArrayList z0 = pk7.z0(updates, TL_update.TL_updateGroupCall.class);
        int size = z0.size();
        TLRPC.GroupCall groupCall2 = null;
        while (i < size) {
            Object obj = z0.get(i);
            i++;
            groupCall2 = ((TL_update.TL_updateGroupCall) obj).call;
        }
        if (LaunchActivity.L1 == null || groupCall2 == null) {
            return;
        }
        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
        tL_inputGroupCall2.id = groupCall2.id;
        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
        syc.g(LaunchActivity.L1, this.currentAccount, tL_inputGroupCall2, false, groupCall2, hashSet);
    }

    @Override // pj5
    public final void s0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            TLRPC.User Z1 = getMessagesController().Z1((Long) hashSet.iterator().next());
            TLRPC.UserFull a2 = getMessagesController().a2(Z1.id);
            if (a2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = getMessagesController().q1(Z1.id);
                getConnectionsManager().sendRequest(tLMethod_users_getFullUser, new oz3(this, Z1, (byte) 18));
                return;
            }
            syc.m(Z1, false, a2.video_calls_available, getParentActivity(), a2, getAccountInstance());
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_phone_createConferenceCall, new oz3(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
