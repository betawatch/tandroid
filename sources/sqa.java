// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class sqa extends pqa {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ uqa J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public wdb s;
    public final int w;
    public final qqa x;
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
    public sqa(uqa uqaVar, Context context, int i, boolean z) {
        super(uqaVar, context);
        int i2;
        qzc b2;
        this.J = uqaVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = uqaVar.k1;
        long j = uqaVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        wdb wdbVar = null;
        if (!TextUtils.isEmpty(uqaVar.getStoriesHashtag())) {
            wdb wdbVar2 = uqaVar.K1;
            if (wdbVar2 == null) {
                wdbVar2 = new rdb(currentAccount, TextUtils.isEmpty(uqaVar.getStoriesHashtagUsername()) ? null : uqaVar.getStoriesHashtagUsername(), uqaVar.getStoriesHashtag());
                uqaVar.K1 = wdbVar2;
            }
            wdbVar = wdbVar2;
            this.s = wdbVar;
        } else if (uqaVar.getStoriesArea() != null) {
            wdb wdbVar3 = uqaVar.K1;
            if (wdbVar3 == null) {
                wdbVar3 = new rdb(currentAccount, uqaVar.getStoriesArea());
                uqaVar.K1 = wdbVar3;
            }
            wdbVar = wdbVar3;
            this.s = wdbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = gj7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                wdbVar = eVar.getMessagesController().S1().z(0, i, uqaVar.c1, true);
                this.s = wdbVar;
            } else {
                deb S1 = eVar.getMessagesController().S1();
                long j2 = uqaVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    wdbVar = S1.z(i2, -1, j2, true);
                    this.s = wdbVar;
                }
                i2 = i3;
                wdbVar = S1.z(i2, -1, j2, true);
                this.s = wdbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (wdbVar != null) {
            this.w = wdbVar.o();
            this.x = new qqa(this, eVar.getMessagesController().S1(), uqaVar.c1, this.s.c);
        }
        N();
    }

    @Override // pqa, jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // pqa, se9
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        wdb wdbVar = this.s;
        if (wdbVar == null || i < 0 || i >= wdbVar.i.size() || (xa7Var = (xa7) this.s.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
    }

    @Override // pqa, se9
    public final void I() {
        this.J.u1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        wdb wdbVar;
        if (this.h || (wdbVar = this.s) == null) {
            return false;
        }
        if (wdbVar instanceof qdb) {
            uqa uqaVar = this.J;
            qzc b2 = gj7.w1(uqaVar.k1.getCurrentAccount()).b2(Long.valueOf(uqaVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= wdbVar.i.size()) {
            return false;
        }
        xa7 xa7Var = (xa7) this.s.i.get(i);
        wdb wdbVar2 = this.s;
        if (wdbVar2.f > 0) {
            return true;
        }
        return wdbVar2.m(xa7Var.j1());
    }

    public final void N() {
        spa spaVar;
        spa spaVar2;
        spa spaVar3;
        spa spaVar4;
        wdb wdbVar = this.s;
        if (wdbVar == null || this.h) {
            return;
        }
        uqa uqaVar = this.J;
        boolean z = uqaVar.e1;
        spa[] spaVarArr = uqaVar.b0;
        int[] iArr = uqaVar.f1;
        if ((!z || (uqaVar.d1 && wdbVar.g() > 1)) && this.s.g() > 0 && !uqaVar.z0()) {
            uqaVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (spaVarArr != null && (spaVar3 = spaVarArr[0]) != null && (spaVar4 = spaVarArr[1]) != null && spaVar3.h != null && spaVar4.h != null) {
                    uqaVar.E1(false);
                }
                uqaVar.d1 = iArr[1] == 1;
            } else if (uqaVar.d1) {
                uqaVar.d1 = false;
                iArr[1] = Math.max(2, fna.q1);
                if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (spaVar2 = spaVarArr[1]) != null && spaVar.h != null && spaVar2.h != null) {
                    uqaVar.E1(false);
                }
            }
            uqaVar.e1 = true;
        }
    }

    public final int O() {
        uqa uqaVar = this.J;
        return this == uqaVar.n ? uqaVar.f1[0] : uqaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((xa7) this.s.i.get(i)).j1()));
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

    @Override // pqa, of9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.g0()) ? 0 : this.s.g());
    }

    @Override // pqa, of9
    public final int d(int i) {
        return 19;
    }

    @Override // pqa, of9
    public final int e() {
        return b();
    }

    @Override // of9
    public void f() {
        if (this.s != null) {
            uqa uqaVar = this.J;
            if (uqaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = gj7.w1(this.s.c).S1().E(uqaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // pqa, of9
    public final void t(kg9 kg9Var, int i) {
        if (this.s == null || kg9Var.f != 19) {
            return;
        }
        View view = kg9Var.a;
        if (view instanceof xqa) {
            xqa xqaVar = (xqa) view;
            xqaVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    xqaVar.j0 = false;
                    xqaVar.k(O(), null, false);
                    xqaVar.h0 = true;
                    return;
                }
                xa7 xa7Var = (xa7) this.s.i.get(size);
                xqaVar.j0 = xa7Var != null && this.s.m(xa7Var.j1());
                uqa uqaVar = this.J;
                xqaVar.setReorder(uqaVar.p0() || xqaVar.j0);
                xqaVar.h = uqaVar.x0();
                xqaVar.k(O(), xa7Var, false);
                if (!uqaVar.r1 || xa7Var == null) {
                    xqaVar.j(false, false);
                } else {
                    xqaVar.j(uqaVar.S0[(xa7.E0(xa7Var.k) > uqaVar.c1 ? 1 : (xa7.E0(xa7Var.k) == uqaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) >= 0, true);
                }
                xqaVar.l(this.y, false);
                return;
            }
            ceb cebVar = (ceb) arrayList.get(i);
            xqaVar.j0 = false;
            xa7 xa7Var2 = cebVar.O;
            if (xa7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = cebVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = cebVar.f;
                rqa rqaVar = new rqa(this.s.c, tL_storyItem);
                cebVar.O = rqaVar;
                rqaVar.m = cebVar;
                xa7Var2 = rqaVar;
            }
            xqaVar.k(O(), xa7Var2, false);
            xqaVar.h0 = true;
            xqaVar.setReorder(false);
            xqaVar.j(false, false);
        }
    }

    @Override // pqa, of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        kg9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof xqa) {
            ((xqa) view).h0 = true;
        }
        return x;
    }

    @Override // pqa
    public final int L(int i) {
        return i;
    }
}
