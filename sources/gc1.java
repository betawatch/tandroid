// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gc1 extends ep5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // ep5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            TLRPC.User a2 = pq7.v1(i).a2((Long) hashSet.iterator().next());
            TLRPC.UserFull b2 = pq7.v1(i).b2(a2.id);
            if (b2 == null) {
                TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                tLMethod_users_getFullUser.id = pq7.v1(i).r1(a2.id);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_users_getFullUser, new ap7((Object) this, i, (Object) a2, (byte) 2));
                return;
            }
            d8d.m(a2, false, b2.video_calls_available, getParentActivity(), b2, k5.a(i));
        } else {
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_createConferenceCall, new ap7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
