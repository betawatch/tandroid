// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class p4c extends ka {
    public final /* synthetic */ y4c d;

    public p4c(y4c y4cVar) {
        this.d = y4cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 3;
    }

    @Override // cc9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((q4c) this.d.b.get(i)).a;
    }

    @Override // cc9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        v4c v4cVar;
        int i2;
        boolean z;
        int i3;
        y4c y4cVar = this.d;
        ArrayList arrayList = y4cVar.b;
        long j = y4cVar.a;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                v4c v4cVar2 = (v4c) view;
                v4cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !y4cVar.O.W0()) {
                    z2 = false;
                }
                v4cVar2.b5 = z2;
                v4cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((q4c) y4cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < y4cVar.b.size() ? ((q4c) y4cVar.b.get(i5)).c : null;
        v4c v4cVar3 = (v4c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = v4cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && v4cVar3.c5 == i && y4cVar.H;
        if (message != null) {
            i3 = ((e) y4cVar).currentAccount;
            z77 z77Var = new z77(i3, message, false, false);
            if (!y4cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                v4cVar = v4cVar3;
                i2 = i7;
                boolean z4 = z3;
                v4cVar.g0(tL_forumTopic, -j, z77Var, y4cVar.isInPreviewMode(), z4);
                z = z4;
                v4cVar.b5 = i != arrayList.size() - 1 || y4cVar.O.W0();
                boolean z5 = tL_forumTopic.pinned;
                v4cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                v4cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                v4cVar.c5 = i;
                if (!y4cVar.getMessagesController().B2(-j)) {
                    v4cVar.setTopicIcon(tL_forumTopic);
                }
                v4cVar.d0(y4cVar.b0.contains(Integer.valueOf(i2)), z);
                v4cVar.setDialogSelected(y4cVar.R0 != ((long) i2));
                v4cVar.a0(y4cVar.c0, true);
            }
            v4cVar3.r0 = true;
            v4cVar3.y = true;
            v4cVar3.O = tL_forumTopic;
            v4cVar3.J = (byte) 72;
            v4cVar3.V = 42.0f;
            v4cVar3.K = (byte) 72;
            v4cVar3.L = (byte) 78;
            long n = bh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            v4cVar3.e0(n, z77Var, i8, false, false);
            v4cVar3.t0 = true;
            v4cVar3.t2 = i5 < b();
            v4cVar = v4cVar3;
        } else {
            v4cVar = v4cVar3;
            i2 = i7;
        }
        z = z3;
        if (!y4cVar.getMessagesController().B2(-j)) {
        }
        v4cVar.d0(y4cVar.b0.contains(Integer.valueOf(i2)), z);
        v4cVar.setDialogSelected(y4cVar.R0 != ((long) i2));
        v4cVar.a0(y4cVar.c0, true);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        y4c y4cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                o4c o4cVar = new o4c(this, y4cVar.getParentActivity());
                y4cVar.F0 = o4cVar;
                return new eb9(o4cVar);
            }
            rm4 rm4Var = new rm4(viewGroup.getContext(), null);
            rm4Var.setViewType(24);
            rm4Var.setIsSingleCell(true);
            rm4Var.x = true;
            return new eb9(rm4Var);
        }
        v4c v4cVar = new v4c(y4cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) y4cVar).currentAccount;
            boolean x = rgc.x(fg7.s1(i2).X1(Long.valueOf(-y4cVar.a)));
            v4cVar.setForumIcon(qq4.e(nq4.k[0], ""));
            v4cVar.setTitleOverride(ue6.M0(!x ? 2131753051 : 2131753053, null));
            v4cVar.setCustomMessage(ue6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) y4cVar).inPreviewMode;
        v4cVar.l0 = z;
        v4cVar.setArchivedPullAnimation(y4cVar.x);
        return new eb9(v4cVar);
    }
}
