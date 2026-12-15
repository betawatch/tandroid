// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class osa extends lsa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ rsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public vfb s;
    public final int w;
    public final msa x;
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
    public osa(rsa rsaVar, Context context, int i, boolean z) {
        super(rsaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = rsaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = rsaVar.y1;
        long j = rsaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        vfb vfbVar = null;
        if (!TextUtils.isEmpty(rsaVar.getStoriesHashtag())) {
            vfb vfbVar2 = rsaVar.Z1;
            if (vfbVar2 == null) {
                vfbVar2 = new qfb(currentAccount, TextUtils.isEmpty(rsaVar.getStoriesHashtagUsername()) ? null : rsaVar.getStoriesHashtagUsername(), rsaVar.getStoriesHashtag());
                rsaVar.Z1 = vfbVar2;
            }
            vfbVar = vfbVar2;
            this.s = vfbVar;
        } else if (rsaVar.getStoriesArea() != null) {
            vfb vfbVar3 = rsaVar.Z1;
            if (vfbVar3 == null) {
                vfbVar3 = new qfb(currentAccount, rsaVar.getStoriesArea());
                rsaVar.Z1 = vfbVar3;
            }
            vfbVar = vfbVar3;
            this.s = vfbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = mj7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                vfbVar = eVar.getMessagesController().O1().z(0, i, rsaVar.m1, true);
                this.s = vfbVar;
            } else {
                cgb O1 = eVar.getMessagesController().O1();
                long j2 = rsaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    vfbVar = O1.z(i2, -1, j2, true);
                    this.s = vfbVar;
                }
                i2 = i3;
                vfbVar = O1.z(i2, -1, j2, true);
                this.s = vfbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (vfbVar != null) {
            this.w = vfbVar.o();
            this.x = new msa(this, eVar.getMessagesController().O1(), rsaVar.m1, this.s.c);
        }
        N();
    }

    @Override // lsa, dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // lsa, mf9
    public final String F(int i) {
        bb7 bb7Var;
        TL_stories.StoryItem storyItem;
        vfb vfbVar = this.s;
        if (vfbVar == null || i < 0 || i >= vfbVar.i.size() || (bb7Var = (bb7) this.s.i.get(i)) == null || (storyItem = bb7Var.l) == null) {
            return null;
        }
        return ii6.e0(storyItem.date, true);
    }

    @Override // lsa, mf9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        vfb vfbVar;
        if (this.h || (vfbVar = this.s) == null) {
            return false;
        }
        if (vfbVar instanceof pfb) {
            rsa rsaVar = this.G;
            TLRPC.User X1 = mj7.s1(rsaVar.y1.getCurrentAccount()).X1(Long.valueOf(rsaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= vfbVar.i.size()) {
            return false;
        }
        bb7 bb7Var = (bb7) this.s.i.get(i);
        vfb vfbVar2 = this.s;
        if (vfbVar2.f > 0) {
            return true;
        }
        return vfbVar2.m(bb7Var.f1());
    }

    public final void N() {
        lra lraVar;
        lra lraVar2;
        lra lraVar3;
        lra lraVar4;
        vfb vfbVar = this.s;
        if (vfbVar == null || this.h) {
            return;
        }
        rsa rsaVar = this.G;
        boolean z = rsaVar.o1;
        lra[] lraVarArr = rsaVar.n0;
        int[] iArr = rsaVar.p1;
        if ((!z || (rsaVar.n1 && vfbVar.g() > 1)) && this.s.g() > 0 && !rsaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (lraVarArr != null && (lraVar3 = lraVarArr[0]) != null && (lraVar4 = lraVarArr[1]) != null && lraVar3.h != null && lraVar4.h != null) {
                    rsaVar.E1(false);
                }
                rsaVar.n1 = iArr[1] == 1;
            } else if (rsaVar.n1) {
                rsaVar.n1 = false;
                iArr[1] = Math.max(2, hoa.q1);
                if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.h != null && lraVar2.h != null) {
                    rsaVar.E1(false);
                }
            }
            rsaVar.o1 = true;
        }
    }

    public final int O() {
        rsa rsaVar = this.G;
        wqa wqaVar = rsaVar.K;
        int[] iArr = rsaVar.p1;
        return this == wqaVar ? iArr[0] : rsaVar.C1(this) != -1 ? iArr[1] : rsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((bb7) this.s.i.get(i)).f1()));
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

    @Override // lsa, jg9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // lsa, jg9
    public final int d(int i) {
        return 19;
    }

    @Override // lsa, jg9
    public final int e() {
        return b();
    }

    @Override // jg9
    public void f() {
        if (this.s != null) {
            rsa rsaVar = this.G;
            if (rsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = mj7.s1(this.s.c).O1().E(rsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // lsa, jg9
    public final void t(fh9 fh9Var, int i) {
        if (this.s == null || fh9Var.f != 19) {
            return;
        }
        View view = fh9Var.a;
        if (view instanceof usa) {
            usa usaVar = (usa) view;
            usaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    usaVar.g0 = false;
                    usaVar.k(O(), null, false);
                    usaVar.e0 = true;
                    return;
                }
                bb7 bb7Var = (bb7) this.s.i.get(size);
                usaVar.g0 = bb7Var != null && this.s.m(bb7Var.f1());
                rsa rsaVar = this.G;
                usaVar.setReorder(rsaVar.o0() || usaVar.g0);
                usaVar.h = rsaVar.u0();
                usaVar.k(O(), bb7Var, false);
                if (!rsaVar.F1 || bb7Var == null) {
                    usaVar.i(false, false);
                } else {
                    usaVar.i(rsaVar.c1[(bb7.B0(bb7Var.k) > rsaVar.m1 ? 1 : (bb7.B0(bb7Var.k) == rsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var.f1()) >= 0, true);
                }
                usaVar.l(this.y, false);
                return;
            }
            bgb bgbVar = (bgb) arrayList.get(i);
            usaVar.g0 = false;
            bb7 bb7Var2 = bgbVar.L;
            if (bb7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = bgbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = bgbVar.f;
                nsa nsaVar = new nsa(this.s.c, tL_storyItem);
                bgbVar.L = nsaVar;
                nsaVar.m = bgbVar;
                bb7Var2 = nsaVar;
            }
            usaVar.k(O(), bb7Var2, false);
            usaVar.e0 = true;
            usaVar.setReorder(false);
            usaVar.i(false, false);
        }
    }

    @Override // lsa, jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        fh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof usa) {
            ((usa) view).e0 = true;
        }
        return x;
    }

    @Override // lsa
    public final int L(int i) {
        return i;
    }

    public osa(rsa rsaVar, Context context, boolean z) {
        this(rsaVar, context, 0, z);
    }
}
