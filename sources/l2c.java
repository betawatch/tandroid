// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l2c extends la {
    public final /* synthetic */ u2c d;

    public l2c(u2c u2cVar) {
        this.d = u2cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 3;
    }

    @Override // aa9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((m2c) this.d.b.get(i)).a;
    }

    @Override // aa9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        r2c r2cVar;
        int i2;
        boolean z;
        int i3;
        u2c u2cVar = this.d;
        ArrayList arrayList = u2cVar.b;
        long j = u2cVar.a;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                r2c r2cVar2 = (r2c) view;
                r2cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !u2cVar.O.U0()) {
                    z2 = false;
                }
                r2cVar2.b5 = z2;
                r2cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((m2c) u2cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < u2cVar.b.size() ? ((m2c) u2cVar.b.get(i5)).c : null;
        r2c r2cVar3 = (r2c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = r2cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && r2cVar3.c5 == i && u2cVar.H;
        if (message != null) {
            i3 = ((e) u2cVar).currentAccount;
            s67 s67Var = new s67(i3, message, false, false);
            if (!u2cVar.getMessagesController().C2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                r2cVar = r2cVar3;
                i2 = i7;
                boolean z4 = z3;
                r2cVar.h0(tL_forumTopic, -j, s67Var, u2cVar.isInPreviewMode(), z4);
                z = z4;
                r2cVar.b5 = i != arrayList.size() - 1 || u2cVar.O.U0();
                boolean z5 = tL_forumTopic.pinned;
                r2cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                r2cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                r2cVar.c5 = i;
                if (!u2cVar.getMessagesController().C2(-j)) {
                    r2cVar.setTopicIcon(tL_forumTopic);
                }
                r2cVar.e0(u2cVar.b0.contains(Integer.valueOf(i2)), z);
                r2cVar.setDialogSelected(u2cVar.R0 != ((long) i2));
                r2cVar.c0(u2cVar.c0, true);
            }
            r2cVar3.r0 = true;
            r2cVar3.y = true;
            r2cVar3.O = tL_forumTopic;
            r2cVar3.J = (byte) 72;
            r2cVar3.V = 42.0f;
            r2cVar3.K = (byte) 72;
            r2cVar3.L = (byte) 78;
            long n = fh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            r2cVar3.f0(n, s67Var, i8, false, false);
            r2cVar3.t0 = true;
            r2cVar3.t2 = i5 < b();
            r2cVar = r2cVar3;
        } else {
            r2cVar = r2cVar3;
            i2 = i7;
        }
        z = z3;
        if (!u2cVar.getMessagesController().C2(-j)) {
        }
        r2cVar.e0(u2cVar.b0.contains(Integer.valueOf(i2)), z);
        r2cVar.setDialogSelected(u2cVar.R0 != ((long) i2));
        r2cVar.c0(u2cVar.c0, true);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        u2c u2cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                k2c k2cVar = new k2c(this, u2cVar.getParentActivity());
                u2cVar.F0 = k2cVar;
                return new e99(k2cVar);
            }
            xl4 xl4Var = new xl4(viewGroup.getContext(), null);
            xl4Var.setViewType(24);
            xl4Var.setIsSingleCell(true);
            xl4Var.x = true;
            return new e99(xl4Var);
        }
        r2c r2cVar = new r2c(u2cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) u2cVar).currentAccount;
            boolean x = nec.x(ye7.t1(i2).Y1(Long.valueOf(-u2cVar.a)));
            r2cVar.setForumIcon(up4.e(rp4.k[0], ""));
            r2cVar.setTitleOverride(nd6.M0(!x ? 2131753027 : 2131753029, null));
            r2cVar.setCustomMessage(nd6.M0(!x ? 2131753028 : 2131753030, null));
        }
        z = ((e) u2cVar).inPreviewMode;
        r2cVar.l0 = z;
        r2cVar.setArchivedPullAnimation(u2cVar.x);
        return new e99(r2cVar);
    }
}
