// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju8 implements fy4, jd9, pg5 {
    public final /* synthetic */ mu8 a;

    public /* synthetic */ ju8(mu8 mu8Var) {
        this.a = mu8Var;
    }

    @Override // pg5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        mu8 mu8Var = this.a;
        if (i < mu8Var.r || i >= mu8Var.s) {
            return false;
        }
        if (!mu8Var.E) {
            throw null;
        }
        mu8Var.Z(Long.valueOf(mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r)), view);
        return true;
    }

    @Override // fy4
    public final Object m(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(lvb.p1(0.12f, lvb.w0(null, lvb.p7, false)));
        }
        return null;
    }
}
