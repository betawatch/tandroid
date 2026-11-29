// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ea1 extends le5 {
    public final /* synthetic */ int w0;
    public final /* synthetic */ e x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.w0 = i;
        this.x0 = eVar;
    }

    @Override // le5
    public final void r0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.w0;
        if (size == 1) {
            TLRPC.User Y1 = ye7.t1(i).Y1((Long) hashSet.iterator().next());
            TLRPC.UserFull Z1 = ye7.t1(i).Z1(Y1.id);
            if (Z1 == null) {
                TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                tL_users_getFullUser.id = ye7.t1(i).p1(Y1.id);
                ConnectionsManager.getInstance(i).sendRequest(tL_users_getFullUser, new ld7((Object) this, i, (Object) Y1, (byte) 2));
                return;
            }
            aoc.m(Y1, false, Z1.video_calls_available, getParentActivity(), Z1, k5.a(i));
        } else {
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new ld7(i, (Object) hashSet, (Object) this.x0, (byte) 3));
        }
        finishFragment();
    }
}
