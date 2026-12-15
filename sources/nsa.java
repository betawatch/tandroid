// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class nsa extends ksa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ qsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public ufb s;
    public final int w;
    public final lsa x;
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
    public nsa(qsa qsaVar, Context context, int i, boolean z) {
        super(qsaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = qsaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = qsaVar.y1;
        long j = qsaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        ufb ufbVar = null;
        if (!TextUtils.isEmpty(qsaVar.getStoriesHashtag())) {
            ufb ufbVar2 = qsaVar.Z1;
            if (ufbVar2 == null) {
                ufbVar2 = new pfb(currentAccount, TextUtils.isEmpty(qsaVar.getStoriesHashtagUsername()) ? null : qsaVar.getStoriesHashtagUsername(), qsaVar.getStoriesHashtag());
                qsaVar.Z1 = ufbVar2;
            }
            ufbVar = ufbVar2;
            this.s = ufbVar;
        } else if (qsaVar.getStoriesArea() != null) {
            ufb ufbVar3 = qsaVar.Z1;
            if (ufbVar3 == null) {
                ufbVar3 = new pfb(currentAccount, qsaVar.getStoriesArea());
                qsaVar.Z1 = ufbVar3;
            }
            ufbVar = ufbVar3;
            this.s = ufbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = lj7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                ufbVar = eVar.getMessagesController().O1().z(0, i, qsaVar.m1, true);
                this.s = ufbVar;
            } else {
                bgb O1 = eVar.getMessagesController().O1();
                long j2 = qsaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    ufbVar = O1.z(i2, -1, j2, true);
                    this.s = ufbVar;
                }
                i2 = i3;
                ufbVar = O1.z(i2, -1, j2, true);
                this.s = ufbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (ufbVar != null) {
            this.w = ufbVar.o();
            this.x = new lsa(this, eVar.getMessagesController().O1(), qsaVar.m1, this.s.c);
        }
        N();
    }

    @Override // ksa, cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ksa, lf9
    public final String F(int i) {
        ab7 ab7Var;
        TL_stories.StoryItem storyItem;
        ufb ufbVar = this.s;
        if (ufbVar == null || i < 0 || i >= ufbVar.i.size() || (ab7Var = (ab7) this.s.i.get(i)) == null || (storyItem = ab7Var.l) == null) {
            return null;
        }
        return hi6.e0(storyItem.date, true);
    }

    @Override // ksa, lf9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        ufb ufbVar;
        if (this.h || (ufbVar = this.s) == null) {
            return false;
        }
        if (ufbVar instanceof ofb) {
            qsa qsaVar = this.G;
            TLRPC.User X1 = lj7.s1(qsaVar.y1.getCurrentAccount()).X1(Long.valueOf(qsaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= ufbVar.i.size()) {
            return false;
        }
        ab7 ab7Var = (ab7) this.s.i.get(i);
        ufb ufbVar2 = this.s;
        if (ufbVar2.f > 0) {
            return true;
        }
        return ufbVar2.m(ab7Var.f1());
    }

    public final void N() {
        kra kraVar;
        kra kraVar2;
        kra kraVar3;
        kra kraVar4;
        ufb ufbVar = this.s;
        if (ufbVar == null || this.h) {
            return;
        }
        qsa qsaVar = this.G;
        boolean z = qsaVar.o1;
        kra[] kraVarArr = qsaVar.n0;
        int[] iArr = qsaVar.p1;
        if ((!z || (qsaVar.n1 && ufbVar.g() > 1)) && this.s.g() > 0 && !qsaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (kraVarArr != null && (kraVar3 = kraVarArr[0]) != null && (kraVar4 = kraVarArr[1]) != null && kraVar3.h != null && kraVar4.h != null) {
                    qsaVar.E1(false);
                }
                qsaVar.n1 = iArr[1] == 1;
            } else if (qsaVar.n1) {
                qsaVar.n1 = false;
                iArr[1] = Math.max(2, goa.q1);
                if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (kraVar2 = kraVarArr[1]) != null && kraVar.h != null && kraVar2.h != null) {
                    qsaVar.E1(false);
                }
            }
            qsaVar.o1 = true;
        }
    }

    public final int O() {
        qsa qsaVar = this.G;
        vqa vqaVar = qsaVar.K;
        int[] iArr = qsaVar.p1;
        return this == vqaVar ? iArr[0] : qsaVar.C1(this) != -1 ? iArr[1] : qsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ab7) this.s.i.get(i)).f1()));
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

    @Override // ksa, ig9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // ksa, ig9
    public final int d(int i) {
        return 19;
    }

    @Override // ksa, ig9
    public final int e() {
        return b();
    }

    @Override // ig9
    public void f() {
        if (this.s != null) {
            qsa qsaVar = this.G;
            if (qsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = lj7.s1(this.s.c).O1().E(qsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // ksa, ig9
    public final void t(eh9 eh9Var, int i) {
        if (this.s == null || eh9Var.f != 19) {
            return;
        }
        View view = eh9Var.a;
        if (view instanceof tsa) {
            tsa tsaVar = (tsa) view;
            tsaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    tsaVar.g0 = false;
                    tsaVar.k(O(), null, false);
                    tsaVar.e0 = true;
                    return;
                }
                ab7 ab7Var = (ab7) this.s.i.get(size);
                tsaVar.g0 = ab7Var != null && this.s.m(ab7Var.f1());
                qsa qsaVar = this.G;
                tsaVar.setReorder(qsaVar.o0() || tsaVar.g0);
                tsaVar.h = qsaVar.u0();
                tsaVar.k(O(), ab7Var, false);
                if (!qsaVar.F1 || ab7Var == null) {
                    tsaVar.i(false, false);
                } else {
                    tsaVar.i(qsaVar.c1[(ab7.B0(ab7Var.k) > qsaVar.m1 ? 1 : (ab7.B0(ab7Var.k) == qsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ab7Var.f1()) >= 0, true);
                }
                tsaVar.l(this.y, false);
                return;
            }
            agb agbVar = (agb) arrayList.get(i);
            tsaVar.g0 = false;
            ab7 ab7Var2 = agbVar.L;
            if (ab7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = agbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = agbVar.f;
                msa msaVar = new msa(this.s.c, tL_storyItem);
                agbVar.L = msaVar;
                msaVar.m = agbVar;
                ab7Var2 = msaVar;
            }
            tsaVar.k(O(), ab7Var2, false);
            tsaVar.e0 = true;
            tsaVar.setReorder(false);
            tsaVar.i(false, false);
        }
    }

    @Override // ksa, ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        eh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof tsa) {
            ((tsa) view).e0 = true;
        }
        return x;
    }

    @Override // ksa
    public final int L(int i) {
        return i;
    }

    public nsa(qsa qsaVar, Context context, boolean z) {
        this(qsaVar, context, 0, z);
    }
}
