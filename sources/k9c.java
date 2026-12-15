// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k9c extends oa {
    public final /* synthetic */ s9c d;

    public k9c(s9c s9cVar) {
        this.d = s9cVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 0 || i == 3;
    }

    @Override // fg9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((l9c) this.d.b.get(i)).a;
    }

    @Override // fg9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        p9c p9cVar;
        int i2;
        boolean z;
        int i3;
        s9c s9cVar = this.d;
        ArrayList arrayList = s9cVar.b;
        long j = s9cVar.a;
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                p9c p9cVar2 = (p9c) view;
                p9cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !s9cVar.O.Y0()) {
                    z2 = false;
                }
                p9cVar2.a5 = z2;
                p9cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((l9c) s9cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < s9cVar.b.size() ? ((l9c) s9cVar.b.get(i5)).c : null;
        p9c p9cVar3 = (p9c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = p9cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && p9cVar3.b5 == i && s9cVar.H;
        if (message != null) {
            i3 = ((e) s9cVar).currentAccount;
            xa7 xa7Var = new xa7(i3, message, false, false);
            if (!s9cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                p9cVar = p9cVar3;
                i2 = i7;
                boolean z4 = z3;
                p9cVar.f0(tL_forumTopic, -j, xa7Var, s9cVar.isInPreviewMode(), z4);
                z = z4;
                p9cVar.a5 = i != arrayList.size() - 1 || s9cVar.O.Y0();
                boolean z5 = tL_forumTopic.pinned;
                p9cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                p9cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                p9cVar.b5 = i;
                if (!s9cVar.getMessagesController().B2(-j)) {
                    p9cVar.setTopicIcon(tL_forumTopic);
                }
                p9cVar.c0(s9cVar.b0.contains(Integer.valueOf(i2)), z);
                p9cVar.setDialogSelected(s9cVar.R0 != ((long) i2));
                p9cVar.a0(s9cVar.c0, true);
            }
            p9cVar3.q0 = true;
            p9cVar3.x = true;
            p9cVar3.N = tL_forumTopic;
            p9cVar3.I = (byte) 72;
            p9cVar3.U = 42.0f;
            p9cVar3.J = (byte) 72;
            p9cVar3.K = (byte) 78;
            long n = ri3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            p9cVar3.d0(n, xa7Var, i8, false, false);
            p9cVar3.s0 = true;
            p9cVar3.s2 = i5 < b();
            p9cVar = p9cVar3;
        } else {
            p9cVar = p9cVar3;
            i2 = i7;
        }
        z = z3;
        if (!s9cVar.getMessagesController().B2(-j)) {
        }
        p9cVar.c0(s9cVar.b0.contains(Integer.valueOf(i2)), z);
        p9cVar.setDialogSelected(s9cVar.R0 != ((long) i2));
        p9cVar.a0(s9cVar.c0, true);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        s9c s9cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                j9c j9cVar = new j9c(this, s9cVar.getParentActivity());
                s9cVar.F0 = j9cVar;
                return new kf9(j9cVar);
            }
            oo4 oo4Var = new oo4(viewGroup.getContext(), null);
            oo4Var.setViewType(24);
            oo4Var.setIsSingleCell(true);
            oo4Var.x = true;
            return new kf9(oo4Var);
        }
        p9c p9cVar = new p9c(s9cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) s9cVar).currentAccount;
            boolean x = klc.x(ij7.s1(i2).X1(Long.valueOf(-s9cVar.a)));
            p9cVar.setForumIcon(ms4.d(js4.k[0], ""));
            p9cVar.setTitleOverride(fi6.M0(!x ? 2131753053 : 2131753055, null));
            p9cVar.setCustomMessage(fi6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) s9cVar).inPreviewMode;
        p9cVar.k0 = z;
        p9cVar.setArchivedPullAnimation(s9cVar.x);
        return new kf9(p9cVar);
    }
}
