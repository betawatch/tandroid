// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r9c extends oa {
    public final /* synthetic */ z9c d;

    public r9c(z9c z9cVar) {
        this.d = z9cVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 0 || i == 3;
    }

    @Override // ig9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((s9c) this.d.b.get(i)).a;
    }

    @Override // ig9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        w9c w9cVar;
        int i2;
        boolean z;
        int i3;
        z9c z9cVar = this.d;
        ArrayList arrayList = z9cVar.b;
        long j = z9cVar.a;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                w9c w9cVar2 = (w9c) view;
                w9cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !z9cVar.O.Y0()) {
                    z2 = false;
                }
                w9cVar2.a5 = z2;
                w9cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((s9c) z9cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < z9cVar.b.size() ? ((s9c) z9cVar.b.get(i5)).c : null;
        w9c w9cVar3 = (w9c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = w9cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && w9cVar3.b5 == i && z9cVar.H;
        if (message != null) {
            i3 = ((e) z9cVar).currentAccount;
            ab7 ab7Var = new ab7(i3, message, false, false);
            if (!z9cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                w9cVar = w9cVar3;
                i2 = i7;
                boolean z4 = z3;
                w9cVar.f0(tL_forumTopic, -j, ab7Var, z9cVar.isInPreviewMode(), z4);
                z = z4;
                w9cVar.a5 = i != arrayList.size() - 1 || z9cVar.O.Y0();
                boolean z5 = tL_forumTopic.pinned;
                w9cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                w9cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                w9cVar.b5 = i;
                if (!z9cVar.getMessagesController().B2(-j)) {
                    w9cVar.setTopicIcon(tL_forumTopic);
                }
                w9cVar.c0(z9cVar.b0.contains(Integer.valueOf(i2)), z);
                w9cVar.setDialogSelected(z9cVar.R0 != ((long) i2));
                w9cVar.a0(z9cVar.c0, true);
            }
            w9cVar3.q0 = true;
            w9cVar3.x = true;
            w9cVar3.N = tL_forumTopic;
            w9cVar3.I = (byte) 72;
            w9cVar3.U = 42.0f;
            w9cVar3.J = (byte) 72;
            w9cVar3.K = (byte) 78;
            long n = si3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            w9cVar3.d0(n, ab7Var, i8, false, false);
            w9cVar3.s0 = true;
            w9cVar3.s2 = i5 < b();
            w9cVar = w9cVar3;
        } else {
            w9cVar = w9cVar3;
            i2 = i7;
        }
        z = z3;
        if (!z9cVar.getMessagesController().B2(-j)) {
        }
        w9cVar.c0(z9cVar.b0.contains(Integer.valueOf(i2)), z);
        w9cVar.setDialogSelected(z9cVar.R0 != ((long) i2));
        w9cVar.a0(z9cVar.c0, true);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        z9c z9cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                q9c q9cVar = new q9c(this, z9cVar.getParentActivity());
                z9cVar.F0 = q9cVar;
                return new nf9(q9cVar);
            }
            qo4 qo4Var = new qo4(viewGroup.getContext(), null);
            qo4Var.setViewType(24);
            qo4Var.setIsSingleCell(true);
            qo4Var.x = true;
            return new nf9(qo4Var);
        }
        w9c w9cVar = new w9c(z9cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) z9cVar).currentAccount;
            boolean x = rlc.x(lj7.s1(i2).X1(Long.valueOf(-z9cVar.a)));
            w9cVar.setForumIcon(os4.d(ls4.k[0], ""));
            w9cVar.setTitleOverride(hi6.M0(!x ? 2131753053 : 2131753055, null));
            w9cVar.setCustomMessage(hi6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) z9cVar).inPreviewMode;
        w9cVar.k0 = z;
        w9cVar.setArchivedPullAnimation(z9cVar.x);
        return new nf9(w9cVar);
    }
}
