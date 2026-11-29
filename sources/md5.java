// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class md5 extends t99 {
    public be2 c;
    public final int d;
    public ArrayList f;
    public y85 h;
    public final db5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public md5(be2 be2Var, int i, db5 db5Var) {
        this.c = be2Var;
        this.d = i;
        this.n = db5Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E(kb5 kb5Var, boolean z) {
        if (z) {
            if (kb5Var.getRenderer() == null) {
                kb5Var.setRenderer(ec5.c(this.f, this.h, null, null, kb5Var, kb5Var.getParticipant(), this.c, this.n));
            }
        } else if (kb5Var.getRenderer() != null) {
            kb5Var.getRenderer().setTabletGridView(null);
            kb5Var.setRenderer(null);
        }
    }

    public final int F() {
        u99 u99Var = this.n.f4;
        int size = this.e.size();
        return size <= 1 ? u99Var.getMeasuredHeight() : size <= 4 ? u99Var.getMeasuredHeight() / 2 : (int) (u99Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, y85 y85Var) {
        this.f = arrayList;
        this.h = y85Var;
    }

    public final void H(u99 u99Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                View childAt = u99Var.getChildAt(i);
                if (childAt instanceof kb5) {
                    kb5 kb5Var = (kb5) childAt;
                    if (kb5Var.getParticipant() != null) {
                        E(kb5Var, z);
                    }
                }
            }
        }
    }

    public final void I(u99 u99Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (!z) {
            arrayList.clear();
            arrayList.addAll(this.c.f);
            f();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            l08.a(new l62(this, arrayList2, (byte) 3), true).c(this);
            hm.V3(u99Var);
        }
    }

    @Override // aa9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        int i2;
        kb5 kb5Var = (kb5) xa9Var.a;
        ce2 participant = kb5Var.getParticipant();
        ArrayList arrayList = this.e;
        ce2 ce2Var = (ce2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((ce2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            kb5Var.a = i2;
            kb5Var.b = this;
            if (kb5Var.getMeasuredHeight() != F()) {
                kb5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            kb5Var.d = ce2Var;
            if (participant == null && !participant.equals(ce2Var) && kb5Var.e && kb5Var.getRenderer() != null) {
                E(kb5Var, false);
                E(kb5Var, true);
                return;
            } else {
                if (kb5Var.getRenderer() == null) {
                    kb5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        kb5Var.a = i2;
        kb5Var.b = this;
        if (kb5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        kb5Var.d = ce2Var;
        if (participant == null) {
        }
        if (kb5Var.getRenderer() == null) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new e99(new xa5(this, viewGroup.getContext()));
    }
}
