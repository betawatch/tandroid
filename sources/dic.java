// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dic extends oa {
    public final /* synthetic */ lic d;

    public dic(lic licVar) {
        this.d = licVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 3;
    }

    @Override // gn9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((eic) this.d.b.get(i)).a;
    }

    @Override // gn9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        iic iicVar;
        int i2;
        boolean z;
        int i3;
        lic licVar = this.d;
        ArrayList arrayList = licVar.b;
        long j = licVar.a;
        int i4 = co9Var.f;
        View view = co9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                iic iicVar2 = (iic) view;
                iicVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !licVar.R.Y0()) {
                    z2 = false;
                }
                iicVar2.d5 = z2;
                iicVar2.e5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((eic) licVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < licVar.b.size() ? ((eic) licVar.b.get(i5)).c : null;
        iic iicVar3 = (iic) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = iicVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && iicVar3.e5 == i && licVar.K;
        if (message != null) {
            i3 = ((e) licVar).currentAccount;
            ug7 ug7Var = new ug7(i3, message, false, false);
            if (!licVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                iicVar = iicVar3;
                i2 = i7;
                boolean z4 = z3;
                iicVar.e0(tL_forumTopic, -j, ug7Var, licVar.isInPreviewMode(), z4);
                z = z4;
                iicVar.d5 = i != arrayList.size() - 1 || licVar.R.Y0();
                boolean z5 = tL_forumTopic.pinned;
                iicVar.w2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                iicVar.setPinForced(z5 && !tL_forumTopic.hidden);
                iicVar.e5 = i;
                if (!licVar.getMessagesController().B2(-j)) {
                    iicVar.setTopicIcon(tL_forumTopic);
                }
                iicVar.b0(licVar.e0.contains(Integer.valueOf(i2)), z);
                iicVar.setDialogSelected(licVar.U0 != ((long) i2));
                iicVar.Z(licVar.f0, true);
            }
            iicVar3.t0 = true;
            iicVar3.x = true;
            iicVar3.Q = tL_forumTopic;
            iicVar3.L = (byte) 72;
            iicVar3.a0 = 42.0f;
            iicVar3.M = (byte) 72;
            iicVar3.N = (byte) 78;
            long n = gl3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            iicVar3.c0(n, ug7Var, i8, false, false);
            iicVar3.v0 = true;
            iicVar3.v2 = i5 < b();
            iicVar = iicVar3;
        } else {
            iicVar = iicVar3;
            i2 = i7;
        }
        z = z3;
        if (!licVar.getMessagesController().B2(-j)) {
        }
        iicVar.b0(licVar.e0.contains(Integer.valueOf(i2)), z);
        iicVar.setDialogSelected(licVar.U0 != ((long) i2));
        iicVar.Z(licVar.f0, true);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        lic licVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                cic cicVar = new cic(this, licVar.getParentActivity());
                licVar.I0 = cicVar;
                return new lm9(cicVar);
            }
            js4 js4Var = new js4(viewGroup.getContext(), null);
            js4Var.setViewType(24);
            js4Var.setIsSingleCell(true);
            js4Var.x = true;
            return new lm9(js4Var);
        }
        iic iicVar = new iic(licVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) licVar).currentAccount;
            boolean x = muc.x(ep7.s1(i2).X1(Long.valueOf(-licVar.a)));
            iicVar.setForumIcon(lw4.d(iw4.k[0], ""));
            iicVar.setTitleOverride(on6.M0(!x ? 2131753053 : 2131753055, null));
            iicVar.setCustomMessage(on6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) licVar).inPreviewMode;
        iicVar.n0 = z;
        iicVar.setArchivedPullAnimation(licVar.x);
        return new lm9(iicVar);
    }
}
