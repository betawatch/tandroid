// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ua1 extends lj5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // lj5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            k2d b2 = mk7.w1(i).b2((Long) hashSet.iterator().next());
            l2d c2 = mk7.w1(i).c2(b2.id);
            if (c2 == null) {
                kee keeVar = new kee();
                keeVar.id = mk7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(keeVar, new zi7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            ulf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, j5.a(i));
        } else {
            kae kaeVar = new kae();
            kaeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(kaeVar, new zi7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
