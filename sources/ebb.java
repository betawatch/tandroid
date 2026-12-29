// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ebb extends dbb {
    public final int w;
    public final /* synthetic */ sbb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebb(sbb sbbVar, Context context, int i, int i2, mh0 mh0Var) {
        super(context, i2, mh0Var, null);
        this.x = sbbVar;
        this.w = i;
    }

    @Override // dbb
    public final void b(fbb fbbVar) {
        int i;
        sbb sbbVar = this.x;
        i = ((e) sbbVar).classGuid;
        fbbVar.a(this.w, i, sbbVar.a.stats_dc, new jq1(sbbVar, this.r, (byte) 1));
    }

    @Override // dbb
    public final void c() {
        int i;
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
                sbb sbbVar = this.x;
                sbbVar.k0();
                String str = this.r.g + "_" + selectedDate;
                em1 em1Var = (em1) sbbVar.Y.j(str);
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
                sbbVar.c0 = uyVar;
                sbbVar.W.getClass();
                uyVar.a = RecyclerView.U(this);
                nh0Var.x0.d(true, false);
                int i2 = this.w;
                int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(mceVar, new pc8((Object) this, (Object) str, (Object) uyVar, (byte) 25), null, null, 0, sbbVar.a.stats_dc, 1, true);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i = ((e) sbbVar).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i);
            }
        }
    }

    @Override // dbb
    public final void f() {
        this.x.k0();
    }
}
