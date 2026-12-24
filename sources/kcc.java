// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kcc extends oa {
    public final /* synthetic */ scc d;

    public kcc(scc sccVar) {
        this.d = sccVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 3;
    }

    @Override // gi9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((lcc) this.d.b.get(i)).a;
    }

    @Override // gi9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        pcc pccVar;
        int i2;
        boolean z;
        int i3;
        scc sccVar = this.d;
        ArrayList arrayList = sccVar.b;
        long j = sccVar.a;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                pcc pccVar2 = (pcc) view;
                pccVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !sccVar.O.Z0()) {
                    z2 = false;
                }
                pccVar2.a5 = z2;
                pccVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((lcc) sccVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < sccVar.b.size() ? ((lcc) sccVar.b.get(i5)).c : null;
        pcc pccVar3 = (pcc) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = pccVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && pccVar3.b5 == i && sccVar.H;
        if (message != null) {
            i3 = ((e) sccVar).currentAccount;
            fc7 fc7Var = new fc7(i3, message, false, false);
            if (!sccVar.getMessagesController().C2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                pccVar = pccVar3;
                i2 = i7;
                boolean z4 = z3;
                pccVar.e0(tL_forumTopic, -j, fc7Var, sccVar.isInPreviewMode(), z4);
                z = z4;
                pccVar.a5 = i != arrayList.size() - 1 || sccVar.O.Z0();
                boolean z5 = tL_forumTopic.pinned;
                pccVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                pccVar.setPinForced(z5 && !tL_forumTopic.hidden);
                pccVar.b5 = i;
                if (!sccVar.getMessagesController().C2(-j)) {
                    pccVar.setTopicIcon(tL_forumTopic);
                }
                pccVar.b0(sccVar.b0.contains(Integer.valueOf(i2)), z);
                pccVar.setDialogSelected(sccVar.R0 != ((long) i2));
                pccVar.Z(sccVar.c0, true);
            }
            pccVar3.q0 = true;
            pccVar3.x = true;
            pccVar3.N = tL_forumTopic;
            pccVar3.I = (byte) 72;
            pccVar3.U = 42.0f;
            pccVar3.J = (byte) 72;
            pccVar3.K = (byte) 78;
            long n = qi3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            pccVar3.c0(n, fc7Var, i8, false, false);
            pccVar3.s0 = true;
            pccVar3.s2 = i5 < b();
            pccVar = pccVar3;
        } else {
            pccVar = pccVar3;
            i2 = i7;
        }
        z = z3;
        if (!sccVar.getMessagesController().C2(-j)) {
        }
        pccVar.b0(sccVar.b0.contains(Integer.valueOf(i2)), z);
        pccVar.setDialogSelected(sccVar.R0 != ((long) i2));
        pccVar.Z(sccVar.c0, true);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        scc sccVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                jcc jccVar = new jcc(this, sccVar.getParentActivity());
                sccVar.F0 = jccVar;
                return new lh9(jccVar);
            }
            po4 po4Var = new po4(viewGroup.getContext(), null);
            po4Var.setViewType(24);
            po4Var.setIsSingleCell(true);
            po4Var.x = true;
            return new lh9(po4Var);
        }
        pcc pccVar = new pcc(sccVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) sccVar).currentAccount;
            boolean x = moc.x(pk7.u1(i2).Z1(Long.valueOf(-sccVar.a)));
            pccVar.setForumIcon(ps4.d(ms4.k[0], ""));
            pccVar.setTitleOverride(wi6.M0(!x ? 2131753053 : 2131753055, null));
            pccVar.setCustomMessage(wi6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) sccVar).inPreviewMode;
        pccVar.k0 = z;
        pccVar.setArchivedPullAnimation(sccVar.x);
        return new lh9(pccVar);
    }
}
