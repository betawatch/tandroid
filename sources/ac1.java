// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ac1 extends vo5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // vo5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            TLRPC.User b2 = kq7.w1(i).b2((Long) hashSet.iterator().next());
            TLRPC.UserFull c2 = kq7.w1(i).c2(b2.id);
            if (c2 == null) {
                rjd rjdVar = new rjd();
                rjdVar.id = kq7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(rjdVar, new wo7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            lre.m(b2, false, c2.video_calls_available, getParentActivity(), c2, k5.a(i));
        } else {
            pfd pfdVar = new pfd();
            pfdVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(pfdVar, new wo7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
