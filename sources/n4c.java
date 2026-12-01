// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n4c extends ka {
    public final /* synthetic */ w4c d;

    public n4c(w4c w4cVar) {
        this.d = w4cVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 0 || i == 3;
    }

    @Override // bc9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((o4c) this.d.b.get(i)).a;
    }

    @Override // bc9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        t4c t4cVar;
        int i2;
        boolean z;
        int i3;
        w4c w4cVar = this.d;
        ArrayList arrayList = w4cVar.b;
        long j = w4cVar.a;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                t4c t4cVar2 = (t4c) view;
                t4cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !w4cVar.O.W0()) {
                    z2 = false;
                }
                t4cVar2.b5 = z2;
                t4cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((o4c) w4cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < w4cVar.b.size() ? ((o4c) w4cVar.b.get(i5)).c : null;
        t4c t4cVar3 = (t4c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = t4cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && t4cVar3.c5 == i && w4cVar.H;
        if (message != null) {
            i3 = ((e) w4cVar).currentAccount;
            a87 a87Var = new a87(i3, message, false, false);
            if (!w4cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                t4cVar = t4cVar3;
                i2 = i7;
                boolean z4 = z3;
                t4cVar.g0(tL_forumTopic, -j, a87Var, w4cVar.isInPreviewMode(), z4);
                z = z4;
                t4cVar.b5 = i != arrayList.size() - 1 || w4cVar.O.W0();
                boolean z5 = tL_forumTopic.pinned;
                t4cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                t4cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                t4cVar.c5 = i;
                if (!w4cVar.getMessagesController().B2(-j)) {
                    t4cVar.setTopicIcon(tL_forumTopic);
                }
                t4cVar.d0(w4cVar.b0.contains(Integer.valueOf(i2)), z);
                t4cVar.setDialogSelected(w4cVar.R0 != ((long) i2));
                t4cVar.a0(w4cVar.c0, true);
            }
            t4cVar3.r0 = true;
            t4cVar3.y = true;
            t4cVar3.O = tL_forumTopic;
            t4cVar3.J = (byte) 72;
            t4cVar3.V = 42.0f;
            t4cVar3.K = (byte) 72;
            t4cVar3.L = (byte) 78;
            long n = bh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            t4cVar3.e0(n, a87Var, i8, false, false);
            t4cVar3.t0 = true;
            t4cVar3.t2 = i5 < b();
            t4cVar = t4cVar3;
        } else {
            t4cVar = t4cVar3;
            i2 = i7;
        }
        z = z3;
        if (!w4cVar.getMessagesController().B2(-j)) {
        }
        t4cVar.d0(w4cVar.b0.contains(Integer.valueOf(i2)), z);
        t4cVar.setDialogSelected(w4cVar.R0 != ((long) i2));
        t4cVar.a0(w4cVar.c0, true);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        w4c w4cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                m4c m4cVar = new m4c(this, w4cVar.getParentActivity());
                w4cVar.F0 = m4cVar;
                return new db9(m4cVar);
            }
            sm4 sm4Var = new sm4(viewGroup.getContext(), null);
            sm4Var.setViewType(24);
            sm4Var.setIsSingleCell(true);
            sm4Var.x = true;
            return new db9(sm4Var);
        }
        t4c t4cVar = new t4c(w4cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) w4cVar).currentAccount;
            boolean x = ogc.x(fg7.s1(i2).X1(Long.valueOf(-w4cVar.a)));
            t4cVar.setForumIcon(rq4.e(oq4.k[0], ""));
            t4cVar.setTitleOverride(ve6.M0(!x ? 2131753051 : 2131753053, null));
            t4cVar.setCustomMessage(ve6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) w4cVar).inPreviewMode;
        t4cVar.l0 = z;
        t4cVar.setArchivedPullAnimation(w4cVar.x);
        return new db9(t4cVar);
    }
}
