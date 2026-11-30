// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a2c extends ka {
    public final /* synthetic */ k2c d;

    public a2c(k2c k2cVar) {
        this.d = k2cVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 0 || i == 3;
    }

    @Override // r99
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // r99
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((b2c) this.d.b.get(i)).a;
    }

    @Override // r99
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        g2c g2cVar;
        int i2;
        boolean z;
        int i3;
        k2c k2cVar = this.d;
        ArrayList arrayList = k2cVar.b;
        long j = k2cVar.a;
        int i4 = na9Var.f;
        View view = na9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                g2c g2cVar2 = (g2c) view;
                g2cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !k2cVar.O.V0()) {
                    z2 = false;
                }
                g2cVar2.b5 = z2;
                g2cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((b2c) k2cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < k2cVar.b.size() ? ((b2c) k2cVar.b.get(i5)).c : null;
        g2c g2cVar3 = (g2c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = g2cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && g2cVar3.c5 == i && k2cVar.H;
        if (message != null) {
            i3 = ((e) k2cVar).currentAccount;
            y57 y57Var = new y57(i3, message, false, false);
            if (!k2cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                g2cVar = g2cVar3;
                i2 = i7;
                boolean z4 = z3;
                g2cVar.g0(tL_forumTopic, -j, y57Var, k2cVar.isInPreviewMode(), z4);
                z = z4;
                g2cVar.b5 = i != arrayList.size() - 1 || k2cVar.O.V0();
                boolean z5 = tL_forumTopic.pinned;
                g2cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                g2cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                g2cVar.c5 = i;
                if (!k2cVar.getMessagesController().B2(-j)) {
                    g2cVar.setTopicIcon(tL_forumTopic);
                }
                g2cVar.d0(k2cVar.b0.contains(Integer.valueOf(i2)), z);
                g2cVar.setDialogSelected(k2cVar.R0 != ((long) i2));
                g2cVar.b0(k2cVar.c0, true);
            }
            g2cVar3.r0 = true;
            g2cVar3.y = true;
            g2cVar3.O = tL_forumTopic;
            g2cVar3.J = (byte) 72;
            g2cVar3.V = 42.0f;
            g2cVar3.K = (byte) 72;
            g2cVar3.L = (byte) 78;
            long n = fg3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            g2cVar3.e0(n, y57Var, i8, false, false);
            g2cVar3.t0 = true;
            g2cVar3.t2 = i5 < b();
            g2cVar = g2cVar3;
        } else {
            g2cVar = g2cVar3;
            i2 = i7;
        }
        z = z3;
        if (!k2cVar.getMessagesController().B2(-j)) {
        }
        g2cVar.d0(k2cVar.b0.contains(Integer.valueOf(i2)), z);
        g2cVar.setDialogSelected(k2cVar.R0 != ((long) i2));
        g2cVar.b0(k2cVar.c0, true);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        k2c k2cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                z1c z1cVar = new z1c(this, k2cVar.getParentActivity());
                k2cVar.F0 = z1cVar;
                return new v89(z1cVar);
            }
            pl4 pl4Var = new pl4(viewGroup.getContext(), null);
            pl4Var.setViewType(24);
            pl4Var.setIsSingleCell(true);
            pl4Var.x = true;
            return new v89(pl4Var);
        }
        g2c g2cVar = new g2c(k2cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) k2cVar).currentAccount;
            boolean x = cec.x(ce7.s1(i2).X1(Long.valueOf(-k2cVar.a)));
            g2cVar.setForumIcon(pp4.e(mp4.k[0], ""));
            g2cVar.setTitleOverride(sc6.M0(!x ? 2131753051 : 2131753053, null));
            g2cVar.setCustomMessage(sc6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) k2cVar).inPreviewMode;
        g2cVar.l0 = z;
        g2cVar.setArchivedPullAnimation(k2cVar.x);
        return new v89(g2cVar);
    }
}
