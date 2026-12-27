// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class q0b extends n0b {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ t0b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public gob s;
    public final int w;
    public final o0b x;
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
    public q0b(t0b t0bVar, Context context, int i, boolean z) {
        super(t0bVar, context);
        int i2;
        TLRPC.User b2;
        this.J = t0bVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = t0bVar.k1;
        long j = t0bVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        gob gobVar = null;
        if (!TextUtils.isEmpty(t0bVar.getStoriesHashtag())) {
            gob gobVar2 = t0bVar.K1;
            if (gobVar2 == null) {
                gobVar2 = new bob(currentAccount, TextUtils.isEmpty(t0bVar.getStoriesHashtagUsername()) ? null : t0bVar.getStoriesHashtagUsername(), t0bVar.getStoriesHashtag());
                t0bVar.K1 = gobVar2;
            }
            gobVar = gobVar2;
            this.s = gobVar;
        } else if (t0bVar.getStoriesArea() != null) {
            gob gobVar3 = t0bVar.K1;
            if (gobVar3 == null) {
                gobVar3 = new bob(currentAccount, t0bVar.getStoriesArea());
                t0bVar.K1 = gobVar3;
            }
            gobVar = gobVar3;
            this.s = gobVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = wp7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                gobVar = eVar.getMessagesController().S1().z(0, i, t0bVar.c1, true);
                this.s = gobVar;
            } else {
                nob S1 = eVar.getMessagesController().S1();
                long j2 = t0bVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    gobVar = S1.z(i2, -1, j2, true);
                    this.s = gobVar;
                }
                i2 = i3;
                gobVar = S1.z(i2, -1, j2, true);
                this.s = gobVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (gobVar != null) {
            this.w = gobVar.o();
            this.x = new o0b(this, eVar.getMessagesController().S1(), t0bVar.c1, this.s.c);
        }
        N();
    }

    @Override // n0b, on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // n0b, xm9
    public final String F(int i) {
        hh7 hh7Var;
        TL_stories.StoryItem storyItem;
        gob gobVar = this.s;
        if (gobVar == null || i < 0 || i >= gobVar.i.size() || (hh7Var = (hh7) this.s.i.get(i)) == null || (storyItem = hh7Var.l) == null) {
            return null;
        }
        return oo6.e0(storyItem.date, true);
    }

    @Override // n0b, xm9
    public final void I() {
        this.J.t1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        gob gobVar;
        if (this.h || (gobVar = this.s) == null) {
            return false;
        }
        if (gobVar instanceof aob) {
            t0b t0bVar = this.J;
            TLRPC.User b2 = wp7.w1(t0bVar.k1.getCurrentAccount()).b2(Long.valueOf(t0bVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= gobVar.i.size()) {
            return false;
        }
        hh7 hh7Var = (hh7) this.s.i.get(i);
        gob gobVar2 = this.s;
        if (gobVar2.f > 0) {
            return true;
        }
        return gobVar2.m(hh7Var.i1());
    }

    public final void N() {
        pza pzaVar;
        pza pzaVar2;
        pza pzaVar3;
        pza pzaVar4;
        gob gobVar = this.s;
        if (gobVar == null || this.h) {
            return;
        }
        t0b t0bVar = this.J;
        boolean z = t0bVar.e1;
        pza[] pzaVarArr = t0bVar.b0;
        int[] iArr = t0bVar.f1;
        if ((!z || (t0bVar.d1 && gobVar.g() > 1)) && this.s.g() > 0 && !t0bVar.y0()) {
            t0bVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (pzaVarArr != null && (pzaVar3 = pzaVarArr[0]) != null && (pzaVar4 = pzaVarArr[1]) != null && pzaVar3.h != null && pzaVar4.h != null) {
                    t0bVar.D1(false);
                }
                t0bVar.d1 = iArr[1] == 1;
            } else if (t0bVar.d1) {
                t0bVar.d1 = false;
                iArr[1] = Math.max(2, pwa.q1);
                if (pzaVarArr != null && (pzaVar = pzaVarArr[0]) != null && (pzaVar2 = pzaVarArr[1]) != null && pzaVar.h != null && pzaVar2.h != null) {
                    t0bVar.D1(false);
                }
            }
            t0bVar.e1 = true;
        }
    }

    public final int O() {
        t0b t0bVar = this.J;
        return this == t0bVar.n ? t0bVar.f1[0] : t0bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((hh7) this.s.i.get(i)).i1()));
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

    @Override // n0b, un9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.f0()) ? 0 : this.s.g());
    }

    @Override // n0b, un9
    public final int d(int i) {
        return 19;
    }

    @Override // n0b, un9
    public final int e() {
        return b();
    }

    @Override // un9
    public void f() {
        if (this.s != null) {
            t0b t0bVar = this.J;
            if (t0bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = wp7.w1(this.s.c).S1().E(t0bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // n0b, un9
    public final void t(qo9 qo9Var, int i) {
        if (this.s == null || qo9Var.f != 19) {
            return;
        }
        View view = qo9Var.a;
        if (view instanceof w0b) {
            w0b w0bVar = (w0b) view;
            w0bVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    w0bVar.j0 = false;
                    w0bVar.k(O(), null, false);
                    w0bVar.h0 = true;
                    return;
                }
                hh7 hh7Var = (hh7) this.s.i.get(size);
                w0bVar.j0 = hh7Var != null && this.s.m(hh7Var.i1());
                t0b t0bVar = this.J;
                w0bVar.setReorder(t0bVar.o0() || w0bVar.j0);
                w0bVar.h = t0bVar.w0();
                w0bVar.k(O(), hh7Var, false);
                if (!t0bVar.r1 || hh7Var == null) {
                    w0bVar.j(false, false);
                } else {
                    w0bVar.j(t0bVar.S0[(hh7.E0(hh7Var.k) > t0bVar.c1 ? 1 : (hh7.E0(hh7Var.k) == t0bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) >= 0, true);
                }
                w0bVar.l(this.y, false);
                return;
            }
            mob mobVar = (mob) arrayList.get(i);
            w0bVar.j0 = false;
            hh7 hh7Var2 = mobVar.O;
            if (hh7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = mobVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = mobVar.f;
                p0b p0bVar = new p0b(this.s.c, tL_storyItem);
                mobVar.O = p0bVar;
                p0bVar.m = mobVar;
                hh7Var2 = p0bVar;
            }
            w0bVar.k(O(), hh7Var2, false);
            w0bVar.h0 = true;
            w0bVar.setReorder(false);
            w0bVar.j(false, false);
        }
    }

    @Override // n0b, un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qo9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof w0b) {
            ((w0b) view).h0 = true;
        }
        return x;
    }

    @Override // n0b
    public final int L(int i) {
        return i;
    }
}
