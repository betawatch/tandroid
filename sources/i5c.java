// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i5c extends la {
    public final /* synthetic */ r5c d;

    public i5c(r5c r5cVar) {
        this.d = r5cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 3;
    }

    @Override // sc9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((j5c) this.d.b.get(i)).a;
    }

    @Override // sc9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        o5c o5cVar;
        int i2;
        boolean z;
        int i3;
        r5c r5cVar = this.d;
        ArrayList arrayList = r5cVar.b;
        long j = r5cVar.a;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                o5c o5cVar2 = (o5c) view;
                o5cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !r5cVar.O.W0()) {
                    z2 = false;
                }
                o5cVar2.b5 = z2;
                o5cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((j5c) r5cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < r5cVar.b.size() ? ((j5c) r5cVar.b.get(i5)).c : null;
        o5c o5cVar3 = (o5c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = o5cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && o5cVar3.c5 == i && r5cVar.H;
        if (message != null) {
            i3 = ((e) r5cVar).currentAccount;
            u87 u87Var = new u87(i3, message, false, false);
            if (!r5cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                o5cVar = o5cVar3;
                i2 = i7;
                boolean z4 = z3;
                o5cVar.h0(tL_forumTopic, -j, u87Var, r5cVar.isInPreviewMode(), z4);
                z = z4;
                o5cVar.b5 = i != arrayList.size() - 1 || r5cVar.O.W0();
                boolean z5 = tL_forumTopic.pinned;
                o5cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                o5cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                o5cVar.c5 = i;
                if (!r5cVar.getMessagesController().B2(-j)) {
                    o5cVar.setTopicIcon(tL_forumTopic);
                }
                o5cVar.e0(r5cVar.b0.contains(Integer.valueOf(i2)), z);
                o5cVar.setDialogSelected(r5cVar.R0 != ((long) i2));
                o5cVar.c0(r5cVar.c0, true);
            }
            o5cVar3.r0 = true;
            o5cVar3.y = true;
            o5cVar3.O = tL_forumTopic;
            o5cVar3.J = (byte) 72;
            o5cVar3.V = 42.0f;
            o5cVar3.K = (byte) 72;
            o5cVar3.L = (byte) 78;
            long n = vh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            o5cVar3.f0(n, u87Var, i8, false, false);
            o5cVar3.t0 = true;
            o5cVar3.t2 = i5 < b();
            o5cVar = o5cVar3;
        } else {
            o5cVar = o5cVar3;
            i2 = i7;
        }
        z = z3;
        if (!r5cVar.getMessagesController().B2(-j)) {
        }
        o5cVar.e0(r5cVar.b0.contains(Integer.valueOf(i2)), z);
        o5cVar.setDialogSelected(r5cVar.R0 != ((long) i2));
        o5cVar.c0(r5cVar.c0, true);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        r5c r5cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                h5c h5cVar = new h5c(this, r5cVar.getParentActivity());
                r5cVar.F0 = h5cVar;
                return new wb9(h5cVar);
            }
            mn4 mn4Var = new mn4(viewGroup.getContext(), null);
            mn4Var.setViewType(24);
            mn4Var.setIsSingleCell(true);
            mn4Var.x = true;
            return new wb9(mn4Var);
        }
        o5c o5cVar = new o5c(r5cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) r5cVar).currentAccount;
            boolean x = mhc.x(ah7.s1(i2).X1(Long.valueOf(-r5cVar.a)));
            o5cVar.setForumIcon(lr4.e(ir4.k[0], ""));
            o5cVar.setTitleOverride(qf6.M0(!x ? 2131753051 : 2131753053, null));
            o5cVar.setCustomMessage(qf6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) r5cVar).inPreviewMode;
        o5cVar.l0 = z;
        o5cVar.setArchivedPullAnimation(r5cVar.x);
        return new wb9(o5cVar);
    }
}
