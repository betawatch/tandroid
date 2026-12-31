// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv8 extends q5a {
    public final /* synthetic */ h5a[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wue wueVar, int i2, h5a[] h5aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wueVar, i2);
        this.j2 = profileActivity;
        this.i2 = h5aVarArr;
    }

    @Override // q5a
    public final boolean E(nxc nxcVar) {
        int i;
        if (nxcVar == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return l0b.v(i, false).k(nxcVar.id) == null || gg7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // q5a
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        rwb rwbVar;
        int i;
        int i2;
        int i3;
        h5a[] h5aVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (nxcVar != null) {
            i = ((e) profileActivity).currentAccount;
            etc k = l0b.v(i, false).k(nxcVar.id);
            if (k != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                gg7.g1().edit().putInt("statusgiftpage", gg7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                zxa zxaVar = new zxa(context, i2, zhf.h(i3).e(), profileActivity.D0, null);
                zxaVar.n2(k, null);
                zxaVar.u2();
                zxaVar.show();
                h5a h5aVar = h5aVarArr[0];
                if (h5aVar != null) {
                    profileActivity.f6 = null;
                    h5aVar.dismiss();
                    return;
                }
                return;
            }
            wwb wwbVar = new wwb();
            wwbVar.collectible_id = nxcVar.id;
            rwbVar = wwbVar;
            if (num != null) {
                wwbVar.flags |= 1;
                wwbVar.until = num.intValue();
                rwbVar = wwbVar;
            }
        } else if (l == null) {
            rwbVar = new uwb();
        } else {
            swb swbVar = new swb();
            swbVar.document_id = l.longValue();
            rwbVar = swbVar;
            if (num != null) {
                swbVar.flags |= 1;
                swbVar.until = num.intValue();
                rwbVar = swbVar;
            }
        }
        rwb rwbVar2 = rwbVar;
        profileActivity.I = nxcVar != null ? Long.valueOf(nxcVar.id) : null;
        gg7 messagesController = profileActivity.getMessagesController();
        iqb iqbVar = profileActivity.I2;
        messagesController.z5(iqbVar == null ? 0L : -iqbVar.id, rwbVar2, nxcVar, null);
        cn cnVar = profileActivity.J;
        if (cnVar != null) {
            if (l != null) {
                cnVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                cnVar.g(profileActivity.w2(), true);
            } else {
                cnVar.g(null, true);
            }
            profileActivity.J.m(nxcVar != null, true);
        }
        if (l != null) {
            no noVar = profileActivity.h0;
            p99 p99Var = new p99();
            long longValue = l.longValue();
            p99Var.g = longValue;
            p99Var.h = longValue;
            noVar.a(p99Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        h5a h5aVar2 = h5aVarArr[0];
        if (h5aVar2 != null) {
            profileActivity.f6 = null;
            h5aVar2.dismiss();
        }
    }
}
