// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class p1b extends m1b {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ s1b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public fpb s;
    public final int w;
    public final n1b x;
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
    public p1b(s1b s1bVar, Context context, int i, boolean z) {
        super(s1bVar, context);
        int i2;
        TLRPC.User b2;
        this.J = s1bVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = s1bVar.k1;
        long j = s1bVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        fpb fpbVar = null;
        if (!TextUtils.isEmpty(s1bVar.getStoriesHashtag())) {
            fpb fpbVar2 = s1bVar.K1;
            if (fpbVar2 == null) {
                fpbVar2 = new apb(currentAccount, TextUtils.isEmpty(s1bVar.getStoriesHashtagUsername()) ? null : s1bVar.getStoriesHashtagUsername(), s1bVar.getStoriesHashtag());
                s1bVar.K1 = fpbVar2;
            }
            fpbVar = fpbVar2;
            this.s = fpbVar;
        } else if (s1bVar.getStoriesArea() != null) {
            fpb fpbVar3 = s1bVar.K1;
            if (fpbVar3 == null) {
                fpbVar3 = new apb(currentAccount, s1bVar.getStoriesArea());
                s1bVar.K1 = fpbVar3;
            }
            fpbVar = fpbVar3;
            this.s = fpbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = kq7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                fpbVar = eVar.getMessagesController().S1().z(0, i, s1bVar.c1, true);
                this.s = fpbVar;
            } else {
                npb S1 = eVar.getMessagesController().S1();
                long j2 = s1bVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    fpbVar = S1.z(i2, -1, j2, true);
                    this.s = fpbVar;
                }
                i2 = i3;
                fpbVar = S1.z(i2, -1, j2, true);
                this.s = fpbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (fpbVar != null) {
            this.w = fpbVar.o();
            this.x = new n1b(this, eVar.getMessagesController().S1(), s1bVar.c1, this.s.c);
        }
        N();
    }

    @Override // m1b, no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // m1b, wn9
    public final String F(int i) {
        vh7 vh7Var;
        TL_stories.StoryItem storyItem;
        fpb fpbVar = this.s;
        if (fpbVar == null || i < 0 || i >= fpbVar.i.size() || (vh7Var = (vh7) this.s.i.get(i)) == null || (storyItem = vh7Var.l) == null) {
            return null;
        }
        return qo6.e0(storyItem.date, true);
    }

    @Override // m1b, wn9
    public final void I() {
        this.J.t1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        fpb fpbVar;
        if (this.h || (fpbVar = this.s) == null) {
            return false;
        }
        if (fpbVar instanceof zob) {
            s1b s1bVar = this.J;
            TLRPC.User b2 = kq7.w1(s1bVar.k1.getCurrentAccount()).b2(Long.valueOf(s1bVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= fpbVar.i.size()) {
            return false;
        }
        vh7 vh7Var = (vh7) this.s.i.get(i);
        fpb fpbVar2 = this.s;
        if (fpbVar2.f > 0) {
            return true;
        }
        return fpbVar2.m(vh7Var.i1());
    }

    public final void N() {
        o0b o0bVar;
        o0b o0bVar2;
        o0b o0bVar3;
        o0b o0bVar4;
        fpb fpbVar = this.s;
        if (fpbVar == null || this.h) {
            return;
        }
        s1b s1bVar = this.J;
        boolean z = s1bVar.e1;
        o0b[] o0bVarArr = s1bVar.b0;
        int[] iArr = s1bVar.f1;
        if ((!z || (s1bVar.d1 && fpbVar.g() > 1)) && this.s.g() > 0 && !s1bVar.y0()) {
            s1bVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (o0bVarArr != null && (o0bVar3 = o0bVarArr[0]) != null && (o0bVar4 = o0bVarArr[1]) != null && o0bVar3.h != null && o0bVar4.h != null) {
                    s1bVar.D1(false);
                }
                s1bVar.d1 = iArr[1] == 1;
            } else if (s1bVar.d1) {
                s1bVar.d1 = false;
                iArr[1] = Math.max(2, pxa.q1);
                if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (o0bVar2 = o0bVarArr[1]) != null && o0bVar.h != null && o0bVar2.h != null) {
                    s1bVar.D1(false);
                }
            }
            s1bVar.e1 = true;
        }
    }

    public final int O() {
        s1b s1bVar = this.J;
        return this == s1bVar.n ? s1bVar.f1[0] : s1bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((vh7) this.s.i.get(i)).i1()));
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

    @Override // m1b, to9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.f0()) ? 0 : this.s.g());
    }

    @Override // m1b, to9
    public final int d(int i) {
        return 19;
    }

    @Override // m1b, to9
    public final int e() {
        return b();
    }

    @Override // to9
    public void f() {
        if (this.s != null) {
            s1b s1bVar = this.J;
            if (s1bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = kq7.w1(this.s.c).S1().E(s1bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // m1b, to9
    public final void t(pp9 pp9Var, int i) {
        if (this.s == null || pp9Var.f != 19) {
            return;
        }
        View view = pp9Var.a;
        if (view instanceof v1b) {
            v1b v1bVar = (v1b) view;
            v1bVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    v1bVar.j0 = false;
                    v1bVar.k(O(), null, false);
                    v1bVar.h0 = true;
                    return;
                }
                vh7 vh7Var = (vh7) this.s.i.get(size);
                v1bVar.j0 = vh7Var != null && this.s.m(vh7Var.i1());
                s1b s1bVar = this.J;
                v1bVar.setReorder(s1bVar.o0() || v1bVar.j0);
                v1bVar.h = s1bVar.w0();
                v1bVar.k(O(), vh7Var, false);
                if (!s1bVar.r1 || vh7Var == null) {
                    v1bVar.j(false, false);
                } else {
                    v1bVar.j(s1bVar.S0[(vh7.E0(vh7Var.k) > s1bVar.c1 ? 1 : (vh7.E0(vh7Var.k) == s1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) >= 0, true);
                }
                v1bVar.l(this.y, false);
                return;
            }
            mpb mpbVar = (mpb) arrayList.get(i);
            v1bVar.j0 = false;
            vh7 vh7Var2 = mpbVar.O;
            if (vh7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = mpbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = mpbVar.f;
                o1b o1bVar = new o1b(this.s.c, tL_storyItem);
                mpbVar.O = o1bVar;
                o1bVar.m = mpbVar;
                vh7Var2 = o1bVar;
            }
            v1bVar.k(O(), vh7Var2, false);
            v1bVar.h0 = true;
            v1bVar.setReorder(false);
            v1bVar.j(false, false);
        }
    }

    @Override // m1b, to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        pp9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof v1b) {
            ((v1b) view).h0 = true;
        }
        return x;
    }

    @Override // m1b
    public final int L(int i) {
        return i;
    }
}
