// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t9c extends oa {
    public final /* synthetic */ bac d;

    public t9c(bac bacVar) {
        this.d = bacVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 0 || i == 3;
    }

    @Override // jg9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((u9c) this.d.b.get(i)).a;
    }

    @Override // jg9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        y9c y9cVar;
        int i2;
        boolean z;
        int i3;
        bac bacVar = this.d;
        ArrayList arrayList = bacVar.b;
        long j = bacVar.a;
        int i4 = fh9Var.f;
        View view = fh9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                y9c y9cVar2 = (y9c) view;
                y9cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !bacVar.O.Y0()) {
                    z2 = false;
                }
                y9cVar2.a5 = z2;
                y9cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((u9c) bacVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < bacVar.b.size() ? ((u9c) bacVar.b.get(i5)).c : null;
        y9c y9cVar3 = (y9c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = y9cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && y9cVar3.b5 == i && bacVar.H;
        if (message != null) {
            i3 = ((e) bacVar).currentAccount;
            bb7 bb7Var = new bb7(i3, message, false, false);
            if (!bacVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                y9cVar = y9cVar3;
                i2 = i7;
                boolean z4 = z3;
                y9cVar.f0(tL_forumTopic, -j, bb7Var, bacVar.isInPreviewMode(), z4);
                z = z4;
                y9cVar.a5 = i != arrayList.size() - 1 || bacVar.O.Y0();
                boolean z5 = tL_forumTopic.pinned;
                y9cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                y9cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                y9cVar.b5 = i;
                if (!bacVar.getMessagesController().B2(-j)) {
                    y9cVar.setTopicIcon(tL_forumTopic);
                }
                y9cVar.c0(bacVar.b0.contains(Integer.valueOf(i2)), z);
                y9cVar.setDialogSelected(bacVar.R0 != ((long) i2));
                y9cVar.a0(bacVar.c0, true);
            }
            y9cVar3.q0 = true;
            y9cVar3.x = true;
            y9cVar3.N = tL_forumTopic;
            y9cVar3.I = (byte) 72;
            y9cVar3.U = 42.0f;
            y9cVar3.J = (byte) 72;
            y9cVar3.K = (byte) 78;
            long n = si3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            y9cVar3.d0(n, bb7Var, i8, false, false);
            y9cVar3.s0 = true;
            y9cVar3.s2 = i5 < b();
            y9cVar = y9cVar3;
        } else {
            y9cVar = y9cVar3;
            i2 = i7;
        }
        z = z3;
        if (!bacVar.getMessagesController().B2(-j)) {
        }
        y9cVar.c0(bacVar.b0.contains(Integer.valueOf(i2)), z);
        y9cVar.setDialogSelected(bacVar.R0 != ((long) i2));
        y9cVar.a0(bacVar.c0, true);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        bac bacVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                s9c s9cVar = new s9c(this, bacVar.getParentActivity());
                bacVar.F0 = s9cVar;
                return new of9(s9cVar);
            }
            ro4 ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setViewType(24);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = true;
            return new of9(ro4Var);
        }
        y9c y9cVar = new y9c(bacVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) bacVar).currentAccount;
            boolean x = tlc.x(mj7.s1(i2).X1(Long.valueOf(-bacVar.a)));
            y9cVar.setForumIcon(ps4.d(ms4.k[0], ""));
            y9cVar.setTitleOverride(ii6.M0(!x ? 2131753053 : 2131753055, null));
            y9cVar.setCustomMessage(ii6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) bacVar).inPreviewMode;
        y9cVar.k0 = z;
        y9cVar.setArchivedPullAnimation(bacVar.x);
        return new of9(y9cVar);
    }
}
