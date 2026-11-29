// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jb5 extends t99 {
    public be2 c;
    public final int d;
    public ArrayList h;
    public y85 n;
    public final db5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public jb5(be2 be2Var, int i, db5 db5Var) {
        this.c = be2Var;
        this.d = i;
        this.r = db5Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, y85 y85Var) {
        this.h = arrayList;
        this.n = y85Var;
    }

    public final void F(u85 u85Var, boolean z) {
        this.s = z;
        for (int i = 0; i < u85Var.getChildCount(); i++) {
            View childAt = u85Var.getChildAt(i);
            if (childAt instanceof ib5) {
                ib5 ib5Var = (ib5) childAt;
                if (ib5Var.getVideoParticipant() != null) {
                    ib5Var.b(z);
                }
            }
        }
    }

    public final void G(u99 u99Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList2.clear();
            be2 be2Var = this.c;
            if (!be2Var.b.rtmp_stream) {
                arrayList2.addAll(be2Var.g);
            }
            arrayList.clear();
            be2 be2Var2 = this.c;
            if (!be2Var2.b.rtmp_stream) {
                arrayList.addAll(be2Var2.f);
            }
            f();
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        ArrayList arrayList4 = new ArrayList(arrayList);
        arrayList2.clear();
        be2 be2Var3 = this.c;
        if (!be2Var3.b.rtmp_stream) {
            arrayList2.addAll(be2Var3.g);
        }
        arrayList.clear();
        be2 be2Var4 = this.c;
        if (!be2Var4.b.rtmp_stream) {
            arrayList.addAll(be2Var4.f);
        }
        l08.a(new gb5(this, arrayList4, arrayList3), true).c(this);
        hm.V3(u99Var);
    }

    @Override // aa9
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        ce2 ce2Var;
        ib5 ib5Var = (ib5) xa9Var.a;
        ce2 ce2Var2 = ib5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            ce2Var = (ce2) arrayList.get(i);
            groupCallParticipant = ((ce2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size >= arrayList2.size()) {
                return;
            }
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
            ce2Var = null;
        }
        ib5Var.e(ce2Var, groupCallParticipant);
        if (ce2Var2 != null && !ce2Var2.equals(ce2Var) && ib5Var.L && ib5Var.getRenderer() != null) {
            ib5Var.b(false);
            if (ce2Var != null) {
                ib5Var.b(true);
                return;
            }
            return;
        }
        if (ib5Var.L) {
            if (ib5Var.getRenderer() == null && ce2Var != null && this.s) {
                ib5Var.b(true);
            } else {
                if (ib5Var.getRenderer() == null || ce2Var != null) {
                    return;
                }
                ib5Var.b(false);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new ib5(this, viewGroup.getContext()));
    }
}
