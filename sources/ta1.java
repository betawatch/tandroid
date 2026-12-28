// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ta1 extends jj5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // jj5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            qzc b2 = gj7.w1(i).b2((Long) hashSet.iterator().next());
            rzc c2 = gj7.w1(i).c2(b2.id);
            if (c2 == null) {
                nbe nbeVar = new nbe();
                nbeVar.id = gj7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(nbeVar, new uh7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            yhf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, j5.a(i));
        } else {
            n7e n7eVar = new n7e();
            n7eVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(n7eVar, new uh7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
