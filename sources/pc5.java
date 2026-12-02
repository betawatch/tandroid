// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pc5 extends tb9 {
    public yd2 c;
    public final int d;
    public ArrayList h;
    public ea5 n;
    public final jc5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public pc5(yd2 yd2Var, int i, jc5 jc5Var) {
        this.c = yd2Var;
        this.d = i;
        this.r = jc5Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ea5 ea5Var) {
        this.h = arrayList;
        this.n = ea5Var;
    }

    public final void F(aa5 aa5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < aa5Var.getChildCount(); i++) {
            View childAt = aa5Var.getChildAt(i);
            if (childAt instanceof oc5) {
                oc5 oc5Var = (oc5) childAt;
                if (oc5Var.getVideoParticipant() != null) {
                    oc5Var.b(z);
                }
            }
        }
    }

    public final void G(ub9 ub9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList2.clear();
            yd2 yd2Var = this.c;
            if (!yd2Var.b.rtmp_stream) {
                arrayList2.addAll(yd2Var.g);
            }
            arrayList.clear();
            yd2 yd2Var2 = this.c;
            if (!yd2Var2.b.rtmp_stream) {
                arrayList.addAll(yd2Var2.f);
            }
            f();
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        ArrayList arrayList4 = new ArrayList(arrayList);
        arrayList2.clear();
        yd2 yd2Var3 = this.c;
        if (!yd2Var3.b.rtmp_stream) {
            arrayList2.addAll(yd2Var3.g);
        }
        arrayList.clear();
        yd2 yd2Var4 = this.c;
        if (!yd2Var4.b.rtmp_stream) {
            arrayList.addAll(yd2Var4.f);
        }
        l28.a(new mc5(this, arrayList4, arrayList3), true).c(this);
        gl.W3(ub9Var);
    }

    @Override // cc9
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        zd2 zd2Var;
        oc5 oc5Var = (oc5) zc9Var.a;
        zd2 zd2Var2 = oc5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            zd2Var = (zd2) arrayList.get(i);
            groupCallParticipant = ((zd2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size >= arrayList2.size()) {
                return;
            }
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
            zd2Var = null;
        }
        oc5Var.e(zd2Var, groupCallParticipant);
        if (zd2Var2 != null && !zd2Var2.equals(zd2Var) && oc5Var.L && oc5Var.getRenderer() != null) {
            oc5Var.b(false);
            if (zd2Var != null) {
                oc5Var.b(true);
                return;
            }
            return;
        }
        if (oc5Var.L) {
            if (oc5Var.getRenderer() == null && zd2Var != null && this.s) {
                oc5Var.b(true);
            } else {
                if (oc5Var.getRenderer() == null || zd2Var != null) {
                    return;
                }
                oc5Var.b(false);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new oc5(this, viewGroup.getContext()));
    }
}
