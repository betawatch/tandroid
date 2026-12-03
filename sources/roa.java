// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class roa extends ooa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ uoa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public qbb s;
    public final int w;
    public final poa x;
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
    public roa(uoa uoaVar, Context context, int i, boolean z) {
        super(uoaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = uoaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = uoaVar.y1;
        long j = uoaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        qbb qbbVar = null;
        if (!TextUtils.isEmpty(uoaVar.getStoriesHashtag())) {
            qbb qbbVar2 = uoaVar.Z1;
            if (qbbVar2 == null) {
                qbbVar2 = new lbb(currentAccount, TextUtils.isEmpty(uoaVar.getStoriesHashtagUsername()) ? null : uoaVar.getStoriesHashtagUsername(), uoaVar.getStoriesHashtag());
                uoaVar.Z1 = qbbVar2;
            }
            qbbVar = qbbVar2;
            this.s = qbbVar;
        } else if (uoaVar.getStoriesArea() != null) {
            qbb qbbVar3 = uoaVar.Z1;
            if (qbbVar3 == null) {
                qbbVar3 = new lbb(currentAccount, uoaVar.getStoriesArea());
                uoaVar.Z1 = qbbVar3;
            }
            qbbVar = qbbVar3;
            this.s = qbbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = ah7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                qbbVar = eVar.getMessagesController().O1().z(0, i, uoaVar.m1, true);
                this.s = qbbVar;
            } else {
                xbb O1 = eVar.getMessagesController().O1();
                long j2 = uoaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    qbbVar = O1.z(i2, -1, j2, true);
                    this.s = qbbVar;
                }
                i2 = i3;
                qbbVar = O1.z(i2, -1, j2, true);
                this.s = qbbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (qbbVar != null) {
            this.w = qbbVar.o();
            this.x = new poa(this, eVar.getMessagesController().O1(), uoaVar.m1, this.s.c);
        }
        N();
    }

    @Override // ooa, lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // ooa, ub9
    public final String F(int i) {
        u87 u87Var;
        TL_stories.StoryItem storyItem;
        qbb qbbVar = this.s;
        if (qbbVar == null || i < 0 || i >= qbbVar.i.size() || (u87Var = (u87) this.s.i.get(i)) == null || (storyItem = u87Var.l) == null) {
            return null;
        }
        return qf6.e0(storyItem.date, true);
    }

    @Override // ooa, ub9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        qbb qbbVar;
        if (this.h || (qbbVar = this.s) == null) {
            return false;
        }
        if (qbbVar instanceof kbb) {
            uoa uoaVar = this.G;
            TLRPC.User X1 = ah7.s1(uoaVar.y1.getCurrentAccount()).X1(Long.valueOf(uoaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= qbbVar.i.size()) {
            return false;
        }
        u87 u87Var = (u87) this.s.i.get(i);
        qbb qbbVar2 = this.s;
        if (qbbVar2.f > 0) {
            return true;
        }
        return qbbVar2.m(u87Var.f1());
    }

    public final void N() {
        pna pnaVar;
        pna pnaVar2;
        pna pnaVar3;
        pna pnaVar4;
        qbb qbbVar = this.s;
        if (qbbVar == null || this.h) {
            return;
        }
        uoa uoaVar = this.G;
        boolean z = uoaVar.o1;
        pna[] pnaVarArr = uoaVar.n0;
        int[] iArr = uoaVar.p1;
        if ((!z || (uoaVar.n1 && qbbVar.g() > 1)) && this.s.g() > 0 && !uoaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (pnaVarArr != null && (pnaVar3 = pnaVarArr[0]) != null && (pnaVar4 = pnaVarArr[1]) != null && pnaVar3.h != null && pnaVar4.h != null) {
                    uoaVar.E1(false);
                }
                uoaVar.n1 = iArr[1] == 1;
            } else if (uoaVar.n1) {
                uoaVar.n1 = false;
                iArr[1] = Math.max(2, mka.p1);
                if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (pnaVar2 = pnaVarArr[1]) != null && pnaVar.h != null && pnaVar2.h != null) {
                    uoaVar.E1(false);
                }
            }
            uoaVar.o1 = true;
        }
    }

    public final int O() {
        uoa uoaVar = this.G;
        bna bnaVar = uoaVar.K;
        int[] iArr = uoaVar.p1;
        return this == bnaVar ? iArr[0] : uoaVar.C1(this) != -1 ? iArr[1] : uoaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((u87) this.s.i.get(i)).f1()));
            }
        }
        return arrayList;
    }

    public final void Q() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // ooa, sc9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // ooa, sc9
    public final int d(int i) {
        return 19;
    }

    @Override // ooa, sc9
    public final int e() {
        return b();
    }

    @Override // sc9
    public void f() {
        if (this.s != null) {
            uoa uoaVar = this.G;
            if (uoaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ah7.s1(this.s.c).O1().E(uoaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // ooa, sc9
    public final void t(pd9 pd9Var, int i) {
        if (this.s == null || pd9Var.f != 19) {
            return;
        }
        View view = pd9Var.a;
        if (view instanceof yoa) {
            yoa yoaVar = (yoa) view;
            yoaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    yoaVar.g0 = false;
                    yoaVar.k(O(), null, false);
                    yoaVar.e0 = true;
                    return;
                }
                u87 u87Var = (u87) this.s.i.get(size);
                yoaVar.g0 = u87Var != null && this.s.m(u87Var.f1());
                uoa uoaVar = this.G;
                yoaVar.setReorder(uoaVar.o0() || yoaVar.g0);
                yoaVar.h = uoaVar.u0();
                yoaVar.k(O(), u87Var, false);
                if (!uoaVar.F1 || u87Var == null) {
                    yoaVar.i(false, false);
                } else {
                    yoaVar.i(uoaVar.c1[(u87.B0(u87Var.k) > uoaVar.m1 ? 1 : (u87.B0(u87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(u87Var.f1()) >= 0, true);
                }
                yoaVar.l(this.y, false);
                return;
            }
            wbb wbbVar = (wbb) arrayList.get(i);
            yoaVar.g0 = false;
            u87 u87Var2 = wbbVar.L;
            if (u87Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = wbbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = wbbVar.f;
                qoa qoaVar = new qoa(this.s.c, tL_storyItem);
                wbbVar.L = qoaVar;
                qoaVar.m = wbbVar;
                u87Var2 = qoaVar;
            }
            yoaVar.k(O(), u87Var2, false);
            yoaVar.e0 = true;
            yoaVar.setReorder(false);
            yoaVar.i(false, false);
        }
    }

    @Override // ooa, sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        pd9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof yoa) {
            ((yoa) view).e0 = true;
        }
        return x;
    }

    @Override // ooa
    public final int L(int i) {
        return i;
    }

    public roa(uoa uoaVar, Context context, boolean z) {
        this(uoaVar, context, 0, z);
    }
}
