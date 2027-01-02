// default package

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iea implements hq4, fg7, xj3 {
    public final /* synthetic */ yga a;

    public /* synthetic */ iea(yga ygaVar) {
        this.a = ygaVar;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // fg7
    public final void a(String str) {
        this.a.D0(str);
    }

    public final void b(boolean z) {
        yga ygaVar = this.a;
        if (!z) {
            ygaVar.requestLayout();
        }
        ygaVar.setVisibleHeight(ygaVar.D1);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        yga ygaVar = this.a;
        SparseArray[] sparseArrayArr = ygaVar.S0;
        e eVar = ygaVar.k1;
        ArrayList arrayList2 = new ArrayList();
        boolean z3 = true;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (i3 < 0) {
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i5 = 0; i5 < sparseArrayArr[i3].size(); i5++) {
                arrayList3.add(Integer.valueOf(sparseArrayArr[i3].keyAt(i5)));
            }
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            while (i4 < size) {
                Object obj = arrayList3.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0) {
                    arrayList2.add((n57) sparseArrayArr[i3].get(num.intValue()));
                }
            }
            sparseArrayArr[i3].clear();
            i3--;
        }
        ygaVar.T0 = 0;
        ygaVar.s1(false);
        mga mgaVar = ygaVar.K;
        if (mgaVar != null) {
            mgaVar.x.clear();
        }
        UndoView undoView = null;
        if (arrayList.size() <= 1 && ((gg7) arrayList.get(0)).a != eVar.getUserConfig().e() && charSequence == null) {
            long j = ((gg7) arrayList.get(0)).a;
            Bundle m = sr2.m("scrollToTopOnResume", true);
            if (pth.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (pth.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!eVar.getMessagesController().C(m, dk3Var, null, null)) {
                    return true;
                }
            }
            eVar.getNotificationCenter().k(jq7.s, new Object[0]);
            ku1 ku1Var = new ku1(m);
            dp4.a(ku1Var, (gg7) arrayList.get(0));
            dk3Var.presentFragment(ku1Var, true);
            ku1Var.tc(arrayList2);
            return true;
        }
        ygaVar.P1(true);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            long j2 = ((gg7) arrayList.get(i6)).a;
            if (charSequence != null) {
                eVar.getSendMessagesHelper().q0(s6a.f(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            eVar.getSendMessagesHelper().p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i6++;
            z3 = z3;
            undoView = undoView;
        }
        boolean z4 = z3;
        UndoView undoView2 = undoView;
        dk3Var.finishFragment();
        UndoView undoView3 = eVar instanceof ProfileActivity ? ((ProfileActivity) eVar).P : undoView2;
        if (undoView3 == null) {
            return z4;
        }
        if (arrayList.size() == z4) {
            undoView3.m(((gg7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
            return z4;
        }
        undoView3.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
        return z4;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }
}
