// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m3e extends oa {
    public final /* synthetic */ u3e d;

    public m3e(u3e u3eVar) {
        this.d = u3eVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 0 || i == 3;
    }

    @Override // to9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((n3e) this.d.b.get(i)).a;
    }

    @Override // to9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        r3e r3eVar;
        int i2;
        boolean z;
        int i3;
        u3e u3eVar = this.d;
        ArrayList arrayList = u3eVar.b;
        long j = u3eVar.a;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                r3e r3eVar2 = (r3e) view;
                r3eVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !u3eVar.R.Z0()) {
                    z2 = false;
                }
                r3eVar2.e5 = z2;
                r3eVar2.f5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((n3e) u3eVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < u3eVar.b.size() ? ((n3e) u3eVar.b.get(i5)).c : null;
        r3e r3eVar3 = (r3e) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = r3eVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && r3eVar3.f5 == i && u3eVar.K;
        if (message != null) {
            i3 = ((e) u3eVar).currentAccount;
            vh7 vh7Var = new vh7(i3, message, false, false);
            if (!u3eVar.getMessagesController().F2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                r3eVar = r3eVar3;
                i2 = i7;
                boolean z4 = z3;
                r3eVar.d0(tL_forumTopic, -j, vh7Var, u3eVar.isInPreviewMode(), z4);
                z = z4;
                r3eVar.e5 = i != arrayList.size() - 1 || u3eVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                r3eVar.x2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                r3eVar.setPinForced(z5 && !tL_forumTopic.hidden);
                r3eVar.f5 = i;
                if (!u3eVar.getMessagesController().F2(-j)) {
                    r3eVar.setTopicIcon(tL_forumTopic);
                }
                r3eVar.a0(u3eVar.e0.contains(Integer.valueOf(i2)), z);
                r3eVar.setDialogSelected(u3eVar.U0 != ((long) i2));
                r3eVar.X(u3eVar.f0, true);
            }
            r3eVar3.t0 = true;
            r3eVar3.x = true;
            r3eVar3.Q = tL_forumTopic;
            r3eVar3.L = (byte) 72;
            r3eVar3.a0 = 42.0f;
            r3eVar3.M = (byte) 72;
            r3eVar3.N = (byte) 78;
            long n = dm3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            r3eVar3.b0(n, vh7Var, i8, false, false);
            r3eVar3.v0 = true;
            r3eVar3.w2 = i5 < b();
            r3eVar = r3eVar3;
        } else {
            r3eVar = r3eVar3;
            i2 = i7;
        }
        z = z3;
        if (!u3eVar.getMessagesController().F2(-j)) {
        }
        r3eVar.a0(u3eVar.e0.contains(Integer.valueOf(i2)), z);
        r3eVar.setDialogSelected(u3eVar.U0 != ((long) i2));
        r3eVar.X(u3eVar.f0, true);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        u3e u3eVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                l3e l3eVar = new l3e(this, u3eVar.getParentActivity());
                u3eVar.I0 = l3eVar;
                return new yn9(l3eVar);
            }
            it4 it4Var = new it4(viewGroup.getContext(), null);
            it4Var.setViewType(24);
            it4Var.setIsSingleCell(true);
            it4Var.x = true;
            return new yn9(it4Var);
        }
        r3e r3eVar = new r3e(u3eVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) u3eVar).currentAccount;
            boolean x = zfe.x(kq7.w1(i2).b2(Long.valueOf(-u3eVar.a)));
            r3eVar.setForumIcon(jx4.d(gx4.k[0], ""));
            r3eVar.setTitleOverride(qo6.M0(!x ? 2131753021 : 2131753023, null));
            r3eVar.setCustomMessage(qo6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) u3eVar).inPreviewMode;
        r3eVar.n0 = z;
        r3eVar.setArchivedPullAnimation(u3eVar.x);
        return new yn9(r3eVar);
    }
}
