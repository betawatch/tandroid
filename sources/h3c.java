// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h3c extends la {
    public final /* synthetic */ r3c d;

    public h3c(r3c r3cVar) {
        this.d = r3cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 0 || i == 3;
    }

    @Override // xa9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((i3c) this.d.b.get(i)).a;
    }

    @Override // xa9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        n3c n3cVar;
        int i2;
        boolean z;
        int i3;
        r3c r3cVar = this.d;
        ArrayList arrayList = r3cVar.b;
        long j = r3cVar.a;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                n3c n3cVar2 = (n3c) view;
                n3cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !r3cVar.O.V0()) {
                    z2 = false;
                }
                n3cVar2.b5 = z2;
                n3cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((i3c) r3cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < r3cVar.b.size() ? ((i3c) r3cVar.b.get(i5)).c : null;
        n3c n3cVar3 = (n3c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = n3cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && n3cVar3.c5 == i && r3cVar.H;
        if (message != null) {
            i3 = ((e) r3cVar).currentAccount;
            a77 a77Var = new a77(i3, message, false, false);
            if (!r3cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                n3cVar = n3cVar3;
                i2 = i7;
                boolean z4 = z3;
                n3cVar.h0(tL_forumTopic, -j, a77Var, r3cVar.isInPreviewMode(), z4);
                z = z4;
                n3cVar.b5 = i != arrayList.size() - 1 || r3cVar.O.V0();
                boolean z5 = tL_forumTopic.pinned;
                n3cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                n3cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                n3cVar.c5 = i;
                if (!r3cVar.getMessagesController().B2(-j)) {
                    n3cVar.setTopicIcon(tL_forumTopic);
                }
                n3cVar.e0(r3cVar.b0.contains(Integer.valueOf(i2)), z);
                n3cVar.setDialogSelected(r3cVar.R0 != ((long) i2));
                n3cVar.c0(r3cVar.c0, true);
            }
            n3cVar3.r0 = true;
            n3cVar3.y = true;
            n3cVar3.O = tL_forumTopic;
            n3cVar3.J = (byte) 72;
            n3cVar3.V = 42.0f;
            n3cVar3.K = (byte) 72;
            n3cVar3.L = (byte) 78;
            long n = ig3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            n3cVar3.f0(n, a77Var, i8, false, false);
            n3cVar3.t0 = true;
            n3cVar3.t2 = i5 < b();
            n3cVar = n3cVar3;
        } else {
            n3cVar = n3cVar3;
            i2 = i7;
        }
        z = z3;
        if (!r3cVar.getMessagesController().B2(-j)) {
        }
        n3cVar.e0(r3cVar.b0.contains(Integer.valueOf(i2)), z);
        n3cVar.setDialogSelected(r3cVar.R0 != ((long) i2));
        n3cVar.c0(r3cVar.c0, true);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        r3c r3cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                g3c g3cVar = new g3c(this, r3cVar.getParentActivity());
                r3cVar.F0 = g3cVar;
                return new ba9(g3cVar);
            }
            ul4 ul4Var = new ul4(viewGroup.getContext(), null);
            ul4Var.setViewType(24);
            ul4Var.setIsSingleCell(true);
            ul4Var.x = true;
            return new ba9(ul4Var);
        }
        n3c n3cVar = new n3c(r3cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) r3cVar).currentAccount;
            boolean x = jfc.x(ef7.s1(i2).X1(Long.valueOf(-r3cVar.a)));
            n3cVar.setForumIcon(up4.e(rp4.k[0], ""));
            n3cVar.setTitleOverride(xd6.M0(!x ? 2131753051 : 2131753053, null));
            n3cVar.setCustomMessage(xd6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) r3cVar).inPreviewMode;
        n3cVar.l0 = z;
        n3cVar.setArchivedPullAnimation(r3cVar.x);
        return new ba9(n3cVar);
    }
}
