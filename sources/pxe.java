// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pxe extends ma {
    public final /* synthetic */ xxe d;

    public pxe(xxe xxeVar) {
        this.d = xxeVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 0 || i == 3;
    }

    @Override // gh9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((qxe) this.d.b.get(i)).a;
    }

    @Override // gh9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        uxe uxeVar;
        int i2;
        boolean z;
        int i3;
        xxe xxeVar = this.d;
        ArrayList arrayList = xxeVar.b;
        long j = xxeVar.a;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                uxe uxeVar2 = (uxe) view;
                uxeVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !xxeVar.R.Z0()) {
                    z2 = false;
                }
                uxeVar2.e5 = z2;
                uxeVar2.f5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((qxe) xxeVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < xxeVar.b.size() ? ((qxe) xxeVar.b.get(i5)).c : null;
        uxe uxeVar3 = (uxe) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = uxeVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && uxeVar3.f5 == i && xxeVar.K;
        if (message != null) {
            i3 = ((e) xxeVar).currentAccount;
            dc7 dc7Var = new dc7(i3, message, false, false);
            if (!xxeVar.getMessagesController().F2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                uxeVar = uxeVar3;
                i2 = i7;
                boolean z4 = z3;
                uxeVar.f0(tL_forumTopic, -j, dc7Var, xxeVar.isInPreviewMode(), z4);
                z = z4;
                uxeVar.e5 = i != arrayList.size() - 1 || xxeVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                uxeVar.x2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                uxeVar.setPinForced(z5 && !tL_forumTopic.hidden);
                uxeVar.f5 = i;
                if (!xxeVar.getMessagesController().F2(-j)) {
                    uxeVar.setTopicIcon(tL_forumTopic);
                }
                uxeVar.c0(xxeVar.e0.contains(Integer.valueOf(i2)), z);
                uxeVar.setDialogSelected(xxeVar.U0 != ((long) i2));
                uxeVar.a0(xxeVar.f0, true);
            }
            uxeVar3.t0 = true;
            uxeVar3.x = true;
            uxeVar3.Q = tL_forumTopic;
            uxeVar3.L = (byte) 72;
            uxeVar3.a0 = 42.0f;
            uxeVar3.M = (byte) 72;
            uxeVar3.N = (byte) 78;
            long n = gj3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            uxeVar3.d0(n, dc7Var, i8, false, false);
            uxeVar3.v0 = true;
            uxeVar3.w2 = i5 < b();
            uxeVar = uxeVar3;
        } else {
            uxeVar = uxeVar3;
            i2 = i7;
        }
        z = z3;
        if (!xxeVar.getMessagesController().F2(-j)) {
        }
        uxeVar.c0(xxeVar.e0.contains(Integer.valueOf(i2)), z);
        uxeVar.setDialogSelected(xxeVar.U0 != ((long) i2));
        uxeVar.a0(xxeVar.f0, true);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        xxe xxeVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                oxe oxeVar = new oxe(this, xxeVar.getParentActivity());
                xxeVar.I0 = oxeVar;
                return new mg9(oxeVar);
            }
            lp4 lp4Var = new lp4(viewGroup.getContext(), null);
            lp4Var.setViewType(24);
            lp4Var.setIsSingleCell(true);
            lp4Var.x = true;
            return new mg9(lp4Var);
        }
        uxe uxeVar = new uxe(xxeVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) xxeVar).currentAccount;
            boolean x = faf.x(mk7.w1(i2).b2(Long.valueOf(-xxeVar.a)));
            uxeVar.setForumIcon(lt4.d(it4.k[0], ""));
            uxeVar.setTitleOverride(fj6.M0(!x ? 2131753021 : 2131753023, null));
            uxeVar.setCustomMessage(fj6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) xxeVar).inPreviewMode;
        uxeVar.n0 = z;
        uxeVar.setArchivedPullAnimation(xxeVar.x);
        return new mg9(uxeVar);
    }
}
