// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mue extends ma {
    public final /* synthetic */ uue d;

    public mue(uue uueVar) {
        this.d = uueVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 0 || i == 3;
    }

    @Override // of9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // of9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((nue) this.d.b.get(i)).a;
    }

    @Override // of9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        rue rueVar;
        int i2;
        boolean z;
        int i3;
        uue uueVar = this.d;
        ArrayList arrayList = uueVar.b;
        long j = uueVar.a;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                rue rueVar2 = (rue) view;
                rueVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !uueVar.R.Z0()) {
                    z2 = false;
                }
                rueVar2.e5 = z2;
                rueVar2.f5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((nue) uueVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < uueVar.b.size() ? ((nue) uueVar.b.get(i5)).c : null;
        rue rueVar3 = (rue) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = rueVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && rueVar3.f5 == i && uueVar.K;
        if (message != null) {
            i3 = ((e) uueVar).currentAccount;
            xa7 xa7Var = new xa7(i3, message, false, false);
            if (!uueVar.getMessagesController().F2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                rueVar = rueVar3;
                i2 = i7;
                boolean z4 = z3;
                rueVar.f0(tL_forumTopic, -j, xa7Var, uueVar.isInPreviewMode(), z4);
                z = z4;
                rueVar.e5 = i != arrayList.size() - 1 || uueVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                rueVar.x2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                rueVar.setPinForced(z5 && !tL_forumTopic.hidden);
                rueVar.f5 = i;
                if (!uueVar.getMessagesController().F2(-j)) {
                    rueVar.setTopicIcon(tL_forumTopic);
                }
                rueVar.c0(uueVar.e0.contains(Integer.valueOf(i2)), z);
                rueVar.setDialogSelected(uueVar.U0 != ((long) i2));
                rueVar.Z(uueVar.f0, true);
            }
            rueVar3.t0 = true;
            rueVar3.x = true;
            rueVar3.Q = tL_forumTopic;
            rueVar3.L = (byte) 72;
            rueVar3.a0 = 42.0f;
            rueVar3.M = (byte) 72;
            rueVar3.N = (byte) 78;
            long n = fj3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            rueVar3.d0(n, xa7Var, i8, false, false);
            rueVar3.v0 = true;
            rueVar3.w2 = i5 < b();
            rueVar = rueVar3;
        } else {
            rueVar = rueVar3;
            i2 = i7;
        }
        z = z3;
        if (!uueVar.getMessagesController().F2(-j)) {
        }
        rueVar.c0(uueVar.e0.contains(Integer.valueOf(i2)), z);
        rueVar.setDialogSelected(uueVar.U0 != ((long) i2));
        rueVar.Z(uueVar.f0, true);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        uue uueVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                lue lueVar = new lue(this, uueVar.getParentActivity());
                uueVar.I0 = lueVar;
                return new ue9(lueVar);
            }
            kp4 kp4Var = new kp4(viewGroup.getContext(), null);
            kp4Var.setViewType(24);
            kp4Var.setIsSingleCell(true);
            kp4Var.x = true;
            return new ue9(kp4Var);
        }
        rue rueVar = new rue(uueVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) uueVar).currentAccount;
            boolean x = n6f.x(gj7.w1(i2).b2(Long.valueOf(-uueVar.a)));
            rueVar.setForumIcon(kt4.d(ht4.k[0], ""));
            rueVar.setTitleOverride(ki6.M0(!x ? 2131753021 : 2131753023, null));
            rueVar.setCustomMessage(ki6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) uueVar).inPreviewMode;
        rueVar.n0 = z;
        rueVar.setArchivedPullAnimation(uueVar.x);
        return new ue9(rueVar);
    }
}
