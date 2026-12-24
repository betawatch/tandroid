// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ikc extends oa {
    public final /* synthetic */ qkc d;

    public ikc(qkc qkcVar) {
        this.d = qkcVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 3;
    }

    @Override // zo9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((jkc) this.d.b.get(i)).a;
    }

    @Override // zo9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        nkc nkcVar;
        int i2;
        boolean z;
        int i3;
        qkc qkcVar = this.d;
        ArrayList arrayList = qkcVar.b;
        long j = qkcVar.a;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                nkc nkcVar2 = (nkc) view;
                nkcVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !qkcVar.R.Z0()) {
                    z2 = false;
                }
                nkcVar2.d5 = z2;
                nkcVar2.e5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((jkc) qkcVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < qkcVar.b.size() ? ((jkc) qkcVar.b.get(i5)).c : null;
        nkc nkcVar3 = (nkc) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = nkcVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && nkcVar3.e5 == i && qkcVar.K;
        if (message != null) {
            i3 = ((e) qkcVar).currentAccount;
            fi7 fi7Var = new fi7(i3, message, false, false);
            if (!qkcVar.getMessagesController().E2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                nkcVar = nkcVar3;
                i2 = i7;
                boolean z4 = z3;
                nkcVar.d0(tL_forumTopic, -j, fi7Var, qkcVar.isInPreviewMode(), z4);
                z = z4;
                nkcVar.d5 = i != arrayList.size() - 1 || qkcVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                nkcVar.w2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                nkcVar.setPinForced(z5 && !tL_forumTopic.hidden);
                nkcVar.e5 = i;
                if (!qkcVar.getMessagesController().E2(-j)) {
                    nkcVar.setTopicIcon(tL_forumTopic);
                }
                nkcVar.a0(qkcVar.e0.contains(Integer.valueOf(i2)), z);
                nkcVar.setDialogSelected(qkcVar.U0 != ((long) i2));
                nkcVar.X(qkcVar.f0, true);
            }
            nkcVar3.t0 = true;
            nkcVar3.x = true;
            nkcVar3.Q = tL_forumTopic;
            nkcVar3.L = (byte) 72;
            nkcVar3.a0 = 42.0f;
            nkcVar3.M = (byte) 72;
            nkcVar3.N = (byte) 78;
            long n = km3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            nkcVar3.b0(n, fi7Var, i8, false, false);
            nkcVar3.v0 = true;
            nkcVar3.v2 = i5 < b();
            nkcVar = nkcVar3;
        } else {
            nkcVar = nkcVar3;
            i2 = i7;
        }
        z = z3;
        if (!qkcVar.getMessagesController().E2(-j)) {
        }
        nkcVar.a0(qkcVar.e0.contains(Integer.valueOf(i2)), z);
        nkcVar.setDialogSelected(qkcVar.U0 != ((long) i2));
        nkcVar.X(qkcVar.f0, true);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        qkc qkcVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                hkc hkcVar = new hkc(this, qkcVar.getParentActivity());
                qkcVar.I0 = hkcVar;
                return new eo9(hkcVar);
            }
            pt4 pt4Var = new pt4(viewGroup.getContext(), null);
            pt4Var.setViewType(24);
            pt4Var.setIsSingleCell(true);
            pt4Var.x = true;
            return new eo9(pt4Var);
        }
        nkc nkcVar = new nkc(qkcVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) qkcVar).currentAccount;
            boolean x = uwc.x(pq7.v1(i2).a2(Long.valueOf(-qkcVar.a)));
            nkcVar.setForumIcon(px4.d(mx4.k[0], ""));
            nkcVar.setTitleOverride(xo6.M0(!x ? 2131753021 : 2131753023, null));
            nkcVar.setCustomMessage(xo6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) qkcVar).inPreviewMode;
        nkcVar.n0 = z;
        nkcVar.setArchivedPullAnimation(qkcVar.x);
        return new eo9(nkcVar);
    }
}
