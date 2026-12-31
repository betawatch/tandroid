// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fa1 extends mg5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // mg5
    public final void y0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            s8d b2 = gg7.w1(i).b2((Long) hashSet.iterator().next());
            t8d c2 = gg7.w1(i).c2(b2.id);
            if (c2 == null) {
                lne lneVar = new lne();
                lneVar.id = gg7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(lneVar, new ue7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            pei.m(b2, false, c2.video_calls_available, getParentActivity(), c2, l5.a(i));
        } else {
            lje ljeVar = new lje();
            ljeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(ljeVar, new ue7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
