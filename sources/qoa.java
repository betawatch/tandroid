// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class qoa extends noa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ toa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public pbb s;
    public final int w;
    public final ooa x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r19.s = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qoa(toa toaVar, Context context, int i, boolean z) {
        super(toaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = toaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = toaVar.y1;
        long j = toaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        pbb pbbVar = null;
        if (!TextUtils.isEmpty(toaVar.getStoriesHashtag())) {
            pbb pbbVar2 = toaVar.X1;
            if (pbbVar2 == null) {
                pbbVar2 = new kbb(currentAccount, TextUtils.isEmpty(toaVar.getStoriesHashtagUsername()) ? null : toaVar.getStoriesHashtagUsername(), toaVar.getStoriesHashtag());
                toaVar.X1 = pbbVar2;
            }
            pbbVar = pbbVar2;
            this.s = pbbVar;
        } else if (toaVar.getStoriesArea() != null) {
            pbb pbbVar3 = toaVar.X1;
            if (pbbVar3 == null) {
                pbbVar3 = new kbb(currentAccount, toaVar.getStoriesArea());
                toaVar.X1 = pbbVar3;
            }
            pbbVar = pbbVar3;
            this.s = pbbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = yg7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                pbbVar = eVar.getMessagesController().O1().z(0, i, toaVar.m1, true);
                this.s = pbbVar;
            } else {
                wbb O1 = eVar.getMessagesController().O1();
                long j2 = toaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    pbbVar = O1.z(i2, -1, j2, true);
                    this.s = pbbVar;
                }
                i2 = i3;
                pbbVar = O1.z(i2, -1, j2, true);
                this.s = pbbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (pbbVar != null) {
            this.w = pbbVar.o();
            this.x = new ooa(this, eVar.getMessagesController().O1(), toaVar.m1, this.s.c);
        }
        N();
    }

    @Override // noa, kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // noa, tb9
    public final String F(int i) {
        s87 s87Var;
        TL_stories.StoryItem storyItem;
        pbb pbbVar = this.s;
        if (pbbVar == null || i < 0 || i >= pbbVar.i.size() || (s87Var = (s87) this.s.i.get(i)) == null || (storyItem = s87Var.l) == null) {
            return null;
        }
        return of6.e0(storyItem.date, true);
    }

    @Override // noa, tb9
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        pbb pbbVar;
        if (this.h || (pbbVar = this.s) == null) {
            return false;
        }
        if (pbbVar instanceof jbb) {
            toa toaVar = this.G;
            TLRPC.User X1 = yg7.s1(toaVar.y1.getCurrentAccount()).X1(Long.valueOf(toaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= pbbVar.i.size()) {
            return false;
        }
        s87 s87Var = (s87) this.s.i.get(i);
        pbb pbbVar2 = this.s;
        if (pbbVar2.f > 0) {
            return true;
        }
        return pbbVar2.m(s87Var.e1());
    }

    public final void N() {
        nna nnaVar;
        nna nnaVar2;
        nna nnaVar3;
        nna nnaVar4;
        pbb pbbVar = this.s;
        if (pbbVar == null || this.h) {
            return;
        }
        toa toaVar = this.G;
        boolean z = toaVar.o1;
        nna[] nnaVarArr = toaVar.n0;
        int[] iArr = toaVar.p1;
        if ((!z || (toaVar.n1 && pbbVar.g() > 1)) && this.s.g() > 0 && !toaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (nnaVarArr != null && (nnaVar3 = nnaVarArr[0]) != null && (nnaVar4 = nnaVarArr[1]) != null && nnaVar3.h != null && nnaVar4.h != null) {
                    toaVar.z1(false);
                }
                toaVar.n1 = iArr[1] == 1;
            } else if (toaVar.n1) {
                toaVar.n1 = false;
                iArr[1] = Math.max(2, lka.p1);
                if (nnaVarArr != null && (nnaVar = nnaVarArr[0]) != null && (nnaVar2 = nnaVarArr[1]) != null && nnaVar.h != null && nnaVar2.h != null) {
                    toaVar.z1(false);
                }
            }
            toaVar.o1 = true;
        }
    }

    public final int O() {
        toa toaVar = this.G;
        zma zmaVar = toaVar.K;
        int[] iArr = toaVar.p1;
        return this == zmaVar ? iArr[0] : toaVar.x1(this) != -1 ? iArr[1] : toaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // noa, rc9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // noa, rc9
    public final int d(int i) {
        return 19;
    }

    @Override // noa, rc9
    public final int e() {
        return b();
    }

    @Override // rc9
    public void f() {
        if (this.s != null) {
            toa toaVar = this.G;
            if (toaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = yg7.s1(this.s.c).O1().E(toaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // noa, rc9
    public final void t(od9 od9Var, int i) {
        if (this.s == null || od9Var.f != 19) {
            return;
        }
        View view = od9Var.a;
        if (view instanceof xoa) {
            xoa xoaVar = (xoa) view;
            xoaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    xoaVar.g0 = false;
                    xoaVar.k(O(), null, false);
                    xoaVar.e0 = true;
                    return;
                }
                s87 s87Var = (s87) this.s.i.get(size);
                xoaVar.g0 = s87Var != null && this.s.m(s87Var.e1());
                toa toaVar = this.G;
                xoaVar.setReorder(toaVar.l0() || xoaVar.g0);
                xoaVar.h = toaVar.q0();
                xoaVar.k(O(), s87Var, false);
                if (!toaVar.F1 || s87Var == null) {
                    xoaVar.i(false, false);
                } else {
                    xoaVar.i(toaVar.c1[(s87.B0(s87Var.k) > toaVar.m1 ? 1 : (s87.B0(s87Var.k) == toaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) >= 0, true);
                }
                xoaVar.l(this.y, false);
                return;
            }
            vbb vbbVar = (vbb) arrayList.get(i);
            xoaVar.g0 = false;
            s87 s87Var2 = vbbVar.L;
            if (s87Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = vbbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = vbbVar.f;
                poa poaVar = new poa(this.s.c, tL_storyItem);
                vbbVar.L = poaVar;
                poaVar.m = vbbVar;
                s87Var2 = poaVar;
            }
            xoaVar.k(O(), s87Var2, false);
            xoaVar.e0 = true;
            xoaVar.setReorder(false);
            xoaVar.i(false, false);
        }
    }

    @Override // noa, rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        od9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof xoa) {
            ((xoa) view).e0 = true;
        }
        return x;
    }

    @Override // noa
    public final int L(int i) {
        return i;
    }

    public qoa(toa toaVar, Context context, boolean z) {
        this(toaVar, context, 0, z);
    }
}
