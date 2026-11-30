// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class pla extends mla {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ sla G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public l8b s;
    public final int w;
    public final nla x;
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
    public pla(sla slaVar, Context context, int i, boolean z) {
        super(slaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = slaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = slaVar.y1;
        long j = slaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        l8b l8bVar = null;
        if (!TextUtils.isEmpty(slaVar.getStoriesHashtag())) {
            l8b l8bVar2 = slaVar.X1;
            if (l8bVar2 == null) {
                l8bVar2 = new g8b(currentAccount, TextUtils.isEmpty(slaVar.getStoriesHashtagUsername()) ? null : slaVar.getStoriesHashtagUsername(), slaVar.getStoriesHashtag());
                slaVar.X1 = l8bVar2;
            }
            l8bVar = l8bVar2;
            this.s = l8bVar;
        } else if (slaVar.getStoriesArea() != null) {
            l8b l8bVar3 = slaVar.X1;
            if (l8bVar3 == null) {
                l8bVar3 = new g8b(currentAccount, slaVar.getStoriesArea());
                slaVar.X1 = l8bVar3;
            }
            l8bVar = l8bVar3;
            this.s = l8bVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = ce7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                l8bVar = eVar.getMessagesController().O1().z(0, i, slaVar.m1, true);
                this.s = l8bVar;
            } else {
                s8b O1 = eVar.getMessagesController().O1();
                long j2 = slaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    l8bVar = O1.z(i2, -1, j2, true);
                    this.s = l8bVar;
                }
                i2 = i3;
                l8bVar = O1.z(i2, -1, j2, true);
                this.s = l8bVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (l8bVar != null) {
            this.w = l8bVar.o();
            this.x = new nla(this, eVar.getMessagesController().O1(), slaVar.m1, this.s.c);
        }
        N();
    }

    @Override // mla, k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // mla, t89
    public final String F(int i) {
        y57 y57Var;
        TL_stories.StoryItem storyItem;
        l8b l8bVar = this.s;
        if (l8bVar == null || i < 0 || i >= l8bVar.i.size() || (y57Var = (y57) this.s.i.get(i)) == null || (storyItem = y57Var.l) == null) {
            return null;
        }
        return sc6.e0(storyItem.date, true);
    }

    @Override // mla, t89
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        l8b l8bVar;
        if (this.h || (l8bVar = this.s) == null) {
            return false;
        }
        if (l8bVar instanceof f8b) {
            sla slaVar = this.G;
            TLRPC.User X1 = ce7.s1(slaVar.y1.getCurrentAccount()).X1(Long.valueOf(slaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= l8bVar.i.size()) {
            return false;
        }
        y57 y57Var = (y57) this.s.i.get(i);
        l8b l8bVar2 = this.s;
        if (l8bVar2.f > 0) {
            return true;
        }
        return l8bVar2.m(y57Var.e1());
    }

    public final void N() {
        nka nkaVar;
        nka nkaVar2;
        nka nkaVar3;
        nka nkaVar4;
        l8b l8bVar = this.s;
        if (l8bVar == null || this.h) {
            return;
        }
        sla slaVar = this.G;
        boolean z = slaVar.o1;
        nka[] nkaVarArr = slaVar.n0;
        int[] iArr = slaVar.p1;
        if ((!z || (slaVar.n1 && l8bVar.g() > 1)) && this.s.g() > 0 && !slaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (nkaVarArr != null && (nkaVar3 = nkaVarArr[0]) != null && (nkaVar4 = nkaVarArr[1]) != null && nkaVar3.h != null && nkaVar4.h != null) {
                    slaVar.z1(false);
                }
                slaVar.n1 = iArr[1] == 1;
            } else if (slaVar.n1) {
                slaVar.n1 = false;
                iArr[1] = Math.max(2, kha.q1);
                if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (nkaVar2 = nkaVarArr[1]) != null && nkaVar.h != null && nkaVar2.h != null) {
                    slaVar.z1(false);
                }
            }
            slaVar.o1 = true;
        }
    }

    public final int O() {
        sla slaVar = this.G;
        zja zjaVar = slaVar.K;
        int[] iArr = slaVar.p1;
        return this == zjaVar ? iArr[0] : slaVar.x1(this) != -1 ? iArr[1] : slaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // mla, r99
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // mla, r99
    public final int d(int i) {
        return 19;
    }

    @Override // mla, r99
    public final int e() {
        return b();
    }

    @Override // r99
    public void f() {
        if (this.s != null) {
            sla slaVar = this.G;
            if (slaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ce7.s1(this.s.c).O1().E(slaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // mla, r99
    public final void t(na9 na9Var, int i) {
        if (this.s == null || na9Var.f != 19) {
            return;
        }
        View view = na9Var.a;
        if (view instanceof vla) {
            vla vlaVar = (vla) view;
            vlaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    vlaVar.g0 = false;
                    vlaVar.k(O(), null, false);
                    vlaVar.e0 = true;
                    return;
                }
                y57 y57Var = (y57) this.s.i.get(size);
                vlaVar.g0 = y57Var != null && this.s.m(y57Var.e1());
                sla slaVar = this.G;
                vlaVar.setReorder(slaVar.l0() || vlaVar.g0);
                vlaVar.h = slaVar.q0();
                vlaVar.k(O(), y57Var, false);
                if (!slaVar.F1 || y57Var == null) {
                    vlaVar.i(false, false);
                } else {
                    vlaVar.i(slaVar.c1[(y57.B0(y57Var.k) > slaVar.m1 ? 1 : (y57.B0(y57Var.k) == slaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) >= 0, true);
                }
                vlaVar.l(this.y, false);
                return;
            }
            r8b r8bVar = (r8b) arrayList.get(i);
            vlaVar.g0 = false;
            y57 y57Var2 = r8bVar.L;
            if (y57Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = r8bVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = r8bVar.f;
                ola olaVar = new ola(this.s.c, tL_storyItem);
                r8bVar.L = olaVar;
                olaVar.m = r8bVar;
                y57Var2 = olaVar;
            }
            vlaVar.k(O(), y57Var2, false);
            vlaVar.e0 = true;
            vlaVar.setReorder(false);
            vlaVar.i(false, false);
        }
    }

    @Override // mla, r99
    public final na9 x(ViewGroup viewGroup, int i) {
        na9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof vla) {
            ((vla) view).e0 = true;
        }
        return x;
    }

    @Override // mla
    public final int L(int i) {
        return i;
    }

    public pla(sla slaVar, Context context, boolean z) {
        this(slaVar, context, 0, z);
    }
}
