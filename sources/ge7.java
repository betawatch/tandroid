// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ge7 extends dbb {
    public final /* synthetic */ he7 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge7(he7 he7Var, Context context, int i, mh0 mh0Var, ule uleVar) {
        super(context, i, mh0Var, uleVar);
        this.w = he7Var;
    }

    @Override // dbb
    public final void c() {
        int i;
        int i2;
        int i3;
        je7 je7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            nh0 nh0Var = this.b;
            if (nh0Var.x0.K) {
                long selectedDate = nh0Var.getSelectedDate();
                fbb fbbVar = this.r;
                if (this.s == 4) {
                    fbbVar.e = new f0b(fbbVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (fbbVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                em1 em1Var = (em1) je7Var.w.j(str);
                if (em1Var != null) {
                    this.r.e = em1Var;
                    g(false);
                    return;
                }
                mce mceVar = new mce();
                mceVar.token = this.r.g;
                if (selectedDate != 0) {
                    mceVar.x = selectedDate;
                    mceVar.flags |= 1;
                }
                uy uyVar = new uy();
                je7Var.x = uyVar;
                je7Var.f.getClass();
                uyVar.a = RecyclerView.U(this);
                nh0Var.x0.d(true, false);
                i = ((e) je7Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(mceVar, new oe5(this, str, uyVar, (byte) 18), null, null, 0, je7Var.a.stats_dc, 1, true);
                i2 = ((e) je7Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) je7Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // dbb
    public final void f() {
        je7 je7Var = this.w.d;
        uy uyVar = je7Var.x;
        if (uyVar != null) {
            uyVar.b = true;
        }
        int childCount = je7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = je7Var.f.getChildAt(i);
            if (childAt instanceof dbb) {
                ((dbb) childAt).b.x0.d(false, true);
            }
        }
    }
}
