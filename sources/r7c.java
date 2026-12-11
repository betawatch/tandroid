// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r7c extends na {
    public final /* synthetic */ z7c d;

    public r7c(z7c z7cVar) {
        this.d = z7cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 3;
    }

    @Override // df9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // df9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((s7c) this.d.b.get(i)).a;
    }

    @Override // df9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        w7c w7cVar;
        int i2;
        boolean z;
        int i3;
        z7c z7cVar = this.d;
        ArrayList arrayList = z7cVar.b;
        long j = z7cVar.a;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                w7c w7cVar2 = (w7c) view;
                w7cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !z7cVar.O.X0()) {
                    z2 = false;
                }
                w7cVar2.a5 = z2;
                w7cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((s7c) z7cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < z7cVar.b.size() ? ((s7c) z7cVar.b.get(i5)).c : null;
        w7c w7cVar3 = (w7c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = w7cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && w7cVar3.b5 == i && z7cVar.H;
        if (message != null) {
            i3 = ((e) z7cVar).currentAccount;
            ca7 ca7Var = new ca7(i3, message, false, false);
            if (!z7cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                w7cVar = w7cVar3;
                i2 = i7;
                boolean z4 = z3;
                w7cVar.f0(tL_forumTopic, -j, ca7Var, z7cVar.isInPreviewMode(), z4);
                z = z4;
                w7cVar.a5 = i != arrayList.size() - 1 || z7cVar.O.X0();
                boolean z5 = tL_forumTopic.pinned;
                w7cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                w7cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                w7cVar.b5 = i;
                if (!z7cVar.getMessagesController().B2(-j)) {
                    w7cVar.setTopicIcon(tL_forumTopic);
                }
                w7cVar.c0(z7cVar.b0.contains(Integer.valueOf(i2)), z);
                w7cVar.setDialogSelected(z7cVar.R0 != ((long) i2));
                w7cVar.Z(z7cVar.c0, true);
            }
            w7cVar3.q0 = true;
            w7cVar3.x = true;
            w7cVar3.N = tL_forumTopic;
            w7cVar3.I = (byte) 72;
            w7cVar3.U = 42.0f;
            w7cVar3.J = (byte) 72;
            w7cVar3.K = (byte) 78;
            long n = fi3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            w7cVar3.d0(n, ca7Var, i8, false, false);
            w7cVar3.s0 = true;
            w7cVar3.s2 = i5 < b();
            w7cVar = w7cVar3;
        } else {
            w7cVar = w7cVar3;
            i2 = i7;
        }
        z = z3;
        if (!z7cVar.getMessagesController().B2(-j)) {
        }
        w7cVar.c0(z7cVar.b0.contains(Integer.valueOf(i2)), z);
        w7cVar.setDialogSelected(z7cVar.R0 != ((long) i2));
        w7cVar.Z(z7cVar.c0, true);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        z7c z7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                q7c q7cVar = new q7c(this, z7cVar.getParentActivity());
                z7cVar.F0 = q7cVar;
                return new ie9(q7cVar);
            }
            ao4 ao4Var = new ao4(viewGroup.getContext(), null);
            ao4Var.setViewType(24);
            ao4Var.setIsSingleCell(true);
            ao4Var.x = true;
            return new ie9(ao4Var);
        }
        w7c w7cVar = new w7c(z7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) z7cVar).currentAccount;
            boolean x = rjc.x(li7.s1(i2).X1(Long.valueOf(-z7cVar.a)));
            w7cVar.setForumIcon(zr4.e(wr4.k[0], ""));
            w7cVar.setTitleOverride(jh6.M0(!x ? 2131753053 : 2131753055, null));
            w7cVar.setCustomMessage(jh6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) z7cVar).inPreviewMode;
        w7cVar.k0 = z;
        w7cVar.setArchivedPullAnimation(z7cVar.x);
        return new ie9(w7cVar);
    }
}
