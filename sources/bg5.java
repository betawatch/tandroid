// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bg5 extends dg9 {
    public ze2 c;
    public final int d;
    public ArrayList h;
    public rd5 n;
    public final vf5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public bg5(ze2 ze2Var, int i, vf5 vf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.r = vf5Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, rd5 rd5Var) {
        this.h = arrayList;
        this.n = rd5Var;
    }

    public final void F(nd5 nd5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < nd5Var.getChildCount(); i++) {
            View childAt = nd5Var.getChildAt(i);
            if (childAt instanceof ag5) {
                ag5 ag5Var = (ag5) childAt;
                if (ag5Var.getVideoParticipant() != null) {
                    ag5Var.b(z);
                }
            }
        }
    }

    public final void G(eg9 eg9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList2.clear();
            ze2 ze2Var = this.c;
            if (!ze2Var.b.rtmp_stream) {
                arrayList2.addAll(ze2Var.g);
            }
            arrayList.clear();
            ze2 ze2Var2 = this.c;
            if (!ze2Var2.b.rtmp_stream) {
                arrayList.addAll(ze2Var2.f);
            }
            f();
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        ArrayList arrayList4 = new ArrayList(arrayList);
        arrayList2.clear();
        ze2 ze2Var3 = this.c;
        if (!ze2Var3.b.rtmp_stream) {
            arrayList2.addAll(ze2Var3.g);
        }
        arrayList.clear();
        ze2 ze2Var4 = this.c;
        if (!ze2Var4.b.rtmp_stream) {
            arrayList.addAll(ze2Var4.f);
        }
        r68.a(new yf5(this, arrayList4, arrayList3), true).c(this);
        bm.Y3(eg9Var);
    }

    @Override // jg9
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        af2 af2Var;
        ag5 ag5Var = (ag5) fh9Var.a;
        af2 af2Var2 = ag5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            af2Var = (af2) arrayList.get(i);
            groupCallParticipant = ((af2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size >= arrayList2.size()) {
                return;
            }
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
            af2Var = null;
        }
        ag5Var.e(af2Var, groupCallParticipant);
        if (af2Var2 != null && !af2Var2.equals(af2Var) && ag5Var.L && ag5Var.getRenderer() != null) {
            ag5Var.b(false);
            if (af2Var != null) {
                ag5Var.b(true);
                return;
            }
            return;
        }
        if (ag5Var.L) {
            if (ag5Var.getRenderer() == null && af2Var != null && this.s) {
                ag5Var.b(true);
            } else {
                if (ag5Var.getRenderer() == null || af2Var != null) {
                    return;
                }
                ag5Var.b(false);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new ag5(this, viewGroup.getContext()));
    }
}
