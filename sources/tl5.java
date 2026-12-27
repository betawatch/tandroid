// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tl5 extends on9 {
    public vg2 c;
    public final int d;
    public ArrayList h;
    public ij5 n;
    public final nl5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public tl5(vg2 vg2Var, int i, nl5 nl5Var) {
        this.c = vg2Var;
        this.d = i;
        this.r = nl5Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ij5 ij5Var) {
        this.h = arrayList;
        this.n = ij5Var;
    }

    public final void F(ej5 ej5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < ej5Var.getChildCount(); i++) {
            View childAt = ej5Var.getChildAt(i);
            if (childAt instanceof sl5) {
                sl5 sl5Var = (sl5) childAt;
                if (sl5Var.getVideoParticipant() != null) {
                    sl5Var.b(z);
                }
            }
        }
    }

    public final void G(pn9 pn9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList2.clear();
            vg2 vg2Var = this.c;
            if (!vg2Var.b.rtmp_stream) {
                arrayList2.addAll(vg2Var.g);
            }
            arrayList.clear();
            vg2 vg2Var2 = this.c;
            if (!vg2Var2.b.rtmp_stream) {
                arrayList.addAll(vg2Var2.f);
            }
            f();
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        ArrayList arrayList4 = new ArrayList(arrayList);
        arrayList2.clear();
        vg2 vg2Var3 = this.c;
        if (!vg2Var3.b.rtmp_stream) {
            arrayList2.addAll(vg2Var3.g);
        }
        arrayList.clear();
        vg2 vg2Var4 = this.c;
        if (!vg2Var4.b.rtmp_stream) {
            arrayList.addAll(vg2Var4.f);
        }
        oae.b(new ql5(this, arrayList4, arrayList3), true).c(this);
        an.a4(pn9Var);
    }

    @Override // un9
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        wg2 wg2Var;
        sl5 sl5Var = (sl5) qo9Var.a;
        wg2 wg2Var2 = sl5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            wg2Var = (wg2) arrayList.get(i);
            groupCallParticipant = ((wg2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size >= arrayList2.size()) {
                return;
            }
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
            wg2Var = null;
        }
        sl5Var.e(wg2Var, groupCallParticipant);
        if (wg2Var2 != null && !wg2Var2.equals(wg2Var) && sl5Var.O && sl5Var.getRenderer() != null) {
            sl5Var.b(false);
            if (wg2Var != null) {
                sl5Var.b(true);
                return;
            }
            return;
        }
        if (sl5Var.O) {
            if (sl5Var.getRenderer() == null && wg2Var != null && this.s) {
                sl5Var.b(true);
            } else {
                if (sl5Var.getRenderer() == null || wg2Var != null) {
                    return;
                }
                sl5Var.b(false);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new sl5(this, viewGroup.getContext()));
    }
}
