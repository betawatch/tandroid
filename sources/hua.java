// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class hua extends eua {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ kua G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public rhb s;
    public final int w;
    public final fua x;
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
    public hua(kua kuaVar, Context context, int i, boolean z) {
        super(kuaVar, context);
        int i2;
        TLRPC.User Z1;
        this.G = kuaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = kuaVar.h1;
        long j = kuaVar.Z0;
        int currentAccount = eVar.getCurrentAccount();
        rhb rhbVar = null;
        if (!TextUtils.isEmpty(kuaVar.getStoriesHashtag())) {
            rhb rhbVar2 = kuaVar.H1;
            if (rhbVar2 == null) {
                rhbVar2 = new mhb(currentAccount, TextUtils.isEmpty(kuaVar.getStoriesHashtagUsername()) ? null : kuaVar.getStoriesHashtagUsername(), kuaVar.getStoriesHashtag());
                kuaVar.H1 = rhbVar2;
            }
            rhbVar = rhbVar2;
            this.s = rhbVar;
        } else if (kuaVar.getStoriesArea() != null) {
            rhb rhbVar3 = kuaVar.H1;
            if (rhbVar3 == null) {
                rhbVar3 = new mhb(currentAccount, kuaVar.getStoriesArea());
                kuaVar.H1 = rhbVar3;
            }
            rhbVar = rhbVar3;
            this.s = rhbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (Z1 = pk7.u1(currentAccount).Z1(Long.valueOf(j))) != null && Z1.bot;
            if (i <= 0) {
                rhbVar = eVar.getMessagesController().Q1().z(0, i, kuaVar.Z0, true);
                this.s = rhbVar;
            } else {
                yhb Q1 = eVar.getMessagesController().Q1();
                long j2 = kuaVar.Z0;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    rhbVar = Q1.z(i2, -1, j2, true);
                    this.s = rhbVar;
                }
                i2 = i3;
                rhbVar = Q1.z(i2, -1, j2, true);
                this.s = rhbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (rhbVar != null) {
            this.w = rhbVar.o();
            this.x = new fua(this, eVar.getMessagesController().Q1(), kuaVar.Z0, this.s.c);
        }
        N();
    }

    @Override // eua, ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // eua, jh9
    public final String F(int i) {
        fc7 fc7Var;
        TL_stories.StoryItem storyItem;
        rhb rhbVar = this.s;
        if (rhbVar == null || i < 0 || i >= rhbVar.i.size() || (fc7Var = (fc7) this.s.i.get(i)) == null || (storyItem = fc7Var.l) == null) {
            return null;
        }
        return wi6.e0(storyItem.date, true);
    }

    @Override // eua, jh9
    public final void I() {
        this.G.t1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        rhb rhbVar;
        if (this.h || (rhbVar = this.s) == null) {
            return false;
        }
        if (rhbVar instanceof lhb) {
            kua kuaVar = this.G;
            TLRPC.User Z1 = pk7.u1(kuaVar.h1.getCurrentAccount()).Z1(Long.valueOf(kuaVar.Z0));
            return Z1 != null && Z1.bot && Z1.bot_has_main_app && Z1.bot_can_edit;
        }
        if (i < 0 || i >= rhbVar.i.size()) {
            return false;
        }
        fc7 fc7Var = (fc7) this.s.i.get(i);
        rhb rhbVar2 = this.s;
        if (rhbVar2.f > 0) {
            return true;
        }
        return rhbVar2.m(fc7Var.i1());
    }

    public final void N() {
        gta gtaVar;
        gta gtaVar2;
        gta gtaVar3;
        gta gtaVar4;
        rhb rhbVar = this.s;
        if (rhbVar == null || this.h) {
            return;
        }
        kua kuaVar = this.G;
        boolean z = kuaVar.b1;
        gta[] gtaVarArr = kuaVar.V;
        int[] iArr = kuaVar.c1;
        if ((!z || (kuaVar.a1 && rhbVar.g() > 1)) && this.s.g() > 0 && !kuaVar.y0()) {
            kuaVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (gtaVarArr != null && (gtaVar3 = gtaVarArr[0]) != null && (gtaVar4 = gtaVarArr[1]) != null && gtaVar3.h != null && gtaVar4.h != null) {
                    kuaVar.D1(false);
                }
                kuaVar.a1 = iArr[1] == 1;
            } else if (kuaVar.a1) {
                kuaVar.a1 = false;
                iArr[1] = Math.max(2, hqa.r1);
                if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (gtaVar2 = gtaVarArr[1]) != null && gtaVar.h != null && gtaVar2.h != null) {
                    kuaVar.D1(false);
                }
            }
            kuaVar.b1 = true;
        }
    }

    public final int O() {
        kua kuaVar = this.G;
        return this == kuaVar.n ? kuaVar.c1[0] : kuaVar.c1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((fc7) this.s.i.get(i)).i1()));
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

    @Override // eua, gi9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // eua, gi9
    public final int d(int i) {
        return 19;
    }

    @Override // eua, gi9
    public final int e() {
        return b();
    }

    @Override // gi9
    public void f() {
        if (this.s != null) {
            kua kuaVar = this.G;
            if (kuaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = pk7.u1(this.s.c).Q1().E(kuaVar.Z0);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // eua, gi9
    public final void t(cj9 cj9Var, int i) {
        if (this.s == null || cj9Var.f != 19) {
            return;
        }
        View view = cj9Var.a;
        if (view instanceof nua) {
            nua nuaVar = (nua) view;
            nuaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    nuaVar.g0 = false;
                    nuaVar.k(O(), null, false);
                    nuaVar.e0 = true;
                    return;
                }
                fc7 fc7Var = (fc7) this.s.i.get(size);
                nuaVar.g0 = fc7Var != null && this.s.m(fc7Var.i1());
                kua kuaVar = this.G;
                nuaVar.setReorder(kuaVar.o0() || nuaVar.g0);
                nuaVar.h = kuaVar.w0();
                nuaVar.k(O(), fc7Var, false);
                if (!kuaVar.o1 || fc7Var == null) {
                    nuaVar.j(false, false);
                } else {
                    nuaVar.j(kuaVar.P0[(fc7.E0(fc7Var.k) > kuaVar.Z0 ? 1 : (fc7.E0(fc7Var.k) == kuaVar.Z0 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) >= 0, true);
                }
                nuaVar.l(this.y, false);
                return;
            }
            xhb xhbVar = (xhb) arrayList.get(i);
            nuaVar.g0 = false;
            fc7 fc7Var2 = xhbVar.L;
            if (fc7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = xhbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = xhbVar.f;
                gua guaVar = new gua(this.s.c, tL_storyItem);
                xhbVar.L = guaVar;
                guaVar.m = xhbVar;
                fc7Var2 = guaVar;
            }
            nuaVar.k(O(), fc7Var2, false);
            nuaVar.e0 = true;
            nuaVar.setReorder(false);
            nuaVar.j(false, false);
        }
    }

    @Override // eua, gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        cj9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof nua) {
            ((nua) view).e0 = true;
        }
        return x;
    }

    @Override // eua
    public final int L(int i) {
        return i;
    }
}
