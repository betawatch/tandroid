// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d7c extends na {
    public final /* synthetic */ l7c d;

    public d7c(l7c l7cVar) {
        this.d = l7cVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 3;
    }

    @Override // ie9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((e7c) this.d.b.get(i)).a;
    }

    @Override // ie9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        i7c i7cVar;
        int i2;
        boolean z;
        int i3;
        l7c l7cVar = this.d;
        ArrayList arrayList = l7cVar.b;
        long j = l7cVar.a;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                i7c i7cVar2 = (i7c) view;
                i7cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !l7cVar.O.X0()) {
                    z2 = false;
                }
                i7cVar2.a5 = z2;
                i7cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((e7c) l7cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < l7cVar.b.size() ? ((e7c) l7cVar.b.get(i5)).c : null;
        i7c i7cVar3 = (i7c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = i7cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && i7cVar3.b5 == i && l7cVar.H;
        if (message != null) {
            i3 = ((e) l7cVar).currentAccount;
            k97 k97Var = new k97(i3, message, false, false);
            if (!l7cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                i7cVar = i7cVar3;
                i2 = i7;
                boolean z4 = z3;
                i7cVar.g0(tL_forumTopic, -j, k97Var, l7cVar.isInPreviewMode(), z4);
                z = z4;
                i7cVar.a5 = i != arrayList.size() - 1 || l7cVar.O.X0();
                boolean z5 = tL_forumTopic.pinned;
                i7cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                i7cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                i7cVar.b5 = i;
                if (!l7cVar.getMessagesController().B2(-j)) {
                    i7cVar.setTopicIcon(tL_forumTopic);
                }
                i7cVar.d0(l7cVar.b0.contains(Integer.valueOf(i2)), z);
                i7cVar.setDialogSelected(l7cVar.R0 != ((long) i2));
                i7cVar.b0(l7cVar.c0, true);
            }
            i7cVar3.q0 = true;
            i7cVar3.x = true;
            i7cVar3.N = tL_forumTopic;
            i7cVar3.I = (byte) 72;
            i7cVar3.U = 42.0f;
            i7cVar3.J = (byte) 72;
            i7cVar3.K = (byte) 78;
            long n = ai3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            i7cVar3.e0(n, k97Var, i8, false, false);
            i7cVar3.s0 = true;
            i7cVar3.s2 = i5 < b();
            i7cVar = i7cVar3;
        } else {
            i7cVar = i7cVar3;
            i2 = i7;
        }
        z = z3;
        if (!l7cVar.getMessagesController().B2(-j)) {
        }
        i7cVar.d0(l7cVar.b0.contains(Integer.valueOf(i2)), z);
        i7cVar.setDialogSelected(l7cVar.R0 != ((long) i2));
        i7cVar.b0(l7cVar.c0, true);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        l7c l7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                c7c c7cVar = new c7c(this, l7cVar.getParentActivity());
                l7cVar.F0 = c7cVar;
                return new md9(c7cVar);
            }
            wn4 wn4Var = new wn4(viewGroup.getContext(), null);
            wn4Var.setViewType(24);
            wn4Var.setIsSingleCell(true);
            wn4Var.x = true;
            return new md9(wn4Var);
        }
        i7c i7cVar = new i7c(l7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) l7cVar).currentAccount;
            boolean x = ijc.x(qh7.s1(i2).X1(Long.valueOf(-l7cVar.a)));
            i7cVar.setForumIcon(vr4.e(sr4.k[0], ""));
            i7cVar.setTitleOverride(fg6.M0(!x ? 2131753052 : 2131753054, null));
            i7cVar.setCustomMessage(fg6.M0(!x ? 2131753053 : 2131753055, null));
        }
        z = ((e) l7cVar).inPreviewMode;
        i7cVar.k0 = z;
        i7cVar.setArchivedPullAnimation(l7cVar.x);
        return new md9(i7cVar);
    }
}
