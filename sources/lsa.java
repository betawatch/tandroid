// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class lsa extends isa {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ nsa J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public pfb s;
    public final int w;
    public final jsa x;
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
    public lsa(nsa nsaVar, Context context, int i, boolean z) {
        super(nsaVar, context);
        int i2;
        k2d b2;
        this.J = nsaVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = nsaVar.k1;
        long j = nsaVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        pfb pfbVar = null;
        if (!TextUtils.isEmpty(nsaVar.getStoriesHashtag())) {
            pfb pfbVar2 = nsaVar.K1;
            if (pfbVar2 == null) {
                pfbVar2 = new kfb(currentAccount, TextUtils.isEmpty(nsaVar.getStoriesHashtagUsername()) ? null : nsaVar.getStoriesHashtagUsername(), nsaVar.getStoriesHashtag());
                nsaVar.K1 = pfbVar2;
            }
            pfbVar = pfbVar2;
            this.s = pfbVar;
        } else if (nsaVar.getStoriesArea() != null) {
            pfb pfbVar3 = nsaVar.K1;
            if (pfbVar3 == null) {
                pfbVar3 = new kfb(currentAccount, nsaVar.getStoriesArea());
                nsaVar.K1 = pfbVar3;
            }
            pfbVar = pfbVar3;
            this.s = pfbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = mk7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                pfbVar = eVar.getMessagesController().S1().z(0, i, nsaVar.c1, true);
                this.s = pfbVar;
            } else {
                xfb S1 = eVar.getMessagesController().S1();
                long j2 = nsaVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    pfbVar = S1.z(i2, -1, j2, true);
                    this.s = pfbVar;
                }
                i2 = i3;
                pfbVar = S1.z(i2, -1, j2, true);
                this.s = pfbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (pfbVar != null) {
            this.w = pfbVar.o();
            this.x = new jsa(this, eVar.getMessagesController().S1(), nsaVar.c1, this.s.c);
        }
        N();
    }

    @Override // isa, bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // isa, kg9
    public final String F(int i) {
        dc7 dc7Var;
        TL_stories.StoryItem storyItem;
        pfb pfbVar = this.s;
        if (pfbVar == null || i < 0 || i >= pfbVar.i.size() || (dc7Var = (dc7) this.s.i.get(i)) == null || (storyItem = dc7Var.l) == null) {
            return null;
        }
        return fj6.e0(storyItem.date, true);
    }

    @Override // isa, kg9
    public final void I() {
        this.J.u1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        pfb pfbVar;
        if (this.h || (pfbVar = this.s) == null) {
            return false;
        }
        if (pfbVar instanceof jfb) {
            nsa nsaVar = this.J;
            k2d b2 = mk7.w1(nsaVar.k1.getCurrentAccount()).b2(Long.valueOf(nsaVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= pfbVar.i.size()) {
            return false;
        }
        dc7 dc7Var = (dc7) this.s.i.get(i);
        pfb pfbVar2 = this.s;
        if (pfbVar2.f > 0) {
            return true;
        }
        return pfbVar2.m(dc7Var.j1());
    }

    public final void N() {
        lra lraVar;
        lra lraVar2;
        lra lraVar3;
        lra lraVar4;
        pfb pfbVar = this.s;
        if (pfbVar == null || this.h) {
            return;
        }
        nsa nsaVar = this.J;
        boolean z = nsaVar.e1;
        lra[] lraVarArr = nsaVar.b0;
        int[] iArr = nsaVar.f1;
        if ((!z || (nsaVar.d1 && pfbVar.g() > 1)) && this.s.g() > 0 && !nsaVar.z0()) {
            nsaVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (lraVarArr != null && (lraVar3 = lraVarArr[0]) != null && (lraVar4 = lraVarArr[1]) != null && lraVar3.h != null && lraVar4.h != null) {
                    nsaVar.E1(false);
                }
                nsaVar.d1 = iArr[1] == 1;
            } else if (nsaVar.d1) {
                nsaVar.d1 = false;
                iArr[1] = Math.max(2, apa.q1);
                if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.h != null && lraVar2.h != null) {
                    nsaVar.E1(false);
                }
            }
            nsaVar.e1 = true;
        }
    }

    public final int O() {
        nsa nsaVar = this.J;
        return this == nsaVar.n ? nsaVar.f1[0] : nsaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((dc7) this.s.i.get(i)).j1()));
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

    @Override // isa, gh9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.g0()) ? 0 : this.s.g());
    }

    @Override // isa, gh9
    public final int d(int i) {
        return 19;
    }

    @Override // isa, gh9
    public final int e() {
        return b();
    }

    @Override // gh9
    public void f() {
        if (this.s != null) {
            nsa nsaVar = this.J;
            if (nsaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = mk7.w1(this.s.c).S1().E(nsaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // isa, gh9
    public final void t(ci9 ci9Var, int i) {
        if (this.s == null || ci9Var.f != 19) {
            return;
        }
        View view = ci9Var.a;
        if (view instanceof qsa) {
            qsa qsaVar = (qsa) view;
            qsaVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    qsaVar.j0 = false;
                    qsaVar.k(O(), null, false);
                    qsaVar.h0 = true;
                    return;
                }
                dc7 dc7Var = (dc7) this.s.i.get(size);
                qsaVar.j0 = dc7Var != null && this.s.m(dc7Var.j1());
                nsa nsaVar = this.J;
                qsaVar.setReorder(nsaVar.p0() || qsaVar.j0);
                qsaVar.h = nsaVar.x0();
                qsaVar.k(O(), dc7Var, false);
                if (!nsaVar.r1 || dc7Var == null) {
                    qsaVar.j(false, false);
                } else {
                    qsaVar.j(nsaVar.S0[(dc7.E0(dc7Var.k) > nsaVar.c1 ? 1 : (dc7.E0(dc7Var.k) == nsaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(dc7Var.j1()) >= 0, true);
                }
                qsaVar.l(this.y, false);
                return;
            }
            wfb wfbVar = (wfb) arrayList.get(i);
            qsaVar.j0 = false;
            dc7 dc7Var2 = wfbVar.O;
            if (dc7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = wfbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = wfbVar.f;
                ksa ksaVar = new ksa(this.s.c, tL_storyItem);
                wfbVar.O = ksaVar;
                ksaVar.m = wfbVar;
                dc7Var2 = ksaVar;
            }
            qsaVar.k(O(), dc7Var2, false);
            qsaVar.h0 = true;
            qsaVar.setReorder(false);
            qsaVar.j(false, false);
        }
    }

    @Override // isa, gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ci9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof qsa) {
            ((qsa) view).h0 = true;
        }
        return x;
    }

    @Override // isa
    public final int L(int i) {
        return i;
    }
}
