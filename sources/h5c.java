// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h5c extends la {
    public final /* synthetic */ q5c d;

    public h5c(q5c q5cVar) {
        this.d = q5cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 0 || i == 3;
    }

    @Override // rc9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((i5c) this.d.b.get(i)).a;
    }

    @Override // rc9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        n5c n5cVar;
        int i2;
        boolean z;
        int i3;
        q5c q5cVar = this.d;
        ArrayList arrayList = q5cVar.b;
        long j = q5cVar.a;
        int i4 = od9Var.f;
        View view = od9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                n5c n5cVar2 = (n5c) view;
                n5cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !q5cVar.O.W0()) {
                    z2 = false;
                }
                n5cVar2.b5 = z2;
                n5cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((i5c) q5cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < q5cVar.b.size() ? ((i5c) q5cVar.b.get(i5)).c : null;
        n5c n5cVar3 = (n5c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = n5cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && n5cVar3.c5 == i && q5cVar.H;
        if (message != null) {
            i3 = ((e) q5cVar).currentAccount;
            s87 s87Var = new s87(i3, message, false, false);
            if (!q5cVar.getMessagesController().A2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                n5cVar = n5cVar3;
                i2 = i7;
                boolean z4 = z3;
                n5cVar.h0(tL_forumTopic, -j, s87Var, q5cVar.isInPreviewMode(), z4);
                z = z4;
                n5cVar.b5 = i != arrayList.size() - 1 || q5cVar.O.W0();
                boolean z5 = tL_forumTopic.pinned;
                n5cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                n5cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                n5cVar.c5 = i;
                if (!q5cVar.getMessagesController().A2(-j)) {
                    n5cVar.setTopicIcon(tL_forumTopic);
                }
                n5cVar.e0(q5cVar.b0.contains(Integer.valueOf(i2)), z);
                n5cVar.setDialogSelected(q5cVar.R0 != ((long) i2));
                n5cVar.c0(q5cVar.c0, true);
            }
            n5cVar3.r0 = true;
            n5cVar3.y = true;
            n5cVar3.O = tL_forumTopic;
            n5cVar3.J = (byte) 72;
            n5cVar3.V = 42.0f;
            n5cVar3.K = (byte) 72;
            n5cVar3.L = (byte) 78;
            long n = uh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            n5cVar3.f0(n, s87Var, i8, false, false);
            n5cVar3.t0 = true;
            n5cVar3.t2 = i5 < b();
            n5cVar = n5cVar3;
        } else {
            n5cVar = n5cVar3;
            i2 = i7;
        }
        z = z3;
        if (!q5cVar.getMessagesController().A2(-j)) {
        }
        n5cVar.e0(q5cVar.b0.contains(Integer.valueOf(i2)), z);
        n5cVar.setDialogSelected(q5cVar.R0 != ((long) i2));
        n5cVar.c0(q5cVar.c0, true);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        q5c q5cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                g5c g5cVar = new g5c(this, q5cVar.getParentActivity());
                q5cVar.F0 = g5cVar;
                return new vb9(g5cVar);
            }
            kn4 kn4Var = new kn4(viewGroup.getContext(), null);
            kn4Var.setViewType(24);
            kn4Var.setIsSingleCell(true);
            kn4Var.x = true;
            return new vb9(kn4Var);
        }
        n5c n5cVar = new n5c(q5cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) q5cVar).currentAccount;
            boolean x = lhc.x(yg7.s1(i2).X1(Long.valueOf(-q5cVar.a)));
            n5cVar.setForumIcon(jr4.e(gr4.k[0], ""));
            n5cVar.setTitleOverride(of6.M0(!x ? 2131753051 : 2131753053, null));
            n5cVar.setCustomMessage(of6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) q5cVar).inPreviewMode;
        n5cVar.l0 = z;
        n5cVar.setArchivedPullAnimation(q5cVar.x);
        return new vb9(n5cVar);
    }
}
